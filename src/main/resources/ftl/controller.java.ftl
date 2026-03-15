package ${package.Controller};


import ${package.Entity}.${entity};
import ${package.Service}.${table.serviceName};
import com.csg.api.support.base.BaseController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
<#if swagger>
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
</#if>
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* <p>
*  ${entity}控制器
* </p>
*
* @author ${author}
* @since ${date}
*/
@RequestMapping("/${table.entityPath}" )
<#if swagger>
@Api(tags = "${table.controllerName}", description = "${entity}控制器")
</#if>
<#if restControllerStyle>
@RestController
<#else>
@Controller
</#if>
public class ${table.controllerName} extends BaseController<${table.serviceName}, ${entity}, Integer> {


    <#if swagger>
	@ApiOperation(value = "新增")
    </#if>
	@PostMapping(value = "/add")
	public RespData<${entity}> add(@Validated ${entity} bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    <#if swagger>
    @ApiOperation(value = "删除")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    </#if>
    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }


    <#if swagger>
    @ApiOperation(value = "修改")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    </#if>
    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id,  ${entity} bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }


    <#if swagger>
    @ApiOperation(value = "获取详情")
    @ApiImplicitParam(paramType = "query", name = "id", value = "标识", required = true)
    </#if>
    @GetMapping(value = "/get")
    public RespData<${entity}> get(@RequestParam Integer id) {
        return RespData.success(service.getById(id));
    }

    <#if swagger>
    @ApiOperation(value = "获取列表")
    </#if>
    @GetMapping("/list")
    public RespData<List<${entity}>> list(){
        return RespData.success(service.list());
    }

    <#if swagger>
    @ApiOperation(value = "分页查询")
    </#if>
    @GetMapping("/selectPage")
    public RespData<PageData<${entity}>> selectPage(PageParam param){
        return RespData.success(service.selectPage(param));
    }
}
