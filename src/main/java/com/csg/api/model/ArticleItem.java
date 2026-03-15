package com.csg.api.model;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("微信图文消息")
public class ArticleItem {

    @ApiModelProperty("图文消息标题")
    @JSONField(name = "Title")
    private String title;

    @ApiModelProperty("图文消息描述")
    @JSONField(name = "Description")
    private String description;

    @ApiModelProperty("图片链接，支持JPG、PNG格式，较好的效果为大图360*200，小图200*200")
    @JSONField(name = "PicUrl")
    private String picUrl;

    @ApiModelProperty("点击图文消息跳转链接")
    @JSONField(name = "Url")
    private String url;

    public ArticleItem(String title, String description, String picUrl, String url) {
        this.title = title;
        this.description = description;
        this.picUrl = picUrl;
        this.url = url;
    }
}
