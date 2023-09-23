package com.example.config;


import com.alibaba.druid.pool.DruidDataSource;
import com.github.pagehelper.PageInterceptor;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.Objects;
import java.util.Properties;

/**
 * @author: zhijie.han
 * @date: 2021/1/22 10:58
 */
public interface DataSourceConfigValues {
    /**
     * get dataSource name
     *
     * @return dataSource name
     */
    String getName();

    /**
     * get dataSource driver class name
     *
     * @return dataSource driver class name
     */
    String getDriverClassName();


    /**
     * get dataSource url
     *
     * @return dataSource url
     */
    String getUrl();

    /**
     * get dataSource user name
     *
     * @return dataSource user name
     */
    String getUserName();

    /**
     * get dataSource password
     *
     * @return dataSource password
     */
    String getPassword();

    /**
     * get druid dataSource max active
     *
     * @return druid dataSource max active
     */
    int getMaxPoolSize();


    /**
     * get druid dataSource min pool size
     *
     * @return druid dataSource min pool size
     */
    int getMinPoolSize();

    /**
     * get druid dataSource init pool size
     *
     * @return druid dataSource init pool size
     */
    int getInitialPoolSize();

    /**
     * get druid dataSource max wait mills
     *
     * @return druid dataSource max wait mills
     */
    int getMaxIdleTime();

    /**
     * method to generate datasource bean
     *
     * @param values datasource params
     * @return datasource instance
     * @throws SQLException fail fast
     */
    default DataSource getDataSource(DataSourceConfigValues values) throws SQLException {
        DruidDataSource druidDataSource = new DruidDataSource();
        druidDataSource.setUsername(values.getUserName());
        druidDataSource.setPassword(values.getPassword());
        druidDataSource.setUrl(values.getUrl());
        druidDataSource.setFilters("stat,wall");
        druidDataSource.setInitialSize(values.getInitialPoolSize());
        druidDataSource.setMinIdle(values.getMinPoolSize());
        druidDataSource.setMaxActive(values.getMaxPoolSize());
        druidDataSource.setMaxWait(values.getMaxIdleTime());
        druidDataSource.setUseGlobalDataSourceStat(true);
        druidDataSource.setDriverClassName(values.getDriverClassName());
        return druidDataSource;
    }

    /**
     * get SqlSessionFactory
     *
     * @param dataSource data source bean
     * @param mapperPath mapper path
     * @return SqlSessionFactory
     * @throws Exception exception
     */
    default SqlSessionFactory getSqlSessionFactory(DataSource dataSource, String mapperPath) throws Exception {
        SqlSessionFactoryBean bean = new SqlSessionFactoryBean();
        bean.setDataSource(dataSource);
        // 分页插件
        Properties properties = new Properties();
        properties.setProperty("supportMethodsArguments", "true");
        properties.setProperty("returnPageInfo", "check");
        properties.setProperty("notEmpty", "false");
        // 添加插件
        Interceptor i = new PageInterceptor();
        i.setProperties(properties);
        bean.setPlugins(new Interceptor[]{i});
        // 指定mapper xml目录
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        bean.setMapperLocations(resolver.getResources(mapperPath));
        Objects.requireNonNull(bean.getObject()).getConfiguration().setMapUnderscoreToCamelCase(true);
        return bean.getObject();
    }
}
