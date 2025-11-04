package com.pluaralsight.collection;

import java.util.ArrayList;
import java.util.List;

public class FixedList<T>{
    private List<T> items;
    private int maxSize;


    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>();
    }

    public List<T> getItems() {
        return new ArrayList<>(items);
    }
    public boolean add(T item){
        if (items.size() >= maxSize) {
            return false;
        }
        items.add(item);
        return true;
    }
}
