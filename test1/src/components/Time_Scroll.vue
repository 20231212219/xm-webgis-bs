<template>
  <div class="time">
    <div class="time-scroll">
      <!-- <Timing text="2066" size="big" />
            <Timing text="1" />
            <Timing text="2" size="mini" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="2066" size="big" />
            <Timing text="1" />
            <Timing text="2" size="mini" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="2066" size="big" />
            <Timing text="1" />
            <Timing text="2" size="mini" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" />
            <Timing text="3" /> -->
      <XScroll>
        <template v-for="item in points">
          <Timing :year="item.year.toString()" size="big" />
          <template v-for="i in item.children">
            <Timing
              :month="i.month.toString()"
              :year="item.year.toString()"
              :classString="cs"
            />
          </template>
        </template>
      </XScroll>
    </div>
  </div>
</template>
<script>
import Timing from "@/components/bottom-components/Timing.vue";
import XScroll from "@/components/bottom-components/X-Scroll.vue";
import MapTools from "@/utils/mapTools";

export default {
  name: "Test1TimeScroll",
  components: { Timing, XScroll },
  data() {
    return {
      list: [
        { year: 2006, month: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12] },
        { year: 2007, month: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12] },
        { year: 2008, month: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12] },
        { year: 2009, month: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12] },
        { year: 2010, month: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12] },
        { year: 2011, month: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12] },
      ],
      points: [],
      cs: { year: null, month: null },
      y: 0,
      m: 0,
    };
  },
  computed: {
    getAllData() {
      return this.$store.state.points;
    },
  },

  watch: {
    getAllData: {
      handler(newVal) {
        if (newVal.length > 0) {
          this.points = newVal;
        }
      },
      deep: true,
      immediate: true,
    },
  },

  mounted() {
    let y = 0,
      m = 0;
    setInterval(() => {
      if (y == this.points.length) y = 0;
      if (m == this.points[y].children.length) (m = 0), y++;
      this.cs = {
        year: this.points[y].year,
        month: this.points[y].children[m].month,
      };

      let currentPoints = this.points[y].children[m].points;
      
      let mapTools = new MapTools(Map);
      mapTools.addPoint(currentPoints);

      m++;
    }, 4000);
  },

  methods: {
    getcs(y, m) {},
  },
};
</script>

<style lang="less" scoped>
.time {
  width: 100%;
  height: 100%;

  .time-scroll {
    display: flex;
    height: 100%;
    flex-direction: row;
    flex-wrap: nowrap;
    overflow-x: scroll;
    padding: 0 5px;
  }
}

::-webkit-scrollbar {
  /* 修改滚动条的宽度 */
  width: 10px;
  height: 1px;
  display: none;
}

::-webkit-scrollbar-track {
  /* 修改滚动条的轨道颜色 */
  background-color: #f5f5f5;
}

::-webkit-scrollbar-thumb {
  /* 修改滚动条滑块的颜色 */
  background-color: #007bff;
  border-radius: 10px;
}

::-webkit-scrollbar-thumb:hover {
  /* 修改滚动条滑块在悬停状态下的颜色 */
  background-color: #0056b3;
}
</style>
