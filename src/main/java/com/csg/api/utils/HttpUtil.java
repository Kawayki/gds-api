package com.csg.api.utils;

import com.alibaba.fastjson.JSON;
import com.csg.api.support.exception.FailException;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

@Slf4j
public class HttpUtil {

    private static final String charset = "UTF-8";

    private static final ContentType STRING_CONTENT_TYPE = ContentType.create("text/plain", StandardCharsets.UTF_8);

    private static final int connectTimeout = 1000;// 连接超时时间
    private static final int connectionRequestTimeout = 5000;// 请求超时时间
    private static final int socketTimeout = 5000;// 响应超时时间
    private static final RequestConfig defaultRequestConfig = RequestConfig.custom()
            .setSocketTimeout(socketTimeout)
            .setConnectTimeout(connectTimeout)
            .setConnectionRequestTimeout(connectionRequestTimeout)
            .build();

    public static final int formData = 0;
    public static final int json = 1;


    public static String get(String url, Map<String, Object> params) {
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(defaultRequestConfig)
                .build();
        CloseableHttpResponse response = null;
        String content = null;
        try {
            URIBuilder builder = new URIBuilder(url);
            if (params != null && !params.isEmpty()) {
                params.forEach((key, value) -> {
                    builder.setParameter(key, value.toString());
                });
            }
            URI uri = builder.build();
            // 创建HttpGet请求，相当于在浏览器输入地址
            HttpGet httpGet = new HttpGet(uri);
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                // 解析响应数据
                content = EntityUtils.toString(response.getEntity(), charset);
            }
        } catch (Exception e) {
            throw new FailException(e);
        } finally {
            if (response != null) {
                try {
                    response.close();
                    httpClient.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return content;
    }

    public static String get(String url) {
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(defaultRequestConfig)
                .build();
        CloseableHttpResponse response = null;
        String content = null;
        try {
            URIBuilder builder = new URIBuilder(url);
            URI uri = builder.build();
            // 创建HttpGet请求，相当于在浏览器输入地址
            HttpGet httpGet = new HttpGet(uri);
            // 执行请求
            response = httpClient.execute(httpGet);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                // 解析响应数据
                content = EntityUtils.toString(response.getEntity(), charset);
            }
        } catch (Exception e) {
            throw new FailException(e);
        } finally {
            if (response != null) {
                try {
                    response.close();
                    httpClient.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return content;
    }


    public static String postFormData(String url, Map<String, Object> params) {
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(defaultRequestConfig)
                .build();
        // 创建HttpGet请求，相当于在浏览器输入地址
        HttpPost httpPost = new HttpPost(url);
        CloseableHttpResponse response = null;
        String content = null;
        try {
            if (params != null && !params.isEmpty()) {
                List<NameValuePair> listParam = new ArrayList<>();
                params.forEach((key, value) -> {
                    listParam.add(new BasicNameValuePair(key, value.toString()));
                });
                // 构造一个form表单式的实体
                UrlEncodedFormEntity formEntity = new UrlEncodedFormEntity(listParam);
                // 将请求实体设置到httpPost对象中
                httpPost.setEntity(formEntity);
            }
            // 执行请求
            response = httpClient.execute(httpPost);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                // 解析响应数据
                content = EntityUtils.toString(response.getEntity(), charset);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (response != null) {
                try {
                    response.close();
                    httpClient.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return content;
    }

    public static String postJson(String url, String jsonStr) {
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(defaultRequestConfig)
                .build();
        // 创建HttpGet请求，相当于在浏览器输入地址
        HttpPost httpPost = new HttpPost(url);
        CloseableHttpResponse response = null;
        String content = null;
        try {
            StringEntity formEntity = new StringEntity(jsonStr, "utf-8");//解决中文乱码问题
            formEntity.setContentEncoding("UTF-8");
            formEntity.setContentType("application/json");
            httpPost.setEntity(formEntity);
            // 执行请求
            response = httpClient.execute(httpPost);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                // 解析响应数据
                content = EntityUtils.toString(response.getEntity(), charset);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (response != null) {
                try {
                    response.close();
                    httpClient.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return content;
    }

    public static String upload(String url, Map<String, Object> params) {
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(defaultRequestConfig)
                .build();
        // 创建HttpGet请求，相当于在浏览器输入地址
        HttpPost httpPost = new HttpPost(url);
        CloseableHttpResponse response = null;
        String content = null;
        try {
            if (params != null && !params.isEmpty()) {
                MultipartEntityBuilder builder = MultipartEntityBuilder.create();
                for (Map.Entry<String, Object> entry : params.entrySet()) {
                    String key = entry.getKey();
                    Object value = params.get(key);
                    addMultipartBody(builder, key, value);
                }
                HttpEntity entity = builder.build();
                httpPost.setEntity(entity);
            }
            // 执行请求
            response = httpClient.execute(httpPost);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                // 解析响应数据
                content = EntityUtils.toString(response.getEntity(), charset);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("上传接口", e);
        } finally {
            if (response != null) {
                try {
                    response.close();
                    httpClient.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return content;
    }


    public static String upload(String url, String key, File file) {
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(defaultRequestConfig)
                .build();
        // 创建HttpGet请求，相当于在浏览器输入地址
        HttpPost httpPost = new HttpPost(url);
        CloseableHttpResponse response = null;
        String content = null;
        try {
            MultipartEntityBuilder builder = MultipartEntityBuilder.create();
            //设置浏览器兼容模式
            //设置请求的编码格式

            // 设置 Content-Type
            //添加文件
            builder.addPart(key, new FileBody(file));
            HttpEntity entity = builder.build();
            httpPost.setEntity(entity);
            // 执行请求
            response = httpClient.execute(httpPost);
            // 判断返回状态是否为200
            if (response.getStatusLine().getStatusCode() == 200) {
                // 解析响应数据
                content = EntityUtils.toString(response.getEntity(), charset);
            }
        } catch (Exception e) {
            e.printStackTrace();
//            log.error("上传接口", e);
//            throw new FailException(e.toString());
        } finally {
            if (response != null) {
                try {
                    response.close();
                    httpClient.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return content;
    }

    private static void addMultipartBody(MultipartEntityBuilder builder, String key, Object value) {
        if (value == null) {
            return;
        }
        // MultipartFile 是 spring mvc 接收到的文件。
        if (value instanceof MultipartFile) {
            MultipartFile file = (MultipartFile) value;
            try {
                builder.addBinaryBody(key, file.getInputStream(), ContentType.MULTIPART_FORM_DATA, file.getOriginalFilename());
            } catch (IOException e) {
                log.error("read file err.", e);
            }
        } else if (value instanceof File) {
            File file = (File) value;
            builder.addBinaryBody(key, file, ContentType.MULTIPART_FORM_DATA, file.getName());
        } else if (value instanceof List) {
            // 列表形式的参数，要一个一个 add
            List<?> list = (List<?>) value;
            for (Object o : list) {
                addMultipartBody(builder, key, o);
            }
        } else if (value instanceof Date) {
            // 日期格式的参数，使用约定的格式
            builder.addTextBody(key, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(value));
        } else {
            // 使用 UTF_8 编码的 ContentType，否则可能会有中文乱码问题
            builder.addTextBody(key, value.toString(), STRING_CONTENT_TYPE);
        }
    }


    public static void main(String[] args) throws Exception {
        String accessToken = "70_axYj03F7Hl-CHXfvwYCbkYFV_r_mgYTPvK_SgvjfvGzugbxPyLi7_9Ll0SdXHJvQPiA6QIyD91Z9d0zisnBL5t9CAgsBW-5CbrGmR7s00Phzo24dRVv2T2w5kLsHQVfAAAPYD";
        String url = "https://api.weixin.qq.com/cgi-bin/material/add_material?access_token=%s&type=image";
        url = String.format(url, accessToken);
        File file = new File("C:\\Users\\JengCh\\Desktop/6c07fc2fb46a8aa18d2216b4f867d39.jpg");
        Map<String,Object> params = new HashMap<>();
        params.put("media",file);
        String res = upload(url, params);
        System.out.println(res);
    }
}
