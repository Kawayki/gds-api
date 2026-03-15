package com.csg.api.config;

import com.alibaba.fastjson.JSON;
import com.csg.api.utils.CommonUtil;
import com.csg.auth.entity.AuthUser;
import com.csg.system.audit.AuditLog;
import com.csg.system.entity.OperLog;
import com.csg.system.entity.enums.OperType;
import com.csg.system.service.OperLogService;
import org.apache.shiro.SecurityUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Aspect
@Component
public class AuditLogInterceptor {


    @Autowired
    private OperLogService operLogService;

    @Autowired
    private HttpServletRequest request;


    @Around("@annotation(com.csg.system.audit.AuditLog)")
    public Object logAudit(ProceedingJoinPoint joinPoint) throws Throwable {
        Method method = getTargetMethod(joinPoint);
        if (method == null) {
            return joinPoint.proceed();
        }
        AuditLog auditLog = method.getAnnotation(AuditLog.class);
        Object result = joinPoint.proceed();
        // 获取用户信息和 IP 地址
        AuthUser user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
        String ipAddress = CommonUtil.getLocalIp();
        Map<String, String[]> paramsMap = request.getParameterMap();
        Method meth = getTargetMethod(joinPoint);
        OperLog record = new OperLog();
        record.setName(auditLog.name());
        record.setOperType(auditLog.operType());
        record.setAccount(user != null ? user.getLoginName() : null);
        record.setOperIp(ipAddress);
        record.setMeth(meth.toGenericString());
        record.setReqMeth(request.getMethod());
        record.setOperParams(JSON.toJSONString(paramsMap));
        record.setOperUrl(getURL(request));

        try {
            if (!OperType.UPLOAD.equals(auditLog.operType()) && !OperType.DOWNLOAD.equals(auditLog.operType())) {
                record.setOperRes(JSON.toJSONString(result));
            }
            record.setStatus(1);
            operLogService.saveLog(record);
        } catch (Exception e) {
            record.setOperRes(e.getMessage());
            record.setStatus(-1);
            operLogService.saveLog(record);
        }
        return result;
    }

    private Method getTargetMethod(ProceedingJoinPoint joinPoint) {
        Method method = null;
        try {
            method = joinPoint.getTarget().getClass().getMethod(joinPoint.getSignature().getName(),
                    ((MethodSignature) joinPoint.getSignature()).getParameterTypes());
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
        return method;
    }

    // 假设这个方法在Servlet的doGet或者doPost方法中调用
    public String getURL(HttpServletRequest request) {
        // 获取请求的完整URL，不包括查询参数
        StringBuffer url = request.getRequestURL();

        // 获取查询字符串，即URL中"?"后面的部分
        String queryString = request.getQueryString();

        // 如果查询字符串不为空，将其添加到URL末尾
        if (queryString != null) {
            url.append('?').append(queryString);
        }
        // 打印或者返回URL
        return url.toString();
    }



    public static String getIpAddress(HttpServletRequest request) {
        String[] headersToCheck = {"X-Forwarded-For", "Proxy-Client-IP", "WL-Proxy-Client-IP"};

        for (String header : headersToCheck) {
            String ipAddress = request.getHeader(header);

            if (ipAddress != null && !ipAddress.isEmpty() && !"unknown".equalsIgnoreCase(ipAddress)) {
                // Extract the first IP address from the comma-separated list if multiple addresses are present
                if (ipAddress.contains(",")) {
                    return ipAddress.split(",")[0].trim();
                } else {
                    return ipAddress.trim();
                }
            }
        }
        // If no valid IP found in headers, fallback to the default method
        return request.getRemoteAddr();
    }
}
