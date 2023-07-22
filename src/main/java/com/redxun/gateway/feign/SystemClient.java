package com.redxun.gateway.feign;

import com.redxun.common.base.entity.JsonResult;
import com.redxun.gateway.SysAppAuthDto;
import com.redxun.gateway.SysAppManagerDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @Description: Feign调用
 * @Author: Elwin ZHANG
 * @Date: 2021/8/23 17:21
 **/
@FeignClient(name = "jpaas-system")
public interface SystemClient {

    /**
     * 通过appId查询授权接口
     * @param appId
     * @return
     */
    @GetMapping("/system/core/sysAppAuth/findListByAppId")
    List<SysAppAuthDto> findListByAppId(@RequestParam(value="appId") String appId);

    /**
     * 通过主键获取授权客户端访问授权信息
     * @param pkId
     * @return
     */
    @GetMapping("/system/core/sysAuthManager/get")
    JsonResult<SysAppManagerDto> get(@RequestParam (value="pkId") String pkId);

}
