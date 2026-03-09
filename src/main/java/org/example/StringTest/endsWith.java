package org.example.StringTest;

import org.apache.commons.lang3.StringUtils;

public class endsWith {

    public static void main(String[] args) {
        String souceTradeNo = "JY202601090002A";
        System.out.println(StringUtils.endsWith(souceTradeNo, "2A"));
    }
}
