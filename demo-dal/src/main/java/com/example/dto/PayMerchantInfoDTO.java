package com.example.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author shibin.tang
 */

@Setter
@Getter
@ToString
public class PayMerchantInfoDTO {

    private Integer id;

    private String merchantNo;

    private String merchantName;

    private String categoryCode;

    private String categoryName;

    private String publicKey;

    private String privateKey;

    private Integer isEnable;

    private String extendedField;

    private String payCallbackUrl;

    private String refundCallbackUrl;

    private String payScene;

    private String collectionCompany;

    private String monitorEmailAddress;

    /**
     * 支付单模式
     */
    private String payOrderMode;

    /**
     * 蔚来值
     */
    private Boolean enableNioRank;
}
