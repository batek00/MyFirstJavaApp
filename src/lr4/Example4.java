package lr4;

import java.util.Scanner;

public class Example4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер высоты треугольника: ");
        int a = in.nextInt();
        int b = a;

        int[][] twoDimArray = new int[a][b];

        for (int i = 0; i < a; i++) {
            for (int j = 0; j <= i; j++) {
                twoDimArray[i][j] = 1;
            }
        }

        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                System.out.print(twoDimArray[i][j]);
            }
            System.out.println();
        }
        in.close();
    }
}
