package com.csg.api.support.base;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.AbstractWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.*;
import com.baomidou.mybatisplus.core.toolkit.ReflectionKit;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.csg.api.support.exception.FailException;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Id;
import org.springframework.lang.NonNull;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 公用service基类
 */
@SuppressWarnings("all")
public class BaseService<M extends IBaseMapper<T>, T, PK extends Serializable> extends ServiceImpl<M, T> implements IBaseService<M, T, PK> {
    private static final Logger log = LoggerFactory.getLogger(BaseService.class);

    public static String bizName;

    public static String bizKey;
    /**
     * 实体类型
     */
    final protected Class<T> entityClass;
    /**
     * 预生成实例
     */
    final protected T inst;
    /**
     * 数据库表信息
     */
    protected TableInfo tableInfo;
    /**
     * 数据库表名
     */
    protected String tableName;
    /**
     * 是否复合
     */
    protected Boolean multiPk = false;
    /**
     * 复合主键属性名
     */
    protected Set<String> pkFields;
    /**
     * 可修改的属性，默认所有的属性可以修改
     */
    protected String[] modifyFields = null;
    /**
     * 属性-字段映射
     */
    protected HashMap<String, String> prop2ColMap = new HashMap<>();


    protected M mapper;


    /**
     * 初始化 预处理 泛型定义的实体类、实体类注解的表名、备用的实例
     */
    public BaseService() {
        this.entityClass = initEntityClass();
        this.inst = initInst();
    }
    //---------------初始化---------------------------------------

    /**
     * 初始化获取泛型定义的实体类
     * 特殊情况，子类覆写此方法，指定
     *
     * @return 实体类class
     */
    protected Class initEntityClass() {
        final Type genericSuperclass = getClass().getGenericSuperclass();
        if (!(genericSuperclass instanceof ParameterizedType)) {
            log.warn(String.format("获取泛型定义的实体时，出现错误泛型参数：%s", genericSuperclass));
            return null;
        }
        final Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
        final int length;
        if (null == actualTypeArguments || (length = actualTypeArguments.length) == 0) {
            log.warn(String.format("获取泛型定义的实体时，泛型参数为空"));
            return null;
        }

        Class firstEntityClass = null;
        for (int i = 0; i < length; i++) {
            Type actualTypeArgument = getBoundClass(actualTypeArguments[i]);
            if (!(actualTypeArgument instanceof Class)) {
                log.warn(String.format("获取泛型定义的实体时，出现错误泛型参数：%s", actualTypeArgument));
                continue;
            }
            Class<T> classTemp = (Class<T>) actualTypeArgument;
            if (null == classTemp) {
                continue;
            }
            if (null != firstEntityClass) {
                firstEntityClass = classTemp;
            }
            if (classTemp.isAnnotationPresent(TableName.class)) {
                return classTemp;
            }
        }
        return firstEntityClass;
    }

    protected Type getBoundClass(Type actualTypeArgument) {
        if (actualTypeArgument instanceof Class) {
            return actualTypeArgument;
        }
        if (actualTypeArgument instanceof TypeVariable) {
            final Type[] bounds = ((TypeVariable) actualTypeArgument).getBounds();
            return getBoundClass(bounds[0]);
        }
        if (actualTypeArgument instanceof ParameterizedType) {
            actualTypeArgument = ((ParameterizedType) actualTypeArgument).getRawType();
        }
        return actualTypeArgument;
    }

    /**
     * 初始化获取 预生成实例
     * 特殊情况，子类覆写此方法，指定
     *
     * @return 预生成实例
     */
    protected T initInst() {
        if (null == entityClass) {
            return null;
        }
        return BeanUtils.instantiate(entityClass);
    }

    /**
     * 初始化获取 数据库表信息
     * 特殊情况，子类覆写此方法，指定
     *
     * @return 数据库表信息
     */
    protected TableInfo initTableInfo() {
        if (null == this.entityClass) {
            return null;
        }
        final TableInfo tableInfo = TableInfoHelper.getTableInfo(this.entityClass);
        if (tableInfo == null) {
            return null;
        }
        final List<TableFieldInfo> fieldList = tableInfo.getFieldList();
        for (TableFieldInfo fieldInfo : fieldList) {
            prop2ColMap.put(fieldInfo.getProperty(), fieldInfo.getColumn());
        }
        String keyProperty = tableInfo.getKeyProperty();
        if (keyProperty != null) {
            prop2ColMap.put(keyProperty, tableInfo.getKeyColumn());
        }
        return tableInfo;
    }

    /**
     * 初始化获取 数据库表名
     * 特殊情况，子类覆写此方法，指定
     *
     * @return 数据库表名
     */
    protected String initTableName() {
        if (null != this.tableInfo) {
            final String tableName = tableInfo.getTableName();
            if (tableName != null) {
                return tableName;
            }
        }

        if (null == entityClass) {
            return null;
        }

        if (entityClass.isAnnotationPresent(TableName.class)) {
            // 获取类上的注解
            TableName annotation = (TableName) entityClass.getAnnotation(TableName.class);
            // 输出注解上的属性
            return annotation.value();
        }
        return null;
    }

    /**
     * 初始化获取 主键名
     * 特殊情况(Map,Array)，子类覆写此方法，指定
     *
     * @return 数据库表名
     */
    protected Set initPrimaryKey() {
        if (null != this.tableInfo) {
            final String tableName = tableInfo.getKeyProperty();
            final String pkField = tableInfo.getKeyProperty();
            if (pkField != null) {
                final LinkedHashSet<String> pkFields = new LinkedHashSet<>(1);
                final Class<?> keyType = tableInfo.getKeyType();
                if (isPrimitive(keyType)) {
                    pkFields.add(pkField);
                } else {
                    if (keyType.isAssignableFrom(Map.class)) {
                        //
                    } else {
                        Field[] fields = keyType.getDeclaredFields();
                        for (Field field : fields) {
                            if (field.isAnnotationPresent(Id.class) || field.isAnnotationPresent(TableId.class)) {
                                pkFields.add(field.getName());
                                field.getType();
                            }
                        }
                    }
                }
                return pkFields;
            }
        }
        //处理复合主键
        if (null == entityClass) {
            return null;
        }
        final LinkedHashSet<String> pkFields = new LinkedHashSet<>(1);
        Field[] fields = getFields(entityClass);
        for (Field field : fields) {
            if (field.isAnnotationPresent(Id.class)) {
                pkFields.add(field.getName());
                field.getType();
            }
        }
        return pkFields;
    }


    /**
     * 初始化获取 是否复合主键
     * 特殊情况，子类覆写此方法，指定
     *
     * @return 数据库表名
     */
    protected boolean initMultiPk() {
        return pkFields.size() > 1;
    }

    /**
     * 初始化获取 修改的属性，默认所有的属性可以修改。
     *
     * @return
     */
    protected String[] initModifyFields() {
        final TableInfo tableInfo = SqlHelper.table(entityClass);
        final List<TableFieldInfo> fieldList = tableInfo.getFieldList();
        final String[] ModifyFields = fieldList.stream()
                .map((field) -> field.getProperty())
                .filter((field) -> !this.pkFields.contains(field))
                .collect(Collectors.toList()).toArray(new String[]{});
        return ModifyFields;
    }

    //[END]---------------初始化---------------------------------------
    //---------------配置调整---------------------------------------
    //特殊情况下，子类@Override并调用父类注入dao
    @Autowired
    @Override
    public void setMapper(M mapper) {
        this.mapper = mapper;
        //tableInfo 在maper初始化才有
        if (this.tableInfo == null) {
            this.tableInfo = initTableInfo();
        }
        if (this.tableName == null) {
            this.tableName = initTableName();
        }
        if (this.pkFields == null) {
            this.pkFields = initPrimaryKey();
        }
        if (this.multiPk == null) {
            this.multiPk = initMultiPk();
        }
        if (this.modifyFields == null) {
            this.modifyFields = initModifyFields();
        }
    }


    @Override
    public Class<T> getEntityClass() {
        return entityClass;
    }

    public static String getBizName() {
        return bizName;
    }

    public static String getBizKey() {
        return bizKey;
    }

    public T getInst() {
        return inst;
    }

    public TableInfo getTableInfo() {
        return tableInfo;
    }

    public String getTableName() {
        return tableName;
    }

    public Boolean getMultiPk() {
        return multiPk;
    }

    public Set<String> getPkFields() {
        return pkFields;
    }

    public String[] getModifyFields() {
        return modifyFields;
    }

    public HashMap<String, String> getProp2ColMap() {
        return prop2ColMap;
    }

    public M getMapper() {
        return mapper;
    }

    @Override
    public T newInstance() {
        return BeanUtils.instantiate(entityClass);
    }

    //[END]---------------配置调整---------------------------------------
    // ----------------helper--------------------------

    /**
     * 是否 基本类型或包装类
     */
    public static boolean isPrimitive(Class clazz) {
        return ReflectionKit.isPrimitiveOrWrapper(clazz) || clazz == String.class;
    }

    /**
     * 获取本类和父类的fields，不包括被子类同名覆盖的父类属性
     *
     * @param entityClass
     * @return
     */
    public static Field[] getFields(Class entityClass) {
        if (entityClass == null) {
            return null;
        }

        //Object的直接子类直接返回本类getDeclaredFields
        boolean isObjectSon = entityClass.getSuperclass() == Object.class;
        if (isObjectSon) {
            return entityClass.getDeclaredFields();
        }

        final HashSet<String> fieldNameSet = new HashSet<>();
        final ArrayList<Field> fieldList = new ArrayList<>();
        Class tempClass = entityClass;
        do {
            final Field[] fields = tempClass.getDeclaredFields();
            for (Field field : fields) {
                final String fieldName = field.getName();
                //排除已经被子类同名覆盖的父类属性
                if (fieldNameSet.contains(fieldName)) {
                    continue;
                }
                fieldNameSet.add(fieldName);
                fieldList.add(field);
            }
        } while ((tempClass = tempClass.getSuperclass()) != Object.class);
        return fieldList.toArray(new Field[]{});
    }


    /**
     * 添加排序条件
     */
    public QueryWrapper appendOrderCnd(QueryWrapper cnd, String[]... orders) {
        for (String[] order : orders) {
            cnd = appendOrderCnd(cnd, order[0], order[1]);
        }
        return cnd;
    }

    /**
     * 添加排序条件
     */
    public QueryWrapper appendOrderCnd(QueryWrapper cnd, List<String[]> orders) {
        for (String[] order : orders) {
            cnd = appendOrderCnd(cnd, order[0], order[1]);
        }
        return cnd;
    }

    /**
     * 添加排序条件
     *
     * @param cnd
     * @param orderBy
     * @param orderDir
     * @return
     */
    public QueryWrapper appendOrderCnd(QueryWrapper cnd, String orderBy, String orderDir) {
        if (null != orderBy && orderBy.length() > 0) {
            String column = this.prop2ColMap.get(orderBy);
            boolean isDesc = "desc".equals(orderDir);
            if (isDesc) {
                cnd.orderByDesc(column);
            } else {
                cnd.orderByAsc(column);
            }
        }
        return cnd;
    }

    public static boolean appendLikeCnd(QueryWrapper cnd, String field, String val) {
        if (null != val) {
            if (val.trim().length() > 0) {
                cnd.like(field, val);
                return true;
            }
        }
        return false;
    }

    public boolean appendLikeCnd(LambdaQueryWrapper cnd, final SFunction<T, ?> fieldGetter, String val) {
        if (null != val) {
            if (val.length() > 0) {
                cnd.like(fieldGetter, val);
                return true;
            }
        }
        return false;
    }

    /**
     * 填加模糊条件
     * 过滤空白字符串
     *
     * @param cnd
     * @param field
     * @param val
     * @param action 有添加条件时回调，一般要把bean中的值set nul
     * @return
     */
    public static boolean appendLikeCnd(QueryWrapper cnd, String field, String val, Runnable action) {
        if (null == val) {
            return false;
        }
        action.run();
        if (val.trim().length() == 0) {
            return false;
        }
        cnd.like(field, val);
        return true;
    }

    /**
     * 填加多选条件
     * 过滤空白字符串
     *
     * @param cnd
     * @param field
     * @param vals
     * @param action 有添加条件时回调，一般要把bean中的值set null
     */
    public static boolean appendInCnd(QueryWrapper cnd, String field, Object[] vals) {
        int len;
        if (vals == null || (len = vals.length) == 0) {
            return false;
        }
        vals = filterEmpty(vals);

        len = vals.length;
        if (len == 0) {
            return false;
        }
        if (len == 1) {
            cnd.eq(field, vals[0]);
        } else {
            cnd.in(field, vals);
        }
        return true;
    }

    /**
     * 填加多选条件
     * 过滤空白字符串
     */
    public static boolean appendInCnd(QueryWrapper cnd, String field, Collection vals) {
        return appendInCnd(cnd, field, vals.toArray());
    }

    /**
     * 填加多选条件
     * 过滤空白字符串
     *
     * @param cnd
     * @param field
     * @param vals
     * @param action 有添加条件时回调，一般要把bean中的值set null
     */
    public static boolean appendInCnd(QueryWrapper cnd, String field, Object[] vals, Runnable action) {
        final boolean isAppended = appendInCnd(cnd, field, vals);
        if (isAppended) {
            action.run();
        }
        return isAppended;
    }

    /**
     * 过滤掉空的值
     *
     * @param vals
     * @param len
     * @return
     */
    private static Object[] filterEmpty(Object[] vals) {
        int len;
        if (vals == null || (len = vals.length) == 0) {
            return vals;
        }
        int nullCount = 0;
        for (int i = 0; i < len; i++) {
            final Object val = vals[i];
            if (val == null) {
                nullCount++;
                continue;
            }
            if (val instanceof String) {
                if (((String) val).trim().length() == 0) {
                    vals[i] = null;
                    nullCount++;
                }
            }
        }
        if (nullCount > 0) {
            Object[] vals2 = new Object[len - nullCount];
            int j = 0;
            for (int i = 0; i < len; i++) {
                final Object val = vals[i];
                if (val == null) {
                    continue;
                }
                vals2[j] = val;
                j++;
            }
            vals = vals2;
        }
        return vals;
    }


    /**
     * 填加多选条件
     * 过滤空白字符串
     */
    public static <T1> boolean appendInCnd(QueryWrapper cnd, String field, Collection<T1> vals, Function<T1, Object> getPropAction) {
        final int len;
        if (vals == null || (len = vals.size()) == 0) {
            return false;
        }
        final Object[] props = new Object[len];
        final ArrayList<Object> objects = new ArrayList<>();
        for (T1 val : vals) {
            if (val == null) continue;
            objects.add(getPropAction.apply(val));
        }
        return appendInCnd(cnd, field, objects.toArray());
    }

    /**
     * 填加多选条件
     * 过滤空白字符串
     */
    public static <T1> boolean appendInCnd(QueryWrapper cnd, String field, T1[] vals, Function<T1, Object> getPropAction) {
        final int len;
        if (vals == null || (len = vals.length) == 0) {
            return false;
        }
        List<T1> list = Arrays.asList(vals);
        return appendInCnd(cnd, field, list, getPropAction);
    }

    //-----------------处理复合主键------------------------------------------

    /**
     * 添加主键条件，用于查询/update
     *
     * @param keyFields
     * @param pk
     * @param cnd
     * @return
     */
    public AbstractWrapper appendPkCnd(AbstractWrapper cnd, @NonNull PK pk, Set<String> pkFields) {
        //基本类型判断
        final Class<? extends Serializable> pkClass = pk.getClass();
        //基本类型或包装类
        if (isPrimitive(pkClass)) {
            cnd.eq(pkFields.iterator().next(), pk);
            return cnd;
        }

        Object[] pkArray = null;
        Map pkMap = null;
        if (pk instanceof Object[]) {
            pkArray = (Object[]) pk;
        } else if (pk instanceof Map) {
            pkMap = (Map) pk;
        } else {
            pkMap = beanToMap(pk);
        }
        if (pkArray != null) {
            int i = 0;
            for (String pkField : pkFields) {
                cnd.eq(pkField, pkArray[i]);
                i++;
            }
        } else if (pkMap != null) {
            for (String pkField : pkFields) {
                cnd.eq(pkField, pkMap.get(pkField));
            }
        }
        return cnd;
    }

    public AbstractWrapper appendPkCnd(AbstractWrapper cnd, PK pk) {
        if (!multiPk) {
            cnd.eq(pkFields.iterator().next(), pk);
            return cnd;
        }
        return appendPkCnd(cnd, pk, pkFields);
    }

    /**
     * 生成主键条件，用于查询/删除
     *
     * @param pk
     * @param keyFields
     * @return
     */
    public QueryWrapper<T> buildPkCnd(PK pk, Set keyFields) {
        final QueryWrapper<T> cnd = new QueryWrapper<>();
        appendPkCnd(cnd, pk, keyFields);
        return cnd;
    }

    public QueryWrapper<T> buildPkCnd(PK pk) {
        final QueryWrapper<T> cnd = new QueryWrapper<>();
        appendPkCnd(cnd, pk);
        return cnd;
    }
    //[END]-----------------处理复合主键------------------------------------------

    // ----------------biz--------------------------


    @Override
    public boolean add(T bean) {
        return save(bean);
    }

    @Override
    public boolean del(PK pk) {
        return removeById(pk);
    }


    @Override
    public boolean removeById(Serializable pk) {
        if (!multiPk) {
            return super.removeById(pk);
        }
        final int deleteCount = baseMapper.delete(buildPkCnd((PK) pk));
        return deleteCount > 0;
    }


    @Override
    public int delBatchIds(Collection<PK> idList) {
        if (idList == null || idList.isEmpty()) {
            return 0;
        }
        return getBaseMapper().deleteBatchIds(idList);
    }


    // ----------------biz 改--------------------------
    @Override
    public boolean modify(final PK id, final T bean, final Set<String> paramSet) {
        //没有可修改属性列表时，默认所有属性可修改
        if (modifyFields == null) {
            return modifyByField(id, bean, paramSet);
        }
        if (modifyFields.length == 0) {
            return false;
        }
        return modifyByField(id, bean, paramSet, modifyFields);
    }


    /**
     * 根据id、参数列表、可修改的属性修改记录
     *
     * @param id
     * @param bean
     * @param paramNames
     * @param includeFields
     * @return
     */
    @Override
    public boolean modifyByField(final PK id, final T bean, final Set<String> paramSet, final String... includeFields) {
        Set<String> fields = new HashSet<>();
        if (null != paramSet && paramSet.size() > 0 && null != includeFields && includeFields.length > 0) {
            for (String field : includeFields) {
                if (paramSet.contains(field)) {
                    fields.add(field);
                }
            }
        }
        return modifyByField(id, bean, fields);
    }

    /**
     * 根据id、参数列表、可修改的属性修改记录
     *
     * @param id
     * @param bean
     * @param paramNames
     * @param includeFields
     * @return
     */
    public boolean modifyByField(final PK id, final T bean, final Set<String> paramSet, final Set<String> includeFields) {
        Set<String> fields = new HashSet<>();
        if (null != paramSet && paramSet.size() > 0 && null != includeFields) {
            for (String field : includeFields) {
                if (paramSet.contains(field)) {
                    fields.add(field);
                }
            }
        }
        return modifyByField(id, bean, fields);
    }

    /**
     * 根据id和属性修改
     *
     * @param id
     * @param bean
     * @param fields
     * @return
     * @auth zxc
     * @date 2020年2月12日
     */
    @Override
    public boolean modifyByField(final PK id, final T bean, final Set<String> fields) {
        final String[] fieldArray = fields.toArray(new String[]{});
        return modifyByField(id, bean, fieldArray);
    }


    /**
     * 根据id和属性修改
     *
     * @param id
     * @param bean
     * @param fields
     * @return
     * @auth zxc
     * @date 2020年2月12日
     */
    @Override
    public boolean modifyByField(PK id, T bean, String... fields) {
        if (null == fields || fields.length == 0) {
            return false;
            //throw new FailException("没有修改的属性");
        }
        Map<String, Object> beanMap = beanToMap(bean);
        final HashMap<String, Object> paramMap = new HashMap<>();
        if (null != fields) {
            List<String> modifyFieldList = Arrays.asList(modifyFields);
            for (String field : fields) {
                if (!beanMap.containsKey(field)) {
                    continue;
                }
                if(modifyFieldList.size()>0 && !modifyFieldList.contains(field)){
                    continue;
                }
                paramMap.put(field, beanMap.get(field));
            }
        }

        return this.updateByMap(id, paramMap);
    }

    /**
     * 根据id和属性修改
     *
     * @param id
     * @param map
     * @return
     * @auth zxc
     * @date 2020年2月12日
     */
    @Override
    public boolean updateByField(@NonNull final PK id, final String field, final Object value) {
        final UpdateWrapper<T> updateWrapper = new UpdateWrapper<>();
        String col = this.prop2ColMap.get(field);
        if (col == null) {
            return false;
        }
        updateWrapper.set(col, value);
        appendPkCnd(updateWrapper, id);
        return this.update(updateWrapper);
    }

    @Override
    public boolean updateByField(@NonNull PK id,
                                 String field1, Object value1,
                                 String field2, Object value2) {
        final HashMap<String, Object> updateMap = new HashMap<>();
        updateMap.put(field1, value1);
        updateMap.put(field2, value2);
        return updateByMap(id, updateMap);
    }

    @Override
    public boolean updateByField(@NonNull PK id,
                                 String field1, Object value1,
                                 String field2, Object value2,
                                 String field3, Object value3) {
        final HashMap<String, Object> updateMap = new HashMap<>();
        updateMap.put(field1, value1);
        updateMap.put(field2, value2);
        updateMap.put(field3, value3);
        return updateByMap(id, updateMap);
    }

    @Override
    public boolean updateByField(@NonNull PK id,
                                 String field1, Object value1,
                                 String field2, Object value2,
                                 String field3, Object value3,
                                 String field4, Object value4) {
        final HashMap<String, Object> updateMap = new HashMap<>();
        updateMap.put(field1, value1);
        updateMap.put(field2, value2);
        updateMap.put(field3, value3);
        updateMap.put(field4, value4);
        return updateByMap(id, updateMap);
    }


    @Override
    public boolean updateByField(@NonNull PK id,
                                 String field1, Object value1,
                                 String field2, Object value2,
                                 String field3, Object value3,
                                 String field4, Object value4,
                                 String field5, Object value5) {
        final HashMap<String, Object> updateMap = new HashMap<>();
        updateMap.put(field1, value1);
        updateMap.put(field2, value2);
        updateMap.put(field3, value3);
        updateMap.put(field4, value4);
        updateMap.put(field5, value5);
        return updateByMap(id, updateMap);
    }

    @Override
    public boolean updateByField(@NonNull PK id,
                                 Map.Entry<String, Object>... fieldValue) {
        final HashMap<String, Object> updateMap = new HashMap<>();
        for (Map.Entry<String, Object> entry : fieldValue) {
            updateMap.put(entry.getKey(), entry.getValue());
        }
        return updateByMap(id, updateMap);
    }

    /**
     * 根据id和map修改
     *
     * @param id
     * @param map
     * @return
     * @auth zxc
     * @date 2020年2月12日
     */
    @Override
    public boolean updateByField(@NonNull PK id, T bean, String... fields) {
        if (null == bean) {
            return false;
        }
        final UpdateWrapper<T> updateWrapper = new UpdateWrapper<>();
        final Map<String, Object> beanMap = beanToMap(bean);
        final HashMap<String, Object> paramMap = new HashMap<>();
        for (String field : fields) {
            paramMap.put(field, beanMap.get(field));
        }
        return updateByMap(id, paramMap);
    }

    /**
     * 根据id和map修改
     *
     * @param id
     * @param map
     * @return
     * @auth zxc
     * @date 2020年2月12日
     */
    @Override
    public boolean updateByMap(@NonNull PK id, Map<String, Object> map) {
        if (null == map || map.size() == 0) {
            return false;
        }
        boolean shuldUpdate = false;
        final UpdateWrapper<T> updateWrapper = new UpdateWrapper<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String field = entry.getKey();
            Object value = entry.getValue();
            String col = this.prop2ColMap.get(field);
            if (col == null) {
                continue;
                //col = field;
            }
            shuldUpdate = true;
            if (value == null) {
                updateWrapper.setSql(col + "=NULL");
            } else {
                updateWrapper.set(col, value);
            }
        }
        if (!shuldUpdate) {
            return false;
        }
        appendPkCnd(updateWrapper, id);
        return this.update(updateWrapper);
    }

    @Override
    public PageData<T> selectPage(PageParam pageParam) {
        IPage<T> iPage = page(buildPage(pageParam));
        return new PageData<>(iPage);
    }

    @Override
    public PageData<T> selectPage(Wrapper<T> cnd, PageParam pageParam) {
        IPage<T> iPage = page(buildPage(pageParam), cnd);
        return new PageData<>(iPage);
    }


    // ----------------biz 查--------------------------
    public T getById(Serializable pk) {
        if (pk == null) {
            return null;
        }
        if (!multiPk) {
            return super.getById(pk);
        }
        final QueryWrapper<T> cnd = buildPkCnd((PK) pk);
        return super.getOne(cnd);
    }

    public T get(PK pk) {
        return getById(pk);
    }


    /**
     * 根据id获取数据,获取不到时抛出异常
     *
     * @param id
     * @return
     */
    @Override
    public T getExistById(PK id) {
        final T bean = getById(id);
        if (null == bean) {
            throw new FailException(String.format("数据不存在，标识[%s]", id));
        }
        return bean;
    }

    public T getExistById(PK id, String resName) {
        final T bean = getById(id);
        if (null == bean) {
            throw new FailException(String.format("%s不存在，标识[%s]", resName, id));
        }
        return bean;
    }

    public T getFirstByName(String name) {
        QueryWrapper<T> cnd = new QueryWrapper<>();
        cnd.eq("name", name);
        return getFirstOne(cnd);
    }


    public T getFirstOne(Wrapper<T> cnd) {
        List<T> list = list(cnd);
        if (list.size() == 0) {
            return null;
        }
        return list.get(0);
    }

    //-------------------------------------------------------------
    @Override
    public List<T> list(T bean, String orderBy, String orderDir) {
        final QueryWrapper<T> cnd = new QueryWrapper<>(bean);
        appendOrderCnd(cnd, orderBy, orderDir);
        return mapper.selectList(cnd);
    }

    @Override
    public List<T> list(String orderBy, String orderDir) {
        return list(null, orderBy, orderDir);
    }

    @Override
    public List<T> list(T bean) {
        return list(bean, null, null);
    }

    //-------------------------------------------------------------
    public List<T> listInBatch(QueryWrapper<T> cnd, String column, Collection params, int batchSize) {
        if (params instanceof List) {
            return listInBatch(cnd, column, (List) params, batchSize);
        } else if (params instanceof Set) {
            return listInBatchDistinct(cnd, column, params, batchSize);
        } else {
            List params2 = (List) params.stream().distinct().collect(Collectors.toList());
            return listInBatchDistinct(cnd, column, params2, batchSize);
        }
    }

    public List<T> listInBatch(QueryWrapper<T> cnd, String column, List params, int batchSize) {
        params = (List) params.stream().distinct().collect(Collectors.toList());
        return listInBatchDistinct(cnd, column, params, batchSize);
    }


    /**
     * 分批查in查询
     */
    public List<T> listInBatchDistinct(QueryWrapper<T> cnd, String column, Collection params, int batchSize) {
        if (params == null) {
            return list(cnd);
        }
        int size = params.size();
        if (size == 0) {
            return new ArrayList<>();
        }

        if (size <= batchSize) {
            cnd.in(column, params);
            return list(cnd);
        }
        List<T> totalList = new ArrayList<>();

        int totalLoopCount = size / batchSize;
        int modSize = size - (totalLoopCount * batchSize);
        Object[] loopParams = new Object[batchSize];
        int beforeBatchSize = batchSize - 1;
        int k = 0;
        int loopCount = 1;
        for (Object param : params) {
            loopParams[k] = param;
            if (k == beforeBatchSize) {
                QueryWrapper<T> cnd2 = cnd.clone();
                cnd2.in(column, loopParams);
                totalList.addAll(list(cnd2));
                k = 0;
                int loopSize;
                if (loopCount < totalLoopCount) {
                    loopSize = batchSize;
                } else {
                    loopSize = modSize;
                }
                loopParams = new Object[loopSize];
                loopCount++;
            } else {
                k++;
            }
        }
        if (k > 0) {
            cnd.in(column, loopParams);
            totalList.addAll(list(cnd));
        }
        return totalList;
    }

    /**
     * 构建 查询page
     *
     * @param pageParam
     * @return
     */
    protected Page buildPage(PageParam pageParam) {
        final Page page = new Page(pageParam.getPage(), pageParam.getPageSize());
        Map<String, Boolean> orderMap = pageParam.getOrders();
        if (orderMap != null && orderMap.size() > 0) {
            List<OrderItem> orders = new ArrayList<>();
            for (String key : orderMap.keySet()) {
                if(orderMap.get(key)){
                    orders.add(OrderItem.asc(key));
                }else{
                    orders.add(OrderItem.desc(key));
                }

            }
            if (!orders.isEmpty()) {
                page.setOrders(orders);
            }
        }
        return page;
    }

    public List<T> getByIds(Collection<Integer> ids) {
        QueryWrapper<T> cnd = new QueryWrapper<>();
        cnd.in("id", ids);
        return list(cnd);
    }

    public List<T> getByIds(String ids) {
        Set<String> idSet = new HashSet<>(Arrays.asList(ids.split(",")));
        QueryWrapper<T> cnd = new QueryWrapper<>();
        cnd.in("id", ids);
        return list(cnd);
    }

    /**
     * 对象转Map
     *
     * @param object
     * @return
     * @throws IllegalAccessException
     */
    public static Map beanToMap(Object object) {
        try {
            Map<String, Object> map = new HashMap<String, Object>();
            Field[] fields = object.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                map.put(field.getName(), field.get(object));
            }
            return map;
        } catch (Exception e) {
            throw new FailException(e);
        }
    }

    public int getMax(String column, QueryWrapper<T> cnd) {
        cnd.select(String.format("IFNULL(max(%s),0) AS max",column));
        Map<String, Object> map = getMap(cnd);
        Object max = map.get("max");
        return max != null ? Integer.parseInt(max.toString()) : 0;
    }
}
