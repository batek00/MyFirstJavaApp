package lr4;

import java.util.Scanner;
import java.util.Random;

public class Example5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер двумерного массива: ");
        int a = in.nextInt();
        int b = in.nextInt();
        Random random = new Random();

        int[][] twoDimArray = new int[a][b];

        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                twoDimArray[i][j] = random.nextInt(100);
            }
        }

        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                System.out.print(twoDimArray[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Новый массив:");

        int[][] twoDimArray2 = new int[b][a];

        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                twoDimArray2[j][i] = twoDimArray[i][j];
            }
        }

        for (int i = 0; i < b; i++) {
            for (int j = 0; j < a; j++) {
                System.out.print(twoDimArray2[i][j] + " ");
            }
            System.out.println();
        }
        in.close();
    }
}