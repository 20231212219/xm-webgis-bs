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
            >&nbsp;<font size="5">查询</font>&nbsp;</dv-decoration-7
          >
          <div class="tool">
            <i class="el-icon-close" @click="removeFn"></i>
          </div>
        </div>
        <!-- <div class="box-content">
          <h3 class="title">关键词查询</h3>
          <div class="card">
            <div class="card-item">
              <el-input placeholder="请输入关键词" v-model="keyword">
                <el-button slot="append" icon="el-icon-search" @click="byKeyWordsQueryFn"></el-button>
              </el-input>
              <p><b>*</b> 根据地名关键词搜索，如“新疆喀什地区”等</p>
            </div>
          </div>
          <h3 class="title">时间段查询</h3>
          <div class="card">
            <div class="card-item">
              <el-date-picker
                v-model="timeBucket"
                type="daterange"
                range-separator="至"
                start-placeholder="开始日期"
                end-placeholder="结束日期"
              >
              </el-date-picker>
              <el-button slot="append" icon="el-icon-search"></el-button>
              <p><b>*</b> 根据地震发生时间查询，如“2009-01-01到2012-11-30”等</p>
            </div>
          </div>
          <h3 class="title">几何体查询</h3>
          <div class="card">
            <div class="card-item">
              <el-select v-model="feature" clearable placeholder="请选择">
                <el-option
                  v-for="item in options"
                  :key="item.title"
                  :label="item.title"
                  :value="item.layer"
                >
                </el-option>
              </el-select>
              <el-button slot="append" icon="el-icon-search"></el-button>
              <p>
                <b>*</b>
                根据面状几何体查询，几何体可以在“工具菜单栏”“创建要素”创建使用。
              </p>
            </div>
          </div>
        </div> -->
        <div class="box-content">
          <el-collapse v-model="activeNames" @change="handleChange">
            <el-collapse-item name="1">
              <template slot="title">
                <h3 class="title">关键词查询</h3>
              </template>
              <div class="card">
                <div class="card-item">
                  <el-input placeholder="请输入关键词" v-model="keyword">
                    <el-button
                      slot="append"
                      icon="el-icon-search"
                      @click="byKeyWordsQueryFn"
                    ></el-button>
                  </el-input>
                  <p><b>*</b> 根据地名关键词搜索，如“新疆喀什地区”等</p>
                </div>
              </div>
            </el-collapse-item>
            <el-collapse-item name="2">
              <template slot="title">
                <h3 class="title">时间段查询</h3>
              </template>
              <div class="card">
                <div class="card-item">
                  <el-date-picker
                    v-model="timeBucket"
                    type="daterange"
                    range-separator="至"
                    start-placeholder="开始日期"
                    end-placeholder="结束日期"
                  >
                  </el-date-picker>
                  <el-button slot="append" icon="el-icon-search"></el-button>
                  <p>
                    <b>*</b> 根据地震发生时间查询，如“2009-01-01到2012-11-30”等
                  </p>
                </div>
              </div>
            </el-collapse-item>
            <el-collapse-item name="3">
              <template slot="title">
                <h3 class="title">几何体查询</h3>
              </template>

              <div class="card">
                <div class="card-item">
                  <el-select v-model="feature" clearable placeholder="请选择">
                    <el-option
                      v-for="item in options"
                      :key="item.title"
                      :label="item.title"
                      :value="item.layer"
                    >
                    </el-option>
                  </el-select>
                  <el-button slot="append" icon="el-icon-search"></el-button>
                  <p>
                    <b>*</b>
                    根据面状几何体查询，几何体可以在“工具菜单栏”“创建要素”创建使用。
                  </p>
                </div>
              </div>
            </el-collapse-item>
            <el-divider></el-divider>
            <el-collapse-item name="4">
              <template slot="title">
                <h3 class="title">结果数据集</h3>
              </template>
              <div v-if="resultes.length > 0" class="card">
                <el-collapse class="result" accordion>
                  <el-collapse-item v-for="item in resultes" :key="item.id">
                    <template slot="title">
                      <div class="card-item">
                        <div>
                          <p>{{ item.title }}</p>
                          <span>total:{{ item.length }}</span>
                          <span>是否添加地图上：否</span>
                        </div>
                      </div>
                    </template>
                    <template>
                      <el-table :data="item.points" stripe style="width: 100%">
                        <el-table-column type="index" label="id">
                        </el-table-column>
                        <el-table-column prop="scale" label="日期" width="180">
                        </el-table-column>
                        <el-table-column prop="depth" label="姓名" width="180">
                        </el-table-column>
                        <el-table-column prop="location" label="地址">
                        </el-table-column>
                      </el-table>
                    </template>
                  </el-collapse-item>
                </el-collapse>
              </div>
              <template v-else>
                <p style="color: red; text-align: center">
                  暂无用户查询数据集...
                </p>
              </template>
            </el-collapse-item>
          </el-collapse>
        </div>
      </div>
    </div>
  </dv-border-box-10>
</template>

<script>
import { getCityNameQuery } from "@/api";
export default {
  name: "Test1LeftRow",
  data() {
    return {
      right: -500,
      flag: "M3",
      keyword: "",
      timeBucket: "",
      options: this.$store.getters.getLayeres.ul,
      feature: "",
      activeNames: ["4"],
      resultes: [{}, {}],
    };
  },

  mounted() {},
  computed: {
    getMenuFlag() {
      return this.$store.state.activeMenu;
    },
    getSelection() {
      return this.$store.state.selections;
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
    getSelection: {
      handler(newValue, oldValue) {
        this.resultes = newValue;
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
    async byKeyWordsQueryFn() {
      if (this.keyword == "") return this.$message.error("请输入关键字");
      const { data: res } = await getCityNameQuery(this.keyword);
      if (res) {
        let l = {
          id: new Date().getTime(),
          title: "关键词  '" + this.keyword + "'  查询",
          length: res.length,
          points: res,
        };

        // 数据集中提交
        let selections = this.$store.state.selections;
        selections.push(l);
        this.$store.commit("setSelections", selections);
      }
      console.log(res);
    },
    handleChange(val) {
      // console.log(val);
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

        &:hover {
          scale: 1.0005;
        }
        p {
          margin-bottom: 0;
          text-align: start;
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
.el-date-editor--daterange.el-input,
.el-date-editor--daterange.el-input__inner,
.el-date-editor--timerange.el-input,
.el-date-editor--timerange.el-input__inner {
  width: 79% !important;
}
</style>
<style>
.el-collapse {
  border: none;
}
.el-collapse-item__header,
.el-collapse-item__wrap,
.el-collapse-item__content {
  background-color: transparent;
  color: var(--t-color);
  text-align: start;
}

.el-collapse-item__header {
  line-height: normal;
  border: none;
}
.el-collapse-item__content {
  padding-bottom: 0%;
}
.el-collapse-item__wrap {
  border-bottom: none;
  /* border-bottom: 1px dashed var(--t-color); */
}
.result {
  width: 100%;
  height: 100%;
}
.result .el-collapse-item__header,
.result.el-collapse-item__wrap,
.result.el-collapse-item__content {
  background-color: #2f338a;
}
.result .el-collapse-item__header {
  height: 100%;
  margin: 8px;
  border-radius: 4px;
}
</style>
