package vulcao.estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Pilha implementada com uma lista simplesmente ligada. O último elemento a entrar é o primeiro a sair.
 *
 * @param <T> tipo dos elementos
 */
public class LinkedStack<T> implements StackADT<T>, Iterable<T> {

    /** Topo da pilha (próximo a sair). */
    private LinearNode<T> top;

    /** Número de elementos na pilha. */
    private int count;

    /** Cria uma pilha vazia. */
    public LinkedStack() {
        top = null;
        count = 0;
    }

    @Override
    public void push(T element) {
        LinearNode<T> node = new LinearNode<>(element);
        node.setNext(top);
        top = node;
        count++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Stack");
        }
        T result = top.getElement();
        top = top.getNext();
        count--;
        return result;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Stack");
        }
        return top.getElement();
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
     * Percorre a pilha do topo para a base, sem a alterar
     * (útil para mostrar, por exemplo, os recursos disponíveis).
     *
     * @return iterador do topo para a base
     */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private LinearNode<T> current = top;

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
     * Representação do topo para a base, por exemplo {@code [3, 2, 1]}.
     *
     * @return texto com os elementos
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (LinearNode<T> n = top; n != null; n = n.getNext()) {
            sb.append(n.getElement());
            if (n.getNext() != null) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}