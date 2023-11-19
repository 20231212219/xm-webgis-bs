<template>
  <div class="map-box">
    <div class="title">
      <dv-decoration-5 class="decoration transfromColor"></dv-decoration-5>
      <h3 class="title-text transfromColor">地震数据可视化平台</h3>
    </div>
    <div id="map" class="map"></div>
    <!-- 组件 -->
    <left-row></left-row>
    <right-row></right-row>

    <div class="bottom-components">
      <dv-border-box-10 backgroundColor="#00003bc1" :color="['#4789e3', '#65bfe5']" class="left-row-bg">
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
import LayerTile from 'ol/layer/Tile';
import GeoJSON from "ol/format/GeoJSON";
import { pan } from "ol/interaction/Interaction";
import TileGrid from "ol/tilegrid/TileGrid";
import TileImage from "ol/source/TileImage";
import ImageLayer from 'ol/layer/Image';
import { Raster as RasterSource } from 'ol/source';
import XYZ from "ol/source/XYZ";
import OSM from "ol/source/OSM";
import { Style, Stroke, Fill } from "ol/style";

import { fromLonLat } from "@/utils";

import VectorSource from "ol/source/Vector";

import LeftRow from '@/components/LeftRow'
import RightRow from "@/components/RightRow.vue";
import Time_Scroll from "@/components/Time_Scroll.vue";

import { getDataAll } from "@/api/index"
export default {
  name: "Test1OlView",
  components: { 'left-row': LeftRow, 'right-row': RightRow, "Time-Scroll": Time_Scroll },
  data() {
    return {
      openMap: null,

      // token
      token: 'b9031f80391e6b65bd1dd80dcde1b097',
      token1: 'bffd0ce8bba01c741131af47c414eafc',
      t: 'cfa8d419cee99810c9987fca7fe904c9',
      // 西宁的坐标
      center: [104, 36],
      z: 4.5,
    };
  },

  mounted() {
    this.initMap();
    this.getDataAll()
  },

  methods: {
    initMap() {
      let _this = this;

      //高德使用
      var gaodeMapLayer = new TileLayer({
        title: "高德地图",
        className: "baseLayerClass",
        source: new XYZ({
          url: 'http://wprd0{1-4}.is.autonavi.com/appmaptile?lang=zh_cn&size=1&style=7&x={x}&y={y}&z={z}',
          wrapX: false,
          extent: [68.17665, 7.96553, 97.40256, 35.49401]
        })
      });

      // 天地图
      let layerOrigin = new LayerTile({
        name: "天地图矢量图层",
        className: "baseLayerClass",
        source: new XYZ({
          url: `http://t4.tianditu.com/DataServer?T=vec_w&tk=${_this.token}&x={x}&y={y}&l={z}`,
          // wrapX: false,
          crossOrigin: 'anonymous'
        })
      });
      // 标注图层(就是我们所看见的行政区名称，道路)
      var tileMark = new TileLayer({
        title: '标注图层',
        className: "baseLayerClass",
        source: new XYZ({
          // wrapX: false,
          crossOrigin: 'anonymous',
          url: 'http://t4.tianditu.com/DataServer?T=cva_w&tk=b9031f80391e6b65bd1dd80dcde1b097&x={x}&y={y}&l={z}',
          crossOrigin: 'anonymous',
        })
      })

      this.openMap = new Map({
        target: "map",
        // layers: [gaodeMapLayer],
        layers: [layerOrigin, tileMark],
        view: new View({
          projection: "EPSG:3857",   // 3857
          center: fromLonLat(_this.center[0], _this.center[1]),
          zoom: _this.z,
          // extent: [-180, -90, 180, 90]
        }),
        // 显示鼠标位置坐标
        controls: []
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
            width: 4 // 设置描边宽度为 4 像素
          }),
        })
      })
      this.openMap.addLayer(geoJson)

      



      this.setFlashPoint()
    },

    async getDataAll() {
      const { data: res } = await getDataAll(2011, 2012);
      console.log(res);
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
        positioning: 'center-center',
      });
      this.openMap.addOverlay(point_overlay);
      point_overlay.setPosition(fromLonLat(120, 30));
      //第二种样式
      var ele = document.createElement("div");
      ele.className = "css_animation";
      var point_overlay2 = new Overlay({
        element: ele,
        positioning: 'center-center',
      });
      this.openMap.addOverlay(point_overlay2);
      point_overlay2.setPosition(fromLonLat(110, 30));
    }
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
  height: 60px;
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
</style>
