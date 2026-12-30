package vulcao.estruturas;

/**
 * Lista não ordenada duplamente ligada: o utilizador decide onde inserir
 * (frente, fim ou depois de um elemento existente).
 *
 * @param <T> tipo dos elementos
 */
public class DoubleLinkedUnorderedList<T>
        extends DoubleLinkedList<T> implements UnorderedListADT<T> {

    /** Cria uma lista não ordenada vazia. */
    public DoubleLinkedUnorderedList() {
        super();
    }

    @Override
    public void addToFront(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        }
        count++;
        modCount++;
    }

    @Override
    public void addToRear(T element) {
        DoubleNode<T> newNode = new DoubleNode<>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
        count++;
        modCount++;
    }

    @Override
    public void addAfter(T element, T target) {
        DoubleNode<T> targetNode = findNode(target);
        if (targetNode == null) {
            throw new ElementNotFoundException("List");
        }

        DoubleNode<T> newNode = new DoubleNode<>(element);
        DoubleNode<T> after = targetNode.getNext();

        newNode.setPrevious(targetNode);
        newNode.setNext(after);
        targetNode.setNext(newNode);

        if (after == null) {
            tail = newNode;               // inseriu depois do último
        } else {
            after.setPrevious(newNode);
        }
        count++;
        modCount++;
    }
}