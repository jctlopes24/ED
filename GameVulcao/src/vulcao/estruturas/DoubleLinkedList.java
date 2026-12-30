package vulcao.estruturas;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista duplamente ligada: base comum da lista ordenada e da não ordenada.
 * Tem as operações que não dependem da forma de inserir (remover, consultar e percorrer).
 *
 * @param <T> tipo dos elementos
 */
public abstract class DoubleLinkedList<T> implements ListADT<T> {

    /** Primeiro nó da lista, ou null se estiver vazia. */
    protected DoubleNode<T> head;
    /** Último nó da lista, ou null se estiver vazia. */
    protected DoubleNode<T> tail;
    /** Número de elementos na lista. */
    protected int count;
    /** Número de modificações estruturais (adições e remoções), usado pelos iteradores. */
    protected int modCount;

    /** Cria uma lista vazia. */
    public DoubleLinkedList() {
        head = null;
        tail = null;
        count = 0;
        modCount = 0;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        T result = head.getElement();
        head = head.getNext();
        if (head == null) {
            tail = null;               // a lista ficou vazia
        } else {
            head.setPrevious(null);
        }
        count--;
        modCount++;
        return result;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        T result = tail.getElement();
        tail = tail.getPrevious();
        if (tail == null) {
            head = null;               // a lista ficou vazia
        } else {
            tail.setNext(null);
        }
        count--;
        modCount++;
        return result;
    }

    @Override
    public T remove(T element) {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        DoubleNode<T> node = findNode(element);
        if (node == null) {
            throw new ElementNotFoundException("List");
        }

        if (node == head) {
            removeFirst();
        } else if (node == tail) {
            removeLast();
        } else {
            // sem precisar de guardar o "previous" à parte: o nó já o conhece
            node.getPrevious().setNext(node.getNext());
            node.getNext().setPrevious(node.getPrevious());
            count--;
            modCount++;
        }
        return node.getElement();
    }

    /**
     * Procura o nó que contém o elemento (comparação com equals), do início para o fim.
     *
     * @param target elemento procurado
     * @return o nó que contém o elemento, ou null se não existir
     */
    protected DoubleNode<T> findNode(T target) {
        DoubleNode<T> current = head;
        while (current != null) {
            if (current.getElement().equals(target)) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }

    @Override
    public T first() {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        return head.getElement();
    }

    @Override
    public T last() {
        if (isEmpty()) {
            throw new EmptyCollectionException("List");
        }
        return tail.getElement();
    }

    @Override
    public boolean contains(T target) {
        return findNode(target) != null;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public Iterator<T> iterator() {
        return new BasicIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> current = head;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getNext() != null) {
                sb.append(", ");
            }
            current = current.getNext();
        }
        return sb.append("]").toString();
    }

    /**
     * Representação da lista do fim para o início (só é simples porque a lista é duplamente ligada).
     *
     * @return texto com os elementos, por exemplo {@code [3, 2, 1]}
     */
    public String toStringReverse() {
        StringBuilder sb = new StringBuilder("[");
        DoubleNode<T> current = tail;
        while (current != null) {
            sb.append(current.getElement());
            if (current.getPrevious() != null) {
                sb.append(", ");
            }
            current = current.getPrevious();
        }
        return sb.append("]").toString();
    }

    /**
     * Copia os elementos para um array de Object, do primeiro para o último.
     * O array é uma cópia: alterá-lo não afeta a lista.
     * Complexidade: O(n).
     *
     * @return novo array com os elementos, do primeiro para o último
     */
    public Object[] toArray() {
        Object[] result = new Object[count];
        int i = 0;
        DoubleNode<T> current = head;
        while (current != null) {
            result[i++] = current.getElement();
            current = current.getNext();
        }
        return result;
    }

    // ---------- Iterador (inner class) ----------
    /**
     * Iterador do primeiro para o último nó, sem suporte para remoção.
     * Se a lista for modificada durante a iteração, hasNext() e next() lançam
     * {@link ConcurrentModificationException}.
     */
    private class BasicIterator implements Iterator<T> {

        /** Nó cujo elemento será devolvido pelo próximo next(). */
        private DoubleNode<T> current = head;

        /** Valor de modCount quando o iterador foi criado. */
        private final int expectedModCount = modCount;

        /** Verifica se a lista foi modificada desde a criação do iterador. */
        private void checkModification() {
            if (modCount != expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override
        public boolean hasNext() {
            checkModification();
            return current != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T element = current.getElement();
            current = current.getNext();
            return element;
        }
    }
}