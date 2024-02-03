<template>
  <dv-border-box-10
    :style="{ '--right': right + 'px' }"
    backgroundColor="#00003bc1"
    :color="['#4789e3', '#65bfe5']"
    class="right-row-bg"
  >
    <div class="right-row-box">
      <!-- <dv-border-box-12 class="border-box">dv-border-box-13</dv-border-box-12> -->
      <!-- <div class="tolbar">
                <h4 style="text-align: center; margin: 0; font-size: 20px;">实时数据</h4>
            </div> -->
      <div class="content">
        <div class="tools">
          <dv-decoration-7 :dur="2" class="title"
            >&nbsp;详细信息&nbsp;</dv-decoration-7
          >
          <div class="tool">
            <i class="el-icon-close" @click="removeFn"></i>
          </div>
        </div>
        <div class="box-content">
          <el-descriptions
            class="margin-left"
            :column="2"
            :contentStyle="{ 'font-weight': 'bold' }"
          >
            <el-descriptions-item label="经度">{{
              point.lon
            }}</el-descriptions-item>
            <el-descriptions-item label="纬度">{{
              point.lat
            }}</el-descriptions-item>
            <el-descriptions-item label="深度">{{
              point.depth
            }}</el-descriptions-item>
            <el-descriptions-item label="震级">{{
              point.scale
            }}</el-descriptions-item>
            <el-descriptions-item label="发点" :span="2">{{
              point.location
            }}</el-descriptions-item>
            <el-descriptions-item label="损害">--</el-descriptions-item>
          </el-descriptions>
        </div>
        <dv-decoration-7 class="title">&nbsp;缓冲区分析&nbsp;</dv-decoration-7>

        <div class="box-content">
          <Center :lon="point.lon" :lat="point.lat" />
        </div>
        <dv-decoration-7 class="title">&nbsp;网络信息&nbsp;</dv-decoration-7>
        <div class="box-content">
          <div class="item" v-for="(i, index) in 10" :key="i.id">
            <p class="idx">{{ index + 1 }}</p>
            <div class="left">
              <p class="location">地点：{{ index + 1 }}</p>
              <p>
                <span>E:{{ index + 1 }}</span
                >&nbsp; <span>N:{{ index + 1 }}</span
                >&nbsp; <span>震级: {{ index + 1 }}</span
                >&nbsp;
                <span>深度: {{ index + 1 }}km</span>
              </p>
            </div>
            <div class="right">
              <i class="el-icon-map-location" title="定位到地图上"></i>
            </div>
          </div>
        </div>
      </div>
    </div>
  </dv-border-box-10>
</template>

<script>
// https://www.baidu.com/s?wd=aaa&pn=1&rn=10&tn=json
import Top from "@/components/Left_top.vue";
import Bottom from "@/components/Left_bottom.vue";
import Center from "@/components/Right_center.vue";
import { getById } from "@/api";
export default {
  name: "Test1LeftRow",
  components: { Top, Bottom, Center },
  filters: {},
  data() {
    return {
      right: 0,
      flag: "M0",
      selectedId: null,
      point: null,
    };
  },

  mounted() {},
  computed: {
    getMenuFlag() {
      return this.$store.state.activeMenu;
    },
    getSelectedId() {
      return this.$store.state.selectedId;
    },
    getPoint() {
      return this.$store.state.point;
    },
  },
  watch: {
    getMenuFlag: {
      handler(newValue, oldValue) {
        this.right = -500;
        if (newValue === this.flag) {
          this.right = 0;
        }
      },
      deep: true,
      immediate: true,
    },
    getSelectedId: {
      handler(newValue, oldValue) {
        this.selectedId = newValue;
        this.getByID();
      },
      deep: true,
      immediate: true,
    },
    getPoint: {
      handler(newVal, oldVal) {
        this.point = newVal;
      },
      deep: true,
      immediate: true,
    },
  },
  mounted() {},
  methods: {
    removeFn() {
      console.log("removeFn");
      this.right = -500;
    },
    async getByID() {
      if (!this.selectedId) return;
      const { data: res } = await getById(this.selectedId);
      this.point = res;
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
      font-size: 18px;
      font-family: "Courier New", Courier, monospace;
    }
    .item {
      display: flex;
      flex-direction: row;
      height: 50px;
      justify-content: space-between;
      padding: 5px 10px;
      border-bottom: 1px dashed;
      background-color: #2f338a;
      padding: 10px 15px;
        border-radius: 8px;
      .left {
        width: 80%;
        display: flex;
        flex-wrap: wrap;
        flex-direction: row;
        
        p {
          margin: 0;
          white-space: nowrap;
          text-overflow: ellipsis;
          overflow: hidden;
          width: 100%;
          display: inline-block;
        }
        .location {
          font-weight: bold;
          font-size: 16px;
        }
      }
      .right {
        width: 20%;
        display: flex;
        align-items: center;
        flex-wrap: nowrap;
        justify-content: space-evenly;

        i {
          font-size: 24px;
          transition: all 0.1s linear;
          cursor: pointer;
          &:hover {
            scale: 1.01;
          }
        }
      }

      .idx {
        text-align: center;
        margin-right: 15px;
        font-weight: bold;
      }
    }
    .card {
      display: flex;
      flex-direction: row;
      flex-wrap: wrap;
      justify-content: flex-start;

      .card-item {
        width: 100%;
        padding: 10px 15px;
        border-radius: 8px;
        background-color: #2f338a;
        transition: 0.3s linear;

        p {
          font-size: 16px;
          font-weight: bold;
          text-align: start;
        }
      }
      .results {
        width: 100%;
        padding: 10px 10px;

        p {
          margin-top: 0px;
        }
      }
    }
  }

  // .box-content:nth-child(1n) {
  //   flex: 2;
  // }

  // .box-content:nth-child(2n) {
  //   flex: 1;
  // }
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

  .tool {
    position: absolute;
    right: 10px;
    top: 5px;
    background: #4687e240;
  }
}
.title {
  width: 100%;
  height: 30px;
}
.el-descriptions {
  background-color: transparent !important;
  color: #1dc1f5 !important;
  font-size: 18px;
}

.margin-left {
  margin-left: 10px;
}
</style>
