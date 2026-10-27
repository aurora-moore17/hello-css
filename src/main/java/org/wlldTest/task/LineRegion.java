package org.wlldTest.task;


import org.wlld.matrixTools.Matrix;
import org.wlld.matrixTools.MatrixOperation;

public class LineRegion {// w1*x+w2*y+b*1=index
    private double w1;//x系数
    private double w2;//y系数
    private double b;//平移量
    private Matrix XY;//坐标
    private Matrix E;//序列
    private int index;//下标
    private MatrixOperation matrixOperation = new MatrixOperation();

    public LineRegion(int size) {// XY * (w1,w2,b)= E
        XY = new Matrix(size, 3);
        E = new Matrix(size, 1);
        index = 0;
    }

    public double getIndex(double x, double y) {
        return x * w1 + y * w2 + b;
    }

    public void insertPosition(double x, double y, double e) throws Exception {
        XY.setNub(index, 0, x);
        XY.setNub(index, 1, y);
        XY.setNub(index, 2, 1);
        E.setNub(index, 0, e);
        index++;
    }

    public void start() throws Exception {
        Matrix matrix = matrixOperation.getLinearRegression(XY, E);
        if (matrix.getX() == 1 && matrix.getY() == 1) {//矩阵奇异
            throw new Exception("矩阵奇异!");
        } else {
            w1 = matrix.getNumber(0, 0);
            w2 = matrix.getNumber(1, 0);
            b = matrix.getNumber(2, 0);
        }
    }
}

// cf6fe7
