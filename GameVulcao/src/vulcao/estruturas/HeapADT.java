package vulcao.estruturas;

/**
 * Minheap: árvore binária completa em que cada nó é menor ou igual aos seus filhos,
 * por isso o menor elemento está sempre na raiz.
 *
 * @param <T> tipo dos elementos
 */
public interface HeapADT<T> extends BinaryTreeADT<T> {

    /**
     * Adds the specified object to this heap.
     *
     * @param obj the element to be added to this heap
     */
    public void addElement(T obj);

    /**
     * Removes element with the lowest value from this heap.
     *
     * @return the element with the lowest value from this heap
     */
    public T removeMin();

    /**
     * Returns a reference to the element with the lowest value in this heap.
     *
     * @return a reference to the element with the lowest value in this heap
     */
    public T findMin();
}
