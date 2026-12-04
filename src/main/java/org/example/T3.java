package org.example;

public class T3 {
    public static void main(String[] args) {
        char[] chars = "ABCDE".toCharArray();
        rank(chars, 0, 0);
    }
    private static void rank(char[] chars, int i, int j) {
        if (j == chars.length - 1) {
            System.out.println(chars);
            return;
        }
        while (j < chars.length) {
            char tmp = chars[i];
            chars[i] = chars[j];
            chars[j] = tmp;
            // TODO 请补全代码
            rank(chars, i + 1, i + 1);

            tmp = chars[i];
            chars[i] = chars[j];
            chars[j] = tmp;
            j++;
        }
    }
}
