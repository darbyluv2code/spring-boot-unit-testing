package com.luv2code.springmvc;

import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

@TestPropertySource("/application-mysql-test.properties")
@Import(TestcontainersConfiguration.class)
public class StudentAndGradeServiceMySQLTest extends StudentAndGradeServiceTest {
}
