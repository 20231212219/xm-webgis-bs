<template>
  <div>
    <!-- <dv-active-ring-chart :config="config" style="width:300px;height:300px" /> -->
    <div class="pie" id="pie" style="width: 100%;height:250px;"></div>
  </div>
</template>

<script>
export default {
  name: 'Test1LeftCenter',

  data() {
    return {
      config: {
        data: [
          {
            name: '周口',
            value: 55
          },
          {
            name: '南阳',
            value: 120
          },
          {
            name: '西峡',
            value: 78
          },
          {
            name: '驻马店',
            value: 66
          },
          {
            name: '新乡',
            value: 80
          }]
      }
    };
  },

  mounted() {
    setTimeout(() => {
      this.init()

    }, 1500);
  },

  methods: {
    init() {
      var chartDom = document.getElementById('pie');
      var myChart = this.$echarts.init(chartDom);
      var option;

      option = {
        title: {
          text: 'aaa',
          textStyle: {
            textAlign: 'center',
            color: '#1dc1f5'
          }
        },
        toolbox: {
          show: true,
          feature: {
            saveAsImage: {
              show: true
            }
          }
        },

        legend: {
          // show:false,
          top: 'center',
          left: '0',
          orient: 'vertical',
          textStyle: {
            color: '#1dc1f5'
          }
        },
        series: [
          {
            name: 'Access From',
            type: 'pie',
            radius: ['40%', '70%'],
            avoidLabelOverlap: false,
            // top:'30px',
            left:'50px',
            itemStyle: {
              borderRadius: 10,
              borderWidth: 20
            },
            label: {
              show: false,
              position: 'center'
            },

            labelLine: {
              show: false
            },
            data: [
              { value: 1048, name: '≤3' },
              { value: 735, name: '≤4.5' },
              { value: 580, name: '≤6' },
              { value: 484, name: '≤7' },
              { value: 300, name: '≤8' },
              { value: 300, name: '8≥' },
            ]
          }
        ]
      };


      option && myChart.setOption(option);
    }
  },
};
</script>

<style lang="less" scoped></style>