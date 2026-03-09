package org.example;


public class splitTest {
    public static void main(String[] args) {
        String str = "~李**~/tb/~1~~";
        String[] split = str.split("~");
        for (String s : split) {
            System.out.println(s);
        }
    }
}
