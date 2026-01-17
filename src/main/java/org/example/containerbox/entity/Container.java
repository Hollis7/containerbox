package org.example.containerbox.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;


@ConfigurationProperties(prefix = "container")
@Validated
public class Container {
    int solution;//可行方案序号

    double topLength;  // 上长
    double bottomLength;  // 下长
    double sideWidth1;   // 侧宽1
    double sideWidth2;   // 侧宽2

    double depth;  // 深度

    public Container() {
    }

    public int getSolution() {
        return solution;
    }

    public void setSolution(int solution) {
        this.solution = solution;
    }

    public double getTopLength() {
        return topLength;
    }

    public void setTopLength(double topLength) {
        this.topLength = topLength;
    }

    public double getBottomLength() {
        return bottomLength;
    }

    public void setBottomLength(double bottomLength) {
        this.bottomLength = bottomLength;
    }

    public double getSideWidth1() {
        return sideWidth1;
    }

    public void setSideWidth1(double sideWidth1) {
        this.sideWidth1 = sideWidth1;
    }

    public double getSideWidth2() {
        return sideWidth2;
    }

    public void setSideWidth2(double sideWidth2) {
        this.sideWidth2 = sideWidth2;
    }

    public double getDepth() {
        return depth;
    }

    public void setDepth(double depth) {
        this.depth = depth;
    }

    @Override
    public String toString() {
        return "Container{" +
                "solution=" + solution +
                ", topLength=" + topLength +
                ", bottomLength=" + bottomLength +
                ", sideWidth1=" + sideWidth1 +
                ", sideWidth2=" + sideWidth2 +
                ", depth=" + depth +
                '}';
    }
}
