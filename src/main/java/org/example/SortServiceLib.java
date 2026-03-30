package org.example;

import java.util.ArrayList;

public interface SortServiceLib {
    String getSortName();
    int getChangeCnt();
    ArrayList<Integer> getSortedArray(ArrayList<Integer> arr);
}
