package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Profiler profiler = new Profiler();
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5, 2, 4, 1, 3, 9, 11, 12, 4, 1, 9, 9, 1, 1, 3));
        UI ui = new UI(profiler, input);
        ui.showUI();
    }
}