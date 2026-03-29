package com.csg.api.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.csg.auth.entity.AuthUser;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.shiro.SecurityUtils;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

	@Override
	public void insertFill(MetaObject metaObject) {
		AuthUser user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
		this.strictInsertFill(metaObject, "createAt", Date.class, new Date()); // 起始版本 3.3.0(推荐使用)
		String[] columns = metaObject.getGetterNames();
		Set<String> cols = new HashSet<>(Arrays.asList(columns));
		if(cols.contains("createBy")){
			this.strictInsertFill(metaObject, "createBy", String.class, user.getLoginName()); // 起始版本 3.3.0(推荐使用)
		}
		if(cols.contains("createName")){
			this.strictInsertFill(metaObject, "createName", String.class, user.getLoginName()); // 起始版本 3.3.0(推荐使用)
		}
	}

	@Override
	public void updateFill(MetaObject metaObject) {
		AuthUser user = (AuthUser) SecurityUtils.getSubject().getPrincipal();
		this.strictUpdateFill(metaObject, "updateAt", Date.class, new Date()); // 起始版本 3.3.0(推荐)
		String[] columns = metaObject.getGetterNames();
		Set<String> cols = new HashSet<>(Arrays.asList(columns));
		if(cols.contains("updateBy")){
			this.strictInsertFill(metaObject, "createBy", String.class, user.getLoginName()); // 起始版本 3.3.0(推荐使用)
		}
		if(cols.contains("updateName")){
			this.strictInsertFill(metaObject, "createName", String.class, user.getRealName()); // 起始版本 3.3.0(推荐使用)
		}
	}
}
