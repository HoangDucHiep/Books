package com.example.configuration.configuration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.SQLException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest
class ConfigurationApplicationTests {

	@Autowired
	private javax.sql.DataSource dataSource;

	@Test
	void contextLoads() {
	}


	@Test
	public void givenDatasourceAvailableWhenAccessDetailsThenExpectDetails()
			throws SQLException {
		assertThat(dataSource.getClass().getName()).isEqualTo("com.zaxxer.hikari.HikariDataSource");
				assertThat(dataSource.getConnection().getMetaData().getDatabaseProductName()).isEqualTo("H2");
	}

}
