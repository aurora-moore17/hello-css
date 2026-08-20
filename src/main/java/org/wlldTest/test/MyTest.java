package org.wlldTest.test;

import org.wlld.matrixTools.Matrix;
import org.wlld.matrixTools.MatrixOperation;
import org.wlld.tools.Frequency;

import java.util.Arrays;

public class MyTest extends Frequency {
    public static Matrix power;
    public static double study = 0.01;
    public static MatrixOperation matrixOperation;
    public void toGo() throws Exception {
        Matrix data = new Matrix(1, 4, "[2,10,5,10]#");
        Matrix E = new Matrix(1, 4, "[0.5,-0.5,0.5,-0.5]#");
        Matrix b = new Matrix(1, 4, "[0.3,0.2,0.5,0.1]#");
        power = new Matrix(4, 4);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                power.setNub(i, j, 0.5);
            }
        }
        g(data, E, b);
    }

    public void g(Matrix data, Matrix E, Matrix b) throws Exception {
        for (int i = 0; i < 200; i++) {
            Matrix myData = ok(data);
            Matrix want = matrixOperation.add(matrixOperation.mulMatrix(myData, power), b);
            Matrix sub = matrixOperation.sub(E, want);
            System.out.println("误差数据:" + sub.getString());
            matrixOperation.mathMul(sub, study);
            b = matrixOperation.add(sub, b);
            Matrix subMatrix = back(sub, myData);
            data = matrixOperation.add(data, subMatrix);
        }
    }

    public Matrix back(Matrix errorMatrix, Matrix myData) throws Exception {
        Matrix subPower = matrixOperation.matrixMulPd(errorMatrix, myData, power, false);
        Matrix sub = matrixOperation.matrixMulPd(errorMatrix, myData, power, true);
        power = matrixOperation.add(subPower, power);
        double n = Math.sqrt(sub.getY());
        double nt = -n / (n - 1);
        Matrix subMatrix = new Matrix(1, sub.getY());
        for (int i = 0; i < sub.getY(); i++) {
            double subValue = sub.getNumber(0, i);
            double value = subValue * n * study + subMatrix.getNumber(0, i);
            subMatrix.setNub(0, i, value);
            for (int j = 0; j < sub.getY(); j++) {
                if (i != j) {
                    double otherValue = subValue * nt * study + subMatrix.getNumber(0, j);
                    subMatrix.setNub(0, j, otherValue);
                }
            }
        }
        return subMatrix;
    }

    private double getSdByMatrix(Matrix m, double avg, double e) throws Exception {
        double var = 0;
        double size = m.getX() * m.getY();
        for (int i = 0; i < m.getX(); i++) {
            for (int j = 0; j < m.getY(); j++) {
                var = var + Math.pow(m.getNumber(i, j) - avg, 2);
            }
        }
        return Math.sqrt(var / size + e);
    }

    public Matrix ok(Matrix data) throws Exception {
        Matrix result = new Matrix(1, data.getY());
        double avg = data.getAVG();//平均值
        double sd = getSdByMatrix(data, avg, 0.00001);//标准差
        //System.out.println("平均值:" + avg + ",标准差:" + sd);
        for (int i = 0; i < data.getY(); i++) {
            double value = (data.getNumber(0, i) - avg) / sd;
            result.setNub(0, i, value);
        }
        return result;
    }
}
