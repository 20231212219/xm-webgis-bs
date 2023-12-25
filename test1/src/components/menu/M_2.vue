<template>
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
            >&nbsp;<font size="5">图层</font>&nbsp;</dv-decoration-7
          >
          <div class="tool">
            <i class="el-icon-close" @click="removeFn"></i>
          </div>
        </div>
        <div class="box-content">
          <h3 class="title">平台图层</h3>
          <div class="card">
            <div class="card-item">
              <div class="content">
                <img src="../../assets/icon/line.png" />
                <span>中国境界</span>
              </div>
              <div class="tools">
                <el-switch
                  v-model="visible"
                  active-color="#1dc1f5"
                  size="mini"
                  
                >
                </el-switch>
                <el-button disabled size="mini" type="success" icon="el-icon-edit" circle></el-button>
                <el-button disabled size="mini" type="info" icon="el-icon-delete" circle></el-button>
              </div>
            </div>
            <div class="card-item">
              <div class="content">
                <img src="../../assets/icon/point-01.png" />
                <span>中国境界</span>
              </div>
              <div class="tools">
                <el-switch
                  v-model="visible"
                  active-color="#1dc1f5"
                  size="mini"
                  
                >
                </el-switch>
                <el-button disabled size="mini" type="success" icon="el-icon-edit" circle></el-button>
                <el-button disabled size="mini" type="info" icon="el-icon-delete" circle></el-button>
              </div>
            </div>
            <div class="card-item">
              <div class="content">
                <img src="../../assets/icon/mian.png" />
                <span>中国境界</span>
              </div>
              <div class="tools">
                <el-switch
                  v-model="visible"
                  active-color="#1dc1f5"
                  size="mini"
                  
                >
                </el-switch>
                <el-button disabled size="mini" type="success" icon="el-icon-edit" circle></el-button>
                <el-button disabled size="mini" type="info" icon="el-icon-delete" circle></el-button>
              </div>
            </div>
          </div>
          <h3 class="title">用户图层</h3>
          <div class="card">
            <div class="card-item">
              <div class="content">
                <img src="../../assets/icon/line.png" />
                <span>Line 1</span>
              </div>
              <div class="tools">
                <el-switch
                  v-model="visible"
                  active-color="#1dc1f5"
                  size="mini"
                  
                >
                </el-switch>
                <el-button size="mini" type="success" icon="el-icon-edit" circle></el-button>
                <el-button size="mini" type="info" icon="el-icon-delete" circle></el-button>
              </div>
            </div>
            <div class="card-item">
              <div class="content">
                <img src="../../assets/icon/point-01.png" />
                <span>Point 1</span>
              </div>
              <div class="tools">
                <el-switch
                  v-model="visible"
                  active-color="#1dc1f5"
                  size="mini"
                  
                >
                </el-switch>
                <el-button size="mini" type="success" icon="el-icon-edit" circle></el-button>
                <el-button size="mini" type="info" icon="el-icon-delete" circle></el-button>
              </div>
            </div>
            <div class="card-item">
              <div class="content">
                <img src="../../assets/icon/mian.png" />
                <span>Polygon 1</span>
              </div>
              <div class="tools">
                <el-switch
                  v-model="visible"
                  active-color="#1dc1f5"
                  size="mini"
                  
                >
                </el-switch>
                <el-button size="mini" type="success" icon="el-icon-edit" circle></el-button>
                <el-button size="mini" type="info" icon="el-icon-delete" circle></el-button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </dv-border-box-10>
</template>

<script>
export default {
  name: "Test1LeftRow",
  data() {
    return {
      right: -500,
      flag: "M2",
      visible: true,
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

  .box-content {
    .title {
      text-align: left;
      margin: 10px;
      padding-left: 5px;
      border-left: 5px #139fc0 solid;
    }

    .card {
      margin: 5px;
      box-sizing: border-box;
      padding-left: 10px;
      .card-item {
        width: 100%;
        height: 45px;
        box-sizing: border-box;
        display: flex;
        flex-direction: row;
        flex-wrap: nowrap;
        justify-content: space-between;
        align-items: center;
        margin-top: 5px;
        padding: 5px;
        transition: 0.3s linear;

        &:hover {
          border-left: 4px #4789e3 solid;
        }
        div {
          display: flex;
          flex-direction: row;
          align-items: center;
        }
        .content {
          justify-content: flex-start;
          img {
            width: 30px;
            margin-right: 10px;
          }
        }
        .tools {
          justify-content: flex-end;
          i,.el-switch {
            font-size: 22px !important;
            cursor: pointer;
            margin-right: 8px;
          }
        }
      }
    }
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
.el-switch__core{
  height: 14px !important;
}
.el-switch__core:after{
  height: 14px !important;
}
.margin-left {
  margin-left: 10px;
}
</style>
