package com.csg.api.support.base;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.lang.NonNull;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author zxc
 * @date 2020-04-21 14:12
 * @since 1.0
 */
public interface IBaseService<M extends IBaseMapper<T>, T, PK extends Serializable> extends IService<T> {

	//特殊情况下，子类@Override并调用父类注入dao
	void setMapper(M mapper);

	Class getEntityClass();

	T newInstance();

	boolean add(T bean);

	boolean del(PK id);

	int delBatchIds(Collection<PK> idList);

	boolean modify(PK id, T bean, Set<String> paramSet);

	boolean modifyByField(final PK id, final T bean, final Set<String> paramSet, final String... includeFields);

	boolean modifyByField(PK id, T bean, Set<String> fields);

	boolean modifyByField(PK id, T bean, String... fields);

	T getExistById(PK id) throws Exception;

	List<T> list(T bean, String orderBy, String orderDir);

	List<T> list(String orderBy, String orderDir);

	List<T> list(T bean);


	boolean updateByField(@NonNull PK id, String field, Object value);

	boolean updateByField(@NonNull PK id,
						  String field1, Object value1,
						  String field2, Object value2);

	boolean updateByField(@NonNull PK id,
						  String field1, Object value1,
						  String field2, Object value2,
						  String field3, Object value3);

	boolean updateByField(@NonNull PK id,
						  String field1, Object value1,
						  String field2, Object value2,
						  String field3, Object value3,
						  String field4, Object value4);

	boolean updateByField(@NonNull PK id,
						  String field1, Object value1,
						  String field2, Object value2,
						  String field3, Object value3,
						  String field4, Object value4,
						  String field5, Object value5);

	boolean updateByField(@NonNull PK id,
						  Map.Entry<String, Object>... fieldValue);

	boolean updateByField(@NonNull PK id, T bean, String... fields);

	boolean updateByMap(@NonNull PK id, Map<String, Object> map);


	PageData<T> selectPage(PageParam pageParam);

	PageData<T> selectPage(Wrapper<T> cnd, PageParam pageParam);
}
