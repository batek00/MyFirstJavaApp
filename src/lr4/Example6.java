package lr4;

import java.util.Scanner;
import java.util.Random;

public class Example6 {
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
        int[][] twoDimArray2 = new int[a-1][b-1];
        int deleted_row = random.nextInt(a);
        int deleted_column = random.nextInt(b);

        System.out.printf("Удаляем %d строку и %d столбец \n", deleted_row, deleted_column);
        System.out.println("Новый массив:");

        for (int i = 0; i < a-1; i++) {
            if (i >= deleted_row) {
                for (int j = 0; j < b-1; j++) {
                    if (j >= deleted_column) {
                        twoDimArray2[i][j] = twoDimArray[i+1][j+1];
                    } else {
                        twoDimArray2[i][j] = twoDimArray[i+1][j];
                    }
                }
            } else {
                for (int j = 0; j < b-1; j++) {
                    if (j >= deleted_column) {
                        twoDimArray2[i][j] = twoDimArray[i][j+1];
                    } else {
                        twoDimArray2[i][j] = twoDimArray[i][j];
                    }
                }
            }

        }

        for (int i = 0; i < a-1; i++) {
            for (int j = 0; j < b-1; j++) {
                System.out.print(twoDimArray2[i][j] + " ");
            }
            System.out.println();
        }
        in.close();
    }
}