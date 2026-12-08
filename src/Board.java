public class Board {

    private char[][] board;
    private int size;

    public Board(char[][] board)
    {
        this.board = board;
        this.size = board.length;
    }

    public int getSize()
    {
        return size;
    }

    public char getLetter(int row, int col)
    {
        return board[row][col];
    }

    public boolean isInside(int row, int col)
    {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    public void printBoard()
    {
        for(int i=0; i<size; i++)
        {
            for (int j=0; j<size; j++)
            {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
