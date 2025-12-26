import java.util.ArrayList;

public class Anagram {
    private final String word;

    Anagram(String word) {
        this.word = word;
    }

    public ArrayList<String> generate() {
       return this.action(word);
    }

    private ArrayList<String> action(String word) {
        ArrayList<String> result = new ArrayList<>();

        if (word.length() == 1) {
            result.add(word);
            return result;
        }
        for(int i = 0; i < word.length(); i++) {
            char head = word.charAt(i);
            ArrayList<String> rest = action(others(i,word));
            for (String item : rest)
                result.add(head+item);
        }

        return result;
    }

    private String others(int index, String word) {
        String output = "";
        for (int i = 0; i < word.length(); i++) {
            if (i != index)
                output += word.charAt(i);
        }
        return output;
    }
}
