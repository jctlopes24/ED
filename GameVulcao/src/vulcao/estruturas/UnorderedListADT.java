package vulcao.estruturas;

/**
 * Lista não ordenada: quem a usa decide onde fica cada elemento.
 *
 * @param <T> tipo dos elementos
 */
public interface UnorderedListADT<T> extends ListADT<T> {

    /**
     * Adds the specified element to the front of this list.
     *
     * @param element the element to be added
     */
    public void addToFront(T element);

    /**
     * Adds the specified element to the rear of this list.
     *
     * @param element the element to be added
     */
    public void addToRear(T element);

    /**
     * Adds the specified element after a particular element already in the list.
     *
     * @param element the element to be added
     * @param target  the element after which the new one is inserted
     * @throws ElementNotFoundException if target is not in the list
     */
    public void addAfter(T element, T target);
}