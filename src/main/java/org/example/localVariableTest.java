package org.example;

import org.example.pojo.User;

public class localVariableTest {
    public static void main(String[] args) {
        int count = 0;
        add(count);
        System.out.println(count);

        User user = new User();
        user.setCount(0);
        add(user);
        System.out.println(user.getCount());
    }

    public static void add(int a) {
        a= a+1;
    }
    public static void add(User user) {
        user.setCount(user.getCount()+1);
    }
}
