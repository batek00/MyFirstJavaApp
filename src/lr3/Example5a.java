package lr3;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Example5a {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите количество чисел в сумме");
        int numbersInSum = in.nextInt();

        List<Integer> list = new ArrayList<>();

        for (int i = 0; list.size() < numbersInSum; i++) {
            if (((i % 5 == 2) || (i % 3 == 1))) {
                System.out.println(i);
                list.add(i);
            } else {
                continue;
            }
        }

        System.out.println(list);
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            sum = sum + list.get(i);
        }
        System.out.print(sum);
        in.close();
    }
}
