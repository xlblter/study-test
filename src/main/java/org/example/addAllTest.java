package org.example;

import java.util.ArrayList;
import java.util.List;

public class addAllTest {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        List<String> newList = new ArrayList<>();
        newList.add("4");
        newList.add("5");
        list.addAll(newList);   // 直接将45加入到了list中
        System.out.println( list);
    }
}
