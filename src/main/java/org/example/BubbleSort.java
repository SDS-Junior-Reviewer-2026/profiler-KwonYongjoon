package org.example;

import java.util.ArrayList;

public class BubbleSort implements SortServiceLib {
    private int changeCnt = 0;
    private ArrayList<Integer> sortedArr;

    public void bubbleSort(ArrayList<Integer> arr) {
        changeCnt = 0;
        for (int i = 0; i < arr.size() - 1; i++) {
            for (int j = 0; j < arr.size() - 1 - i; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    changeCnt++;
                    int temp = arr.get(j);
                    arr.set(j, arr.get(j + 1));
                    arr.set(j + 1, temp);
                }
            }
        }
        sortedArr = arr;
    }

    @Override
    public String getSortName() {
        return "bubbleSort";
    }

    @Override
    public int getChangeCnt() {
        return changeCnt;
    }

    @Override
    public ArrayList<Integer> getSortedArray(ArrayList<Integer> arr) {
        bubbleSort(arr);
        return sortedArr;
    }
}
