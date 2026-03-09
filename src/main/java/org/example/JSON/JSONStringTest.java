package org.example.JSON;
import org.example.pojo.User;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

public class JSONStringTest {
    public static void main(String[] args) {
        String jsonString = "{\"name\":\"John\",\"age\":30,\"city\":\"New York\"}";
        JSONObject jsonObject = (JSONObject) JSONObject.parse(jsonString);
        System.out.println(jsonObject);
        System.out.println(jsonObject.getString("name"));
        System.out.println(jsonObject.getInteger("age"));
        System.out.println("------");
        User user = JSON.parseObject(jsonString, User.class);
        System.out.println(user);
    }


}
