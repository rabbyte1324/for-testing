package com.training.intern.minijobmatch.jobseeker.project.api;

import javax.sql.DataSource;
import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;
import org.jooq.impl.DataSourceConnectionProvider;
import org.jooq.impl.DefaultConfiguration;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jooq.SpringTransactionProvider;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.TransactionAwareDataSourceProxy;
import org.springframework.transaction.PlatformTransactionManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import com.training.intern.minijobmatch.jobseeker.project.api.log.LoggingRepositoryJooqListener;

@Configuration
public class ApplicationDataResourceWriter extends SpringBootServletInitializer {
  // datasource: minijobmatch
  @Value("${datasource.driver-class-name}")
  private String datasourceDriverClassName;

  @Value("${datasource.minijobmatch.writer.url}")
  private String datasourceMinijobmatchUrlWriter;

  @Value("${datasource.minijobmatch.writer.user}")
  private String datasourceMinijobmatchUserNameWriter;

  @Value("${datasource.minijobmatch.writer.pass}")
  private String datasourceMinijobmatchPasswordWriter;

  @Value("${datasource.minijobmatch.writer.hikari.maximum-pool-size}")
  private int datasourceMinijobmatchMaximumPoolSize;

  @Value("${datasource.minijobmatch.writer.hikari.minimum-idle}")
  private int datasourceMinijobmatchMinimumIdle;

  @Value("${datasource.minijobmatch.writer.hikari.idle-timeout}")
  private long datasourceMinijobmatchIdleTimeout;

  @Value("${datasource.minijobmatch.writer.hikari.max-lifetime}")
  private long datasourceMinijobmatchMaxLifetime;

  @Value("${datasource.minijobmatch.writer.hikari.connection-timeout}")
  private long datasourceMinijobmatchConnectionTimeout;

  @Primary
  @Bean("hikariDataSourceMinijobmatchWriter")
  HikariDataSource dataSourceMinijobmatchWriter() {
    HikariConfig config = new HikariConfig();
    config.setDriverClassName(datasourceDriverClassName);
    config.setJdbcUrl(datasourceMinijobmatchUrlWriter);
    config.setUsername(datasourceMinijobmatchUserNameWriter);
    config.setPassword(datasourceMinijobmatchPasswordWriter);
    config.setMaximumPoolSize(datasourceMinijobmatchMaximumPoolSize);
    config.setMinimumIdle(datasourceMinijobmatchMinimumIdle);
    config.setIdleTimeout(datasourceMinijobmatchIdleTimeout);
    config.setMaxLifetime(datasourceMinijobmatchMaxLifetime);
    config.setConnectionTimeout(datasourceMinijobmatchConnectionTimeout);

    return new HikariDataSource(config);
  }

  @Primary
  @Bean("datasourceMinijobmatchTransactionManagerWriter")
  DataSourceTransactionManager transactionManagerWriter(
      @Qualifier("hikariDataSourceMinijobmatchWriter") DataSource dataSource) {
    DataSourceTransactionManager transactionManager = new DataSourceTransactionManager();
    transactionManager.setDataSource(dataSource);
    return transactionManager;
  }

  @Primary
  @Bean("minijobmatchDslContextWriter")
  DSLContext dslMiniJobmatchContextWriter(
      @Qualifier("hikariDataSourceMinijobmatchWriter") DataSource dataSource,
      @Qualifier("datasourceMinijobmatchTransactionManagerWriter") PlatformTransactionManager platformTransactionManager,
      LoggingRepositoryJooqListener loggingRepositoryJooqListener) {
    return DSL.using(new DefaultConfiguration().set(SQLDialect.MYSQL)
        .set(new DataSourceConnectionProvider(new TransactionAwareDataSourceProxy(dataSource)))
        .set(new SpringTransactionProvider(platformTransactionManager))
        .set(loggingRepositoryJooqListener));
  }
}
