package org.wlldTest.lesson10;


import org.wlld.entity.ThreeChannelMatrix;
import org.wlld.matrixTools.Matrix;
import org.wlld.tools.MeanClustering;
import org.wlld.tools.Picture;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) throws Exception {
        test();
    }

    public static void test() throws Exception {
        Picture picture = new Picture();
        ThreeChannelMatrix a = picture.getThreeMatrix("D:\\lesson/a.png");
        ThreeChannelMatrix b = picture.getThreeMatrix("D:\\lesson/b.png");
        ThreeChannelMatrix c = picture.getThreeMatrix("D:\\lesson/c.png");
        ThreeChannelMatrix d = picture.getThreeMatrix("D:\\lesson/d.png");
        double[] af = mean(a);
        double[] bf = mean(b);
        double[] cf = mean(c);
        double[] df = mean(d);
        System.out.println("a:" + Arrays.toString(af));
        System.out.println("b:" + Arrays.toString(bf));
        System.out.println("c:" + Arrays.toString(cf));
        System.out.println("d:" + Arrays.toString(df));

    }

    public static double[] mean(ThreeChannelMatrix t) throws Exception {
        MeanClustering meanClustering = new MeanClustering(3, 50);
        int x = t.getX();
        int y = t.getY();
        Matrix matrixR = t.getMatrixR();
        Matrix matrixG = t.getMatrixG();
        Matrix matrixB = t.getMatrixB();
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                double[] color = new double[]{matrixR.getNumber(i, j), matrixG.getNumber(i, j), matrixB.getNumber(i, j)};
                meanClustering.setFeature(color);
            }
        }
        meanClustering.start();
        return meanClustering.getResultByNorm();
    }


}
