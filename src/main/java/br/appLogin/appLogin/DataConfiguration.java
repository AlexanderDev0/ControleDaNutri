package br.appLogin.appLogin;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

public class DataConfiguration {

    public DataSource dataSource(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/applogin?useTimezone=true&serverTimezone=UTC");
        dataSource.setUsername("Alexander");
        dataSource.setPassword("admin");
        return dataSource;
    }



}
