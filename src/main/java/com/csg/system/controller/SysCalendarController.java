package com.csg.system.controller;


import com.csg.system.entity.SysCalendar;
import com.csg.system.service.SysCalendarService;
import com.csg.api.support.base.BaseController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.csg.api.response.RespData;
import com.csg.api.support.model.PageData;
import com.csg.api.support.model.PageParam;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* <p>
*  SysCalendar控制器
* </p>
*
* @author zzz
* @since 2026-03-17
*/
@RequestMapping("/sysCalendar" )
@RestController
public class SysCalendarController extends BaseController<SysCalendarService, SysCalendar, Integer> {


	@PostMapping(value = "/add")
	public RespData<SysCalendar> add(@Validated SysCalendar bean) {
        service.add(bean);
        return RespData.success(bean);
    }

    @PostMapping(value = "/del")
    public RespData<Boolean> del(@RequestParam Integer id) {
        return RespData.success(service.del(id));
    }


    @PostMapping(value = "/modify")
    public RespData<Boolean> modify(@RequestParam Integer id,  SysCalendar bean, HttpServletRequest request) {
        return RespData.success(service.modify(id, bean, getParamNameSet(request)));
    }


    @GetMapping(value = "/get")
    public RespData<SysCalendar> get(@RequestParam Integer id) {
        return RespData.success(service.getById(id));
    }

    @GetMapping("/list")
    public RespData<List<SysCalendar>> list(){
        return RespData.success(service.list());
    }

    @GetMapping("/selectPage")
    public RespData<PageData<SysCalendar>> selectPage(PageParam param){
        return RespData.success(service.selectPage(param));
    }
}
