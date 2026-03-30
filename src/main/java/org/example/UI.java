package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class UI {
    private Profiler profiler;
    private ArrayList<Integer> initArray;
    public UI(Profiler profiler, ArrayList<Integer> input) {
        this.profiler = profiler;
        this.initArray = input;
    }

    // UI 창을 세팅하고 띄우는 메서드
    public void showUI() {
        JFrame frame = new JFrame();
        frame.setSize(350, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        // 콤보박스 세팅
        String[] sortOptions = {
                "Library 선택",
                "SelectionSort",
                "BubbleSort",
        };
        JComboBox<String> comboBox = new JComboBox<>(sortOptions);
        comboBox.setBackground(Color.WHITE);
        comboBox.setFont(new Font("맑은 고딕", Font.PLAIN, 15));
        comboBox.addActionListener(e -> {
            String selectedLib = (String) comboBox.getSelectedItem();

            if ("Library 선택".equals(selectedLib)) {
                System.out.println("알고리즘을 선택해주세요.");
                return;
            }
            ArrayList<Integer> array = (ArrayList<Integer>) initArray.clone();
            profiler.setData(array);
            profiler.setLib(selectedLib);
            profiler.runLib();
            profiler.showResult();
            System.out.println("================================");
        });

        frame.add(comboBox);
        frame.setVisible(true);
    }
}