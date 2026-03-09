package org.example;

public class StringBuilderAndString {
    public static void main(String[] args) {
        String s = "a"+"b"+"c";  // 底层会创建多个临时的String对象，效率低
        System.out.println(s);

        StringBuilder sb = new StringBuilder();
        sb.append("a").append("b").append("c");
        System.out.println(sb.toString());  // 所有操作在同一个StringBuilder对象的缓冲区中完成，仅在最后调用toString()时创建一个String对象，效率高。
    }
}
