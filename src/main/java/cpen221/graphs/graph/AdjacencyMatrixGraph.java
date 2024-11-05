package cpen221.graphs.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;


public class AdjacencyMatrixGraph<V extends Vertex, E extends Edge<V>>
    implements Graph<V, E> {

    /**
     * Create a graph given a set of vertices and a set of edges.
     */

    private final Set<V> vertices;
    private final Set<E> edges;
    private final Double[][] adjacencyMatrix;
    private List<V> ref;

    public AdjacencyMatrixGraph(Set<V> vertices, Set<E> edges) {
        this.vertices = new HashSet<>(vertices);
        this.edges = new HashSet<>(edges);
        ref = new ArrayList<>(this.vertices);
        this.ref = Collections.unmodifiableList(ref);

        Double[][] tempMatrix = new Double[vertices.size()][vertices.size()];

        for (int row = 0; row < vertices.size(); row++) {
            for (int col = 0; col < vertices.size(); col++) {
                if (row == col) {
                    tempMatrix[row][col] = 0.0;
                } else if (hasEdge(ref.get(row), ref.get(col))) {
                    tempMatrix[row][col] = getEdge(ref.get(row), ref.get(col)).length();
                } else {
                    tempMatrix[row][col] = Double.POSITIVE_INFINITY;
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
            if (edge.distinctVertex(v1) == v2 && edge.distinctVertex(v2) == v1 ||
                edge.distinctVertex(v1) == v1 && edge.distinctVertex(v2) == v2) {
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
            if (adjacencyMatrix[ref.indexOf(v)][col] > 0 && adjacencyMatrix[ref.indexOf(v)][col] < Double.POSITIVE_INFINITY) {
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

    private List<V> reconstructPath(List<V> ref, List<V> path, V source, V sink) {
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
        if (source.equals(sink)) {
            return List.of();
        }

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

                    if (costType == PathCostType.SUM_EDGES) {
                        if (cost[currentIndex] + currentEdge.length() < cost[index] ||
                            cost[ref.indexOf(vertex)] == 0) {

                            path.set(index, currentVertex);
                            cost[index] = cost[currentIndex] + currentEdge.length();
                        }
                    }

                    if (costType == PathCostType.MAX_EDGE) {
                        path.set(index, currentVertex);
                        cost[index] = currentEdge.length();
                    }
                }
            }
            currentIndex = lowestCostIndex(cost, checked);
        }
        return reconstructPath(ref, path, source, sink);
    }

//    @Override
//    public double getDiameter(PathCostType costType) {
//        return 0;
//    }
//
//    @Override
//    public V getCenter(PathCostType costType) {
//        return null;
//    }

    /*************Tragedy in progress*************/

    public List<V> minimumCostPath(V source, V sink, PathCostType costType, Set<V> component) {
        if (source.equals(sink)) {
            return List.of();
        }

        List<V> path = new ArrayList<>();
        double[] cost = new double[component.size()];
        List<Boolean> checked = boolFalseList(component.size());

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

                    if (costType == PathCostType.SUM_EDGES) {
                        if (cost[currentIndex] + currentEdge.length() < cost[index] ||
                            cost[ref.indexOf(vertex)] == 0) {

                            path.set(index, currentVertex);
                            cost[index] = cost[currentIndex] + currentEdge.length();
                        }
                    }

                    if (costType == PathCostType.MAX_EDGE) {
                        path.set(index, currentVertex);
                        cost[index] = currentEdge.length();
                    }
                }
            }
            currentIndex = lowestCostIndex(cost, checked);
        }
        return reconstructPath(ref, path, source, sink);
    }

    private Map<V, Double> getEccentricity(PathCostType costType, Set<V> component) {
        Map<V, Double> eccentricities = new HashMap<>();


        //List<V> searched = new ArrayList<>();
        for (V v1 : component) {
            double longest = 0;
            for (V v2 :component) {
                if (!v1.equals(v2)) {
                    if (costType == PathCostType.SUM_EDGES) {
                        double cost = pathCost(minimumCostPath(v1, v2, costType, component), costType);

                        if (cost > longest) {
                            longest = cost;
                        }
                    }

                    if (costType == PathCostType.MAX_EDGE) {
                        double cost = pathCost(minimumCostPath(v1, v2, costType, component), costType);

                        if (cost > longest) {
                            longest = cost;
                        }
                    }
                }
            }
            eccentricities.put(v1, longest);
        }
        return eccentricities;
    }

    private Set<V> getLargestComponent() {

        Set<V> component = new HashSet<>();
        Set<Set<V>> allComponents = getComponents();

        if (allComponents.size() > 1){
            int largestComponentSize = 0;
            for (Set<V> set : allComponents) {
                if (set.size() > largestComponentSize ) {
                    largestComponentSize = set.size();
                    component.clear();
                    component.addAll(set);
                }
            }
            return component;
        }
        return allComponents.iterator().next();
    }

    @Override
    public double getDiameter(PathCostType costType) {


        Map<V, Double> eccentricity = getEccentricity(costType, getLargestComponent());

        Collection<Double> temp = eccentricity.values();
        List<Double> costs = new ArrayList<>(temp);
        costs.sort(Collections.reverseOrder());

        return costs.getFirst();
    }

    /**
     *
     * @param costType
     * @return in the case of multiple equal centers, will return vertex with smallest id.
     */

    @Override
    public V getCenter(PathCostType costType) {
        Map<V, Double> eccentricityMap = getEccentricity(costType, getLargestComponent());

        Collection<Double> temp = eccentricityMap.values();
        List<Double> eccentricities = new ArrayList<>(temp);
        Collections.sort(eccentricities);

        for (V vertex : eccentricityMap.keySet()) {
            if (eccentricityMap.get(vertex) - eccentricities.getFirst() <= 0.00001){
                return vertex;
            }
        }

        return null;
    }



    public Set<Set<V>> getComponents() {
        Set<Set<V>> allComponents = new HashSet<>();

        List<V> ref = new ArrayList<>(this.getVertices());
        List<Boolean> checked = boolFalseList(ref.size());
        Queue<V> queue = new LinkedList<>();

        Set<V> currentComponent = new HashSet<>();

        while (checked.contains(false)) {

            queue.offer(ref.get(checked.indexOf(false)));
            currentComponent.clear();

            while (!queue.isEmpty()) {
                V currentVertex = queue.poll();
                checked.set(ref.indexOf(currentVertex), true);
                currentComponent.add(currentVertex);

                for (V vertex : getNeighbours(currentVertex).keySet()) {
                    if (!checked.get(ref.indexOf(vertex))) {
                        queue.offer(vertex);
                    }
                }
            }
            allComponents.add(new HashSet<>(currentComponent));
        }

        return allComponents;
    }
}
