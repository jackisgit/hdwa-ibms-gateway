package com.redxun.gateway;

import com.baomidou.mybatisplus.annotation.TableField;
import com.redxun.common.dto.BaseDto;
import lombok.Data;

/**
 * 客户端访问授权对象
 */
@Data
public class SysAppManagerDto extends BaseDto {
    //主键
    private String id;
    //名称
    private String name;
    //过期时间
    private Integer expire=1800;
    //ip或者域名白名单
    private String ipOrDomainWhite;
    //ip或者域名黑名单
    private String ipOrDomainBlack;
}
