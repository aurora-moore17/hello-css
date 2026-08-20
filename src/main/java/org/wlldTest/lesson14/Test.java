package org.wlldTest.lesson14;

import org.wlld.matrixTools.Matrix;
import org.wlld.tools.LVQ;
import org.wlld.tools.MatrixBody;

import java.util.Random;

public class Test {
    public static void main(String[] args) throws Exception {
        test();
    }

    public static Matrix getMatrix(double nub) throws Exception {
        Random random = new Random();
        Matrix matrix = new Matrix(1, 4);
        double n = random.nextDouble() / 10 + nub;//[nub,nub+0.1]
        for (int j = 0; j < 4; j++) {
            matrix.setNub(0, j, n);
        }
        return matrix;
    }

    public static void test() throws Exception {
        LVQ lvq = new LVQ(2, 100, 0.01);
        for (int i = 0; i < 50; i++) {//五十组假数据
            MatrixBody matrixBody1 = new MatrixBody();
            matrixBody1.setId(0);
            matrixBody1.setMatrix(getMatrix(-0.1));
            MatrixBody matrixBody2 = new MatrixBody();
            matrixBody2.setId(1);
            matrixBody2.setMatrix(getMatrix(0.1));
            lvq.insertMatrixBody(matrixBody1);lvq.insertMatrixBody(matrixBody1);
            lvq.insertMatrixBody(matrixBody2);
        }
        lvq.start();
        MatrixBody[] model = lvq.getModel();//返回每个簇的均衡坐标
        Matrix matrix1 = getMatrix(-0.1);
        Matrix matrix2 = getMatrix(0.1);
        int type0 = getType(model, matrix1, lvq);
        int type1 = getType(model, matrix2, lvq);
        System.out.println("type0:" + type0 + ",type1:" + type1);
    }

    public static int getType(MatrixBody[] model, Matrix myMatrix, LVQ lvq) throws Exception {
        double minDist = 100;
        int id = -1;
        for (MatrixBody matrixBody : model) {
            Matrix matrix = matrixBody.getMatrix();//每个簇的均衡点坐标
            double dist = lvq.vectorEqual(myMatrix, matrix);
            if (dist < minDist) {
                minDist = dist;
                id = matrixBody.getId();
            }
        }
        return id;
    }
}
