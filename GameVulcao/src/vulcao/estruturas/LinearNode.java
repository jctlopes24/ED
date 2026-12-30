package vulcao.estruturas;

/**
 * Nó de uma estrutura simplesmente ligada: guarda um elemento e a referência para o nó seguinte.
 *
 * @param <T> tipo do elemento
 */
public class LinearNode<T> {

    /** Nó seguinte, ou null se este for o último. */
    private LinearNode<T> next;

    /** Elemento guardado neste nó. */
    private T element;

    /** Cria um nó vazio, sem elemento nem ligação. */
    public LinearNode() {
        next = null;
        element = null;
    }

    /**
     * Cria um nó com o elemento indicado e sem ligação.
     *
     * @param elem elemento a guardar
     */
    public LinearNode(T elem) {
        next = null;
        element = elem;
    }

    /**
     * Devolve o nó seguinte.
     *
     * @return o nó seguinte, ou null se este for o último
     */
    public LinearNode<T> getNext() {
        return next;
    }

    /**
     * Define o nó seguinte.
     *
     * @param node novo nó seguinte
     */
    public void setNext(LinearNode<T> node) {
        next = node;
    }

    /**
     * Devolve o elemento guardado.
     *
     * @return o elemento deste nó
     */
    public T getElement() {
        return element;
    }

    /**
     * Substitui o elemento guardado.
     *
     * @param elem novo elemento
     */
    public void setElement(T elem) {
        element = elem;
    }
}