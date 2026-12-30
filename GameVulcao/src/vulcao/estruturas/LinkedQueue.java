package vulcao.estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Fila implementada com uma lista simplesmente ligada. O primeiro elemento a entrar é o primeiro a sair.
 *
 * @param <T> tipo dos elementos
 */
public class LinkedQueue<T> implements QueueADT<T>, Iterable<T> {

    /** Frente da fila (próximo a sair). */
    private LinearNode<T> head;

    /** Fim da fila (último a entrar). */
    private LinearNode<T> tail;

    /** Número de elementos na fila. */
    private int count;

    /** Cria uma fila vazia. */
    public LinkedQueue() {
        head = null;
        tail = null;
        count = 0;
    }

    @Override
    public void enqueue(T element) {
        LinearNode<T> node = new LinearNode<>(element);
        if (isEmpty()) {
            head = node;
        } else {
            tail.setNext(node);
        }
        tail = node;
        count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Queue");
        }
        T result = head.getElement();
        head = head.getNext();
        count--;
        if (isEmpty()) {
            tail = null;
        }
        return result;
    }

    @Override
    public T first() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Queue");
        }
        return head.getElement();
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    /**
     * Percorre a fila da frente para o fim, sem a alterar.
     *
     * @return iterador da frente para o fim
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private LinearNode<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                T element = current.getElement();
                current = current.getNext();
                return element;
            }
        };
    }

    /**
     * Representação da frente para o fim, por exemplo {@code [a, b, c]}.
     *
     * @return texto com os elementos
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (LinearNode<T> n = head; n != null; n = n.getNext()) {
            sb.append(n.getElement());
            if (n.getNext() != null) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}