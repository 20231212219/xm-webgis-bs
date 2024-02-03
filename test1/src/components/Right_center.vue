<template>
  <div>
    <div class="radar" id="radar" style="width: 100%; height: 250px"></div>
  </div>
</template>

<script>
import { getByBuffer } from "@/api";

export default {
  name: "Test1RightCenter",
  props: {
    lon: {
      type: Number,
      requered: true,
    },
    lat: {
      type: Number,
      requered: true,
    },
  },
  watch: {
    lon(newVal) {
      console.log(newVal);
      this.getDataList(50);
      this.getDataList(100);
    },
  },

  data() {
    return {
      chart: null,
      op: null,
      eData: [],
    };
  },

  mounted() {
    // setTimeout(() => {
    //   this.init();
    // }, 1500);

    var s = setInterval(() => {
      var chartDom = document.getElementById("radar");
      var l = this.eData.length
      if(chartDom && l >= 2){
        this.init()
        clearInterval(s)
      }
      
    }, 300);
  },

  methods: {
    init() {
      var chartDom = document.getElementById("radar");
      var myChart = this.$echarts.init(chartDom);
      this.chart = myChart;
      var option;

      var _this = this;
      option = {
        title: {
          text: "距离统计",
          textStyle: {
            textAlign: "center",
            color: "#1dc1f5",
          },
        },
        legend: {
          data: ["50", "100"],
          top: "bottom",
          left: "0",
          orient: "vertical",
          textStyle: {
            color: "#1dc1f5",
          },
        },
        tooltip: {
          confine: true,
          trigger: "item",
          axisPointer: {
            type: "cross",
            axis: "y",
            snap: true,
          },
          enterable: true, //鼠标是否可以移动到tooltip区域内
        },
        radar: {
          // shape: 'circle',
          splitNumber: 3,
          radius: "60%",
          indicator: [
            { name: "≤3" },
            { name: "≤4.5" },
            { name: "≤6 " },
            { name: "≤7" },
            { name: "≤8" },
            { name: "≥8" },
          ],
        },
        series: [
          {
            name: "Budget vs spending",
            type: "radar",
            data: _this.eData,
            // [
            //   {
            //     value: [42, 30, 20, 35, 50, 18],
            //     name: "50",
            //   },
            //   {
            //     value: [50, 14, 28, 26, 42, 21],
            //     name: "100",
            //   },
            // ],
          },
        ],
        grid: {
          left: 60,
        },
      };

      option && myChart.setOption(option);
    },
    async getDataList(r) {
      console.log(this.lon, this.lat, r * 1000);
      const { data: res } = await getByBuffer(this.lon, this.lat, r * 1000);
      this.setLevel(res, r + "");
    },
    setLevel(points, name) {
      if (!points) return;
      if (!name) return;

      let ob = { value: [0, 0, 0, 0, 0, 0], name };

      points.forEach((l) => {
        if (l.scale < 3) {
          ob.value[0] += 1;
        } else if (l.scale >= 3 && l.scale < 4.5) {
          ob.value[1] += 1;
        } else if (l.scale >= 4.5 && l.scale < 6) {
          ob.value[2] += 1;
        } else if (l.scale >= 6 && l.scale < 7) {
          ob.value[3] += 1;
        } else if (l.scale >= 7 && l.scale < 8) {
          ob.value[4] += 1;
        } else {
          ob.value[5] += 1;
        }
      });

      this.eData.push(ob);
      
    },
  },
};
</script>

<style lang="less" scoped></style>
