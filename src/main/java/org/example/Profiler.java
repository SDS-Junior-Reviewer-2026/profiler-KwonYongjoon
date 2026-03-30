package org.example;

import java.util.ArrayList;

public class Profiler {
    private SortServiceLib sort;
    ArrayList<Integer> data;
    ArrayList<Integer> sortedData;
    int swapCnt;

    void setData(ArrayList<Integer> input) {
        data = input;
    }

    void setLib(String str) {
        sort = SortFactory.create(str);
    }

    void runLib() {
        sortedData = sort.getSortedArray(data);
        swapCnt = sort.getChangeCnt();
    }

    void showResult() {
        String sortName = sort.getSortName();
        System.out.println(sortName + " 테스트");
        System.out.println("정렬 결과 : " + sortedData);
        System.out.println("swap횟수 : " + swapCnt + "회");
    }
}
