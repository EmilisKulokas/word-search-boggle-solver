import java.util.Random;

public class PerformanceTest {

    public static Board generateBoard(int size) {

        Random random = new Random(123);

        char[][] letters = new char[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {

                letters[i][j] =
                        (char) ('a' + random.nextInt(26));
            }
        }

        return new Board(letters);
    }

    public static void main(String[] args) {

        Dictionary dictionary = new Dictionary();

        dictionary.addWord("java");
        dictionary.addWord("test");
        dictionary.addWord("algorithm");
        dictionary.addWord("computer");
        dictionary.addWord("testing");
        dictionary.addWord("programming");
        dictionary.addWord("data");
        dictionary.addWord("structure");

        int[] sizes = {10, 20, 50, 100, 200};

        int repetitions = 20;

        System.out.println("N | Word Searching (ms) | Boggle (ms)");

        for (int size : sizes) {

            Board board = generateBoard(size);

            long wordTotal = 0;
            long boggleTotal = 0;

            // JVM apsilimas
            for (int i = 0; i < 10; i++) {

                new WordSearch(board, dictionary).search();
                new BoggleSearch(board, dictionary).search();
            }

            // Greitaveikos matavimas
            for (int i = 0; i < repetitions; i++) {

                WordSearch wordSearch =
                        new WordSearch(board, dictionary);

                long start = System.nanoTime();

                wordSearch.search();

                wordTotal += System.nanoTime() - start;

                BoggleSearch boggleSearch =
                        new BoggleSearch(board, dictionary);

                start = System.nanoTime();

                boggleSearch.search();

                boggleTotal += System.nanoTime() - start;
            }

            double wordAverage =
                    wordTotal / (repetitions * 1000000.0);

            double boggleAverage =
                    boggleTotal / (repetitions * 1000000.0);

            System.out.printf("%d | %.6f | %.6f%n",
                    size, wordAverage, boggleAverage);
        }
    }
}
