package org.wlldTest.test;


import org.wlld.entity.KeyWordForSentence;
import org.wlld.matrixTools.Matrix;
import org.wlld.naturalLanguage.languageCreator.CatchKeyWord;
import org.wlld.tools.Frequency;
import org.wlldTest.MySql.Sql;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Test extends Frequency {
    public static List<CatchKeyWord> catchKeyWordList = new ArrayList<>();

    public static void init() {
        for (int i = 0; i < 3; i++) {
            CatchKeyWord catchKeyWord = new CatchKeyWord();
            catchKeyWord.setProTh(-10);
            catchKeyWordList.add(catchKeyWord);
        }
    }

    public static void main(String[] args) throws Exception {

        init();
        Msg msg = data("我想九点半点从烟台出发去往齐齐哈尔");
        System.out.println("出发时间:" + msg.getTime() + "；出发地点：" + msg.getStart() + "；目的地：" + msg.getEnd());

    }

    public static Msg data(String a) throws Exception {
        List<KeyWordForSentence> keyWordTimes = new ArrayList<>();
        List<KeyWordForSentence> starts = new ArrayList<>();
        List<KeyWordForSentence> ends = new ArrayList<>();
        List<MyWord> myWords = Sql.sql().getSql().selectList("selectMyWord");
        for (MyWord myWord : myWords) {
            KeyWordForSentence time = new KeyWordForSentence();
            KeyWordForSentence start = new KeyWordForSentence();
            KeyWordForSentence end = new KeyWordForSentence();
            time.setSentence(myWord.getSentence());
            time.setKeyWord(myWord.getStartTime());
            start.setSentence(myWord.getSentence());
            start.setKeyWord(myWord.getStart());
            end.setSentence(myWord.getSentence());
            end.setKeyWord(myWord.getEnd());
            keyWordTimes.add(time);
            starts.add(start);
            ends.add(end);
        }
        catchKeyWordList.get(0).study(keyWordTimes);
        catchKeyWordList.get(1).study(starts);
        catchKeyWordList.get(2).study(ends);
        Set<String> time = catchKeyWordList.get(0).getKeyWord(a);
        Set<String> start = catchKeyWordList.get(1).getKeyWord(a);
        Set<String> end = catchKeyWordList.get(2).getKeyWord(a);
        Msg msg = new Msg();
        msg.setTime(new ArrayList<>(time).get(0));
        msg.setStart(new ArrayList<>(start).get(0));
        msg.setEnd(new ArrayList<>(end).get(0));
        return msg;
    }
}
