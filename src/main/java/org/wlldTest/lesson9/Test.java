package org.wlldTest.lesson9;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.wlld.config.RZ;
import org.wlld.function.Tanh;
import org.wlld.nerveCenter.ModelParameter;
import org.wlld.nerveCenter.NerveManager;
import org.wlld.nerveEntity.SensoryNerve;
import org.wlldTest.lesson8.Back;
import org.wlldTest.lesson8.Model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Test {
    public static NerveManager nerveManager;

    public static void init() throws Exception {
        nerveManager = new NerveManager(2, 3, 2,
                1, new Tanh(), 0.05, RZ.NOT_RZ, 0,0);
        nerveManager.init(true, true, true);
        ModelParameter modelParameter = JSONObject.parseObject(MyModel.MyModel, ModelParameter.class);
        nerveManager.insertDnnModel(modelParameter);
    }

    public static void main(String[] args) throws Exception {
        init();
        //study();
        test();
    }

    public static void test() throws Exception {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            Back2 back = new Back2();
            System.out.println("=======================");
            double x1 = random.nextDouble() * 0.1;
            double y1 = random.nextDouble() * 0.1 + 0.1;
            double x2 = x1 + 0.5;
            double y2 = y1 + 0.5;
            double[] parameter1 = new double[]{x1, y1};
            double[] parameter2 = new double[]{x2, y2};
            insertParameter(parameter1, false, null, back);
            int id = back.getId();
            double value = back.getOut();
            System.out.println("第一组数据数据分类id为:" + id + ",概率为:" + value);
            back.clear();
            insertParameter(parameter2, false, null, back);
            id = back.getId();
            value = back.getOut();
            System.out.println("第二组数据数据分类id为:" + id + ",概率为:" + value);
        }
    }

    public static void study() throws Exception {
        Random random = new Random();
        Map<Integer, Double> E1 = new HashMap<>();//第一组数据期望
        Map<Integer, Double> E2 = new HashMap<>();//第二组数据期望
        E1.put(1, 1D);
        E2.put(2, 1D);
        for (int i = 0; i < 200; i++) {
            System.out.println("======================");
            double x1 = random.nextDouble() * 0.1;
            double y1 = random.nextDouble() * 0.1 + 0.1;
            double x2 = x1 + 0.5;
            double y2 = y1 + 0.5;
            double[] parameter1 = new double[]{x1, y1};
            double[] parameter2 = new double[]{x2, y2};
            insertParameter(parameter1, true, E1, null);
            insertParameter(parameter2, true, E2, null);
        }
        ModelParameter modelParameter = nerveManager.getDnnModel();
        String model = JSON.toJSONString(modelParameter);
        System.out.println(model);
    }

    public static void insertParameter(double[] parameter, boolean isStudy, Map<Integer, Double> E
            , Back2 back) throws Exception {
        List<SensoryNerve> sensoryNerves = nerveManager.getSensoryNerves();
        for (int i = 0; i < sensoryNerves.size(); i++) {
            sensoryNerves.get(i).postMessage(1, parameter[i], isStudy, E, back);
        }
    }
}
