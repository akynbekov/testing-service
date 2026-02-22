package com.itm.space.testingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class TestingServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(TestingServiceApplication.class, args);
  }
}