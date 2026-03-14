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
* 法律条文表
* @TableName law_article
*/
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class LawArticle implements Serializable {

    /**
    * 主键ID
    */
    private Integer id;
    /**
    * 法律书标题
    */
    private String bookTitle;
    /**
    * 法律条文标题
    */
    private String articleTitle;
    /**
    * 条文内容
    */
    private String content;
    /**
    * 发布日期
    */
    private Date publishDate;
    /**
    * 生效日期
    */
    private Date effectiveDate;
    /**
    * 创建时间
    */
    private Date createTime;
    /**
    * 更新时间
    */
    private Date updateTime;


}
