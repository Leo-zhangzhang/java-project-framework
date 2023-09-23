package com.example.dto;

import lombok.Data;

import java.util.List;

@Data
public class PayConfigDTO {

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

    private Boolean enableNioRank;

}
