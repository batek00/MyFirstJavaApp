package lr4.timus;

import java.util.Scanner;

public class task_1197 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int N = in.nextInt();
        in.nextLine();

        String[] array = new String[N];

        for (int i = 0; i < N; i++) {
            array[i] = in.nextLine();
        }

        String numbers = "12345678";
        String letters = "abcdefgh";

        int[] answer = new int[N];

        for (int i = 0; i < N; i++) {
            if (((letters.indexOf(array[i].charAt(0)) + 2 + 1) <= letters.length()) && ((numbers.indexOf(array[i].charAt(1)) + 1 + 1) <= numbers.length())) { // |_
                answer[i] += 1;
            }
            if ((((letters.indexOf(array[i].charAt(0)) + 1+1) <= letters.length())) && ((numbers.indexOf(array[i].charAt(1)) + 2+1) <= numbers.length())) { // |__
                answer[i] += 1;
            }
            if (((letters.indexOf(array[i].charAt(0)) - 1+1) >= 1) && ((numbers.indexOf(array[i].charAt(1)) + 2+1) <= numbers.length())) { // |¯¯
                answer[i] += 1;
            }
            if (((letters.indexOf(array[i].charAt(0)) - 2+1) >= 1) && ((numbers.indexOf(array[i].charAt(1)) + 1+1) <= numbers.length())) { // |¯
                answer[i] += 1;
            }
            if (((letters.indexOf(array[i].charAt(0)) - 2+1) >= 1) && ((numbers.indexOf(array[i].charAt(1)) - 1+1) >= 1)) { // ¯|
                answer[i] += 1;
            }
            if (((letters.indexOf(array[i].charAt(0)) - 1+1) >= 1) && ((numbers.indexOf(array[i].charAt(1)) - 2+1) >= 1)) { // ¯¯|
                answer[i] += 1;
            }
            if (((letters.indexOf(array[i].charAt(0)) + 1+1) <= letters.length()) && ((numbers.indexOf(array[i].charAt(1)) - 2+1) >= 1)) { // __|
                answer[i] += 1;
            }
            if (((letters.indexOf(array[i].charAt(0)) + 2+1) <= letters.length()) && ((numbers.indexOf(array[i].charAt(1)) - 1+1) >= 1)) { // _|
                answer[i] += 1;
            }
        }
        for (int i = 0; i < answer.length; i++) {
            System.out.println(answer[i]);
        }
        in.close();
    }
}