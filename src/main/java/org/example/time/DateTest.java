package org.example.time;

import java.util.Date;

public class DateTest {
    public static void main(String[] args) {
        Long outgoingtime1 = 1761113319147L;
        Long outgoingtime2 = 1761113319134L;
        Date date1 = new Date(outgoingtime1);
        Date date2 = new Date(outgoingtime2);
        System.out.println(date1);
        System.out.println(date2);
        
    }
}
