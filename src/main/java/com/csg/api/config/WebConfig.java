package com.csg.api.config;

import com.csg.api.factory.BaseEnumConverterFactory;
import com.csg.api.factory.GlobalFormDateConvert;
import com.csg.api.support.base.BaseEnumWebSerializer;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {



    @Value("${allow.origin}")
    String allowOrigin;

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        String[] allowDomain = allowOrigin.split(",");
        registry.addMapping("/**")
                .allowedOrigins(allowDomain) // 允许来自http://localhost的请求
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 允许的HTTP方法
                .exposedHeaders("X-XSS-Protection")
                .exposedHeaders("Content-Security-Policy", "X-XSS-Protection", "X-Frame-Options")
                .allowedHeaders("*"); // 允许的HTTP头部
    }

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        // 重新加入Jackson解析json的类，让其顺序排在xml解析的前面
        converters.add(new MappingJackson2HttpMessageConverter());
    }

    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.stream().filter(converter -> converter instanceof MappingJackson2HttpMessageConverter).forEach(converter -> {
            MappingJackson2HttpMessageConverter jsonConverter = (MappingJackson2HttpMessageConverter) converter;
            BaseEnumWebSerializer dictEnumSerializer = new BaseEnumWebSerializer();
            SimpleModule simpleModule = new SimpleModule();
            simpleModule.addSerializer(dictEnumSerializer);
            jsonConverter.getObjectMapper().registerModule(simpleModule);
        });
    }


    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverterFactory(new BaseEnumConverterFactory());
        registry.addConverter(new GlobalFormDateConvert());
    }



}
