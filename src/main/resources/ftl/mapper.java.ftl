package ${package.Mapper};


import ${package.Entity}.${entity};
import com.csg.api.support.base.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ${table.mapperName} extends IBaseMapper<${entity}>{

}
