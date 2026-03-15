package com.csg.api.support.base;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;

@Slf4j
@SuppressWarnings("all")
public abstract class BaseController<S extends BaseService, T extends Serializable, PK extends Serializable> {

	@Autowired
	protected S service;





	// ------------------------helper----------------------------
	public static Set<String> getParamNameSet(HttpServletRequest request) {
		final Enumeration<String> parameterNames = request.getParameterNames();
		final HashSet<String> fieldSet = new HashSet<>();
		while (parameterNames.hasMoreElements()) {
			final String field = parameterNames.nextElement();
			if (!field.equals("Authorization")) {
				fieldSet.add(field);
			}
		}
		return fieldSet;
	}



}
