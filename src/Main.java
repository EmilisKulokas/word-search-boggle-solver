
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Board board = readBoard(scanner);
        Dictionary dictionary = readDictionary(scanner);

        String mode = "word";

        if (args.length > 0) {
            mode = args[0];
        }

        if (mode.equals("word")) {

            WordSearch wordSearch =
                    new WordSearch(board, dictionary);

            wordSearch.search();

            for (String word : wordSearch.getFoundWords()) {
                System.out.println(word);
            }

        } else if (mode.equals("boggle")) {

            BoggleSearch boggleSearch =
                    new BoggleSearch(board, dictionary);

            boggleSearch.search();

            for (String word : boggleSearch.getFoundWords()) {
                System.out.println(word);
            }

        } else if (mode.equals("compare")) {

            compare(board, dictionary);

        } else {
            System.out.println("Nezinomas paieskos rezimas");
        }

        scanner.close();
    }

    public static Board readBoard(Scanner scanner) {

        int size = scanner.nextInt();

        char[][] letters = new char[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                letters[i][j] = scanner.next().charAt(0);
            }
        }

        return new Board(letters);
    }

    public static Dictionary readDictionary(Scanner scanner) {

        Dictionary dictionary = new Dictionary();

        while (scanner.hasNext()) {
            String word = scanner.next();
            dictionary.addWord(word);
        }

        return dictionary;
    }

    public static void compare(Board board, Dictionary dictionary) {

        WordSearch wordSearch =
                new WordSearch(board, dictionary);

        long start = System.nanoTime();

        wordSearch.search();

        long end = System.nanoTime();

        double wordTime = (end - start) / 1000000.0;

        BoggleSearch boggleSearch =
                new BoggleSearch(board, dictionary);

        start = System.nanoTime();

        boggleSearch.search();

        end = System.nanoTime();

        double boggleTime = (end - start) / 1000000.0;

        System.out.println("Word Searching:");

        for (String word : wordSearch.getFoundWords()) {
            System.out.println(word);
        }

        System.out.println("Rasta zodziu: "
                + wordSearch.getFoundWords().size());

        System.out.println("Laikas: " + wordTime + " ms");

        System.out.println("\nBoggle:");

        for (String word : boggleSearch.getFoundWords()) {
            System.out.println(word);
        }

        System.out.println("Rasta zodziu: "
                + boggleSearch.getFoundWords().size());

        System.out.println("Laikas: " + boggleTime + " ms");
    }
}
