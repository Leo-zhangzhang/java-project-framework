package com.example.enums;

/**
 * @author NIOPAY
 * @desc rocketMQ Tag
 */
public enum RocketMQSelectorTag {
    /**
     * rocketMq选择器枚举,维护方便使用
     * 支付通知
     */
    NOTIFY_PAY,
    /**
     * 退款通知
     */
    NOTIFY_REFUND,
    /**
     * 退款重试
     */
    RETRY_REFUND;

}
