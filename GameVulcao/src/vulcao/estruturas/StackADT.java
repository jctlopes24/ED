package vulcao.estruturas;

/**
 * Pilha: o último elemento inserido é o primeiro a sair.
 *
 * @param <T> tipo dos elementos
 */
public interface StackADT<T> {

    /**
     * Adds the specified element to the top of this stack.
     *
     * @param element element to be pushed onto the stack
     */
    public void push(T element);

    /**
     * Removes and returns the element at the top of this stack.
     *
     * @return the element at the top of this stack
     * @throws EmptyCollectionException if the stack is empty
     */
    public T pop();

    /**
     * Returns without removing the element at the top of this stack.
     *
     * @return the element at the top of this stack
     * @throws EmptyCollectionException if the stack is empty
     */
    public T peek();

    /**
     * Returns true if this stack contains no elements.
     *
     * @return true if this stack is empty
     */
    public boolean isEmpty();

    /**
     * Returns the number of elements in this stack.
     *
     * @return the number of elements in this stack
     */
    public int size();

    /**
     * Returns a string representation of this stack.
     *
     * @return a string representation of this stack
     */
    @Override
    public String toString();
}