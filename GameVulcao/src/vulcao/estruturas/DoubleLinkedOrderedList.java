package vulcao.estruturas;

/**
 * Lista ordenada duplamente ligada: a posição de cada elemento é dada pelo seu compareTo.
 * Elementos iguais ficam pela ordem em que foram inseridos.
 *
 * @param <T> tipo dos elementos, que têm de ser comparáveis
 */
public class DoubleLinkedOrderedList<T extends Comparable<T>>
        extends DoubleLinkedList<T> implements OrderedListADT<T> {

    /** Cria uma lista ordenada vazia. */
    public DoubleLinkedOrderedList() {
        super();
    }

    @Override
    public void add(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);

        // 1) lista vazia
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            count++;
            modCount++;
            return;
        }

        // 2) procurar o primeiro nó cujo elemento é MAIOR que o novo
        //    (empates ficam depois dos existentes: inserção estável)
        DoubleNode<T> current = head;
        while (current != null && element.compareTo(current.getElement()) >= 0) {
            current = current.getNext();
        }

        if (current == null) {
            // 3) nenhum é maior: insere no fim
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            tail = newNode;
        } else if (current == head) {
            // 4) é menor que todos: insere à frente
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        } else {
            // 5) insere antes de current, no meio
            DoubleNode<T> before = current.getPrevious();
            newNode.setPrevious(before);
            newNode.setNext(current);
            before.setNext(newNode);
            current.setPrevious(newNode);
        }
        count++;
        modCount++;
    }
}