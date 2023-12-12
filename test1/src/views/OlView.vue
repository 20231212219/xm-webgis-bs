<template>
  <div class="map-box">
    <div class="title">
      <dv-decoration-5 class="decoration transfromColor"></dv-decoration-5>
      <h3 class="title-text transfromColor">地震数据可视化平台</h3>
    </div>
    <div class="menu-box">
      <div class="menu menu-left">
        <div class="menu-item">图源</div>
        <div class="menu-item">图层</div>
        <div class="menu-item">查询</div>
      </div>
      <div class="menu menu-right">
        <div class="menu-item">工具</div>
        <div class="menu-item">关于</div>
        <!-- <div class="menu-item">搜索</div> -->
      </div>
    </div>
    <div id="map" class="map"></div>
    <!-- 组件 -->
    <left-row></left-row>
    <span class="right-menu-list">
      <right-row></right-row>
      <M0/>
    </span>

    <div class="bottom-components">
      <dv-border-box-10
        backgroundColor="#00003bc1"
        :color="['#4789e3', '#65bfe5']"
        class="left-row-bg"
      >
        <Time-Scroll></Time-Scroll>
      </dv-border-box-10>
    </div>
  </div>
</template>

<script>
import { Map, View, Feature, Overlay } from "ol";
import { Polygon } from "ol/geom";
import * as olProj from "ol/proj";
import { Transform } from "ol/transform";
import VectorLayer from "ol/layer/Vector";
import TileLayer from "ol/layer/Tile";
import LayerTile from "ol/layer/Tile";
import GeoJSON from "ol/format/GeoJSON";
import { pan } from "ol/interaction/Interaction";
import TileGrid from "ol/tilegrid/TileGrid";
import TileImage from "ol/source/TileImage";
import ImageLayer from "ol/layer/Image";
import { Raster as RasterSource } from "ol/source";
import XYZ from "ol/source/XYZ";
import OSM from "ol/source/OSM";
import { Style, Stroke, Fill } from "ol/style";

import { fromLonLat, getLevel } from "@/utils";

import VectorSource from "ol/source/Vector";

import LeftRow from "@/components/LeftRow";
import RightRow from "@/components/RightRow.vue";
import Time_Scroll from "@/components/Time_Scroll.vue";
import M_0 from '@/components/menu/M_0'

import { getDataAll } from "@/api/index";
export default {
  name: "Test1OlView",
  components: {
    "left-row": LeftRow,
    "right-row": RightRow,
    "Time-Scroll": Time_Scroll,
    "M0": M_0
  },
  data() {
    return {
      openMap: null,
      point: this.$store.state.point,
      // token
      token: "b9031f80391e6b65bd1dd80dcde1b097",
      token1: "bffd0ce8bba01c741131af47c414eafc",
      t: "cfa8d419cee99810c9987fca7fe904c9",
      // 西宁的坐标
      center: [104, 36],
      z: 4.5,
    };
  },
  computed: {
    getPoint() {
      return this.$store.state.point;
    },
    getGoto() {
      return this.$store.state.goto;
    },
  },
  watch: {
    getPoint: {
      handler(newVal, oldVal) {
        this.point = newVal;
      },
      deep: true,
      immediate: true,
    },
    getGoto: {
      handler(newVal, oldVal) {
        if (newVal) {
          this.setCenterPoint();
          this.$store.commit("setGoto", false);
        }
      },
      deep: true,
      immediate: true,
    },
  },
  mounted() {
    this.initMap();

    setTimeout(() => {
      this.setFlashPoint2(this.point.lon, this.point.lat, this.point.id);
    }, 500);

    this.getDataAll();
  },

  methods: {
    initMap() {
      let _this = this;

      //高德使用
      var gaodeMapLayer = new TileLayer({
        title: "高德地图",
        className: "baseLayerClass",
        source: new XYZ({
          url: "http://wprd0{1-4}.is.autonavi.com/appmaptile?lang=zh_cn&size=1&style=7&x={x}&y={y}&z={z}",
          wrapX: false,
          extent: [68.17665, 7.96553, 97.40256, 35.49401],
        }),
      });

      // 天地图
      let layerOrigin = new LayerTile({
        name: "天地图矢量图层",
        className: "baseLayerClass",
        source: new XYZ({
          url: `http://t4.tianditu.com/DataServer?T=vec_w&tk=${_this.token}&x={x}&y={y}&l={z}`,
          // wrapX: false,
          crossOrigin: "anonymous",
        }),
      });
      // 标注图层(就是我们所看见的行政区名称，道路)
      var tileMark = new TileLayer({
        title: "标注图层",
        className: "baseLayerClass",
        source: new XYZ({
          // wrapX: false,
          crossOrigin: "anonymous",
          url: "http://t4.tianditu.com/DataServer?T=cva_w&tk=b9031f80391e6b65bd1dd80dcde1b097&x={x}&y={y}&l={z}",
          crossOrigin: "anonymous",
        }),
      });

      this.openMap = new Map({
        target: "map",
        layers: [gaodeMapLayer],
        // layers: [layerOrigin, tileMark],
        view: new View({
          projection: "EPSG:3857", // 3857
          center: fromLonLat(_this.center[0], _this.center[1]),
          zoom: _this.z,
          // extent: [-180, -90, 180, 90]
        }),
        // 显示鼠标位置坐标
        controls: [],
      });

      let geoJson = new VectorLayer({
        name: "geoJson",
        className: "geoJsonLine",
        source: new VectorSource({
          url: "./geoJson/China_line_.json",
          // url: "./geoJson/China.json",
          format: new GeoJSON(),
        }),
        style: new Style({
          stroke: new Stroke({
            color: [71, 137, 227, 1],
            width: 4, // 设置描边宽度为 4 像素
          }),
        }),
      });
      this.openMap.addLayer(geoJson);

      // this.setFlashPoint()
    },

    async getDataAll() {
      const { data: res } = await getDataAll(2011, 2012);

      this.$store.commit("setPoints", res);
    },
    setFlashPoint1(lon, lat, id) {
      var el = document.querySelector(".point_animation");
      if (el) {
        el.remove();
        console.log("el remove");
      }
      //第一种样式
      var element = document.createElement("div");
      this.setEvent(element, "click", id);

      element.className = "point_animation";
      var p = document.createElement("p");
      var span = document.createElement("span");
      element.appendChild(p);
      element.appendChild(span);
      var point_overlay = new Overlay({
        element: element,
        positioning: "center-center",
      });
      this.openMap.addOverlay(point_overlay);
      point_overlay.setPosition(fromLonLat(lon, lat));
    },
    setFlashPoint2(lon, lat, id) {
      var el = document.querySelector(".css_animation");
      if (el) {
        el.remove();
        console.log("el remove");
      }
      //第二种样式
      var ele = document.createElement("div");

      this.setEvent(ele, "click", id);
      ele.className = "css_animation";
      var point_overlay2 = new Overlay({
        element: ele,
        positioning: "center-center",
      });
      this.openMap.addOverlay(point_overlay2);
      point_overlay2.setPosition(fromLonLat(lon, lat));
    },
    setFlashPoint() {
      //第一种样式
      var element = document.createElement("div");
      element.className = "point_animation";
      var p = document.createElement("p");
      var span = document.createElement("span");
      element.appendChild(p);
      element.appendChild(span);
      var point_overlay = new Overlay({
        element: element,
        positioning: "center-center",
      });
      this.openMap.addOverlay(point_overlay);
      point_overlay.setPosition(fromLonLat(120, 30));
      //第二种样式
      var ele = document.createElement("div");
      ele.className = "css_animation";
      var point_overlay2 = new Overlay({
        element: ele,
        positioning: "center-center",
      });
      this.openMap.addOverlay(point_overlay2);
      point_overlay2.setPosition(fromLonLat(110, 30));
    },

    // 设置地图中心点
    setCenterPoint() {
      var center = fromLonLat(this.point.lon, this.point.lat);
      if (this.openMap) {
        this.openMap.getView().animate({
          // 只设置需要的属性即可
          center: center, // 中心点
          zoom: 9, // 缩放级别
          rotation: undefined, // 缩放完成view视图旋转弧度
          duration: 1000, // 缩放持续时间，默认不需要设置
        });
      }
    },

    setEvent(element, event = "click", id) {
      if (element) {
        element.setAttribute("d_id", id);
        element.addEventListener(event, function (e) {
          console.log("click", e.target.getAttribute("d_id"));
        });
      }
    },
  },
};
</script>

<style lang="less" scoped>
.map-box,
.map {
  width: 100%;
  height: 100%;
}

.title {
  position: absolute;
  display: flex;
  top: 0;
  width: 100%;
  height: 100px;
  align-items: flex-start;
  justify-content: center;

  .decoration {
    position: absolute;
    top: 0;
    z-index: 9;
    width: 650px;
    height: 70px;
  }

  .title-text {
    font-size: 25px;
    font-weight: 600;
    color: #3f96a5;
    /* text-shadow: 7px 1px 5px #3f96a5; */
    z-index: 10;
    margin: 0;
    font-weight: bold;
    margin-top: 5px;
    // text-shadow: 0 5px 5px #3f96a5;
    // animation: flicker 1.2s infinite;
  }
}

.bottom-components {
  position: absolute;
  bottom: 0;
  left: 20%;
  width: 900px;
  height: 65px;
  margin: 5px 10px;
}

@keyframes flicker {
  0% {
    opacity: 1;
    scale: 1;
  }

  50% {
    opacity: 1.85;
    scale: 1.02;
  }

  100% {
    opacity: 1;
    scale: 1;
  }
}

.menu-box {
  position: absolute;
  box-sizing: border-box;
  top: 20px;
  left: 20%;
  right: 20%;
  width: 60%;
  height: 25px;
  padding: 0 5px;
  z-index: 10;
  display: flex;
  flex-direction: row;
  justify-content: space-between;

  .menu {
    display: flex;
    width: 27%;
    height: 100%;
    flex-direction: row;

    .menu-item {
      padding: 0 30px;
      height: 100%;
      display: flex;
      justify-content: center;
      align-items: center;
      font-size: 17px;
      font-weight: 600;
      cursor: pointer;
      user-select: none;
      transition: 0.2s;
      background-color: #165e6b;
      border-radius: 8px;
      backdrop-filter: saturate(150%) blur(8px);
      -webkit-backdrop-filter: saturate(150%) blur(8px);
      animation: run-180e4964 1s linear;
      color: #139db5;
      // background: linear-gradient(135deg, #3f96a5 20px, transparent 0) top left,
      //   linear-gradient(-45deg, #3f96a5 20px, transparent 0) bottom right,
      // ;
      // clip-path: polygon(25% 0%, 100% 0%, 73% 100%, 0% 100%);
      // -webkit-clip-path: polygon(25% 0%, 100% 0%, 73% 100%, 0% 100%);

      &:hover {
        color: #fff;
        background-color: #3f96a5;
      }
    }
  }

  .menu-left {
    justify-content: flex-end;

    .menu-item {
      margin-right: -15px;

      -webkit-clip-path: polygon(0 0, 75% 0, 100% 100%, 25% 100%);
      clip-path: polygon(0 0, 75% 0, 100% 100%, 25% 100%);
    }
  }

  .menu-right {
    justify-content: flex-start;

    .menu-item {
      margin-left: -15px;

      clip-path: polygon(25% 0%, 100% 0%, 73% 100%, 0% 100%);
      -webkit-clip-path: polygon(25% 0%, 100% 0%, 73% 100%, 0% 100%);
    }
  }
}
</style>
