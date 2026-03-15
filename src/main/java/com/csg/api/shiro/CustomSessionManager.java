package com.csg.api.shiro;


import org.apache.shiro.SecurityUtils;
import org.apache.shiro.session.InvalidSessionException;
import org.apache.shiro.session.Session;
import org.apache.shiro.session.mgt.SessionKey;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.servlet.ShiroHttpServletRequest;
import org.apache.shiro.web.session.mgt.DefaultWebSessionManager;
import org.apache.shiro.web.util.WebUtils;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class CustomSessionManager extends DefaultWebSessionManager  {


	private Map<String, Set<String>> userSessionMap = new ConcurrentHashMap<>();

	@Override
	public void setTimeout(SessionKey key, long maxIdleTimeInMillis) throws InvalidSessionException {
		super.setTimeout(key, maxIdleTimeInMillis);
	}


}
