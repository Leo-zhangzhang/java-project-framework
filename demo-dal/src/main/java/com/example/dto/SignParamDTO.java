package com.example.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author NIOPAY
 * @desc
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignParamDTO {

    /**
     * PAY分配的代扣签约场景码
     */
    @JsonProperty("signScene")
    private String signScene;

    @JsonProperty("signSceneType")
    private String signSceneType ;

    @NotNull(message = "下次执行时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonProperty("executeTime")
    private Date executeTime;

    /**
     * 单次扣款最大金额single_amount是周期扣款产品必填，即每次发起扣款时限制的最大金额，单位为分。商户每次发起扣款都不允许大于此金额
     */
    @JsonProperty("singleAmount")
    private BigDecimal singleAmount;

    /**
     * 周期产品名称，会在用户页面展示
     */
    @JsonProperty("withholdBizName")
    private String withholdBizName;

    /**
     * 总次数
     */
    @JsonProperty("totalPayments")
    private Long totalPayments;

}
