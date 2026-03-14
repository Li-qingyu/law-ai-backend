package org.lawpojo.entity;

import javax.validation.constraints.Size;
import javax.validation.constraints.NotNull;

import java.io.Serializable;

import java.util.Date;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* 法律类型表
* @TableName law_type
*/
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class LawType implements Serializable {

    /**
    * 主键ID
    */
    private Integer id;
    /**
    * 类型名称
    */
    private String name;
    /**
    * 类型描述
    */
    private String description;
    /**
    * 创建时间
    */
    private Date createTime;
    /**
    * 更新时间
    */
    private Date updateTime;


}
