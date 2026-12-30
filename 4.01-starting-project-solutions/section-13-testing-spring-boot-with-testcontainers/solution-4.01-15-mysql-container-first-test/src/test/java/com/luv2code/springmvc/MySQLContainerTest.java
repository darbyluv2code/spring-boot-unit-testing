package com.luv2code.springmvc;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
public class MySQLContainerTest {

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    public void databaseIsMySQL() {

        String version = jdbc.queryForObject("select version()", String.class);

        System.out.println("MySQL version: " + version);

        assertTrue(version.startsWith("9.7"), "Tests should run on MySQL 9.7");
    }
}
