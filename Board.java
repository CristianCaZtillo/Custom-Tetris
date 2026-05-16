/**
 * Represents the game board that stores tiles.
 */
public class Board
{
    /** 
     * Internal storage for the block tiles. 
     */
    private DynamicArray<DynamicArray<Tile>> board; // the internal storage of the board data

    /** 
     * Storage for the height the board. 
     */
    private int boardHeight;
    /** 
     * Storage for the width the board. 
     */
    private int boardWidth;

    /**
     * Creates an empty board with the given height and width.
     * 
     * @param height the number of rows on the board
     * @param width  the number of columns on the board
     */
    public Board(int height, int width) // this contructor creates a 2D placeholder of null values; these values will be populated later with calls to setTile() -- O(height * width)
    {
        boardHeight = height;
        boardWidth = width;

        board = new DynamicArray<>(height);
        for (int i = 0; i < height; i++){
            DynamicArray<Tile> boardRow = new DynamicArray<>(width);
            for (int j = 0; j < width; j++){
                boardRow.set(j, null);
            }
            board.set(i, boardRow);
        }
    }

    /**
     * Returns the board width.
     * 
     * @return the number of columns on the board
     */
    public int getWidth() // returns the width of the board -- O(1)
    {
        return boardWidth;
    }

    /**
     * Returns the board height.
     * 
     * @return the number of rows on the board
     */
    public int getHeight() // returns the height of the board -- O(1)
    {
        return boardHeight;
    }

    /**
     * Sets a tile at a position.
     * 
     * @param y the row index on the board
     * @param x the column index on the board
     * @param t the tile to place at the given position
     * @throws IndexOutOfBoundsException if y or x is out the board bounds
     */
    public void setTile(int y, int x, Tile t) // sets the tile at location y,x -- O(1)
    {
        if (y < 0 || x >= boardWidth || x < 0 || y >= boardHeight){
            throw new IndexOutOfBoundsException();
        }
        board.get(y).set(x,t);
    }

    /**
     * Gets a tile from a position.
     * 
     * @param y the row index on the board
     * @param x the column index on the board
     * @return the tile at the given position
     * @throws IndexOutOfBoundsException if y or x is out the board bounds
     */
    public Tile getTile(int y, int x) // gets the tile from location y,x -- O(1)
    {
        if (y < 0 || x >= boardWidth || x < 0 || y >= boardHeight){
            throw new IndexOutOfBoundsException();
        }
        return board.get(y).get(x);
    }

    /**
     * Merges a block into the board.
     * 
     * @param block the block to consolidate into the board at its current position
     */
    public void consolidate(Block block) // when the dropping block has reached its final location, this method will consolidate it into the tetris well -- O(block_size)
    {
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    int boardY = block.getY() + i;
                    int boardX = block.getX() + j;
                    if (boardY >= 0 && boardY <  boardHeight && boardX >= 0 && boardX <  boardWidth){
                        setTile(boardY, boardX, block.getTile(i, j));
                    }
                }
            }
        }
    }

    /**
     * Clears completed rows and shifts the rest down.
     */
    public void clearRows() // clear any/all rows that are complete and shifts the above tiles down -- O(board_size)
    {
        int rowCount = boardHeight - 1;
        for (int i = boardHeight - 1; i >= 0; i--){
            boolean full = true;
            for (int j= 0; j < boardWidth; j++){
                if (board.get(i).get(j) == null){
                    full = false;
                    break;
                }
            }
            if (!full){
                board.set(rowCount, board.get(i));
                rowCount--;
            }
        }
        while (rowCount >= 0){
            DynamicArray<Tile> tmpBoard = new DynamicArray<>(boardWidth);
            for (int j = 0; j < boardWidth; j++){
                tmpBoard.set(j, null);
            }
            board.set(rowCount, tmpBoard);
            rowCount--;
        }
    }

    /**
     * Applies a reward to the board when a tile grows in size it finds the row with the most tiles and removes it.
     */
    public void reward() // applies the reward as explained in the project description -- O(board_size)
    {
        int maxTile = -1;
        int removeRow = -1;

        for (int i = 0; i < boardHeight; i++){
            int tileCount = 0;
            for (int j = 0; j < boardWidth; j++){
                if (board.get(i).get(j) != null){
                    tileCount++;
                }
            }
            if (tileCount > maxTile || (tileCount == maxTile && i > removeRow)){
                maxTile = tileCount;
                removeRow = i;
            }
        }
        for (int i = removeRow; i > 0; i--){
            board.set(i, board.get(i - 1));
        }
        DynamicArray<Tile> emptyRow = new DynamicArray<>(boardWidth);
        for (int i = 0; i <  boardWidth; i++){
            emptyRow.set(i,null);
        }
        board.set(0, emptyRow);
    }

    /**
     * Applies a penalty to the board when a tile shrinks in size.
     */
    public void penalize() // applies the penalty as explained in the project description -- O(board_size)
    {
        int minTiles = Integer.MAX_VALUE;
        int rowIndex = -1;

        for (int i = 0; i < boardHeight; i++){
            int tileCount = 0;
            for (int j = 0; j < boardWidth; j++){
                if (board.get(i).get(j) != null){
                    tileCount++;
                }
            }
            if (tileCount > 0 && (rowIndex == -1 || tileCount < minTiles || (tileCount == minTiles && i < rowIndex))){
                minTiles = tileCount;
                rowIndex = i;
            }
        }

        int emptyRowIndex = -1;
        for (int i = rowIndex - 1; i >= 0; i--) {
            boolean ifEmpty = true;
            for (int j = 0; j < boardWidth; j++) {
                if (board.get(i).get(j) != null){ 
                    ifEmpty = false; 
                    break; 
                }
            }
            if (ifEmpty){
                emptyRowIndex = i; 
                break; 
            }
        }

        if (emptyRowIndex == -1){
            return;
        }

        DynamicArray<Tile> newRow = new DynamicArray<>(boardWidth);
        for (int i = 0; i < boardWidth; i++){
            if (board.get(rowIndex).get(i) != null){
                newRow.set(i, new Tile(board.get(rowIndex).get(i).getColor()));
            } 
            else {
                newRow.set(i, null);
            }
        }
        board.set(emptyRowIndex, newRow);
    }
}
