import java.util.Random;

/**
 * Represents the game blocks out of tiles.
 */
public class Block
{
    /** 
     * Storage for the block tiles. 
     */
    private DynamicArray<DynamicArray<Tile>> block; // the internal storage of the block data

    /** 
     * Storage for the top left Y coordinate.
     */
    private int topLeftY;
    /** 
     * Storage for the top left X coordinate. 
     */
    private int topLeftX;

    /**
     * Creates an empty block with the given size and position.
     * 
     * @param y the Y coordinate of the block
     * @param x the X coordinate of the block
     * @param size the side length of the block
     */
    public Block(int y, int x, int size) // this contructor creates a 2D placeholder of null values; these values will be populated later with calls to setTile() -- O(block_size)
    {
        topLeftY = y;
        topLeftX = x;

        block = new DynamicArray<>(size);
        for (int i = 0; i < size; i++){
            DynamicArray<Tile> blockRow = new DynamicArray<>(size);
            for (int j = 0; j < size; j++){
                blockRow.set(j, null);
            }
            block.set(i, blockRow);
        }
    }

    /**
     * Creates a block filled with random tiles of a given color.
     * 
     * @param y the Y coordinate of the block
     * @param x the X coordinate of the block
     * @param size the side length of the block
     * @param color the color for the randomly placed tile
     */
    public Block(int y, int x, int size, byte color) // overloaded constuctor that creates a 2D matrix with actual tile objects; no need to call setTile afterwards -- O(block_size)
    {
        topLeftY = y;
        topLeftX = x;
        Random rand = new Random();

        block = new DynamicArray<>(size);
        for (int i = 0; i < size; i++){
            DynamicArray<Tile> blockRow = new DynamicArray<>(size);
            for (int j = 0; j < size; j++){
                if (rand.nextBoolean()){
                    blockRow.set(j, new Tile(color));
                }
                else{
                    blockRow.set(j, null);
                }
            }
            block.set(i, blockRow);
        }
    }

    /**
     * Returns the block size.
     *
     * @return the size length of the block
     */
    public int getSize() // returns the length of the side of block -- O(1)
    {
        return block.size();
    }

    /**
     * Returns the Y position.
     * 
     * @return the top left Y coordinate of the block
     */
    public int getY() // returns the top-left Y-coordinate of the block -- O(1)
    {
        return topLeftY;
    }

    /**
     * Returns the X position.
     * 
     * @return the top left X coordinate of the block
     */
    public int getX() // returns the top-left X-coordinate of the block -- O(1)
    {
        return topLeftX;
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
        if (y < 0 || x >= getSize() || x < 0 || y >= getSize()){
            throw new IndexOutOfBoundsException();
        }
        block.get(y).set(x, t);
    }

    /**
     * returns a tile with its position.
     * 
     * @param y the row index on the board
     * @param x the column index on the board
     * @return the tile at the given position
     * @throws IndexOutOfBoundsException if y or x is out of block bounds
     */
    public Tile getTile(int y, int x) // gets the tile from location y,x -- O(1)
    {
        if (y < 0 || x >= getSize() || x < 0 || y >= getSize()){
            throw new IndexOutOfBoundsException();
        }
        return block.get(y).get(x);
    }

    /**
     * Moves the block down.
     */
    public void drop() // drops the block by one row -- O(block_size)
    {
        topLeftY++;
    }

    /**
     * Moves the block to the left.
     */
    public void moveLeft() // moves the block one spot to the left -- O(block_size)
    {
        topLeftX--;
    }

    /**
     * Moves the block the right.
     */
    public void moveRight() // moves the block one spot to the right -- O(block_size)
    {
        topLeftX++;
    }

    /**
     * Rotates the block clockwise.
     */
    public void rotate() // rotates the block 90 degrees clockwise -- O(block_size)
    {
        DynamicArray<DynamicArray<Tile>> rotateBlock = new DynamicArray<>(getSize());

        for (int i = 0; i < getSize(); i++){
            rotateBlock.set(i, new DynamicArray<>(getSize()));
        }
        for (int i = 0; i < getSize(); i++){
            for (int j = 0; j < getSize(); j++){
                rotateBlock.get(i).set(j, block.get(getSize() - 1 - j).get(i));
            }
        }
        block = rotateBlock;
    }

    /**
     * Flips the block vertically.
     */
    public void flipVertical() // flips the block vertically -- O(block_size)
    {
        DynamicArray<DynamicArray<Tile>> virticalflipBlock = new DynamicArray<>(getSize());

        for (int i = 0; i < getSize(); i++){
            virticalflipBlock.set(i, new DynamicArray<>(getSize()));
        }
        for (int i = 0; i < getSize(); i++){
            for (int j = 0; j < getSize(); j++){
                virticalflipBlock.get(i).set(j, block.get(i).get(getSize() - 1 - j));
            }
        }
        block = virticalflipBlock;
    }

    /**
     * Flips the block Horizontally.
     */
    public void flipHorizontal() // flips the block horizontally -- O(block_size)
    {
        DynamicArray<DynamicArray<Tile>> horizontalflipBlock = new DynamicArray<>(getSize());

        for (int i  = 0; i < getSize(); i++){
            horizontalflipBlock.set(i, new DynamicArray<>(getSize()));
        }
        for (int i  = 0; i < getSize(); i++){
            for (int j  = 0; j < getSize(); j++){
                horizontalflipBlock.get(i).set(j, block.get(getSize() - 1 - i).get(j));
            }
        }
        block = horizontalflipBlock;
    }

    /**
     * Returns a new block that is doubles its old size.
     * 
     * @return a new block that is doubles its old size
     */
    public Block scaleUp() // scales up the block (double size) -- O(block_size)
    {
        int newSize = getSize() * 2;
        Block grow = new Block(topLeftY, topLeftX, newSize);
        
        for (int i  = 0; i < getSize(); i++){
            for (int j  = 0; j < getSize(); j++){
                if (block.get(i).get(j) != null){
                    grow.setTile(i * 2, j * 2, new Tile(block.get(i).get(j).getColor()));
                    grow.setTile(i * 2, j * 2 + 1, new Tile(block.get(i).get(j).getColor()));
                    grow.setTile(i * 2 + 1, j * 2, new Tile(block.get(i).get(j).getColor()));
                    grow.setTile(i * 2 + 1, j * 2 + 1, new Tile(block.get(i).get(j).getColor()));
                }
            }
        }
        return grow;
    }

    /**
     * Returns a new block that is half its old size.
     * 
     * @return a new block that is half its old size
     */
    public Block scaleDown() // scales down the block (half size) -- O(block_size)
    {
        int newSize = getSize() / 2;
        Block shrink = new Block(topLeftY, topLeftX, newSize);

        for (int i  = 0; i < newSize; i++){
            for (int j  = 0; j < newSize; j++){
                shrink.setTile(i, j, block.get(i * 2).get(j * 2));
            }
        }
        return shrink;
    }
}