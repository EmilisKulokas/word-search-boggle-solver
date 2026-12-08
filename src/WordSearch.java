import java.util.HashSet;

public class WordSearch {
    private Board board;
    private Dictionary dictionary;
    private HashSet<String> foundWords;

    public WordSearch(Board board, Dictionary dictionary){
        this.board = board;
        this.dictionary = dictionary;
        this.foundWords = new HashSet<>();
    }

    public void searchDirection(int row, int col, int dRow, int dCol){
        String word = "";

        while(board.isInside(row, col)){

            word = word + board.getLetter(row, col);

            if(!dictionary.containsPrefix(word)){
                break;
            }

            if(word.length() >= 4 && dictionary.containsWord(word)){
                foundWords.add(word);
            }

            row = row + dRow;
            col = col + dCol;
        }
    }

    public void search()
    {
        for (int i=0; i < board.getSize(); i++){
            for (int j=0; j < board.getSize(); j++){
                for(int dRow = -1; dRow <= 1; dRow++){
                    for(int dCol = -1; dCol <= 1; dCol++){

                        if(dRow == 0 && dCol == 0){
                            continue;
                        }

                        searchDirection(i,j,dRow,dCol);
                    }
                }
            }
        }
    }
    public HashSet<String> getFoundWords(){
        return foundWords;
    }


}
