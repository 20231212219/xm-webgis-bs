<template>
  <div class="box">
    <dv-border-box-10
      :style="{ '--right': right + 'px' }"
      backgroundColor="#00003bc1"
      :color="['#4789e3', '#65bfe5']"
      class="right-row-bg"
    >
      <div class="right-row-box">
        <div class="content">
          <div class="tools">
            <dv-decoration-7 :dur="2" class="title"
              >&nbsp;<font size="5">工具</font>&nbsp;</dv-decoration-7
            >
            <div class="tool">
              <i class="el-icon-close" @click="removeFn"></i>
            </div>
          </div>
          <div class="box-content">
            <h3 class="title">创建要素</h3>
            <div class="card">
              <div class="card-item" @click="drawFeatures('Point')">
                <img src="../../assets/icon/dot.png" class="image" />
                <p>点</p>
              </div>
              <div class="card-item" @click="drawFeatures('LineString')">
                <img src="../../assets/icon/xian_1.png" class="image" />
                <p>线段</p>
              </div>
              <div class="card-item" @click="drawFeatures('Polygon')">
                <img src="../../assets/icon/huaduobianxing.png" class="image" />
                <p>多边形</p>
              </div>
              <div class="card-item" @click="drawFeatures('Circle')">
                <img src="../../assets/icon/circle.png" class="image" />
                <p>圆形</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </dv-border-box-10>
    <dv-border-box-12 class="dialog">
      <p>配置项</p>
      <span>图层名称：<input type="text" v-model="a" /></span>
      <span>图层轮廓宽度：<input type="number" v-model="a" /></span>
      <span>图层轮廓颜色：<input type="color" v-model="a" /></span>
      <span>图层填充颜色：<input type="color" v-model="a" /></span>
      <div class="dialog-commit">
        <span>
          <input type="button" value="撤销" />
          &nbsp;
          <input type="button" value="取消" />
        </span>

        <input type="button" value="结束绘制" />
      </div>
    </dv-border-box-12>
  </div>
</template>

<script>
import Draw from "ol/interaction/Draw.js";
import { Vector as VectorSource } from "ol/source";
import VectorLayer from "ol/layer/Vector";
export default {
  name: "Test1LeftRow",
  data() {
    return {
      right: -500,
      flag: "M4",
      openMap: Map,
      draw: null,
      a: null,
    };
  },
  props: {
    Map: {
      type: Object,
      requered: true,
    },
  },
  mounted() {},
  computed: {
    getMenuFlag() {
      return this.$store.state.activeMenu;
    },
  },
  watch: {
    getMenuFlag: {
      handler(newValue, oldValue) {
        // console.log(newValue, oldValue);
        this.right = -500;
        if (newValue === this.flag) {
          this.right = 0;
        }
      },
      deep: true,
      immediate: true,
    },
  },

  methods: {
    removeFn() {
      console.log("removeFn");
      this.right = -500;
    },
    drawFeatures(type) {
      this.Map.removeInteraction(this.draw);
      this.addInteraction(type);
    },
    addInteraction(type) {
      const source = new VectorSource({ wrapX: false });

      const vector = new VectorLayer({
        source: source,
      });
      this.Map.addLayer(vector);

      if (type) {
        this.draw = new Draw({
          source: source,
          type: type,
        });
        this.Map.addInteraction(this.draw);
      }
    },
  },
};
</script>

<style lang="less" scoped>
.right-row-bg {
  position: absolute;
  top: 0;
  right: var(--right);
  bottom: 0;
  width: 20%;
  margin: 5px;
  z-index: 9;
  backdrop-filter: saturate(150%) blur(8px);
  -webkit-backdrop-filter: saturate(150%) blur(8px);
  animation: run 1s linear;
  color: #1dc1f5;
}

@keyframes run {
  0% {
    left: -100%;
  }

  100% {
    left: 0;
  }
}

.right-row-box {
  position: absolute;

  top: 0;
  left: 0;
  bottom: 0;
  width: 100%;
  height: 100%;
  // color: #4789e3;
  // color: #3f96a5;

  .border-box {
    width: 95%;
    height: 150px;
  }

  // .tolbar {
  //     width: 100%;
  //     height: 5%;
  // }

  .content {
    display: flex;
    flex-direction: column;
    flex-wrap: nowrap;
    justify-content: flex-start;
    width: 100%;
    height: 100%;
  }
  .box-content {
    .title {
      text-align: left;
      margin: 10px;
      padding-left: 5px;
      border-left: 5px #139fc0 solid;
    }
    .card {
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: flex-start;

      .card-item {
        width: 30%;
        height: 100px;
        border-radius: 8px;
        margin-bottom: 10px;
        margin-left: 8px;
        background-color: #2f338a;
        transition: 0.3s linear;

        &:hover {
          scale: 1.05;
        }
        p {
          margin: 0;
          text-align: center;
        }
      }
    }
  }
  .box-content:nth-child(1n) {
    flex: 2;
  }

  .box-content:nth-child(2n) {
    flex: 1;
  }
}

.tools {
  // display: flex;
  // flex-direction: row;
  // flex-wrap: nowrap;
  // justify-content: space-around;
  // align-items: center;
  position: relative;
  width: 100%;
  margin-bottom: 5px;

  .title {
    width: 100%;
    height: 30px;
  }

  .tool {
    position: absolute;
    right: 10px;
    top: 5px;
    background: #4687e240;
  }
}

.el-descriptions {
  background-color: transparent !important;
  color: #1dc1f5 !important;
  font-size: 18px;
}

.margin-left {
  margin-left: 10px;
}

.dialog {
  position: absolute;
  width: 200px;
  height: 250px;
  right: 20.5%;
  bottom: 70px;
  background-color: #000b63;
  backdrop-filter: saturate(150%) blur(8px);
  -webkit-backdrop-filter: saturate(150%) blur(8px);
  color: #1dc1f5;

  span {
    display: block;
    text-align: start;
    margin: 5px 10px;
    input {
      width: 60px;
    }
    input[type="number"] {
      width: 50px;
    }
    input[type="text"] {
      width: 90px;
    }
  }

  .dialog-commit {
    display: flex;
    flex-direction: row;
    flex-wrap: wrap;
    justify-content: space-evenly;
  }
}
</style>
