package lr3;

import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;

public class Example9 {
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

        int[] arrayCopy = Arrays.copyOf(array, array.length);
        Arrays.sort(arrayCopy);

        System.out.println(Arrays.toString(arrayCopy));
        System.out.println("Наименьшее значение: "+arrayCopy[0]);

        for (int i = 0; i < array.length; i++) {
            if (array[i] == arrayCopy[0]) {
                System.out.println("Индекс наименьшего значения: " + i);
            }
        }

        in.close();
    }
}
