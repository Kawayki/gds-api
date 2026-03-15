package com.csg.system.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.csg.api.model.Option;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import com.csg.system.entity.Auth;
import com.csg.system.entity.Role;
import com.csg.system.entity.RoleGroup;
import com.csg.system.mapper.RoleMap;
import com.csg.api.support.base.BaseService;
import com.csg.api.support.exception.FailException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RoleService extends BaseService<RoleMap, Role, Integer> {

    @Autowired
    private RoleGroupService roleGroupService;

    @Autowired
    private AuthService permissionService;


    @PostConstruct
    public void postInit() {
        this.modifyFields = new String[]{"name", "code", "status", "sort", "remark"};
    }

    public List<Role> listByUserId(Integer userId) {
        return getMapper().listByUserId(userId);
    }

    @Override
    public boolean del(Integer id) {
    	Role role = getExistById(id);
    	if(role.isInstalled()){
		    throw new FailException("内置角色不能删除");
	    }
        List<RoleGroup> list = roleGroupService.listByRoleId(id);
        if (!list.isEmpty()) {
            if (roleGroupService.delByRoleId(id)) {
                throw new FailException("角色关联权限删除失败");
            }
        }
        return super.del(id);
    }

    public Role getOneByCode(String code) {
        QueryWrapper<Role> cnd = new QueryWrapper<>();
        cnd.eq("code", code);
        return getOne(cnd);
    }

    public boolean add(Role bean, Integer[] authIds) {
        Role role = getOneByCode(bean.getCode());
        if (role != null) {
            throw new FailException("该编码已存在");
        }
        if (authIds != null && authIds.length > 0) {
            if (super.add(bean)) {
	            Set<Integer> pIdSet = new HashSet<>(Arrays.asList(authIds));
	            if(pIdSet.contains(1)){
		            return setAuths(bean.getId(), new Integer[]{1});
	            }else{
		            return setAuths(bean.getId(), authIds);
	            }
            }
            return false;
        }
        return super.add(bean);
    }

    public boolean modify(Integer id, Role bean, Set<String> params, Integer[] authIds) {
        if (bean.getCode() != null) {
            Role role = getOneByCode(bean.getCode());
            if (role != null && !role.getCode().equals(bean.getCode())) {
                throw new FailException("code编码已存在");
            }
        }
        if (authIds != null && authIds.length > 0) {
        	Set<Integer> pIdSet = new HashSet<>(Arrays.asList(authIds));
        	if(pIdSet.contains(1)){
                setAuths(bean.getId(), new Integer[]{1});
	        }else{
                setAuths(bean.getId(), authIds);
	        }
        }else{
        	roleGroupService.delByRoleId(id);
        }
        return modifyByField(id, bean, params);
    }
	@Override
	public PageData<Role> selectPage(PageParam pageParam) {
		PageData<Role> pageData = super.selectPage(pageParam);
		List<Role> roles = pageData.getList();
		if (roles.isEmpty()) {
			return pageData;
		}
		Set<Integer> roleIds = roles.stream().map(Role::getId).collect(Collectors.toSet());
		List<RoleGroup> roleGroups = roleGroupService.listByRoleIds(roleIds);
		if (roleGroups.isEmpty()) {
			return pageData;
		}
		for (Role role : roles) {
			List<RoleGroup> roleGroupList = roleGroups.stream().filter(roleGroup -> roleGroup.getRid().equals(role.getId())).collect(Collectors.toList());
			if(roleGroupList.isEmpty()){
				continue;
			}
			List<Integer> permissionIds = roleGroupList.stream().map(RoleGroup::getPid).collect(Collectors.toList());
			role.setPermissionIds(permissionIds);
		}
		return pageData;
	}

	public boolean modify(Integer id, Role bean, Set<String> params) {
		if (bean.getCode() != null) {
			Role role = getOneByCode(bean.getCode());
			if (role != null) {
				if(!role.getCode().equals(bean.getCode())){
					throw new FailException("该编码已存在");
				}
			}
		}
		return modifyByField(id, bean, params);
	}

    /**
     * 获取前端角色选项
     */
    public List<Option> listOption() {
        QueryWrapper<Role> cnd = new QueryWrapper<>();
        cnd.eq("status", true);
        List<Role> list = list();
        List<Option> options = new ArrayList<>();
        for (Role role : list) {
            options.add(new Option(role.getId(), role.getName(), role.getId()));
        }
        return options;
    }


	public boolean setAuths(Integer id, Integer[] authIds) {
		getExistById(id);
		List<Auth> auths = permissionService.listByIds(Arrays.asList(authIds));
		if (auths.isEmpty()) {
			throw new FailException("查无对应的权限组");
		}
		Set<Integer> pIdSet = auths.stream().map(Auth::getId).collect(Collectors.toSet());
		roleGroupService.delByRoleId(id);
		List<RoleGroup> list = new ArrayList<>();
		for (Integer pid : pIdSet) {
			list.add(new RoleGroup(id, pid));
		}
		return roleGroupService.saveBatch(list);
	}

    public boolean enable(int id, boolean enable) {
        Role role = getExistById(id);
        role.setStatus(enable);
        return updateByField(id, role, "status");
    }
}
