package lr3;

import java.util.Scanner;

public class Example4c {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите первое целое число");
        int a = in.nextInt();
        System.out.println("Введите второе целое число");
        int b = in.nextInt();

        if (a < b) {
            do {
                System.out.println(a);
                a++;
            }
            while (a < b);
            System.out.print(b);
        } else if (b < a) {
            do {
                System.out.println(b);
                b++;
            }
            while (b < a);
            System.out.print(a);
        } else {
            System.out.print("Числа равны");
        }
        in.close();
    }
}