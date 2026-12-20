package lr4.timus;

import java.util.Scanner;

public class task_1787 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int carsPerMin = in.nextInt();
        int minsSinceStart = in.nextInt();

        int[] array = new int[minsSinceStart];

        for (int i = 0; i < array.length; i++) {
            array[i] = in.nextInt();
        }

        int carsLeft = 0;

        for (int i = 0; i < array.length; i++) {
            if ((array[i] > carsPerMin) && (i != (array.length - 1))) {
                array[i+1] += (array[i] - carsPerMin);
                array[i] = 0;
            }  else if (array[i] <= carsPerMin) {
                array[i] = 0;
            } else if (array[array.length - 1] > carsPerMin) {
                carsLeft = array[array.length - 1] - carsPerMin;
            }
        }

        System.out.println(carsLeft);

        in.close();
    }
}