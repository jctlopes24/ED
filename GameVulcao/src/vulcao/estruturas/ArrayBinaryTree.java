package vulcao.estruturas;

import java.util.Iterator;

/**
 * Árvore binária guardada num array. A raiz está na posição 0 e, para um nó na posição n,
 * o filho esquerdo está em 2n + 1 e o direito em 2(n + 1).
 *
 * <p>Os elementos ocupam as posições 0 a count - 1, sem buracos (árvore completa),
 * que é o caso da heap. As posições livres têm de estar a null.</p>
 *
 * @param <T> tipo dos elementos
 */
public class ArrayBinaryTree<T> implements BinaryTreeADT<T> {

    /** Capacidade inicial do array. */
    private static final int CAPACITY = 50;

    /** Número de elementos na árvore. */
    protected int count;

    /** Elementos da árvore, pela ordem dos níveis. */
    protected T[] tree;

    /** Cria uma árvore vazia. */
    @SuppressWarnings("unchecked")
    public ArrayBinaryTree() {
        count = 0;
        tree = (T[]) new Object[CAPACITY];
    }

    /**
     * Cria uma árvore só com a raiz.
     *
     * @param element elemento que fica na raiz
     */
    public ArrayBinaryTree(T element) {
        this();
        count = 1;
        tree[0] = element;
    }

    /**
     * Devolve o elemento da raiz.
     *
     * @return elemento da raiz
     * @throws EmptyCollectionException se a árvore estiver vazia
     */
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

    /**
     * Procura um elemento (comparação com equals).
     *
     * @param targetElement elemento procurado
     * @return o elemento guardado na árvore
     * @throws ElementNotFoundException se o elemento não existir
     */
    @Override
    public T find(T targetElement) {
        int index = findIndex(targetElement);
        if (index < 0) {
            throw new ElementNotFoundException("binary tree");
        }
        return tree[index];
    }

    /**
     * Pesquisa linear da posição de um elemento.
     *
     * @param targetElement elemento procurado
     * @return posição no array, ou -1 se não existir
     */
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

    /**
     * Travessia em-ordem recursiva: filho esquerdo, nó, filho direito.
     *
     * @param node     posição do nó onde começa
     * @param tempList lista onde ficam os elementos visitados
     */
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

    /**
     * Travessia pré-ordem recursiva: nó, filho esquerdo, filho direito.
     *
     * @param node     posição do nó onde começa
     * @param tempList lista onde ficam os elementos visitados
     */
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

    /**
     * Travessia pós-ordem recursiva: filho esquerdo, filho direito, nó.
     *
     * @param node     posição do nó onde começa
     * @param tempList lista onde ficam os elementos visitados
     */
    protected void postorder(int node, UnorderedListADT<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            postorder(node * 2 + 1, tempList);
            postorder((node + 1) * 2, tempList);
            tempList.addToRear(tree[node]);
        }
    }

    /**
     * Travessia nível-ordem, com uma fila de posições por visitar.
     * As posições sem elemento são ignoradas.
     *
     * @return iterador pelos elementos, nível a nível
     */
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

    /** Duplica a capacidade do array, mantendo os elementos nas mesmas posições. */
    @SuppressWarnings("unchecked")
    protected void expandCapacity() {
        T[] larger = (T[]) new Object[tree.length * 2];
        for (int i = 0; i < tree.length; i++) {
            larger[i] = tree[i];
        }
        tree = larger;
    }

    /**
     * Representação por nível-ordem, por exemplo {@code [A, B, C]}.
     *
     * @return texto com os elementos
     */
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
