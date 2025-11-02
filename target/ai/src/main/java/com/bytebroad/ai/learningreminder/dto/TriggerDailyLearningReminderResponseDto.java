
// /*
// @(#) TriggerDailyLearningReminderResponseDto.java
// @author lism(lism@bytebroad.com)
// @version 1.0.0-SNAPSHOT
// @copyright 润建股份有限公司
// @代工厂 000厂
// */
// package com.bytebroad.ai.learningreminder.dto;
// import io.swagger.annotations.ApiModel;
// import io.swagger.annotations.ApiModelProperty;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;
// /**
//  * 触发每日学习提醒返回参数
//  *
//  * @author lism(lism@bytebroad.com)
//  * @version 1.0.0-SNAPSHOT
//  * @copyright 润建股份有限公司
//  * @代工厂 000厂
//  */
// @ApiModel(description = "触发每日学习提醒返回参数")
// @Data
// @Builder
// public class TriggerDailyLearningReminderResponseDto {
// }

/*
@(#) TriggerDailyLearningReminderResponseDto.java
@author lism(lism@bytebroad.com)
@version 1.0.0-SNAPSHOT
@copyright 润建股份有限公司
@代工厂 000厂
*/
package com.bytebroad.ai.learningreminder.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 触发每日学习提醒返回参数
 *
 * @author lism(lism@bytebroad.com)
 * @version 1.0.0-SNAPSHOT
 * @copyright 润建股份有限公司
 * @代工厂 000厂
 */
@ApiModel(description = "触发每日学习提醒返回参数")
@Data
@Builder // 支持 Builder 模式
@NoArgsConstructor // 无参构造（必要）
@AllArgsConstructor // 全参构造（Builder 依赖）
public class TriggerDailyLearningReminderResponseDto {

    @ApiModelProperty(value = "是否成功")
    private boolean success;

    @ApiModelProperty(value = "返回信息")
    private String message;

    @ApiModelProperty(value = "成功发送提醒数量")
    private int sendCount;
}