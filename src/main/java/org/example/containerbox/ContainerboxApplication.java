package org.example.containerbox;

import org.example.containerbox.entity.Container;
import org.example.containerbox.entity.Goods;
import org.example.containerbox.service.BagService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@EnableConfigurationProperties({Goods.class, Container.class})
public class ContainerboxApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ContainerboxApplication.class, args);

        // 正确方式：从Spring容器中获取Bean
        BagService bagService = context.getBean(BagService.class);
        Goods goods = context.getBean(Goods.class);
        Container container = context.getBean(Container.class);

        //求腰
        double[][] points = new double[2][2];
        points[0][0] = container.getBottomLength() / 2;
        points[0][1] = container.getSideWidth1();
        points[1][0] = container.getTopLength() / 2;
        points[1][1] = container.getSideWidth2();
        double[] lineParams = bagService.calculateLegs(points);

        //6种组合
        double[][] goodsArrangement = bagService.arrangeGoods(goods);

        boolean canPush = bagService.boxInContainer(goodsArrangement, lineParams, container);
        System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        if (canPush) {
            int k = container.getSolution();
            System.out.println("container.bottomLength: " + container.getBottomLength() / 2);
            System.out.println("container.topLength: " + container.getTopLength() / 2);
            System.out.println("goods.length: " + goodsArrangement[k][0] / 2);
            System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            System.out.println("container.depth: " + container.getDepth());
            System.out.println("good.depth: " + goodsArrangement[k][2]);
            System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");

            if (goodsArrangement[k][0] / 2 <= container.getTopLength() / 2) {
                System.out.println("The upper limit is the maximum altitude of the aircraft!!");
                System.out.println("container.width: " + container.getSideWidth2());
                System.out.println("goods.width: " + goodsArrangement[k][1]);
            } else {
                System.out.println("The upper limit is the maximum height of the side of " +
                        "the isosceles trapezoid of the aircraft!!");
                System.out.println("y = " + lineParams[0] + "x + " + lineParams[1]);
                double containerWidth = lineParams[0] * goodsArrangement[k][0] / 2 + lineParams[1];
                System.out.println("container.width: " + containerWidth);
                System.out.println("goods.width: " + goodsArrangement[k][1]);
            }
            System.out.println("-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        } else {
            System.out.println("goods can't push！！！");
        }

    }

}
