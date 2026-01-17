package org.example.containerbox;

import org.example.containerbox.entity.Container;
import org.example.containerbox.entity.Goods;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnableConfigurationProperties({Goods.class, Container.class}) // 显式启用
class ContainerboxApplicationTests {
    @Autowired
    private Container container;
    @Autowired
    private Goods goods;

    @Test
    void contextLoads() {
        System.out.println(container.toString());
        System.out.println(goods.toString());
    }

}
