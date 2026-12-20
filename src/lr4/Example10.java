package lr4;

import java.util.Scanner;

public class Example10 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String alphabet = "qwertyuiopasdfghjklzxcvbnm йцукенгшщзхъфывапролджэячсмитьбюё1234567890~!@#$%^&*(){}[]:<>?;',./|\"\\-=_+`QWERTYUIOPASDFGHJKLZXCVBNMЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮЁ№«»—";
        System.out.println("Введите текст для шифрования: ");
        String initial_text = in.nextLine();
        System.out.println("Введите ключ: ");

        while (true) {
            int key = in.nextInt();
            in.nextLine();

            if ((key > alphabet.length()) || key < 0) {
                System.out.println("Ключ не должен быть длиннее количества символов в алфавите");
            } else {
                char[] arrayChar = new char[initial_text.length()];

                for (int i = 0; i < arrayChar.length; i++) {
                    arrayChar[i] = initial_text.charAt(i);
                }


                for (int i = 0; i < arrayChar.length; i++) {
                    if ((alphabet.indexOf(arrayChar[i]) + key + 1) > alphabet.length()) {
                        arrayChar[i] = alphabet.charAt((alphabet.indexOf(arrayChar[i]) + key) - alphabet.length());
                    } else {
                        arrayChar[i] = alphabet.charAt(alphabet.indexOf(arrayChar[i]) + key);
                    }
                }

                System.out.println("Текст после преобразования: ");


                for (int i = 0; i < arrayChar.length; i++) {
                    System.out.print(arrayChar[i]);
                }
                System.out.println();

                while (true) {

                    System.out.println("Выполнить обратное преобразование? (y/n)");
                    String choice = in.nextLine();

                    if ("y".equals(choice)) {
                        for (int i = 0; i < arrayChar.length; i++) {
                            if ((alphabet.indexOf(arrayChar[i]) - key + 1) < 1) {
                                arrayChar[i] = alphabet.charAt((alphabet.indexOf(arrayChar[i]) - key) + alphabet.length());
                            } else {
                                arrayChar[i] = alphabet.charAt(alphabet.indexOf(arrayChar[i]) - key);
                            }
                        }

                        for (int i = 0; i < arrayChar.length; i++) {
                            System.out.print(arrayChar[i]);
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
                break;
            }
        }

    }
}