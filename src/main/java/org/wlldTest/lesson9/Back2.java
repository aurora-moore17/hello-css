package org.wlldTest.lesson9;

import org.wlld.i.OutBack;
import org.wlld.matrixTools.Matrix;

import java.util.List;

public class Back2 implements OutBack {
    private double out = -1;//概率
    private int id = 0;

    public double getOut() {
        return out;
    }

    public int getId() {
        return id;
    }

    public void clear() {
        out = -1;
        id = 0;
    }

    @Override
    public void getBack(double v, int i, long l) {
        if (v > out) {
            id = i;
            out = v;
        }
    }

    @Override
    public void getSoftMaxBack(long l, List<Double> list) {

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
