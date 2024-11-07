package cpen221.graphs;

import cpen221.graphs.graph.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class AdjacencyMatrixTests {

    private final Vertex v1 = new Vertex(1);
    private final Vertex v2 = new Vertex(2);
    private final Vertex v3 = new Vertex(3);
    private final Vertex v4 = new Vertex(4);
    private final Vertex v5 = new Vertex(5);
    private final Vertex v6 = new Vertex(6);
    private final Vertex v7 = new Vertex(7);


    @Test
    public void has_vertex_edge() {


        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertTrue(g.hasEdge(v1, v2));
        assertTrue(g.hasEdge(v2, v1));
        assertTrue(g.hasEdge(e1));
        assertFalse(g.hasEdge(v1, v3));
        assertFalse(g.hasEdge(e3));
        assertFalse(g.hasEdge(v1, v4));
        assertFalse(g.hasEdge(v4, v1));
        assertFalse(g.hasVertex(new Vertex(4)));
        assertTrue(g.hasVertex(v1));
    }

    @Test
    public void edge_length() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);


        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(5, g.edgeLength(v1, v2));
        assertEquals(5, g.edgeLength(v2, v1));
        assertEquals(0, g.edgeLength(v1, v3));
        assertEquals(0, g.edgeLength(v4, v1));
        assertEquals(6, g.edgeLengthSum());
    }

    @Test
    public void edge_set() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(edgeSet, g.getEdges());

        assertEquals(e1, g.getEdge(v1, v2));
        assertEquals(e1, g.getEdge(v2, v1));
    }

    @Test void vertex_set(){
        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(vertexSet, g.getVertices());
    }

    @Test
    public void get_edge(){
        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(e1, g.getEdge(v1, v2));
        assertEquals(e1, g.getEdge(v2, v1));
    }

    @Test
    public void get_edges() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        Set<Edge<Vertex>> expected = Set.of(e1, e3);

        assertEquals(expected, g.getEdges(v1));
        assertEquals(new HashSet<>(), g.getEdges(new Vertex(4)));
    }

    @Test
    public void get_neighbourhood() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);


        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        Map<Vertex, Edge<Vertex>> expected = new HashMap<>();
        expected.put(v1, e1);
        expected.put(v3, e2);

        assertEquals(expected, g.getNeighbours(v2));
        assertEquals(new HashMap<>(), g.getNeighbours(v4));
    }

    @Test
    public void path_cost() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 4);
        Edge<Vertex> e3 = new Edge<>(v3, v4);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3, v4);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        List<Vertex> path = new ArrayList<>();
        path.add(v1);
        path.add(v2);
        path.add(v3);

        assertEquals(9, g.pathCost(path, PathCostType.SUM_EDGES));
        assertEquals(5, g.pathCost(path, PathCostType.MAX_EDGE));
    }


    @Test
    public void minimum_path_cost_1() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v1, v4, 9);
        Edge<Vertex> e3 = new Edge<>(v2, v5, 1);
        Edge<Vertex> e4 = new Edge<>(v2, v3, 7);
        Edge<Vertex> e5 = new Edge<>(v4, v5, 1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3, e4, e5);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3, v4, v5);


        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(List.of(v1, v2, v5, v4), g.minimumCostPath(v1, v4, PathCostType.SUM_EDGES));
        assertEquals(7,
            g.pathCost(g.minimumCostPath(v1, v4, PathCostType.SUM_EDGES), PathCostType.SUM_EDGES));

        assertEquals(List.of(v1, v2, v5, v4), g.minimumCostPath(v1, v4, PathCostType.MAX_EDGE));
        assertEquals(5,
            g.pathCost(g.minimumCostPath(v1, v4, PathCostType.MAX_EDGE), PathCostType.MAX_EDGE));
    }

    @Test
    public void minimum_path_cost_2() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 7);
        Edge<Vertex> e2 = new Edge<>(v1, v5, 3);
        Edge<Vertex> e3 = new Edge<>(v2, v4, 1);
        Edge<Vertex> e4 = new Edge<>(v2, v3, 2);
        Edge<Vertex> e5 = new Edge<>(v4, v5, 6);
        Edge<Vertex> e6 = new Edge<>(v5, v6, 9);
        Edge<Vertex> e7 = new Edge<>(v6, v7, 1);
        Edge<Vertex> e8 = new Edge<>(v3, v7, 1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3, e4, e5, e6, e7, e8);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3, v4, v5, v6, v7);


        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(List.of(v1, v2, v3, v7), g.minimumCostPath(v1, v7, PathCostType.SUM_EDGES));
        assertEquals(10,
            g.pathCost(g.minimumCostPath(v1, v7, PathCostType.SUM_EDGES), PathCostType.SUM_EDGES));

        assertEquals(List.of(v1, v5, v4, v2, v3, v7),
            g.minimumCostPath(v1, v7, PathCostType.MAX_EDGE));
        assertEquals(6,
            g.pathCost(g.minimumCostPath(v1, v7, PathCostType.MAX_EDGE), PathCostType.MAX_EDGE));

        assertEquals(List.of(v1, v2, v3, v7, v6),
            g.minimumCostPath(v1, v6, PathCostType.SUM_EDGES));
        assertEquals(11,
            g.pathCost(g.minimumCostPath(v1, v6, PathCostType.SUM_EDGES), PathCostType.SUM_EDGES));

        assertEquals(List.of(v1, v5, v4, v2, v3, v7, v6),
            g.minimumCostPath(v1, v6, PathCostType.MAX_EDGE));
        assertEquals(6,
            g.pathCost(g.minimumCostPath(v1, v6, PathCostType.MAX_EDGE), PathCostType.MAX_EDGE));
    }

    @Test
    public void get_components() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);
        Edge<Vertex> e3 = new Edge<>(v5, v4, 1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3, v4, v5);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> testGraph =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        Set<Set<Vertex>> test = new HashSet<>();
        Set<Vertex> innerTest1 = Set.of(v1, v2, v3);
        Set<Vertex> innerTest2 = Set.of(v4, v5);
        test.add(innerTest1);
        test.add(innerTest2);
        assertEquals(test, testGraph.getComponents());
    }

    @Test
    public void diameter_1() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);


        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> testGraph =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);


        assertEquals(3, testGraph.getDiameter(PathCostType.SUM_EDGES));
        assertEquals(2, testGraph.getDiameter(PathCostType.MAX_EDGE));
    }

    @Test
    public void diameter_2() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);
        Edge<Vertex> e3 = new Edge<>(v5, v4, 1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3, v4, v5);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> testGraph =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(3, testGraph.getDiameter(PathCostType.SUM_EDGES));
        assertEquals(2, testGraph.getDiameter(PathCostType.MAX_EDGE));
    }

    @Test
    public void center(){
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);
        Edge<Vertex> e3 = new Edge<>(v5, v4, 1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2, e3);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3, v4, v5);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> testGraph =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(v2, testGraph.getCenter(PathCostType.SUM_EDGES));
        assertEquals(v1, testGraph.getCenter(PathCostType.MAX_EDGE));
    }

    @Test
    public void center_2() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);


        Set<Edge<Vertex>> edgeSet = Set.of(e1, e2);
        Set<Vertex> vertexSet = Set.of(v1, v2, v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> testGraph =
            new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(v2, testGraph.getCenter(PathCostType.SUM_EDGES));
        assertEquals(v1, testGraph.getCenter(PathCostType.MAX_EDGE));

    }

}
