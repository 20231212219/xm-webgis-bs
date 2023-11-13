<template>
    <div>
        <div class="container">
            <div class="point"></div>
            <dv-decoration-12 style="width:150px;height:150px;" />
            <div class="right">
                <p>E: 88.31</p>
                <p>&nbsp;&nbsp;N: 48.31</p>
                <p>&nbsp;&nbsp;&nbsp;深度: 88 Km</p>
                <p>&nbsp;&nbsp;&nbsp;震级: 6.4</p>
                <p>&nbsp;&nbsp;时间: 2009-01-31 18:37:01</p>
            </div>
            <!-- 底部 -->
            <div class="bottom">
                <p>地点: 四川省成都市彭州市、都江堰市交界</p>
            </div>
        </div>
    </div>
</template>

<script>
export default {
    name: 'Test1LeftTop',

    data() {
        return {

        };
    },

    mounted() {

    },

    methods: {

    },
};
</script>

<style lang="less" scoped>
.container {
    position: relative;
    color: #1dc1f5;
    font-size: 17px;
    .right {
        position: absolute;
        top: 0;
        right: 0;
        display: inline-block;
        width: 150px;
        height: 100%;
        text-align: left;
        p{
            padding: 2px;
            margin: 0;
        }
    }
    .bottom{
        width: 95%;
        height: 100%;
        margin: 0px 5px;
    }

    .point{
        position: absolute;
        top: 50px;
        left: 100px;
        width: 6px;
        height: 6px;
        border-radius: 50%;
        background: red;
        animation: point 2s infinite;
    }
}
@keyframes point {
    0%{
        transform: scale(0);
    }
    100%{
        transform: scale(1);
    }
}
</style>