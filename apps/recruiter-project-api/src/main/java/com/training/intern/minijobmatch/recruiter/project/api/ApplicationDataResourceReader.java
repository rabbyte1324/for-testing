package com.training.intern.minijobmatch.recruiter.project.api;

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
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.TransactionAwareDataSourceProxy;
import org.springframework.transaction.PlatformTransactionManager;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import com.training.intern.minijobmatch.recruiter.project.api.log.LoggingRepositoryJooqListener;

@Configuration
public class ApplicationDataResourceReader extends SpringBootServletInitializer {
  // datasource: minijobmatch
  @Value("${datasource.driver-class-name}")
  private String datasourceDriverClassName;

  @Value("${datasource.minijobmatch.reader.url}")
  private String datasourceMinijobmatchUrlReader;

  @Value("${datasource.minijobmatch.reader.user}")
  private String datasourceMinijobmatchUserNameReader;

  @Value("${datasource.minijobmatch.reader.pass}")
  private String datasourceMinijobmatchPasswordReader;

  @Value("${datasource.minijobmatch.reader.hikari.maximum-pool-size}")
  private int datasourceMinijobmatchMaximumPoolSize;

  @Value("${datasource.minijobmatch.reader.hikari.minimum-idle}")
  private int datasourceMinijobmatchMinimumIdle;

  @Value("${datasource.minijobmatch.reader.hikari.idle-timeout}")
  private long datasourceMinijobmatchIdleTimeout;

  @Value("${datasource.minijobmatch.reader.hikari.max-lifetime}")
  private long datasourceMinijobmatchMaxLifetime;

  @Value("${datasource.minijobmatch.reader.hikari.connection-timeout}")
  private long datasourceMinijobmatchConnectionTimeout;

  @Bean("hikariDataSourceMinijobmatchReader")
  HikariDataSource dataSourceMinijobmatchReader() {
    HikariConfig config = new HikariConfig();
    config.setDriverClassName(datasourceDriverClassName);
    config.setJdbcUrl(datasourceMinijobmatchUrlReader);
    config.setUsername(datasourceMinijobmatchUserNameReader);
    config.setPassword(datasourceMinijobmatchPasswordReader);
    config.setMaximumPoolSize(datasourceMinijobmatchMaximumPoolSize);
    config.setMinimumIdle(datasourceMinijobmatchMinimumIdle);
    config.setIdleTimeout(datasourceMinijobmatchIdleTimeout);
    config.setMaxLifetime(datasourceMinijobmatchMaxLifetime);
    config.setConnectionTimeout(datasourceMinijobmatchConnectionTimeout);

    return new HikariDataSource(config);
  }

  @Bean("datasourceMinijobmatchTransactionManagerReader")
  DataSourceTransactionManager datasourceMinijobmatchTransactionManagerReader(
      @Qualifier("hikariDataSourceMinijobmatchReader") DataSource dataSource) {
    return new DataSourceTransactionManager(dataSource);
  }

  @Bean("minijobmatchDslContextReader")
  DSLContext dslMinijobmatchContextReader(
      @Qualifier("hikariDataSourceMinijobmatchReader") DataSource dataSource,
      @Qualifier("datasourceMinijobmatchTransactionManagerReader") PlatformTransactionManager platformTransactionManager,
      LoggingRepositoryJooqListener loggingRepositoryJooqListener) {
    return DSL.using(new DefaultConfiguration().set(SQLDialect.MYSQL)
        .set(new DataSourceConnectionProvider(new TransactionAwareDataSourceProxy(dataSource)))
        .set(new SpringTransactionProvider(platformTransactionManager))
        .set(loggingRepositoryJooqListener));
  }
}
