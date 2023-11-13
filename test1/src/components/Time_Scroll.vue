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
                <template v-for="item in list">
                    <Timing :text="item.year.toString() + '年'" size="big" />
                    <template v-for="i in item.month">
                        <Timing :text="i.toString() + '月'"/>
                    </template>
                </template>
            </XScroll>
        </div>
    </div>
</template>
<script>
import Timing from '@/components/Timing'
import XScroll from '@/components/X-Scroll'

export default {
    name: 'Test1TimeScroll',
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
            ]
        };
    },

    mounted() {

    },

    methods: {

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