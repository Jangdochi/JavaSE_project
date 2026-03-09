package mylab.book.control;

import mylab.book.entity.*;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class StatisticsAnalyzer {

    public void printStatistics(Publication[] publications) {

        System.out.println("\n===== 출판물 통계 분석 =====");

        Map<String,Integer> count = new HashMap<>();
        Map<String,Integer> totalPrice = new HashMap<>();

        for (Publication p : publications) {

            String type = getPublicationType(p);

            count.put(type, count.getOrDefault(type,0)+1);
            totalPrice.put(type, totalPrice.getOrDefault(type,0)+p.getPrice());
        }

        DecimalFormat df = new DecimalFormat("#,###");

        System.out.println("1. 타입별 평균 가격:");

        for (String key : count.keySet()) {

            double avg = (double)totalPrice.get(key)/count.get(key);

            System.out.println(" - " + key + ": " + df.format(avg) + "원");
        }
    }

    private String getPublicationType(Publication pub){

        if(pub instanceof Novel) return "소설";
        if(pub instanceof Magazine) return "잡지";
        if(pub instanceof ReferenceBook) return "참고서";

        return "기타";
    }
}