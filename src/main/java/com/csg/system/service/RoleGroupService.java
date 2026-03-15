package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.system.entity.RoleGroup;
import com.csg.system.mapper.RoleGroupMap;
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class RoleGroupService extends BaseService<RoleGroupMap, RoleGroup, Integer> {


	public List<RoleGroup> listByRoleId(int roleId){
		QueryWrapper<RoleGroup> cnd = new QueryWrapper<>();
		cnd.eq("rid", roleId);
		return list(cnd);
	}

	public List<RoleGroup> listByRoleIds(Collection<Integer> roleIds){
		QueryWrapper<RoleGroup> cnd = new QueryWrapper<>();
		cnd.in("rid", roleIds);
		return list(cnd);
	}

	public boolean delByRoleId(int roleId) {
		List<RoleGroup> roleGroups = listByRoleId(roleId);
		if(roleGroups.isEmpty()){
			return true;
		}
		QueryWrapper<RoleGroup> cnd = new QueryWrapper<>();
		cnd.eq("rid", roleId);
		return remove(cnd);
	}

	public boolean delByRoleId(int roleId, Collection<Integer> pIds) {
		QueryWrapper<RoleGroup> cnd = new QueryWrapper<>();
		cnd.eq("rid", roleId);
		cnd.in("pid", pIds);
		return remove(cnd);
	}


}
