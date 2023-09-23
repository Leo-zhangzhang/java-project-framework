package com.example.vo;

import lombok.Data;

import java.util.Date;

@Data
public class PayMerchantInfoVO {

    private String merchantNo;

    private String merchantName;

    private String categoryCode;

    private String categoryName;

    private String publicKey;

    private String privateKey;

    private Integer isEnable;

    private String extendedField;

    private String lastUpdateUser;

    private String createUser;

    private String payCallbackUrl;

    private String refundCallbackUrl;

    private String payScene;

    /**
     *  公司代码
     */
    private String collectionCompany;

    /**
     * 预警邮件
     */
    private String monitorEmailAddress;

    /**
     * 支付单模式
     */
    private String payOrderMode;

    /**
     * 启用蔚来值
     */
    private Boolean enableNioRank;
}
