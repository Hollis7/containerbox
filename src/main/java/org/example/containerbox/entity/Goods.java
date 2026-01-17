package org.example.containerbox.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;



@ConfigurationProperties(prefix = "goods")
@Validated
public class Goods {

    private double length;

    private double width;

    private double depth;

    // 标准的getter和setter方法
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getDepth() {
        return depth;
    }

    public void setDepth(double depth) {
        this.depth = depth;
    }

    @Override
    public String toString() {
        return "Goods{" +
                "length=" + length +
                ", width=" + width +
                ", depth=" + depth +
                '}';
    }
}
