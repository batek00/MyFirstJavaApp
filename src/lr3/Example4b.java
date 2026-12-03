package lr3;

import java.util.Scanner;
import java.util.Arrays;

public class Example4b {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите первое целое число");
        int a = in.nextInt();
        System.out.println("Введите второе целое число");
        int b = in.nextInt();

        if (a < b) {
            for (; a < b; a++) {
                System.out.println(a);
            }
            System.out.print(b);
        } else if (b < a) {
            for (; b < a; b++) {
                System.out.println(b);
            }
            System.out.print(a);
        } else {
            System.out.print("Числа равны");
        }
        in.close();
    }
}