package com.csg.api.model;


public interface IOption {


	Integer getId();

	String getTitle();

	String getLabel();

	Object getValue();

	default void setTitle(Object title){

	}

	default void setId(Integer id){

	}

	default void setValue(Integer value){

	}

	default void setLabel(String label){

	}
}
