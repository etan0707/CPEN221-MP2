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
 * Mutable implementation of an adjacency list graph. Performs basic
 * graph operations.
 *
 * @param <V> the vertex type
 * @param <E> the edge type
 */
public class AdjacencyListGraph<V extends Vertex, E extends Edge<V>>
    implements Graph<V, E> {
    /*
     * Rep Invariant:
     * 1) this.getVertices() does not contain null values
     * 2) this.getEdges() does not contain null values
     * 3) for all Vertex v in this.getVertices, this.getNeighbours().keySet does not contain null values
     * 4) there is only one unique edge between any connected vertices
     * 5) for all vertices in this.getVertices() each vertex has a unique id
     * 6) for all edges, endpoints of edge must be vertices in this.getVertices
     */


    private Set<E> edges = new HashSet<>();
    private Map<V, Set<V>> adjacencyList = new HashMap<>();

    /*
    Abstract Function:

    For edge in edges, adjacencyList.get(edge.v1()) contains edge.v2().

    */

    /* === TASK 1 === */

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
    }

    /**
     * returns true if vertex v exists in graph and false otherwise.
     *
     * @param v vertex to search for.
     * @return true if vertex v is in graph and false otherwise.
     */
    @Override
    public boolean hasVertex(V v) {
        return adjacencyList.containsKey(v);
    }

    /**
     * Adds vertex v to graph if it does not already exist in graph.
     *
     * @param v vertex to add to graph.
     * @return true if vertex was added successfully, false if addition was
     * unsuccessful (v already in graph).
     */
    public boolean addVertex(V v) {
        if (!hasVertex(v)) {
            adjacencyList.put(v, new HashSet<>());
            return true;
        }
        return false;
    }

    /**
     * Returns true if edge e exists in graph and false otherwise.
     *
     * @param e edge to search for.
     * @return true if graph contains e, false otherwise.
     */
    @Override
    public boolean hasEdge(E e) {
        if (!hasVertex(e.v1()) || !hasVertex(e.v2())) {
            return false;
        }
        return adjacencyList.get(e.v1()).contains(e.v2()) &&
            adjacencyList.get(e.v2()).contains(e.v1()) && edges.contains(e);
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

        return adjacencyList.get(v1).contains(v2) && adjacencyList.get(v2).contains(v1) && inEdges;
    }

    /**
     * Adds new edge e to graph.
     *
     * @param e edge to add to graph.
     * @return true if edge was successfully added. Returns false if edge already exists in graph
     * or vertex/vertices of e do not exist in graph.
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
        double edgeLength = 0;

        for (E edge : edges) {
            if (edge.distinctVertex(v1) == v2) {
                edgeLength = edge.length();
            }
        }
        return edgeLength;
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
        return adjacencyList.keySet();
    }

    /**
     * @return Set containing all edges in graph.
     */
    @Override
    public Set<E> getEdges() {
        return edges;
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

        for (E edge : edges) {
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
     * @return Map where the key is the neighbouring vertex of v and the value is the edge
     * connecting v to its neighbouring vertex. Return empty map if hasVertex(v) == false.
     */
    @Override
    public Map<V, E> getNeighbours(V v) {
        if (!hasVertex(v)) {
            return Collections.emptyMap();
        }

        Map<V, E> neighbours = new HashMap<>();

        for (V vertex : adjacencyList.get(v)) {
            neighbours.put(vertex, getEdge(v, vertex));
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

        double cost = 0;
        double maxCost = 0;

        if (costType.equals(PathCostType.SUM_EDGES)) {

            for (int i = 0; i < path.size() - 1; i++) {
                cost += this.getEdge(path.get(i), path.get(i + 1)).length();
            }
            return cost;
        } else {
            for (int i = 0; i < path.size() - 1; i++) {
                if (maxCost < this.getEdge(path.get(i), path.get(i + 1)).length()) {
                    maxCost = this.getEdge(path.get(i), path.get(i + 1)).length();
                }
            }
            return maxCost;
        }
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

        List<V> ref = new ArrayList<>(component);
        List<V> path = new ArrayList<>();

        for (int i = 0; i < component.size(); i++) {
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


    /* === TASK 2 === */

    /**
     * Removes edge from graph.
     *
     * @param e edge to be removed
     * @return true if hasEdge(e) == true, otherwise false.
     */
    public boolean removeEdge(E e) {
        if (!hasEdge(e)) {
            return false;
        }

        edges.remove(e);
        adjacencyList.get(e.v1()).remove(e.v2());
        adjacencyList.get(e.v2()).remove(e.v1());
        return true;
    }

    /**
     * Removes edge with endpoints v1 and v2 from graph
     *
     * @param v1 first endpoint of graph
     * @param v2 second endpoint of graph
     * @return true if (hasEdge(v1, v2) == true), else false
     */
    public boolean removeEdge(V v1, V v2) {

        if (!hasEdge(v1, v2)) {
            return false;
        }

        for (E edge : edges) {
            if (edge.distinctVertex(v1) == (v2)) {
                edges.remove(edge);
            }
        }

        adjacencyList.get(v1).remove(v2);
        adjacencyList.get(v2).remove(v1);
        return true;
    }

    /**
     * Removes vertex from graph. Removes edges where vertex was an endpoint.
     *
     * @param v vertex to remove
     * @return true if hasVertex(V) == true, else false
     */
    public boolean removeVertex(V v) {
        if (!hasVertex(v)) {
            return false;
        }

        adjacencyList.remove(v);
        for (V vertex : adjacencyList.keySet()) {
            adjacencyList.get(vertex).remove(v);
        }

        return true;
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
    @Override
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

                for (V vertex : adjacencyList.get(currentVertex)) {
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
