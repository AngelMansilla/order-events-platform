package com.angelmansilla.orderevents;

import com.angelmansilla.orderevents.order.application.port.out.OrderRepositoryPort;
import com.angelmansilla.orderevents.order.domain.model.Order;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootTest
class OrderEventsPlatformApplicationTests {

    @Test
    void contextLoads() {
    }

    @TestConfiguration
    static class TestConfig {
        @Bean
        OrderRepositoryPort orderRepositoryPort() {
            return new OrderRepositoryPort() {
                @Override
                public Order save(Order order) {
                    return order;
                }
            };
        }
    }
}
