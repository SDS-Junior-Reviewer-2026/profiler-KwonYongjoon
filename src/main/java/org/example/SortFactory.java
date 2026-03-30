package org.example;

public class SortFactory {
    final static String BUBBLESORT ="BubbleSort";
    final static String SELECTIONSORT = "SelectionSort";

    static SortServiceLib create(String type) {
        if (type.equals(BUBBLESORT)) { return new BubbleSort(); }
        else if (type.equals(SELECTIONSORT)) { return new SelectionSort(); }
        else { return null; }
    }
}
