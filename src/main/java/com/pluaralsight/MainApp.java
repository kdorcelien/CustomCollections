package com.pluaralsight;

import com.pluaralsight.collection.FixedList;

import java.time.LocalDate;

public class MainApp {
    public static void main(String[] args) {
        FixedList<Integer> numbers = new FixedList<>(3);
        numbers.add(10);
        numbers.add(3);
        numbers.add(92);
        numbers.add(43);// this line should fail
        numbers.add(77);
        System.out.println(numbers.getItems());
        FixedList<LocalDate> dates = new FixedList<>(2);
        dates.add(LocalDate.now());
        dates.add(LocalDate.now());
//       dates.add(15); // this line should fail
    }
}
