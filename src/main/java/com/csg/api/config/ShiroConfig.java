package com.csg.api.config;



import com.csg.api.shiro.CustomRealm;
import com.csg.api.shiro.CustomSessionManager;
import com.csg.api.shiro.ShiroProperties;
import com.csg.api.shiro.filter.ShiroFormAuthenticationFilter;
import com.csg.auth.model.AuthProperties;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.codec.Base64;
import org.apache.shiro.mgt.RememberMeManager;
import org.apache.shiro.mgt.SessionsSecurityManager;
import org.apache.shiro.spring.security.interceptor.AuthorizationAttributeSourceAdvisor;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.CookieRememberMeManager;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.apache.shiro.web.servlet.SimpleCookie;
import org.springframework.aop.framework.autoproxy.DefaultAdvisorAutoProxyCreator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.Filter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
@EnableConfigurationProperties(ShiroProperties.class)
public class ShiroConfig {

	@Autowired
	private ShiroProperties shiroProperties;

	@Autowired
	private AuthProperties authProperties;


	@Bean
	public ShiroFilterFactoryBean shiroFilterFactoryBean(SessionsSecurityManager securityManager) {
		ShiroFilterFactoryBean factoryBean = new ShiroFilterFactoryBean();
		// 设置 SecurityManager, 负责整个shiro的运作
		factoryBean.setSecurityManager(securityManager);
		if (shiroProperties.getLoginUrl() != null) {
			factoryBean.setLoginUrl(shiroProperties.getLoginUrl());
		}


		Map<String, String> filterMap = new HashMap<>();
		/**
		 * map的key是访问的路径，map的value是固定值：anno, authc
		 * anon -> anonymous(匿名)
		 * authc -> authencation(认证)
		 */
//		filterMap.put("/login", "anon"); // 匿名
//		filterMap.put("/swagger-ui.html", "anon"); // 匿名
//		filterMap.put("/**", "anon");
		//注入放行地址
		for (String anonUrl : shiroProperties.getAnonUrls()) {
			filterMap.put(anonUrl, "anon");
		}
		//注入授权地址
		for (String authUrl : shiroProperties.getAuthUrls()) {
			filterMap.put(authUrl, "authc");
		}


		Map<String, Filter> filtsMap = new LinkedHashMap<>();
		// 这里使用自定义的filter
		filtsMap.put("authc",new ShiroFormAuthenticationFilter(authProperties));
		factoryBean.setFilters(filtsMap);

		factoryBean.setFilterChainDefinitionMap(filterMap);

		return factoryBean;
	}

	/**
	 * SecurityManager的配置
	 */
	@Bean
	public DefaultWebSecurityManager securityManager(CustomSessionManager manager, CustomRealm realm) {
		DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
		securityManager.setSessionManager(manager);
		securityManager.setRealm(realm);
		return securityManager;
	}

	/**
	 * 该类的作用是，实现注解的方式来设置权限
	 */
	@Bean
	public DefaultAdvisorAutoProxyCreator advisorAutoProxyCreator() {
		DefaultAdvisorAutoProxyCreator advisor = new DefaultAdvisorAutoProxyCreator();
		advisor.setProxyTargetClass(true);
		return advisor;
	}

	/**
	 * 实现注解的方式来配置权限
	 */
	@Bean
	public AuthorizationAttributeSourceAdvisor
	authorizationAttributeSourceAdvisor(SessionsSecurityManager securityManager) {
		AuthorizationAttributeSourceAdvisor authorizationAttributeSourceAdvisor = new
				AuthorizationAttributeSourceAdvisor();
		authorizationAttributeSourceAdvisor.setSecurityManager(securityManager);
		return authorizationAttributeSourceAdvisor;
	}

	/**
	 * SessionManager的配置
	 */
	@Bean
	public CustomSessionManager customSessionManager() {
		CustomSessionManager sessionManager = new CustomSessionManager();
		final long sessionTimeout = shiroProperties.getTimeout();
		sessionManager.setGlobalSessionTimeout(60000 * sessionTimeout);
		sessionManager.setDeleteInvalidSessions(true); // 是否删除无效会话
		sessionManager.setSessionValidationSchedulerEnabled(true); // 是否开启会话验证调度器
		sessionManager.setSessionValidationInterval(1800000); // 会话验证间隔时间，单位毫秒
		sessionManager.setSessionIdUrlRewritingEnabled(false); // 是否URL重写
		return sessionManager;
	}



	/**
	 * Realm
	 *
	 * @return
	 */
	@Bean
	public CustomRealm customRealm() {
		CustomRealm realm = new CustomRealm();
		realm.setCredentialsMatcher(credentialsMatcher());  //密码规则
		return realm;
	}

	@Bean
	public HashedCredentialsMatcher credentialsMatcher() {
		HashedCredentialsMatcher credentialsMatcher = new HashedCredentialsMatcher();
		credentialsMatcher.setHashAlgorithmName("md5");
		credentialsMatcher.setHashIterations(2);
		credentialsMatcher.setStoredCredentialsHexEncoded(true);
		return credentialsMatcher;
	}
}
