package vulcao.estruturas;

public class Network<T> extends Graph<T> implements NetworkADT<T> {

    private double[][] weights = new double[DEFAULT_CAPACITY][DEFAULT_CAPACITY];

    @Override
    protected void expandCapacity() {
        super.expandCapacity();
        double[][] larger = new double[vertices.length][vertices.length];
        for (int i = 0; i < numVertices; i++) {
            System.arraycopy(weights[i], 0, larger[i], 0, numVertices);
        }
        weights = larger;
    }

    @Override
    protected void removeIndex(int index) {
        super.removeIndex(index);
        int moved = numVertices - index;
        System.arraycopy(weights, index + 1, weights, index, moved);
        weights[numVertices] = new double[vertices.length];
        for (int i = 0; i < numVertices; i++) {
            System.arraycopy(weights[i], index + 1, weights[i], index, moved);
        }
    }

    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge(vertex1, vertex2, 1);
    }

    @Override
    public void addEdge(T vertex1, T vertex2, double weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("O peso não pode ser negativo.");
        }
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);
        if (i != -1 && j != -1) {
            setEdge(i, j, true);
            weights[i][j] = weight;
            weights[j][i] = weight;
        }
    }

    @Override
    protected double weight(int i, int j) {
        return weights[i][j];
    }

    public double getEdgeWeight(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);
        boolean exists = i != -1 && j != -1 && adjMatrix[i][j];
        return exists ? weights[i][j] : Double.POSITIVE_INFINITY;
    }

    @Override
    public double shortestPathWeight(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);
        if (i == -1 || j == -1) {
            return Double.POSITIVE_INFINITY;
        }
        return distances(i, new int[numVertices])[j];
    }
}