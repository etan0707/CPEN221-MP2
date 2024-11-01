package cpen221.graphs.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// TODO: Add documentation (Task 2)
public class AdjacencyListGraph<V extends Vertex, E extends Edge<V>>
        implements Graph<V, E> {
     // TODO: Implement this type using an adjacency list representation

    
    final private Set<E> edges = new HashSet<>();
    final private Map<V, Set<V>> adjacencyList = new HashMap<>();

    /* === TASK 1 === */

    @Override
    public boolean hasVertex(V v) {
        return adjacencyList.containsKey(v);
    }

    public boolean addVertex(V v) {
        if (!hasVertex(v)) {
            adjacencyList.put(v, new HashSet<>());
            return true;
        }
        return false;
    }

    @Override
    public boolean hasEdge(E e) {
        if (!hasVertex(e.v1()) || !hasVertex(e.v2())) {
            return false;
        }
        return adjacencyList.get(e.v1()).contains(e.v2());
    }

    @Override
    public boolean hasEdge(V v1, V v2) {
        if (!hasVertex(v1) && !hasVertex(v2)) {
            return false;
        }
        return adjacencyList.get(v1).contains(v2);
    }

    /**
     *
     * @param e both vertices in e must exist in adjacencyList
     * @return
     */
    public boolean addEdge(E e) {
        if (!hasVertex(e.v1()) || !hasVertex(e.v2()) || hasEdge(e)) {
            return false;
        }
        edges.add(e);
        adjacencyList.get(e.v1()).add(e.v2());
        adjacencyList.get(e.v2()).add(e.v1());
        return true;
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
        return adjacencyList.keySet();
    }

    @Override
    public Set<E> getEdges() {
        return edges;
    }

    @Override
    public Set<E> getEdges(V v) {
        Set<E> edgeSet = new HashSet<>();

        for (E edge : edges) {
            if (edge.v1().equals(v) || edge.v2().equals(v)) {
                edgeSet.add(edge);
            }
        }
        return edgeSet;
    }

    @Override
    public Map<V, E> getNeighbours(V v) {
        Map<V, E> neighbours = new HashMap<>();

        for (E edge : edges) {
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

        double cost = 0;
        double maxCost = 0;

        if (costType.equals(PathCostType.SUM_EDGES)) {

            for (int i = 0; i < path.size() - 1; i++) {
                cost += this.getEdge(path.get(i), path.get(i + 1)).length();
            }
            return cost;
        }

        else {
            for (int i = 0; i < path.size() - 1; i++) {
                if (maxCost < this.getEdge(path.get(i), path.get(i + 1)).length()) {
                    maxCost = this.getEdge(path.get(i), path.get(i + 1)).length();
                }
            }
            return  maxCost;
        }
    }


    private static List<Boolean> boolFalseList(int size) {
        List<Boolean> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(false);
        }

        return list;
    }
    private List<V> blankVertexList (int size){
        List<V> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(null);
        }
        return list;
    }


    private static int lowestCostIndex(double[] costArray, List<Boolean> boolList) {
        int minIndex = -1;
        double minValue = Double.MAX_VALUE;

        for (int i = 0; i < costArray.length; i++) {
            if (costArray[i] < minValue && !boolList.get(i) && costArray[i] != 0) {
                minIndex = i;
                minValue = costArray[i];
            }
        }
        return minIndex;
    }

    private List<V> reconstructPath (List<V> ref, List<V> path, double[] cost, V source, V sink){
        List<V> reconstructedPath = new ArrayList<>();

        V currentVertex = sink;
        V nextVertex = null;
        int nextIndex = ref.indexOf(currentVertex);
        while (!reconstructedPath.contains(source)) {
            currentVertex = ref.get(nextIndex);
            reconstructedPath.add(currentVertex);

            nextVertex = path.get(ref.indexOf(currentVertex));
            nextIndex = ref.indexOf(nextVertex);


        }
        Collections.reverse(reconstructedPath);

        return reconstructedPath;
    }




    @Override
    public List<V> minimumCostPath(V source, V sink, PathCostType costType) {


        List<V> ref = new ArrayList<>(this.getVertices());
        List<V> path = new ArrayList<>();

        for (int i = 0; i < adjacencyList.size(); i++) {
            path.add(null);
        }
        List<Boolean> checked = boolFalseList(ref.size());
        double[] cost = new double[ref.size()];
        Arrays.fill(cost, 0);

        V currentVertex = source;
        int currentIndex = ref.indexOf(currentVertex);

        while (checked.contains(false)) {
            checked.set(currentIndex, true);
            currentVertex = ref.get(currentIndex);

            for (V vertex : adjacencyList.get(currentVertex)) {
                if (!checked.get(ref.indexOf(vertex))) {

                    int index = ref.indexOf(vertex);
                    E currentEdge = getEdge(currentVertex, vertex);

                    if(cost[ref.indexOf(currentVertex)] + currentEdge.length() < cost[index] || cost[ref.indexOf(vertex)] == 0) {

                        path.set(index, currentVertex);
                        cost[index] = cost[ref.indexOf(currentVertex)] + currentEdge.length();
                    }
                }
            }
            currentIndex = lowestCostIndex(cost, checked);

        }


        return reconstructPath(ref, path, cost, source, sink);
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

    /* === TASK 2 === */
    public boolean removeEdge(E e) {
        if (!hasEdge(e)) {
            return false;
        }
        else {
            edges.remove(e);
        }
        return false;
    }

    public boolean removeEdge(V v1, V v2) {

        for (E edge : edges) {
            if (edge.distinctVertex(v1) == (v2)){
                edges.remove(edge);
                return true;
            }
        }
        return false;
    }

    public boolean removeVertex(V v) {
        if (!hasVertex(v)) {
            return false;
        }
        //vertices.remove(v);
        return true;
    }

}
