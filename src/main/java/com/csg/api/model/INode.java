package com.csg.api.model;

public interface INode {


    Integer getId();

    void setId(Integer id);

    String getKey();

    void setKey(String id);

    Integer getParentId();

    void setParentId(Integer parentId);

    String getName();

    void setName(String name);

    Boolean getSelectable();

    void setSelectable(Boolean selectable);

    Boolean getDisabled();

    void setDisabled(Boolean disable );


    default String getCode(){
        return null;
    }

    default void setCode(String code){

    }


    default String getParentCode(){
        return null;
    }

    default void setParentCode(String code){

    }
    default Object getValue(){
        return null;
    }

    default void setValue(Object value){

    }

    default String getRouter(){
        return null;
    }

    default void setRouter(String router){

    }

    default Integer getSort(){
        return 0;
    }

    default void setSort(Integer sort){

    }


    default Boolean IsLeaf(){
        return null;
    }

    default void setLeaf(Boolean isLeaf){

    }

    String getDesc();

    void setDesc(String desc);

}
