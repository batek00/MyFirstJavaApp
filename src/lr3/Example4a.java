package lr3;

import java.util.Scanner;
import java.util.Arrays;

public class Example4a {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите первое целое число");
        int a = in.nextInt();
        System.out.println("Введите второе целое число");
        int b = in.nextInt();

        if (a < b) {
            while (a < b) {
                System.out.println(a);
                a++;
            }
            System.out.print(b);
        } else if (b < a) {
            while (b < a) {
                System.out.println(b);
                b++;
            }
            System.out.print(a);
        }
        else {
            System.out.print("Числа равны");
        }
        in.close();
    }
}