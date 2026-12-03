package lr3;

import java.util.Scanner;

public class Example5c {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите количество чисел в сумме");
        int numbersInSum = in.nextInt();
        int sum = 0;
        int count = 0;
        int i = 0;


        do {
            if ((i % 5 == 2) || (i % 3 == 1)) {
                System.out.println(i);
                sum = sum + i;
                count++;
                i++;
            } else {
                i++;
            }
        } while (count < numbersInSum);
        System.out.print(sum);
        in.close();
    }
}
