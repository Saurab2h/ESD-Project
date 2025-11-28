package com.example.SalaryDistribution;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.SalaryDistribution.Repository")
public class FacultySalaryDistributionApplication {

	public static void main(String[] args) {
		SpringApplication.run(FacultySalaryDistributionApplication.class, args);
	}

}
