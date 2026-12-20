package lr4;

import java.util.Scanner;

public class Example2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер высоты треугольника: ");
        int a = in.nextInt();
        int c = 1;

        for (int i = 0; i < a; i++) {
            for (int b = 0; b < c; b++) {
                System.out.print("+");
            }
            System.out.println();
            c++;
        }
        in.close();
    }
}
