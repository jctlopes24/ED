package vulcao.estruturas;

public class PriorityQueueNode<T> implements Comparable<PriorityQueueNode<T>> {

    private static int nextorder = 0;

    private final int priority;
    private final int order;
    private final T element;

    public PriorityQueueNode(T obj, int prio) {
        element = obj;
        priority = prio;
        order = nextorder;
        nextorder++;
    }

    public T getElement() {
        return element;
    }

    public int getPriority() {
        return priority;
    }

    public int getOrder() {
        return order;
    }

    @Override
    public int compareTo(PriorityQueueNode<T> obj) {
        int result;
        if (priority > obj.getPriority()) {
            result = 1;
        } else if (priority < obj.getPriority()) {
            result = -1;
        } else if (order > obj.getOrder()) {
            result = 1;
        } else {
            result = -1;
        }
        return result;
    }

    @Override
    public String toString() {
        return element + " (prioridade " + priority + ", ordem " + order + ")";
    }
}