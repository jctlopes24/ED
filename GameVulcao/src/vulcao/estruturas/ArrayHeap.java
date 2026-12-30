package vulcao.estruturas;

public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {

    public ArrayHeap() {
        super();
    }

    @Override
    public void addElement(T obj) {
        if (count == tree.length) {
            expandCapacity();
        }
        tree[count] = obj;
        count++;
        if (count > 1) {
            heapifyAdd();
        }
    }

    private void heapifyAdd() {
        int next = count - 1;
        T temp = tree[next];
        while (next != 0 && compare(temp, tree[(next - 1) / 2]) < 0) {
            tree[next] = tree[(next - 1) / 2];
            next = (next - 1) / 2;
        }
        tree[next] = temp;
    }

    @Override
    public T removeMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("heap");
        }
        T minElement = tree[0];
        tree[0] = tree[count - 1];
        tree[count - 1] = null;
        count--;
        if (count > 1) {
            heapifyRemove();
        }
        return minElement;
    }

    private void heapifyRemove() {
        int node = 0;
        T temp = tree[node];
        int next = smallerChild(node);
        while (next < count && compare(tree[next], temp) < 0) {
            tree[node] = tree[next];
            node = next;
            next = smallerChild(node);
        }
        tree[node] = temp;
    }

    private int smallerChild(int node) {
        int left = 2 * node + 1;
        int right = 2 * (node + 1);
        if (left >= count) {
            return count;
        }
        if (right >= count || compare(tree[left], tree[right]) < 0) {
            return left;
        }
        return right;
    }

    @Override
    public T findMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("heap");
        }
        return tree[0];
    }

    @SuppressWarnings("unchecked")
    private int compare(T a, T b) {
        return ((Comparable<T>) a).compareTo(b);
    }
}
