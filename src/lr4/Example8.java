package lr4;

import java.util.Scanner;
import java.util.Random;

public class Example8 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Введите текст для шифрования: ");
        String initial_text = in.nextLine();
        System.out.println("Введите ключ: ");
        int key = in.nextInt();
        in.nextLine();

        char[] arrayChar = new char[initial_text.length()];

        for (int i = 0; i < initial_text.length(); i++) {
            arrayChar[i] = initial_text.charAt(i);
        }

        char[] arrayCharNew = new char[initial_text.length()];

        for (int i = 0; i < arrayCharNew.length; i++) {
            arrayCharNew[i] = initial_text.charAt(i);
        }

        for (int i = 0; i < arrayCharNew.length; i++) {
            arrayCharNew[i] += key;
        }

        System.out.println("Текст после преобразования: ");

        for (int i = 0; i < arrayCharNew.length; i++) {
            System.out.print(arrayCharNew[i]);
        }
        System.out.println();

        while (true) {

            System.out.println("Выполнить обратное преобразование? (y/n)");
            String choice = in.nextLine();

            if ("y".equals(choice)) {
                for (int i = 0; i < arrayCharNew.length; i++) {
                    arrayCharNew[i] -= key;
                }

                for (int i = 0; i < arrayCharNew.length; i++) {
                    System.out.print(arrayCharNew[i]);
                }
                System.out.println();
                break;
            } else if ("n".equals(choice)) {
                System.out.println("До свидания!");
                break;
            } else {
                System.out.println("Введите корректный ответ");
            }
        }
    }
}