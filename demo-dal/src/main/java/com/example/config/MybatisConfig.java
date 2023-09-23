package com.example.config;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.sql.SQLException;

/**
 * @author junxin.fang
 * @date 2020-06-24 14:38:52
 */
@Component
@EnableTransactionManagement
@MapperScan(basePackages = {"com.demo.dal.mapper.admin"}, sqlSessionFactoryRef = "adminSqlSessionFactory")
@EntityScan(basePackages = {"com.demo.dal.entity.admin"})
@Slf4j
@Getter
public class MybatisConfig implements DataSourceConfigValues{

    @Value("${datasource.admin.name}")
    private String name;

    @Value("${datasource.admin.driverClassName}")
    private String driverClassName;

    @Value("${datasource.admin.url}")
    private String url;

    @Value("${datasource.admin.username}")
    private String userName;

    @Value("${datasource.admin.password}")
    private String password;

    @Value("${datasource.admin.maxPoolSize}")
    private int maxPoolSize;

    @Value("${datasource.admin.minPollSize}")
    private int minPoolSize;

    @Value("${datasource.admin.initialPoolSize}")
    private int initialPoolSize;

    @Value("${datasource.admin.maxIdleTime}")
    private int maxIdleTime;

    @Bean(name = "adminDataSource")
    @Primary
    public DataSource dataSource() throws SQLException {
        return getDataSource(this);
    }


    @Bean(name = "adminTransactionManager")
    @Primary
    @DependsOn("adminDataSource")
    public DataSourceTransactionManager transactionManager(@Qualifier("adminDataSource") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }

    @Bean(name = "adminSqlSessionFactory")
    @DependsOn("adminDataSource")
    @Primary
    public SqlSessionFactory adminSqlSessionFactory(@Qualifier("adminDataSource") DataSource dataSource) {
        try {
            return getSqlSessionFactory(dataSource, "classpath*:mapperXML/admin/*.xml");
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    @Bean("adminTransactionManager")
    @DependsOn("adminDataSource")
    public DataSourceTransactionManager mysqlTransactionManager(@Qualifier("adminDataSource") DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }
}
