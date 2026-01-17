package org.example.containerbox.service;



import org.example.containerbox.entity.Container;
import org.example.containerbox.entity.Goods;
import org.springframework.stereotype.Service;

@Service
public class BagService {



    public double[] calculateLegs(double[][] points) {
        if (points == null || points.length != 2 || points[0].length != 2 || points[1].length != 2) {
            return null; // 输入不合法
        }

        double x1 = points[0][0];
        double y1 = points[0][1];
        double x2 = points[1][0];
        double y2 = points[1][1];

        // 检查两点是否重合（无法确定唯一一条直线）
        if (x1 == x2 && y1 == y2) {
            return null;
        }

        // 计算斜率 (k = (y2 - y1) / (x2 - x1))
        double lineSlope; // 直线斜率
        if (x1 == x2) {
            // 垂直线（斜率无穷大，无法用斜截式表示）
            return null;
        } else {
            lineSlope = (y2 - y1) / (x2 - x1);
        }

        // 计算 y 截距 (b = y1 - k * x1)
        double yIntercept = y1 - lineSlope * x1;  // y轴截距

        // 返回结果数组
        double[] lineParams = new double[2];
        lineParams[0] = lineSlope;
        lineParams[1] = yIntercept;
        return lineParams;
    }

    public double[][] arrangeGoods(Goods goods) {
        double[][] goodsArrangement = new double[6][3];

        // 原始尺寸
        double l = goods.getLength();
        double w = goods.getWidth();
        double d = goods.getDepth();

        // 6种排列组合
        goodsArrangement[0] = new double[]{l, w, d};  // 长、宽、高
        goodsArrangement[1] = new double[]{l, d, w};  // 长、高、宽
        goodsArrangement[2] = new double[]{w, l, d};  // 宽、长、高
        goodsArrangement[3] = new double[]{w, d, l};  // 宽、高、长
        goodsArrangement[4] = new double[]{d, l, w};  // 高、长、宽
        goodsArrangement[5] = new double[]{d, w, l};  // 高、宽、长

        return goodsArrangement;
    }

    public boolean boxInContainer(double[][] goodsArrangement, double[] lineParams,Container container) {
        boolean flag = false;
        double containerMaxLegsWidth = container.getSideWidth2();
        for (int i = 0; i < 6; i++) {
            //比对下长
            if (goodsArrangement[i][0] > container.getBottomLength()) {
              continue;
            }

            //比对侧高
            double x = goodsArrangement[i][0] / 2;
            if (x <= container.getTopLength() / 2) {
                if (goodsArrangement[i][1] > container.getSideWidth2()) {
                   continue;
                }
            } else if (x > container.getBottomLength() / 2) {
               continue;
            } else {
                containerMaxLegsWidth = lineParams[0] * x + lineParams[1];
                if (goodsArrangement[i][1] > containerMaxLegsWidth) {
                    continue;
                }
            }

            if (goodsArrangement[i][2] <= container.getDepth()) {
                flag = true;
                container.setSolution(i);
                return flag;
            }

        }
        return flag;
    }
}
