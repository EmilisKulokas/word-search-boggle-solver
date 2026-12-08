import java.util.HashSet;

public class Dictionary {

    private HashSet<String> words;
    private HashSet<String> prefixes;

    public Dictionary() {
        words = new HashSet<>();
        prefixes = new HashSet<>();
    }

    public void addWord(String word){
        words.add(word);

        String prefix = "";

        for (int i=0; i < word.length(); i++){
            prefix = prefix + word.charAt(i);
            prefixes.add(prefix);
        }
    }

    public boolean containsWord(String word){
        return words.contains(word);
    }

    public boolean containsPrefix(String prefix){
        return prefixes.contains(prefix);
    }
}
