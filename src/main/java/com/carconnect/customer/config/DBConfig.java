package com.carconnect.customer.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;

//@PropertySource(value = { "classpath:application.properties" })
@Configuration
public class DBConfig {
	
	@Value("${spring.datasource.driverClassName}")
	private String driverClass;
	
	@Value("${spring.datasource.url}")
	private String url;
	
	@Value("${spring.datasource.username}")
	private String username;
	
	@Value("${spring.datasource.password}")
	private String password;
	
	@Value("${spring.jpa.hibernate.ddl-auto}")
	private String ddlAuto;
	
	@Value("${spring.jpa.show-sql}")
	private String showSql;
	
	@Value("${spring.jpa.hibernate.dialect}")
	private String dialect;
	
	
	@Bean
	public DataSource getDataSource() {
		
		DriverManagerDataSource dataSource = new DriverManagerDataSource(url, username, password);
		
		dataSource.setDriverClassName(driverClass);
		return dataSource;
		
	}
	
	@Bean(name= "entityManagerFactory")
	public LocalSessionFactoryBean sessionFactory() {
		LocalSessionFactoryBean factory = new LocalSessionFactoryBean();
		factory.setDataSource(getDataSource());
		factory.setHibernateProperties(hibernateProperties());
		factory.setPackagesToScan(new String[] {"com.carconnect.customer.entity"});
		
		return factory;
		
	}
	
	@Bean
	@Autowired
	public HibernateTransactionManager transactionManager(SessionFactory factory) {
		HibernateTransactionManager transManager = new HibernateTransactionManager();
		transManager.setSessionFactory(factory);
		return transManager;
	}
	
	public Properties hibernateProperties() {
		Properties prop = new Properties();
		prop.put("hibernate.dialect", dialect);
		prop.put("hibernate.show_sql", showSql);
		prop.put("hibernate.hbm2ddl.auto", ddlAuto);
		prop.put("hibernate.format_sql", "true");
		
		return prop;
		
	}

}
