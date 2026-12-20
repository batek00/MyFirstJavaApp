package lr4;

import java.util.Scanner;
import java.util.Random;

public class Example7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер двумерного массива: ");
        int a = in.nextInt();
        int b = in.nextInt();
        int c = 0;

        int[][] twoDimArray = new int[a][b];

        for (int i = 0; i < a; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < b; j++) {
                    twoDimArray[i][j] = c;
                    c++;
                }
            } else {
                for (int j = b-1; j >= 0; j--) {
                    twoDimArray[i][j] = c;
                    c++;
                }
            }
        }

        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                System.out.print(twoDimArray[i][j] + " ");
            }
            System.out.println();
        }
        in.close();
    }
}