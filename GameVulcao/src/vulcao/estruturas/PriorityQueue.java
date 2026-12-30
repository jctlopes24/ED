package vulcao.estruturas;

public class PriorityQueue<T> extends ArrayHeap<PriorityQueueNode<T>> {

    public PriorityQueue() {
        super();
    }

    public void addElement(T object, int priority) {
        PriorityQueueNode<T> node = new PriorityQueueNode<>(object, priority);
        super.addElement(node);
    }

    public T removeNext() {
        PriorityQueueNode<T> temp = super.removeMin();
        return temp.getElement();
    }
}