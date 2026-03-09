package org.example.account;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class test1 {
    public static void main(String[] args) {
        BigDecimal otherFee = new BigDecimal("0.07");
        BigDecimal localExchangeRate = new BigDecimal("7.09");

        System.out.println( otherFee.multiply(localExchangeRate).setScale(2, RoundingMode.HALF_UP));

        String md5 = "EIpS/7IQyzRrC+H0VJMBJ1XVe0E7KpbWkaWFK2sp0JB4sTKekWUR8wdY3ehx4nYm";
        System.out.println(md5.length());
    }
}
