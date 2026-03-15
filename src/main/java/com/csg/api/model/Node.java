package com.csg.api.model;

import lombok.Data;

@Data
public class Node implements INode{

    private Integer id;
    private String key;
    private Integer parentId;
    private String name;
    private Boolean selectable;
    private Boolean disabled;
    private String code;
    private String parentCode;
    private Object value;
    private String router;
    private String desc;
    private Integer sort = 0;

}
