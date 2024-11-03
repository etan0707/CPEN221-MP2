package cpen221.graphs.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


// TODO: Add documentation (Task 2)
public class AdjacencyMatrixGraph<V extends Vertex, E extends Edge<V>>
        implements Graph<V, E> {

    /**
     * Create a graph given a set of vertices and a set of edges.
     */

    private final Set<V> vertices;
    private final Set<E> edges;
    private final Integer[][] adjacencyMatrix;
    private List<V> ref;

    public AdjacencyMatrixGraph(Set<V> vertices, Set<E> edges) {
        this.vertices = new HashSet<>(vertices);
        this.edges = new HashSet<>(edges);
        ref = new ArrayList<>(this.vertices);
        this.ref = Collections.unmodifiableList(ref);

        Integer[][] tempMatrix = new Integer[vertices.size()][vertices.size()];

        for (int row = 0; row < vertices.size(); row++) {
            for (int col = 0; col < vertices.size(); col++) {
                if (row == col) {
                    tempMatrix[row][col] = 0;
                }

                else if (hasEdge(ref.get(row), ref.get(col))){
                    tempMatrix[row][col] = 1;
                }
                else {
                    tempMatrix[row][col] = 0;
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
        if (!hasVertex(v1) || !hasVertex(v2)) {
            return false;
        }

        boolean inEdges = false;
        for (E e : edges) {
            if (e.v1().equals(v1) && e.v2().equals(v2) || e.v2().equals(v1) && e.v1().equals(v2)) {
                inEdges = true;
            }
        }

        return inEdges;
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
        E foundEdge = null;

        for (E edge : edges) {
            if (edge.distinctVertex(v1) == v2 && edge.distinctVertex(v2) == v1 || edge.distinctVertex(v1) == v1 && edge.distinctVertex(v2) == v2) {
                foundEdge = edge;
            }
        }
        return foundEdge;
    }

    @Override
    public Set<V> getVertices() {
        return new HashSet<>(vertices);
    }

    @Override
    public Set<E> getEdges() {
        return new HashSet<>(edges);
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
        if (!hasVertex(v)) {
            return Collections.emptyMap();
        }

        Map<V, E> neighbours = new HashMap<>();

        for (int col = 0; col < vertices.size(); col++) {
            if (adjacencyMatrix[ref.indexOf(v)][col] == 1){
                neighbours.put(ref.get(col), getEdge(ref.get(col), v));
            }
        }

        return neighbours;
    }

    @Override
    public double pathCost(List<V> path, PathCostType costType) {
        double sum = 0;
        double maxEdge = 0;

        if (costType == PathCostType.SUM_EDGES) {
            for (int index = 0; index < path.size() - 1; index++) {
                sum += edgeLength(path.get(index), path.get(index + 1));
            }
            return sum;
        }

        if (costType == PathCostType.MAX_EDGE) {
            for (int index = 0; index < path.size() - 1; index++) {
                if (edgeLength(path.get(index), path.get(index + 1)) > maxEdge) {
                    maxEdge = edgeLength(path.get(index), path.get(index + 1));
                }
            }
            return maxEdge;
        }

        return 0;
    }

    private static List<Boolean> boolFalseList(int size) {
        List<Boolean> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(false);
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

//    Comparator<E> com = new Comparator<E>() {
//        public int compare(E e1, E e2){
//            if (e1.length() < e2.length()) {
//                return -1;
//            }
//            else return 1;
//        }
//    };

    private List<V> reconstructPath (List<V> ref, List<V> path, V source, V sink){
        List<V> reconstructedPath = new ArrayList<>();

        V currentVertex = sink;
        V nextVertex;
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
        //PriorityQueue<E> pq = new PriorityQueue<>(edges.size(), com);

        List<V> path = new ArrayList<>();
        double[] cost = new double[ref.size()];
        List<Boolean> checked = boolFalseList(ref.size());

        for (int i = 0; i < vertices.size(); i++) {
            path.add(null);
        }
        Arrays.fill(cost, 0);

        V currentVertex = source;
        int currentIndex = ref.indexOf(currentVertex);

        while (checked.contains(false)) {
            checked.set(currentIndex, true);
            currentVertex = ref.get(currentIndex);

            for (V vertex : getNeighbours(currentVertex).keySet()) {
                if (!checked.get(ref.indexOf(vertex))) {

                    int index = ref.indexOf(vertex);
                    E currentEdge = getEdge(currentVertex, vertex);

                    if(costType == PathCostType.SUM_EDGES){
                        if(cost[currentIndex] + currentEdge.length() < cost[index] || cost[ref.indexOf(vertex)] == 0) {

                            path.set(index, currentVertex);
                            cost[index] = cost[currentIndex] + currentEdge.length();
                        }

                    }

                    if (costType == PathCostType.MAX_EDGE){
                        //if (cost[index] == 0 || currentEdge.length() > cost[index]) {
                        path.set(index, currentVertex);
                        cost[index] = currentEdge.length();
                        //}
                    }
                }
            }
            currentIndex = lowestCostIndex(cost, checked);
        }

//        while (checked.contains(false)) {
//            checked.set(currentIndex, true);
//            currentVertex = ref.get(currentIndex);
//
//            Map<V, E> neighbours = getNeighbours(currentVertex);
//
//            for (V vertex : neighbours.keySet()) {
//                if (!checked.get(ref.indexOf(vertex))) {
//                    pq.add(neighbours.get(vertex));
//                }
//
//
//            }
//
//            E currentEdge = pq.poll();
//            V childVertex = ref.get(ref.indexOf(currentEdge.distinctVertex(currentVertex)));
//            int childIndex = ref.indexOf(childVertex);
//            int nextIndex = childIndex;
//
//            if (costType == PathCostType.SUM_EDGES) {
//                if (cost[currentIndex] + currentEdge.length() < cost[childIndex] || cost[childIndex] == 0){
//                    path.set(childIndex, currentVertex);
//                    cost[childIndex] = cost[currentIndex] + currentEdge.length();
//                }
//            }
//
//            if (costType == PathCostType.MAX_EDGE) {
//                path.set(childIndex, currentVertex);
//                cost[childIndex] = currentEdge.length();
//            }
//
//            currentIndex = nextIndex;
//        }

        return reconstructPath(ref, path, source, sink);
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
