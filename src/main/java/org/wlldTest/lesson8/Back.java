package org.wlldTest.lesson8;

import org.wlld.i.OutBack;
import org.wlld.matrixTools.Matrix;

import java.util.List;

public class Back implements OutBack {
    private double v1;
    private double v2;

    public double getV1() {
        return v1;
    }

    public double getV2() {
        return v2;
    }

    @Override
    public void getBack(double v, int i, long l) {
        if (i == 1) {
            v1 = v;
        } else {
            v2 = v;
        }
    }

    @Override
    public void getSoftMaxBack(long l, List<Double> list) {
        System.out.println(list);
    }

    @Override
    public void backWord(String s, long l) {

    }

    @Override
    public void getBackMatrix(Matrix matrix, int id, long l) {

    }

    @Override
    public void getWordVector(int i, double v) {

    }
}
