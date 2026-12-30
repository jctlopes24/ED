package vulcao.estruturas;

/**
 * Nó de uma lista duplamente ligada: guarda um elemento e as referências para o nó anterior e o seguinte.
 *
 * @param <E> tipo do elemento
 */
public class DoubleNode<E> {

    /** Nó seguinte, ou null se este for o último. */
    private DoubleNode<E> next;

    /** Elemento guardado neste nó. */
    private E element;

    /** Nó anterior, ou null se este for o primeiro. */
    private DoubleNode<E> previous;

    /** Cria um nó vazio, sem elemento nem ligações. */
    public DoubleNode() {
        next = null;
        element = null;
        previous = null;
    }

    /**
     * Cria um nó com o elemento indicado e sem ligações.
     *
     * @param elem elemento a guardar
     */
    public DoubleNode(E elem) {
        next = null;
        element = elem;
        previous = null;
    }

    /**
     * Devolve o nó seguinte.
     *
     * @return o nó seguinte, ou null se este for o último
     */
    public DoubleNode<E> getNext() {
        return next;
    }

    /**
     * Define o nó seguinte.
     *
     * @param dnode novo nó seguinte
     */
    public void setNext(DoubleNode<E> dnode) {
        next = dnode;
    }

    /**
     * Devolve o nó anterior.
     *
     * @return o nó anterior, ou null se este for o primeiro
     */
    public DoubleNode<E> getPrevious() {
        return previous;
    }

    /**
     * Define o nó anterior.
     *
     * @param dnode novo nó anterior
     */
    public void setPrevious(DoubleNode<E> dnode) {
        previous = dnode;
    }

    /**
     * Devolve o elemento guardado.
     *
     * @return o elemento deste nó
     */
    public E getElement() {
        return element;
    }

    /**
     * Substitui o elemento guardado.
     *
     * @param elem novo elemento
     */
    public void setElement(E elem) {
        element = elem;
    }
}