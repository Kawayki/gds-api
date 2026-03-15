package com.csg.system.model;

import com.csg.system.entity.User;
import lombok.Data;

import java.util.Set;

@Data
public class UserVo {
	private User user;
	private Set<String> role;
}
