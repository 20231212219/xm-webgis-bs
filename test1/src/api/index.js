import request from '@/utils/request'


export const loginAPI = ({ name, password }) => {
    return request({
        url: '/user/login',
        method: 'post',
        data: {
            name, password
        }
    })
}


export const getDataAll = () => {
    return request({
        url: "/point",
    })
}

export const getDataByYaer = (start, end) => {
    return request({
        url: "/point/year",
        method: "get",
        params: {
            start,
            end
        }
    })
}

export const saveGPData = (v)=>{
    return request({
        url: '/gp',
        method: "post",
        data:v
    })
}

export const getLastOne = () =>{
    return request({
        url: "/point/lastOne",
    })
}

export const getByCity = () =>{
    return request({
        url: "/point/getByCity",
    })
}