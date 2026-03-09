package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Request {
    private String name;
    private String data;

    public Request(String name, String data) {
        this.name = name;
        this.data = data;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Request{" +
                "name='" + name + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
public class computeIfAbsentTest {

    public static void main(String[] args) {
//        按照服务名分组请求
        Map<String, List<Request>> map = new HashMap<>();
        Request request1 = new Request("userService","data1");
        Request request2 = new Request("orderService","data2");
        Request request3 = new Request("payService","data3");
        Request request4 = new Request("userService","data4");
        Request request5 = new Request("orderService","data5");
        Request request6 = new Request("payService","data6");

        //如果map中不存在该key，则创建一个key-value对，并将键值对存入map中，如果存在，则在该key的value数组中加入该value
        map.computeIfAbsent(request1.getName(), v -> new ArrayList<>()).add(request1);
        map.computeIfAbsent(request2.getName(), v -> new ArrayList<>()).add(request2);
        map.computeIfAbsent(request3.getName(), v -> new ArrayList<>()).add(request3);
        map.computeIfAbsent(request4.getName(), v -> new ArrayList<>()).add(request4);
        map.computeIfAbsent(request5.getName(), v -> new ArrayList<>()).add(request5);
        map.computeIfAbsent(request6.getName(), v -> new ArrayList<>()).add(request6);

        for (Map.Entry<String, List<Request> > entry : map.entrySet()){
            System.out.println("服务名："+entry.getKey());
            System.out.println("请求数据："+entry.getValue());
        }

    }
}
