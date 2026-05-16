/**
 * A class that checks whether block movements are valid.
 */
public class Tetris
{
    /**
     * Checks if a block can move left.
     * 
     * @param board the current game board
     * @param block the block to check 
     * @return true if the block can move left without going out of bounds or overlapping and false when it does
     */
    public static boolean canMoveLeft(Board board, Block block) // O(board_size)
    {
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    int boardY = block.getY() + i;
                    int boardX = block.getX() + j - 1;

                    if (boardX < 0 ){
                        return false;
                    }
                    if(boardY >= 0 && boardY < board.getHeight() && boardX < board.getWidth() && board.getTile(boardY, boardX) != null){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Checks if a block can move right.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if the block can move right without going out of bounds or overlapping and false when it does
     */
    public static boolean canMoveRight(Board board, Block block) // O(board_size)
    {
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    int boardY = block.getY() + i;
                    int boardX = block.getX() + j + 1;

                    if (boardX >= board.getWidth()){
                        return false;

                    }

                    if (boardY >= 0 && boardY < board.getHeight() && boardX >= 0 && board.getTile(boardY, boardX) != null){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Checks if a block placement is valid.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if all non null tiles of the block are in the board bounds and false when its not
     */
    private static boolean validPlacement(Board board, Block block)
    {
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    int boardY = block.getY() + i;
                    int boardX = block.getX() + j;

                    if (boardX < 0 || boardX >= board.getWidth()){
                        return false;
                    }
                    if (boardY >= board.getHeight()){
                        return false;
                    }

                    if (boardY >= 0 && board.getTile(boardY, boardX) != null){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Checks if a vertical flip is allowed.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if fliping the block vertically is in the board bounds and false when its not
     */
    public static boolean canflipVertical(Board board, Block block) // O(board_size)
    {
        Block blockCopy = new Block(block.getY(), block.getX(), block.getSize());
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                blockCopy.setTile(block.getSize() - 1 - i, j, block.getTile(i, j));
            }
        }
        return validPlacement(board, blockCopy);
    }

    /**
     * Checks if a horizontal flip is allowed.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if fliping the block horizontally is in the board bounds and false when its not
     */
    public static boolean canflipHorizontal(Board board, Block block) // O(board_size)
    {
        Block blockCopy = new Block(block.getY(), block.getX(), block.getSize());
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                blockCopy.setTile(i, block.getSize() - 1 - j, block.getTile(i, j));
            }
        }
        return validPlacement(board, blockCopy);
    }

    /**
     * Checks if rotation is allowed.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if the block can rotate and be in the board bounds and false when its not
     */
    public static boolean canRotate(Board board, Block block) // O(board_size)
    {
        Block blockCopy = new Block(block.getY(), block.getX(), block.getSize());
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                blockCopy.setTile(i, j, block.getTile(block.getSize() - 1 - j, i));
            }
        }
        return validPlacement(board, blockCopy);
    }

    /**
     * Checks if scaling down is allowed.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if the block can shrink and be in the board bounds and false when its not
     */
    public static boolean canScaleDown(Board board, Block block) // O(board_size)
    {
        if (block.getSize() <= 2){
            return false;
        }

        int newSize = block.getSize() / 2;
        Block blockCopy = new Block(block.getY(), block.getX(), newSize);

        for (int i = 0; i < newSize; i++){
            for (int j = 0; j < newSize; j++){
                blockCopy.setTile(i, j, block.getTile(i * 2 , j * 2));
            }
        }
        return validPlacement(board, blockCopy);
    }
    
    /**
     * Checks if scaling up is allowed.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if the block can grow and be in the board bounds and false when its not
     */
    public static boolean canScaleUp(Board board, Block block) // O(board_size)
    {
        int newSize = block.getSize() * 2;
        Block blockCopy = new Block(block.getY(), block.getX(), newSize);

        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    blockCopy.setTile(i * 2, j * 2, block.getTile(i, j));
                    blockCopy.setTile(i * 2, j * 2 + 1, block.getTile(i, j));
                    blockCopy.setTile(i * 2 + 1, j * 2, block.getTile(i, j));
                    blockCopy.setTile(i * 2 + 1, j * 2 + 1, block.getTile(i, j));
                }
            }
        }
        return validPlacement(board, blockCopy);
    }

    /**
     * Checks if a block can drop.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return true if the block can move down a row without going out of the board bounds and false when its not
     */
    public static boolean canDrop(Board board, Block block) // O(board_size)
    {
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    int boardY = block.getY() + i + 1;
                    int boardX = block.getX() + j;

                    if (boardY >= board.getHeight()){
                        return false;
                    }

                    if (boardY >= 0 && boardX >= 0 && boardX < board.getWidth() && board.getTile(boardY, boardX) != null){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Checks if the game is over.
     * 
     * @param board the current game board
     * @param block the block to check
     * @return false if the block cant move down a row without going out of the board bounds and true when its not
     */
    public static boolean isGameOver(Board board, Block block) // O(board_size)
    {
        for (int i = 0; i < block.getSize(); i++){
            for (int j = 0; j < block.getSize(); j++){
                if (block.getTile(i, j) != null){
                    int boardY = block.getY() + i;
                    int boardX = block.getX() + j;

                    if (boardY < board.getHeight() && boardX >= 0 && boardX < board.getWidth() && board.getTile(boardY, boardX) != null){
                        return true;
                    }
                }
            }
        }
        return !canDrop(board, block);
    }
}
