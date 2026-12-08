
import java.util.HashSet;

public class BoggleSearch {

    private Board board;
    private Dictionary dictionary;
    private HashSet<String> foundWords;
    private boolean[][] visited;

    public BoggleSearch(Board board, Dictionary dictionary) {
        this.board = board;
        this.dictionary = dictionary;

        foundWords = new HashSet<>();
        visited = new boolean[board.getSize()][board.getSize()];
    }

    private void dfs(int row, int col, String word) {

        if (!board.isInside(row, col)) {
            return;
        }

        if (visited[row][col]) {
            return;
        }

        word = word + board.getLetter(row, col);

        if (!dictionary.containsPrefix(word)) {
            return;
        }

        if (word.length() >= 4 && dictionary.containsWord(word)) {
            foundWords.add(word);
        }

        visited[row][col] = true;

        for (int dRow = -1; dRow <= 1; dRow++) {
            for (int dCol = -1; dCol <= 1; dCol++) {

                if (dRow == 0 && dCol == 0) {
                    continue;
                }

                dfs(row + dRow, col + dCol, word);
            }
        }

        visited[row][col] = false;
    }

    public void search() {

        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {

                dfs(i, j, "");
            }
        }
    }

    public HashSet<String> getFoundWords() {
        return foundWords;
    }
}
