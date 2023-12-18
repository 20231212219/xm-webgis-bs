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
            <el-descriptions-item label="经度">65.3210</el-descriptions-item>
            <el-descriptions-item label="纬度">88.5741</el-descriptions-item>
            <el-descriptions-item label="深度">44</el-descriptions-item>
            <el-descriptions-item label="震级">6.8</el-descriptions-item>
            <el-descriptions-item label="发点" :span="2"
              >江苏省苏州市吴中区吴中大道 1188 号</el-descriptions-item
            >
            <el-descriptions-item label="损害">--</el-descriptions-item>
          </el-descriptions>
        </div>
        <dv-decoration-7 class="title">&nbsp;缓冲区分析&nbsp;</dv-decoration-7>

        <div class="box-content">
          <Center />
        </div>
        <dv-decoration-7 class="title">&nbsp;网络信息&nbsp;</dv-decoration-7>
        <div class="box-content">
          <Bottom />
        </div>
      </div>
    </div>
  </dv-border-box-10>
</template>

<script>
import Top from "@/components/Left_top.vue";
import Bottom from "@/components/Left_bottom.vue";
import Center from "@/components/Right_center.vue";
export default {
  name: "Test1LeftRow",
  components: { Top, Bottom, Center },
  data() {
    return {
      right: 0,
      flag: 'M0',
    };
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
</style>
