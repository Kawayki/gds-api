package com.csg.api.utils;

import com.alibaba.fastjson.JSON;
import com.quadtalent.service.client.sdk.ResponseResult;
import com.quadtalent.service.client.sdk.v2.ServiceClientV2;

import java.util.HashMap;

public class ElinkUtils {

    public static void invoverTest() {
        String jsonData = null;
        //调用地址
        String getewayUrl = "http://10.92.224.165/ebus/5f4245db397c4c6b9236b0192d493f19/business-gatewaytest/qt/msgw-business-service-sdk";

        //请求头信息
        HashMap headParam = new HashMap<>();
        headParam.put("X-Base-ClientId", "2c948efb89f728d8018a074a956504b9");//客户端id
        headParam.put("X-Base-ClientCode", "gxfwzx");//客户端code

        //ak
        String appkey = "36a3e9bc7b944cab8755f1394faf0307";
        //sk
        String appSecret = "1d38a4b056c74b2499cc7d24c2ba8a5b";
        //服务编码
        String serviceCode = "business.apisdk.returnPost";
        //版本号
        String vsersion = "T.2023.04.30";


        ResponseResult postResult = null;
        ServiceClientV2 client = null;

        //path传参
        HashMap pathParam = new HashMap<>();

        //param传参
        HashMap Param = new HashMap<>();
        //表单产参
        HashMap formData = new HashMap<>();


        try {
            client = ServiceClientV2.builder()
                    // 设置请求URL
                    .url(getewayUrl)
                    // 设置服务path参数 路径上有参数使用这种方式传递 如http:10.92.34.89:8091/test/{name}  name使用下述方式传递
                    //  .addPathParam("name", "aaaaahihi")
                    .pathParams(pathParam)
                    // 设置query参数  例如:http:10.92.34.89:8091/test?age=99
                    .params(Param)
                    //设置表单传参
                    .formData(formData)
                    // 设置head参数
                    .headers(headParam)
                    // 设置raw参数
                    .raw(jsonData)
                    // 设置AK
                    .appKey(appkey)
                    // 设置SK
                    .appSecret(appSecret)
                    // 设置服务编码   一个接口一个编码
                    .serviceCode(serviceCode)
                    // 设置服务版本
                    .version(vsersion)
                    // 超时设置，默认30秒,可按业务设置
                    .connectTimeout(30000)
                    .requestTimeout(30000)
                    .socketTimeout(30000)
                    .build();
            postResult = client.execute();
            System.out.println(postResult);
            System.out.println("【调用 httpTest】 ================================结束");
            System.out.println("【调用 结果】 ================================：{}" + JSON.toJSONString(postResult));

        } catch (Exception e) {
            e.printStackTrace();

        }
    }


    public static ResponseResult sendMessByJSON(String url,String clientId,String clientCode,String appKey,String appSecret,String serviceCode,String version,String jsonData) throws Exception{
        HashMap<String,String> headParam = new HashMap<>();
        headParam.put("X-Base-ClientId", clientId);//客户端id
        headParam.put("X-Base-ClientCode", clientCode);//客户端code
        ServiceClientV2 client = ServiceClientV2.builder()
                // 设置请求URL
                .url(url)
                // 设置head参数
                .headers(headParam)
                // 设置raw参数
                .raw(jsonData)
                // 设置AK
                .appKey(appKey)
                // 设置SK
                .appSecret(appSecret)
                // 设置服务编码   一个接口一个编码
                .serviceCode(serviceCode)
                // 设置服务版本
                .version(version)
                // 超时设置，默认30秒,可按业务设置
                .connectTimeout(30000)
                .requestTimeout(30000)
                .socketTimeout(30000)
                .build();
        return client.execute();
    }


}
