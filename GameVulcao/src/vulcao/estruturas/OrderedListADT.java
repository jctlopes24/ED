package vulcao.estruturas;

/**
 * Lista ordenada: são os próprios elementos que determinam a sua posição.
 *
 * @param <T> tipo dos elementos
 */
public interface OrderedListADT<T> extends ListADT<T> {

    /**
     * Adds the specified element to this list at the proper location.
     *
     * @param element the element to be added to this list
     */
    public void add(T element);
}