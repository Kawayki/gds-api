package com.csg.api.shiro.filter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.ParserConfig;
import com.csg.api.response.RespData;
import com.csg.auth.model.AuthProperties;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.web.filter.authc.FormAuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@Data
@Slf4j
public class ShiroFormAuthenticationFilter extends FormAuthenticationFilter {


	private AuthProperties authProperties;

	public ShiroFormAuthenticationFilter(AuthProperties authProperties) {
		this.authProperties = authProperties;
	}

	@Override
	protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws IOException {
		if (!this.isLoginRequest(request, response)) {
			HttpServletRequest req = (HttpServletRequest)request;
			HttpServletResponse resp = (HttpServletResponse)response;
			resp.setHeader("Access-Control-Allow-Origin", req.getHeader("Origin"));
			resp.setHeader("Access-Control-Allow-Credentials", "true");
			resp.setContentType("application/json; charset=utf-8");
			resp.setCharacterEncoding("UTF-8");
			PrintWriter out = resp.getWriter();
			if(!authProperties.isEnable()){
				RespData<String> data = RespData.authError("/login");
				Object jsonData = JSONObject.parse(JSON.toJSONString(data));
				out.println(jsonData);
			}else{
				RespData<String> data = RespData.authError(authProperties.getAuthUrl());
				Object jsonData = JSONObject.parse(JSON.toJSONString(data));
				out.println(jsonData);
			}
			out.flush();
			out.close();
			return false;
		}
		return true;
	}

}
