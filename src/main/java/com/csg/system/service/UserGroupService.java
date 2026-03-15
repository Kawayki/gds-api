package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.system.entity.Role;
import com.csg.system.entity.UserGroup;
import com.csg.system.mapper.UserGroupMap;
import com.csg.api.support.base.BaseService;
import com.csg.api.support.exception.FailException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserGroupService extends BaseService<UserGroupMap, UserGroup, Integer> {


	public List<UserGroup> getByUid(Integer userId) {
		QueryWrapper<UserGroup> cnd = new QueryWrapper<>();
		cnd.eq("uid", userId);
		return list(cnd);
	}

	public boolean delByUid(Integer userId) {
		QueryWrapper<UserGroup> cnd = new QueryWrapper<>();
		cnd.eq("uid", userId);
		return getMapper().delete(cnd) > 0;
	}

	public void saveByUid(Integer uid, List<Role> roles){
		Set<Integer> roleIdSet = roles.stream().map(Role::getId).collect(Collectors.toSet());
		List<UserGroup> groups = getByUid(uid);
		if(!groups.isEmpty()){
			List<UserGroup> noExistGroup = groups.stream().filter(userGroup -> !roleIdSet.contains(userGroup.getRid())).collect(Collectors.toList());
			List<UserGroup> existGroup = groups.stream().filter(userGroup -> roleIdSet.contains(userGroup.getRid())).collect(Collectors.toList());
			removeBatchByIds(noExistGroup.stream().map(UserGroup::getId).collect(Collectors.toList()));
			if(!existGroup.isEmpty()){
				Set<Integer> existRoleIds = existGroup.stream().map(UserGroup::getRid).collect(Collectors.toSet());
				roles = roles.stream().filter(role -> !existRoleIds.contains(role.getId())).collect(Collectors.toList());
			}
		}
		List<UserGroup> list = new ArrayList<>();
		for (Integer rId : roles.stream().map(Role::getId).collect(Collectors.toSet())) {
			UserGroup userRole = new UserGroup(uid, rId);
			list.add(userRole);
		}
		if(!list.isEmpty()){
			saveBatch(list);
		}
	}

}
