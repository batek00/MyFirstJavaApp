package lr3;

import java.util.Scanner;
import java.util.Arrays;

public class Example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер массива");
        int size = in.nextInt();
        if (size >= 0) {
            int[] arrayInt = new int [size];
            int i = 0;

            for (int a = 0; i < size; a++) {
                if (a % 5 == 2) {
                    System.out.println(a);
                    arrayInt[i] = a;
                    i++;
                }
            }
            System.out.print(Arrays.toString(arrayInt));
        } else {
            System.out.print("Введено некорректное значение");
        }
        in.close();
    }
}
