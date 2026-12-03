package lr3;

import java.util.Scanner;
import java.util.Arrays;

public class Example3c {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите количество чисел в последовательности");
        int size = in.nextInt();
        if (size < 3) {
            System.out.println("Введите число больше 2");
        } else {
            int[] arrayInt = new int[size];
            arrayInt[0] = 1;
            arrayInt[1] = 1;
            int i = 2;

            do {
                arrayInt[i] = arrayInt[i-1] + arrayInt[i-2];
                i++;
            }
            while (i < arrayInt.length);
            System.out.println(Arrays.toString(arrayInt));
        }
        in.close();
    }
}