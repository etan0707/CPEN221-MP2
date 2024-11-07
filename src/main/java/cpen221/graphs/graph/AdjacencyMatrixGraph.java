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


/**
 * Immutable implementation of an adjacency matrix graph. Performs
 * basic graph operations.
 *
 * @param <V> the vertex type
 * @param <E> the edge type
 */

public class AdjacencyMatrixGraph<V extends Vertex, E extends Edge<V>>
    implements Graph<V, E> {

    /*
     * Rep Invariant:
     * 1) this.getVertices() does not contain null values
     * 2) this.getEdges() does not contain null values
     * 3) for all Vertex v in this.getVertices, this.getNeighbours().keySet does not contain null values
     * 4) there is only one unique edge between any connected vertices
     * 5) for all vertices in this.getVertices() each vertex has a unique id
     * 6) for all edges, endpoints of edge must be vertices in this.getVertices
     * 7) values in this.adjacencyMatrix must be in domain [0, Double.POSITIVE_INFINITY)
     */

    private final Set<V> vertices;
    private final Set<E> edges;
    private final Double[][] adjacencyMatrix;
    private List<V> ref;

    /*
    Abstract Function:

    For vertex i and vertex j in vertices, adjacencyMatrix[ref.indexOf(i)][ref.indexOf(j)] is the
    length of edge containing i and j as endpoints. If i == j, [ref.indexOf(i)][ref.indexOf(j)]
    is zero. Else, if edge is not in edges, value of
    adjacencyMatrix[ref.indexOf(i)][ref.indexOf(j)] is Double.POSITIVE.INFINITY.
     */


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

    /**
     * Checks for correct class representation
     * @throws IllegalArgumentException
     */
    private void checkRep() throws IllegalArgumentException {

        List<Integer> ids = new ArrayList<>();
        List<E> uniqueEdges = new ArrayList<>();

        for (V vertex : this.getVertices()) {
            if (vertex == null) {
                throw new IllegalArgumentException("vertex in this.getVertices is null");
            }

            for (V vertexNeighbours : this.getNeighbours(vertex).keySet()) {
                if (vertexNeighbours == null) {
                    throw new IllegalArgumentException(
                        "vertex in adjacencyListGraph values is null");
                }
            }

            if (ids.contains(vertex.id())) {
                throw new IllegalArgumentException(
                    "vertex in adjacencyListGraph contains duplicate vertex");
            }
            ids.add(vertex.id());
        }

        for (E edge : getEdges()) {
            if (edge == null) {
                throw new IllegalArgumentException("edge is null");
            }

            if (uniqueEdges.contains(edge)) {
                throw new IllegalArgumentException("multiple edges between same vertices");
            }
            uniqueEdges.add(edge);

            if (!getVertices().contains(edge.v1()) || !getVertices().contains(edge.v2())) {
                throw new IllegalArgumentException("Edge includes vertex that is not in graph");
            }
        }

        for (int row = 0; row < this.vertices.size(); row++) {
            for (int col = 0; col < this.vertices.size(); col++) {
                if (this.adjacencyMatrix[row][col] < 0) {
                    throw new IllegalArgumentException("Negative edge cost");
                }
            }
        }
    }

    /**
     * returns true if vertex v exists in graph and false otherwise.
     *
     * @param v vertex to search for.
     * @return true if vertex v is in graph and false otherwise.
     */
    @Override
    public boolean hasVertex(V v) {
        return this.vertices.contains(v);
    }

    /**
     * Returns true if edge e exists in graph and false otherwise.
     *
     * @param e edge to search for.
     * @return true if graph contains e, false otherwise.
     */
    @Override
    public boolean hasEdge(E e) {
        return this.edges.contains(e);
    }

    /**
     * Returns true if edge defined by vertices v1 and v2 exist in graph, false otherwise.
     *
     * @param v1 first vertex of edge to search for
     * @param v2 second vertex of edge to search for
     * @return true if edge defined by vertices v1 and v2 exist in graph, false otherwise.
     */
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

    /**
     * Returns the length of an edge in the graph given two end points of edge
     *
     * @param v1 first end point of edge
     * @param v2 second end point of edge
     * @return length of edge defined by end points v1 and v2. Returns 0 if edge does not
     * exist in graph.
     */
    @Override
    public double edgeLength(V v1, V v2) {
        if (!hasEdge(v1, v2)) {
            return 0;
        }

        return adjacencyMatrix[ref.indexOf(v1)][ref.indexOf(v2)];
    }

    /**
     * Returns the sum of all edge lengths in graph.
     *
     * @return sum of all edge lengths in graph. Returns 0 if graph has no edges.
     */
    @Override
    public double edgeLengthSum() {
        double sum = 0;
        for (E edge : edges) {
            sum += edge.length();
        }
        return sum;
    }

    /**
     * Returns the edge instance defined by end points v1 and v2.
     *
     * @param v1 first end point of edge, must satisfy getEdge(v1, v2) == true
     * @param v2 second end point of edge, must satisfy getEdge(v1, v2) == true
     * @return edge instance defined by end points v1 and v2.
     */
    @Override
    public E getEdge(V v1, V v2) {

        E foundEdge = null;
        for (E edge : edges) {
            if (edge.v1().equals(v1) && edge.v2().equals(v2) ||
                edge.v2().equals(v1) && edge.v1().equals(v2)) {
                foundEdge = edge;
            }
        }
        return foundEdge;
    }

    /**
     * @return Set containing all vertices in graph.
     */
    @Override
    public Set<V> getVertices() {
        return new HashSet<>(vertices);
    }

    /**
     * @return Set containing all edges in graph.
     */
    @Override
    public Set<E> getEdges() {
        return new HashSet<>(edges);
    }

    /**
     * Return a Set containing all edges which have vertex v as an end point.
     *
     * @param v end point of edge(s)
     * @return Set containing all edges which have vertex v as an end point. Returns empty set if v
     * does not exist in graph.
     */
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

    /**
     * Returns a Map where the key is the neighbouring vertex of v and the value is the edge
     * connecting v to its neighbouring vertex
     *
     * @param v is the end point of at least one edge in graph
     * @return Map where the key is the neighbouring vertex of v and the value is the edge connecting v to its neighbouring vertex. Return empty map
     * if v does not exist in map.
     */
    @Override
    public Map<V, E> getNeighbours(V v) {
        if (!hasVertex(v)) {
            return Collections.emptyMap();
        }

        Map<V, E> neighbours = new HashMap<>();

        for (int col = 0; col < vertices.size(); col++) {
            if (adjacencyMatrix[ref.indexOf(v)][col] > 0 &&
                adjacencyMatrix[ref.indexOf(v)][col] < Double.POSITIVE_INFINITY) {
                neighbours.put(ref.get(col), getEdge(ref.get(col), v));
            }
        }

        return neighbours;
    }

    /**
     * Determines the path cost of a connected path of vertices. The path cost is calculated using the
     * method determined by costType.
     *
     * @param path     a list of connected vertices where path.getFirst() and path.getLast() represent 2
     *                 endpoints of the path.
     * @param costType one of PathCostType.SUM_EDGES or PathCostType.MAX_EDGE
     * @return the cost of connected path of vertices calculated using the method determined by costType.
     * If costType == PathCostType.SUM_EDGES, return the sum of all edges on path.
     * If costType == PathCostType.MAX_EDGE, return the cost of the most expensive edge on the path.
     */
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

    /**
     * Helper function to create a list of only false boolean values of size parameter size.
     *
     * @param size size of list
     * @return List only containing false boolean values where List.size() = size
     */
    private static List<Boolean> boolFalseList(int size) {
        List<Boolean> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(false);
        }

        return list;
    }

    /**
     * Helper function: given an array representing the costs of paths between vertices and a list
     * representing whether a path has been checked or not, return the index of the lowest cost where
     * its respective path has not been checked.
     *
     * @param costArray costArray.length == boolList.size()
     * @param boolList  boolList.size() == costArray.length
     * @return index of lowest cost in costArray where boolList.get(index) == false.
     */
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

    /**
     * Given the list of vertices included in a component of a graph, a list of vertices representing
     * the path between connected vertices, the source vertex, and the end vertex, returns the path
     * from the source vertex to the end vertex.
     *
     * @param ref    list of vertices included in a component of a graph. Must
     *               satisfy ref.size() == path.size()
     * @param path   List of vertices representing path between vertices. Must satisfy ref.size() == path.size()
     * @param source Beginning vertex of path
     * @param sink   End vertex of path
     * @return A list representing the path between source and sink, where list.getFirst() == source
     * and list.getLast() == sink. Adjacent vertices within list are connected by an edge in getEdges().
     */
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

    /**
     * Given a source vertex and sink vertex which are contained within the same component, return
     * the minimum cost path between source and sink. The minimum cost path is calculated as
     * specified by costType.
     *
     * @param source   Beginning vertex of path. A path that connects source and sink must exist
     * @param sink     End vertex of path. A path that connects source and sink must exist
     * @param costType one of PathCostType.SUM_EDGES or PathCostType.MAX_EDGE
     * @return A list representing the path between source and sink, where list.getFirst() == source
     * and list.getLast() == sink. Adjacent vertices within list are connected by an edge in getEdges().
     * If multiple paths have costs equal to the minimum cost path, return the path with the smallest number
     * of vertices. If source == sink, returns empty list.
     */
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


    /**
     * Given a source vertex and sink vertex which are contained the parameter component, return
     * the minimum cost path between source and sink. The minimum cost path is calculated as
     * specified by costType.
     *
     * @param source    Beginning vertex of path. A path that connects source and sink must exist
     * @param sink      End vertex of path. A path that connects source and sink must exist
     * @param costType  one of PathCostType.SUM_EDGES or PathCostType.MAX_EDGE
     * @param component Set of vertices in component
     * @return A list representing the path between source and sink, where list.getFirst() == source
     * and list.getLast() == sink. Adjacent vertices within list are connected by an edge in getEdges().
     * If multiple paths have costs equal to the minimum cost path, return the path with the smallest number
     * of vertices. If source == sink, returns empty list.
     */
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

    /**
     * Given a component of a graph, return map where every vertex in component is mapped to its
     * eccentricity. Eccentricity is calculated in the method specified by costType.
     *
     * @param costType  one of PathCostType.SUM_EDGES or PathCostType.MAX_EDGE
     * @param component set of vertices representing component. Set.length() >= 1.
     * @return map where map.keySet() contains all vertices in component. For all vertices in map.keySet()
     * map.get(vertex) gives the eccentricity of vertex.
     */
    private Map<V, Double> getEccentricity(PathCostType costType, Set<V> component) {
        Map<V, Double> eccentricities = new HashMap<>();

        for (V v1 : component) {
            double longest = 0;
            for (V v2 : component) {
                if (!v1.equals(v2)) {
                    if (costType == PathCostType.SUM_EDGES) {
                        double cost =
                            pathCost(minimumCostPath(v1, v2, costType, component), costType);

                        if (cost > longest) {
                            longest = cost;
                        }
                    }

                    if (costType == PathCostType.MAX_EDGE) {
                        double cost =
                            pathCost(minimumCostPath(v1, v2, costType, component), costType);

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

    /**
     * Returns set containing all vertices of largest component in graph.
     *
     * @return set containing all vertices of largest component in graph. If getComponents.isEmpty() == true,
     * return empty set.
     */

    private Set<V> getLargestComponent() {

        Set<V> component = new HashSet<>();
        Set<Set<V>> allComponents = getComponents();

        if (allComponents.size() > 1) {
            int largestComponentSize = 0;
            for (Set<V> set : allComponents) {
                if (set.size() > largestComponentSize) {
                    largestComponentSize = set.size();
                    component.clear();
                    component.addAll(set);
                }
            }
            return component;
        }
        return allComponents.iterator().next();
    }

    /**
     * Returns the diameter of the graph. Diameter is calculated in the method specified by costType.
     *
     * @param costType one of PathCostType.SUM_EDGES or PathCostType.MAX_EDGE
     * @return diameter of getLargestComponent() calculated in the method specified by costType.
     * @Pre-Condition getLargestComponent.size() > 1
     */
    @Override
    public double getDiameter(PathCostType costType) {


        Map<V, Double> eccentricity = getEccentricity(costType, getLargestComponent());

        Collection<Double> temp = eccentricity.values();
        List<Double> costs = new ArrayList<>(temp);
        costs.sort(Collections.reverseOrder());

        return costs.getFirst();
    }

    /**
     * Determines the center vertex of graph calculated in method specified by costType
     *
     * @param costType one of PathCostType.SUM_EDGES or PathCostType.MAX_EDGE
     * @return center vertex of graph calculated in method specified by costType. In the case of
     * multiple valid center vertices, will return vertex with smallest id.
     * @Pre-Condition getLargestComponent.size() > 1
     */
    @Override
    public V getCenter(PathCostType costType) {
        Map<V, Double> eccentricityMap = getEccentricity(costType, getLargestComponent());

        Collection<Double> temp = eccentricityMap.values();
        List<Double> eccentricities = new ArrayList<>(temp);
        Collections.sort(eccentricities);

        for (V vertex : eccentricityMap.keySet()) {
            if (eccentricityMap.get(vertex) - eccentricities.getFirst() <= 0.00001) {
                return vertex;
            }
        }

        return null;
    }

    /**
     * Determines all components within graph.
     *
     * @return Set containing sets of vertices. Each set of vertices represents a component of the
     * graph.
     */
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
