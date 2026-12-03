package lr3.Timus.task_2001;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a1 = in.nextInt();
        int b1 = in.nextInt();
        int a2 = in.nextInt();
        int b2 = in.nextInt();
        int a3 = in.nextInt();
        int b3 = in.nextInt();

        int massa2 = b1 - b2;
        int massa1 = a1 - a3;
        System.out.printf("%d %d \n", massa1, massa2);;

        in.close();
    }
}
