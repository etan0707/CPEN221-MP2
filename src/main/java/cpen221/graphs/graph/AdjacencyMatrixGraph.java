package cpen221.graphs.graph;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

// TODO: Add documentation (Task 2)
public class AdjacencyMatrixGraph<V extends Vertex, E extends Edge<V>>
        implements Graph<V, E> {

    /**
     * Create a graph given a set of vertices and a set of edges.
     */

    private final Set<V> vertices;
    private final Set<E> edges;
    private final Integer[][] adjacencyMatrix;

    public AdjacencyMatrixGraph(Set<V> vertices, Set<E> edges) {
        this.vertices = vertices;
        this.edges = edges;

        Integer[][] tempMatrix = new Integer[vertices.size()][vertices.size()];

        for (int row = 0; row < vertices.size(); row++) {
            for (int col = 0; col < vertices.size(); col++) {

                if (row == col) {
                    tempMatrix[row][col] = 0;
                }
                else {
                    for (E edge : this.edges) {
                        if (edge.v1().id() == col + 1 && edge.v2().id() == row + 1) {
                            tempMatrix[row][col] = 1;
                            break;
                        }
                        else if (edge.v1().id() == row + 1 && edge.v2().id() == col + 1) {
                            tempMatrix[row][col] = 1;
                            break;
                        }
                        else {
                            tempMatrix[row][col] = 0;
                        }
                    }
                }
            }
        }
        this.adjacencyMatrix = tempMatrix;
    }

    @Override
    public boolean hasVertex(V v) {
        return this.vertices.contains(v);
    }

    @Override
    public boolean hasEdge(E e) {
        return this.edges.contains(e);
    }

    @Override
    public boolean hasEdge(V v1, V v2) {
        for (E edge : edges) {
            if (edge.distinctVertex(v1) == (v2)){
                return true;
            }
        }
        return false;
    }

    @Override
    public double edgeLength(V v1, V v2) {
        if (!hasEdge(v1, v2)) {
            return 0;
        }

        for (E edge : edges) {
            if (edge.distinctVertex(v1) == v2) {
                return edge.length();
            }
        }
        return 0;
    }

    @Override
    public double edgeLengthSum() {
        double sum = 0;
        for (E edge : edges) {
            sum += edge.length();
        }
        return sum;
    }

    @Override
    public E getEdge(V v1, V v2) {
        if (!hasEdge(v1, v2)) {
            return null;
        }
        for (E edge : edges) {
            if (edge.distinctVertex(v1) == v2) {
                return edge;
            }
        }
        return null;
    }

    @Override
    public Set<V> getVertices() {
        return this.vertices;
    }

    @Override
    public Set<E> getEdges() {
        return this.edges;
    }

    @Override
    public Set<E> getEdges(V v) {
        Set<E> edgeSet = new HashSet<>();

        for (E edge : this.edges) {
            if (edge.v1().equals(v) || edge.v2().equals(v)) {
                edgeSet.add(edge);
            }
        }
        return edgeSet;
    }

    @Override
    public Map<V, E> getNeighbours(V v) {
        Map<V, E> neighbours = new HashMap<>();

        for (E edge : this.edges) {
            if (edge.v1().equals(v)) {
                neighbours.put(edge.v2(), edge);
            }
            if (edge.v2().equals(v)) {
                neighbours.put(edge.v1(), edge);
            }
        }
        return neighbours;
    }

    @Override
    public double pathCost(List<V> path, PathCostType costType) {
        return 0;
    }

    @Override
    public List<V> minimumCostPath(V source, V sink, PathCostType costType) {
        return List.of();
    }

    @Override
    public double getDiameter(PathCostType costType) {
        return 0;
    }

    @Override
    public V getCenter(PathCostType costType) {
        return null;
    }

    @Override
    public Set<Set<V>> getComponents() {
        return Set.of();
    }
}
