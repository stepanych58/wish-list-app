package ru.otus.msa.delivery;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Clock;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class WishListApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoadsAndClockBeanIsPresent() {
        assertThat(context.getBean(Clock.class)).isNotNull();
    }
}
