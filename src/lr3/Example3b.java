package lr3;

import java.util.Scanner;
import java.util.Arrays;

public class Example3b {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите количество чисел в последовательности");
        int size = in.nextInt();
        if (size < 2) {
            System.out.println("Введите число больше 1");
        } else {
            int[] arrayInt = new int[size];
            arrayInt[0] = 1;
            arrayInt[1] = 1;
            int i = 2;
            while (i < arrayInt.length) {
                arrayInt[i] = arrayInt[i-1] + arrayInt[i-2];
                i++;
            }
            System.out.println(Arrays.toString(arrayInt));
        }
        in.close();
    }
}