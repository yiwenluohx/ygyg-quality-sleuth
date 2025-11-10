package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.core.domain.model.bo.TemplateDetailBo;
import io.swagger.annotations.ApiModel;

import java.io.Serializable;

/**
 * 质检方案创建时获取模板详情
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/29 下午4:36
 * @menu 质检方案创建时获取模板详情
 */
@ApiModel(value = "质检方案创建时获取模板详情")
public class PlanTemplateInfoVo extends TemplateDetailBo implements Serializable {
}
