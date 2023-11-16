<template>
  <div>
    <div class="radar" id="radar" style="width: 100%;height:250px;"></div>
  </div>
</template>

<script>
export default {
  name: 'Test1RightCenter',

  data() {
    return {

    };
  },

  mounted() {
    setTimeout(() => {
      this.init()

    }, 1500);
  },

  methods: {
    init() {
      var chartDom = document.getElementById('radar');
      var myChart = this.$echarts.init(chartDom);
      var option;

      option = {
        title: {
          text: '距离统计',
          textStyle: {
            textAlign: 'center',
            color: '#1dc1f5'
          }
        },
        legend: {
          data: ['50', '100'],
          top: 'bottom',
          left: '0',
          orient: 'vertical',
          textStyle: {
            color: '#1dc1f5'
          }
        },
        tooltip: {
          confine: true,
          trigger: 'item',
          axisPointer: {
            type: 'cross',
            axis: 'y',
            snap: true
          },
          enterable: true, //鼠标是否可以移动到tooltip区域内
        },
        radar: {
          // shape: 'circle',
          splitNumber: 3,
          radius: '60%',
          indicator: [
            { name: '≤3' },
            { name: '≤4.5' },
            { name: '≤6 ' },
            { name: '≤7' },
            { name: '≤8' },
            { name: '≥8' }
          ]
        },
        series: [
          {
            name: 'Budget vs spending',
            type: 'radar',
            data: [
              {
                value: [42, 30, 20, 35, 50, 18],
                name: '50'
              },
              {
                value: [50, 14, 28, 26, 42, 21],
                name: '100'
              }
            ]
          }
        ],
        grid: {
          left: 60,
        }
      };


      option && myChart.setOption(option);

    }
  },
};
</script>

<style lang="less" scoped></style>