import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException { 
//        triangleApp();
//        anagramApp();
    }

    public static long power(int number, int power) {
        if (power == 0) return 1;
        if (power == 1) return number;

        if (power %2 == 0)
            return power(number * number, power /2);
        else
            return number * power(number, power  -1 );

    }


    public static int getInt() throws IOException {
        return Integer.parseInt(getString());
    }

    public static String getString() throws IOException {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        return br.readLine();
    }

    public static void triangleApp() throws IOException{
        System.out.print("Enter a number: ");
        int number = getInt();
        System.out.println("Triangle: "+Recursion.triangle(number));
    }

    public static void anagramApp() throws IOException {
        System.out.print("Enter a word: ");
        String input = getString();

        Anagram anagram = new Anagram(input);
        ArrayList<String> result = anagram.generate();
        System.out.println(result);
    }

}