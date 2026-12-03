package lr3;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите размер массива: ");
        int size = in.nextInt();
        Random random = new Random();

        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }
        System.out.println(Arrays.toString(array));

        Arrays.sort(array);
        int[] arrayCopy = new int[size];

        for (int i = 0; i < size; i++) {
            arrayCopy[size-1-i] = array[i];
        }

        System.out.println(Arrays.toString(arrayCopy));
        in.close();
    }
}
