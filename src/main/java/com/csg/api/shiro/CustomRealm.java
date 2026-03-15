package com.csg.api.shiro;



import com.csg.auth.entity.AuthRole;
import com.csg.auth.entity.AuthUser;
import com.csg.auth.service.AuthUserService;

import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.util.ByteSource;
import org.springframework.beans.factory.annotation.Autowired;


import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
public class CustomRealm extends AuthorizingRealm {

	@Autowired
	private AuthUserService authUserService;



	/**
	 * 通过该方法来判断是否由本realm来处理login请求
	 * <p>
	 * 调用{@code doGetAuthenticationInfo(AuthenticationToken)}之前会shiro会调用{@code supper.supports(AuthenticationToken)}
	 * 来判断该realm是否支持对应类型的AuthenticationToken,如果相匹配则会走此realm
	 *
	 * @return
	 */
	@Override
	public Class getAuthenticationTokenClass() {
		log.info("getAuthenticationTokenClass");
		return UsernamePasswordToken.class;
	}

	@Override
	public boolean supports(AuthenticationToken token) {
		//继承但啥都不做就为了打印一下info
		boolean res = super.supports(token);//会调用↑getAuthenticationTokenClass来判断
		log.debug("[UsernamePasswordRealm is supports]" + res);
		return res;
	}


	// 认证, 只要成功返回 AuthenticationInfo,
	@Override
	protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
		log.info("开始认证");
		if (authenticationToken instanceof UsernamePasswordToken) {
			UsernamePasswordToken token = (UsernamePasswordToken) authenticationToken;
			String username = token.getUsername();
			log.info("用户名：" + username);
			String password = new String(token.getPassword()).intern();
			log.info("密码：" + password);
			AuthUser authUser = authUserService.getBean(username);
			String salt = authUser.getSalt();
			return new SimpleAuthenticationInfo(authUser, authUser.getPwd(), ByteSource.Util.bytes(salt), getName());

		}
		return null;
	}


	/**
	 * 进行权限校验的时候回调用
	 */
	@Override
	protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
		SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
		Set<String> roleName;
		Set<String> auths;
		AuthUser authUser = (AuthUser) principals.getPrimaryPrincipal();
		List<AuthRole> roles = authUser.getRoles();
		auths = authUser.getAuths();
		if (roles == null || roles.isEmpty()) {
			return authorizationInfo;
		}
		roleName = roles.stream().map(AuthRole::getCode).collect(Collectors.toSet());
		authorizationInfo.setRoles(roleName);
		authorizationInfo.setStringPermissions(auths);
		// 将权限名称提供给info
		return authorizationInfo;
	}
}
