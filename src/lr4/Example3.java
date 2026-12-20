package lr4;

import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер двумерного массива: ");
        int a = in.nextInt();
        int b = in.nextInt();
        int[][] twoDimArray = new int[a][b];

        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                twoDimArray[i][j] = 2;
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
