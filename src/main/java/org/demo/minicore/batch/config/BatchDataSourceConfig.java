
package org.demo.minicore.batch.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.batch.autoconfigure.BatchTransactionManager;
import org.springframework.boot.batch.jdbc.autoconfigure.BatchDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jdbc.support.JdbcTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import java.sql.Connection;

@Configuration
public class BatchDataSourceConfig {

    @Bean(name = "batchDataSource", defaultCandidate = false)
    @BatchDataSource
    public DataSource batchDataSource() {

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();

        dataSource.setDriverClassName("org.h2.Driver");

        dataSource.setUrl(
                "jdbc:h2:mem:batchdb"
        );

        dataSource.setUsername("sa");
        dataSource.setPassword("");

        return dataSource;
    }
    @Bean
    public ApplicationRunner testBatchDataSource(
            @Qualifier("batchDataSource") DataSource dataSource) {

        return args -> {
            try (Connection connection = dataSource.getConnection()) {
                System.out.println("H2 Batch DB connected: "
                        + connection.getMetaData().getURL());
            }
        };
    }
    @Bean(name = "batchTransactionManager", defaultCandidate = false)
    @BatchTransactionManager
    public PlatformTransactionManager batchTransactionManager(
            @Qualifier("batchDataSource") DataSource dataSource) {

        return new JdbcTransactionManager(dataSource);
    }
}
