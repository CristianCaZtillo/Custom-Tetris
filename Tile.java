/**
 * Represents a single tile with a color value.
 */
public class Tile
{
    /** 
     * The color of the tile. 
     */
    private byte color;

    /**
     * Creates a tile with a given color.
     *
     * @param color the tile color
     */
    public Tile(byte color)
    {
        this.color = color;
    }

    /**
     * Returns the color of the tile.
     *
     * @return the tile color
     */
    public byte getColor()
    {
        return color;
    }
}
