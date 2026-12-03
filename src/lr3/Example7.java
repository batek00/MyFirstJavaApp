package lr3;

import java.util.Arrays;

public class Example7 {
    public static void main(String[] args) {
        int size = 10;
        char[] arrayAlphabet = {'а','б','в','г','д','е','ё','ж','з','и','й','к','л','м','н','о','п','р','с','т','у','ф','х','ц','ч','ш','щ','ъ','ы','ь','э','ю','я'};
        char[] arrayChar = new char[size];
        arrayChar[0] = arrayAlphabet[0];

        int a = 0;
        for (int i = 1; i < size; i++) {
            arrayChar[i] = arrayAlphabet[a+2];
            a+=2;
        }

        char[] arrayCharReversed = new char[size];

        for (int i = 0; i < size; i++) {
            arrayCharReversed[i] = arrayChar[size-1-i];
        }

        System.out.println(Arrays.toString(arrayChar));
        System.out.println(Arrays.toString(arrayCharReversed));
    }
}
