package ${package.Service};


import ${package.Entity}.${entity};
import ${package.Mapper}.${table.mapperName};
import com.csg.api.support.base.BaseService;
import org.springframework.stereotype.Service;

@Service
public class ${table.serviceName} extends BaseService<${table.mapperName}, ${entity}, Integer>{

}
