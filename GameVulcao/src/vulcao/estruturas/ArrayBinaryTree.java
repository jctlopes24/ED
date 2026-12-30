package vulcao.estruturas;

import java.util.Iterator;

public class ArrayBinaryTree<T> implements BinaryTreeADT<T> {

    private static final int CAPACITY = 50;

    protected int count;

    protected T[] tree;

    @SuppressWarnings("unchecked")
    public ArrayBinaryTree() {
        count = 0;
        tree = (T[]) new Object[CAPACITY];
    }

    public ArrayBinaryTree(T element) {
        this();
        count = 1;
        tree[0] = element;
    }

    @Override
    public T getRoot() {
        if (isEmpty()) {
            throw new EmptyCollectionException("binary tree");
        }
        return tree[0];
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
    public boolean contains(T targetElement) {
        return findIndex(targetElement) >= 0;
    }

    @Override
    public T find(T targetElement) {
        int index = findIndex(targetElement);
        if (index < 0) {
            throw new ElementNotFoundException("binary tree");
        }
        return tree[index];
    }

    private int findIndex(T targetElement) {
        for (int i = 0; i < count; i++) {
            if (targetElement.equals(tree[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public Iterator<T> iteratorInOrder() {
        UnorderedListADT<T> tempList = new DoubleLinkedUnorderedList<>();
        inorder(0, tempList);
        return tempList.iterator();
    }

    protected void inorder(int node, UnorderedListADT<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            inorder(node * 2 + 1, tempList);
            tempList.addToRear(tree[node]);
            inorder((node + 1) * 2, tempList);
        }
    }

    @Override
    public Iterator<T> iteratorPreOrder() {
        UnorderedListADT<T> tempList = new DoubleLinkedUnorderedList<>();
        preorder(0, tempList);
        return tempList.iterator();
    }

    protected void preorder(int node, UnorderedListADT<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            tempList.addToRear(tree[node]);
            preorder(node * 2 + 1, tempList);
            preorder((node + 1) * 2, tempList);
        }
    }

    @Override
    public Iterator<T> iteratorPostOrder() {
        UnorderedListADT<T> tempList = new DoubleLinkedUnorderedList<>();
        postorder(0, tempList);
        return tempList.iterator();
    }

    protected void postorder(int node, UnorderedListADT<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            postorder(node * 2 + 1, tempList);
            postorder((node + 1) * 2, tempList);
            tempList.addToRear(tree[node]);
        }
    }

    @Override
    public Iterator<T> iteratorLevelOrder() {
        QueueADT<Integer> nodes = new LinkedQueue<>();
        UnorderedListADT<T> results = new DoubleLinkedUnorderedList<>();
        nodes.enqueue(0);
        while (!nodes.isEmpty()) {
            int node = nodes.dequeue();
            if (node < tree.length && tree[node] != null) {
                results.addToRear(tree[node]);
                nodes.enqueue(node * 2 + 1);
                nodes.enqueue((node + 1) * 2);
            }
        }
        return results.iterator();
    }

    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] larger = (T[]) new Object[tree.length * 2];
        for (int i = 0; i < tree.length; i++) {
            larger[i] = tree[i];
        }
        tree = larger;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<T> it = iteratorLevelOrder();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}
