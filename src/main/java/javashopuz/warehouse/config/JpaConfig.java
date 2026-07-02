package javashopuz.warehouse.config;

import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.SharedEntityManagerCreator;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Objects;


@Slf4j
@Configuration
@EnableJpaRepositories(
        basePackages = {"javashopuz.warehouse"},
        entityManagerFactoryRef = "entityManagerFactory",
        transactionManagerRef = "transactionManager"
)
public class JpaConfig {
    private final Environment env;

    public JpaConfig(Environment env) {
        this.env = env;
    }

    @Primary
    @Bean({"warehouseDataSource", "dataSource"})
    public DataSource warehouseDataSource() {
        log.info("Pfm DB-url: " );
        String propertyPrefix = "services.warehouse";
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUrl(env.getProperty(propertyPrefix + ".datasource.url"));
        log.info("Pfm DB-url: " + dataSource.getUrl());
        dataSource.setUsername(env.getProperty(propertyPrefix + ".datasource.username"));
        dataSource.setPassword(env.getProperty(propertyPrefix + ".datasource.password"));
        dataSource.setDriverClassName(Objects.requireNonNull(env.getProperty(propertyPrefix + ".datasource.driver-class-name")));

        return dataSource;
    }

    @Primary
    @Bean ({"warehouseEntityManagerFactory", "entityManagerFactory"})
    public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean(@Qualifier("warehouseDataSource") DataSource dataSource) {
        String propertyPrefix = "services.warehouse";
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);
        em.setPackagesToScan( "javashopuz.warehouse.**.*" );
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        HashMap<String, Object> props = new HashMap<>();
        props.put("hibernate.dialect", env.getProperty(propertyPrefix + ".jpa.database-platform"));
        var showSql = env.getProperty(propertyPrefix + ".jpa.show-sql");
        if(showSql != null) {
            props.put("hibernate.show_sql", showSql);
        }
        var lazyLoad = env.getProperty(propertyPrefix + ".jpa.enable_lazy_load_no_trans");
        if(lazyLoad != null) {
            props.put("hibernate.enable_lazy_load_no_trans", lazyLoad);
        }
        em.setJpaPropertyMap(props);
        return em;
    }

    @Primary
    @Bean ({"warehouseEntityManager", "entityManager"})
    public EntityManager warehouseEntityManager(
            @Qualifier("warehouseEntityManagerFactory")
            LocalContainerEntityManagerFactoryBean entityManagerFactoryBean
    ) {
        return SharedEntityManagerCreator.createSharedEntityManager(entityManagerFactoryBean.getObject());
    }

    @Primary
    @Bean({"warehouseTransactionManager", "transactionManager"})
    public PlatformTransactionManager warehouseTransactionManager(
            @Qualifier("warehouseEntityManagerFactory")
            LocalContainerEntityManagerFactoryBean entityManagerFactoryBean
    ) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactoryBean.getObject());
        return transactionManager;
    }
}
