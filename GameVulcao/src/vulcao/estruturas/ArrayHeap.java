package vulcao.estruturas;

/**
 * Minheap guardada num array. O pai do nó na posição n está em (n - 1) / 2.
 *
 * <p>addElement e removeMin são O(log n); findMin é O(1). Os elementos têm de implementar
 * Comparable e a sua ordem não pode mudar enquanto estiverem na heap.</p>
 *
 * @param <T> tipo dos elementos
 */
public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {

    /** Cria uma heap vazia. */
    public ArrayHeap() {
        super();
    }

    /**
     * Adiciona um elemento na próxima posição livre e sobe-o até ao seu lugar.
     *
     * @param obj elemento a adicionar
     * @throws ClassCastException se os elementos não forem comparáveis entre si
     */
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

    /** Repõe a ordem depois de adicionar: o último elemento sobe enquanto for menor que o pai. */
    private void heapifyAdd() {
        int next = count - 1;
        T temp = tree[next];
        while (next != 0 && compare(temp, tree[(next - 1) / 2]) < 0) {
            tree[next] = tree[(next - 1) / 2];
            next = (next - 1) / 2;
        }
        tree[next] = temp;
    }

    /**
     * Remove o menor elemento. A última folha passa para a raiz e desce até ao seu lugar.
     *
     * @return o menor elemento
     * @throws EmptyCollectionException se a heap estiver vazia
     */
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

    /** Repõe a ordem depois de remover: a raiz desce enquanto for maior que o menor dos filhos. */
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

    /**
     * Posição do menor filho de um nó.
     *
     * @param node posição do nó
     * @return posição do menor filho, ou count se o nó for uma folha
     */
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

    /**
     * Devolve o menor elemento sem o remover.
     *
     * @return o menor elemento
     * @throws EmptyCollectionException se a heap estiver vazia
     */
    @Override
    public T findMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("heap");
        }
        return tree[0];
    }

    /**
     * Compara dois elementos pela sua ordem natural.
     *
     * @param a um elemento
     * @param b outro elemento
     * @return negativo, zero ou positivo, como em compareTo
     */
    @SuppressWarnings("unchecked")
    private int compare(T a, T b) {
        return ((Comparable<T>) a).compareTo(b);
    }
}
