package org.example;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

public class EscapeDemo {
    public static void main(String[] args) {
        // 正确的字符串定义：每个"需要用\转义，每个\在Java中需要再用\转义
        // 所以最终是用\\\"表示JSON中的一个"
        String correctJsonString = "{\\\"tid\\\": \\\"111111111111\\\", \\\"oid\\\": \\\"222222222222\\\"}";

        System.out.println("Java字符串中的内容: " + correctJsonString);
        System.out.println("----------------------------------------");

        try {
            // 解析JSON字符串
            JSONObject jsonObject = JSON.parseObject(correctJsonString);

            // 提取字段
            String tid = jsonObject.getString("tid");
            String oid = jsonObject.getString("oid");

            System.out.println("解析成功!");
            System.out.println("tid: " + tid);
            System.out.println("oid: " + oid);
            System.out.println("完整JSON对象: " + jsonObject);
        } catch (Exception e) {
            System.out.println("解析失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
