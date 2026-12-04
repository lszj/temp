package org.example;

public class T2 {

    public static void main(String[] args) {
        int rows = 3; // 格子行数
        int cols = 3; // 格子列数
        // 初始数据
        int[][] arr = new int[][]{
                {1, 3, 1},
                {1, 3, 5},
                {4, 2, 1}
        };
        System.out.println(execute(arr, rows - 1, cols - 1));
    }
    private static int execute(int[][] arr, int i, int j) {
        if (i == 0 && j == 0) {
            return arr[0][0];
        }
        if (j == 0) {
            int top = execute(arr, i - 1, j);
            return arr[i][j] + top;
        }
        if (i == 0) {
            int left = execute(arr, i, j - 1);
            return arr[i][j] + left;
        }
        int top = execute(arr, i - 1, j);
        int left = execute(arr, i, j - 1);
        int min = Math.min(top, left);
        // TODO 请填写代码
        return arr[i][j] + min;
    }
}
