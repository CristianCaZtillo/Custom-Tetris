/**
 * A generic dynamic drray structure that stores elements.
 *
 * @param <T> the type of elements stored
 */
public class DynamicArray<T>
{
    /** 
     * Array used for storage. 
     */
    private T[] array;

    /**
     * Creates a new DynamicArray with the given size.
     *
     * @param size the array size
     * @throws RuntimeException if array.length less than or equal to 0
     */
    @SuppressWarnings("unchecked")
    public DynamicArray(int size) // O(1)
    {
        if (size <= 0){
            throw new RuntimeException();
        }
        array = (T[]) new Object[size];
    }

    /**
     * Sets an object at a specific index.
     *
     * @param index position to store the value
     * @param obj object to store
     * @throws IndexOutOfBoundsException if index is out of block bounds
     */
    public void set(int index, T obj) // O(1)
    {
        if (index < 0 || index >= array.length){
            throw new IndexOutOfBoundsException();
        }
        array[index] = obj;
    }

    /**
     * Returns the object at the specified index.
     *
     * @param index position to retrieve
     * @return the stored value
     * @throws IndexOutOfBoundsException if index is out of block bounds
     */
    public T get(int index) // O(1)
    {
        if (index < 0 || index >= array.length){
            throw new IndexOutOfBoundsException();
        }
        return array[index];
    }

    /**
     * Returns the size of the array.
     *
     * @return array size
     */
    public int size() // O(1)
    {
        return array.length;
    }
}
