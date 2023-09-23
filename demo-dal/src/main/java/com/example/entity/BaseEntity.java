package com.example.entity;


import lombok.Data;

import javax.persistence.*;


/**
 * 基础信息
 *
 * @author jung.zhang
 * @since 2016-07-07 10:11
 */
@Data
public class BaseEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Transient
    private Integer page = 1;

    @Transient
    private Integer rows = 10;


}
