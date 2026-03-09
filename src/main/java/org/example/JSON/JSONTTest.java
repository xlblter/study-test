package org.example.JSON;

import org.example.pojo.TGenerics.ResponseTest;
import org.example.pojo.User;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

public class JSONTTest {
    public static void main(String[] args) {
        JSONObject jsonObject = new JSONObject();
        String jsonString ="{\"code\":\"200\",\"message\":\"请求成功\",\"data\":{\"name\":\"hhq\",\"age\":21,\"city\":\"杭州\"}}";
        ResponseTest<User> responseTest = JSON.parseObject(jsonString, ResponseTest.class);
        System.out.println(responseTest);
    }
}
