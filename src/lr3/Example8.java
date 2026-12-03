package lr3;

import java.util.Arrays;

public class Example8 {
    public static void main(String[] args) {
        int size = 10;
        char[] arrayAlphabet = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
        char[] arrayChar = new char[size];
        int a = 0;

        for (int i = 0; i < size;) {
            arrayChar[i] = arrayAlphabet[a];
            if ((arrayChar[i] == 'A') || (arrayChar[i] == 'E') || (arrayChar[i] == 'I')) {
                a++;
            } else {
                i++;
                a++;
            }
        }

        System.out.println(Arrays.toString(arrayChar));
    }
}
