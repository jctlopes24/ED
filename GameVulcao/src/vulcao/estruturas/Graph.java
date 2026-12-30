package vulcao.estruturas;

import java.util.Arrays;
import java.util.Iterator;

public class Graph<T> implements GraphADT<T> {

    protected static final int DEFAULT_CAPACITY = 10;

    protected int numVertices;
    protected boolean[][] adjMatrix = new boolean[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
    @SuppressWarnings("unchecked")
    protected T[] vertices = (T[]) new Object[DEFAULT_CAPACITY];

    @Override
    public void addVertex(T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }
        vertices[numVertices] = vertex;
        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = false;
            adjMatrix[i][numVertices] = false;
        }
        numVertices++;
    }

    protected void expandCapacity() {
        int capacity = vertices.length * 2;
        vertices = Arrays.copyOf(vertices, capacity);
        boolean[][] larger = new boolean[capacity][capacity];
        for (int i = 0; i < numVertices; i++) {
            System.arraycopy(adjMatrix[i], 0, larger[i], 0, numVertices);
        }
        adjMatrix = larger;
    }

    @Override
    public void removeVertex(T vertex) {
        int index = getIndex(vertex);
        if (index != -1) {
            removeIndex(index);
        }
    }

    protected void removeIndex(int index) {
        numVertices--;
        int moved = numVertices - index;
        System.arraycopy(vertices, index + 1, vertices, index, moved);
        vertices[numVertices] = null;
        System.arraycopy(adjMatrix, index + 1, adjMatrix, index, moved);
        adjMatrix[numVertices] = new boolean[vertices.length];
        for (int i = 0; i < numVertices; i++) {
            System.arraycopy(adjMatrix[i], index + 1, adjMatrix[i], index, moved);
        }
    }

    @Override
    public void addEdge(T vertex1, T vertex2) {
        setEdge(getIndex(vertex1), getIndex(vertex2), true);
    }

    @Override
    public void removeEdge(T vertex1, T vertex2) {
        setEdge(getIndex(vertex1), getIndex(vertex2), false);
    }

    protected void setEdge(int i, int j, boolean connected) {
        if (i != -1 && j != -1) {
            adjMatrix[i][j] = connected;
            adjMatrix[j][i] = connected;
        }
    }

    @Override
    public Iterator<T> iteratorBFS(T startVertex) {
        DoubleLinkedUnorderedList<T> result = new DoubleLinkedUnorderedList<>();
        int start = getIndex(startVertex);
        if (start != -1) {
            LinkedQueue<Integer> queue = new LinkedQueue<>();
            boolean[] visited = new boolean[numVertices];
            queue.enqueue(start);
            visited[start] = true;
            while (!queue.isEmpty()) {
                int x = queue.dequeue();
                result.addToRear(vertices[x]);
                for (int i = 0; i < numVertices; i++) {
                    if (adjMatrix[x][i] && !visited[i]) {
                        queue.enqueue(i);
                        visited[i] = true;
                    }
                }
            }
        }
        return result.iterator();
    }

    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        DoubleLinkedUnorderedList<T> result = new DoubleLinkedUnorderedList<>();
        int start = getIndex(startVertex);
        if (start != -1) {
            visit(start, new boolean[numVertices], result);
        }
        return result.iterator();
    }

    private void visit(int x, boolean[] visited, DoubleLinkedUnorderedList<T> result) {
        visited[x] = true;
        result.addToRear(vertices[x]);
        for (int i = 0; i < numVertices; i++) {
            if (adjMatrix[x][i] && !visited[i]) {
                visit(i, visited, result);
            }
        }
    }

    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
        DoubleLinkedUnorderedList<T> path = new DoubleLinkedUnorderedList<>();
        int start = getIndex(startVertex);
        int target = getIndex(targetVertex);
        if (start != -1 && target != -1) {
            int[] previous = new int[numVertices];
            if (distances(start, previous)[target] < Double.POSITIVE_INFINITY) {
                for (int i = target; i != -1; i = previous[i]) {
                    path.addToFront(vertices[i]);
                }
            }
        }
        return path.iterator();
    }

    protected double weight(int i, int j) {
        return 1;
    }

    protected double[] distances(int start, int[] previous) {
        double[] distance = new double[numVertices];
        boolean[] done = new boolean[numVertices];
        Arrays.fill(distance, Double.POSITIVE_INFINITY);
        Arrays.fill(previous, -1);
        distance[start] = 0;
        for (int step = 0; step < numVertices; step++) {
            int u = -1;
            for (int i = 0; i < numVertices; i++) {
                if (!done[i] && (u == -1 || distance[i] < distance[u])) {
                    u = i;
                }
            }
            done[u] = true;
            for (int z = 0; z < numVertices; z++) {
                if (adjMatrix[u][z] && distance[u] + weight(u, z) < distance[z]) {
                    distance[z] = distance[u] + weight(u, z);
                    previous[z] = u;
                }
            }
        }
        return distance;
    }

    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

    @Override
    public boolean isConnected() {
        if (isEmpty()) {
            return false;
        }
        for (double distance : distances(0, new int[numVertices])) {
            if (distance == Double.POSITIVE_INFINITY) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int size() {
        return numVertices;
    }

    protected int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < numVertices; i++) {
            result.append(vertices[i]).append(": ");
            result.append(Arrays.toString(Arrays.copyOf(adjMatrix[i], numVertices))).append('\n');
        }
        return result.toString();
    }
}