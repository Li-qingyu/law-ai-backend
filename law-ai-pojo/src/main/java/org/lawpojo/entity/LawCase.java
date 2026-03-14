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
* 法律案例表
* @TableName law_case
*/
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class LawCase implements Serializable {

    /**
    * 主键ID
    */
    private Integer id;
    /**
    * 案例标题
    */
    private String title;
    /**
    * 法律类型ID（逻辑外键）
    */
    private Integer typeId;
    /**
    * 标签，多个标签用逗号分隔
    */
    private String tags;
    /**
    * 案例内容
    */
    private String content;
    /**
    * 封面图片URL
    */
    private String cover;
    /**
    * 发布时间
    */
    private Date publishTime;
    /**
    * 状态：1-发布，0-下架
    */
    private Integer status;
    /**
    * 创建时间
    */
    private Date createTime;
    /**
    * 更新时间
    */
    private Date updateTime;

}
