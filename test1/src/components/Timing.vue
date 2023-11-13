<template>
    <div class="timing-box">
        <p>{{ title }}</p>
        <div class="box-bottom">
            <div class="line"></div>
            <div v-if="this.type == 'mini'" class="circle-mini"></div>
            <div v-if="this.type == 'big'" class="circle-big"></div>
        </div>
    </div>
</template>

<script>
export default {
    name: 'Test1Timing',
    props: {
        'size':{
            type: String,
            default: 'mini',
            required: false
        },
        'text':{
            type: String,
            default:'0',
            required: false
        }
    },
    data() {
        return {
            type: this.size,
            title: this.text,
        };
    },

    mounted() {
        
    },

    methods: {
        
    },
};
</script>

<style lang="less" scoped>
.timing-box{
    width: 100%;
    height: 100%;
    // display: inline;
    margin: 0;
    padding: 0;
    max-width: 90px;
    min-width: 60px;
    // margin-bottom: 13px;

    p{
        padding: 0;
        margin: 0;
        margin-top: 10px;
        color: #66b1ff;
    }

    .box-bottom{
        position: relative;
        bottom: 0;
        left: 0;
        width: 100%;
        margin-top: 10px;
        .line{
            width: 100%;
            height: 2px;
            background-color: #072c95;
        }
        .circle-mini{
            width: 15px;
            height: 15px;
            border-radius: 50%;
            background-color: #0e51b7;
            position: absolute;
            bottom: 0;
            left: 50%;
            transform: translateX(-50%) translateY(7.5px);
        }
        .circle-big{
            width: 25px;
            height: 25px;
            border-radius: 50%;
            background-color: #1370fb;
            position: absolute;
            bottom: 0;
            left: 50%;
            transform: translateX(-50%) translateY(12.5px);
        }

    }
}
</style>