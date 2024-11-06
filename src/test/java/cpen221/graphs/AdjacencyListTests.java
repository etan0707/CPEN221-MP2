package cpen221.graphs;

import cpen221.graphs.graph.*;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class AdjacencyListTests {

    private final Vertex v1 = new Vertex(1);
    private final Vertex v2 = new Vertex(2);
    private final Vertex v3 = new Vertex(3);
    private final Vertex v4 = new Vertex(4);
    private final Vertex v5 = new Vertex(5);
    private final Vertex v6 = new Vertex(6);
    private final Vertex v7 = new Vertex(7);


    @Test
    public void does_not_contain_vertices() {
        Edge<Vertex> edge = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> g = new AdjacencyListGraph<>();
        g.addVertex(v1);

        assertFalse(g.removeVertex(v2));
        assertFalse(g.removeEdge(edge));
        assertFalse(g.removeEdge(v1, v2));
        assertFalse(g.addEdge(edge));


    }

    @Test
    public void add_vertex() {
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        assertTrue(testGraph.addVertex(v1));
    }

    @Test
    public void add_vertex_2() {
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(1);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);


        assertFalse(testGraph.addVertex(v2));
    }

    @Test
    public void has_edge_1() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);

        testGraph.addEdge(e1);

        assertTrue(testGraph.hasEdge(v1, v2));
        assertTrue(testGraph.hasEdge(e1));
    }

    @Test
    public void has_edge_2() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);

        testGraph.addEdge(e1);

        assertFalse(testGraph.hasEdge(v1, v3));
    }

    @Test
    public void get_edges_1() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v1, v3);
        Edge<Vertex> e3 = new Edge<>(v1, v4);
        Edge<Vertex> e4 = new Edge<>(v2, v4);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addVertex(v4);

        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);
        testGraph.addEdge(e4);

        Set<Edge<Vertex>> Expected = new HashSet<>();
        Expected.add(e1);
        Expected.add(e2);
        Expected.add(e3);

        assertEquals(testGraph.getEdges(v1), Expected);
    }

    @Test
    public void get_edge() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addEdge(e1);

        assertTrue(testGraph.hasEdge(v2, v1));
        assertEquals(testGraph.getEdge(v2, v1), e1);
        assertEquals(testGraph.getEdge(v1, v2), e1);
    }

    @Test
    public void edge_length() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 10);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 1);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);

        assertEquals(10, testGraph.edgeLength(v1, v2));
        assertEquals(10, testGraph.edgeLength(v2, v1));
        assertEquals(0, testGraph.edgeLength(v1, v3));

    }

    @Test
    public void edge_length_sum() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 10);
        Edge<Vertex> e2 = new Edge<>(v1, v3, 5);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);

        assertEquals(15, testGraph.edgeLengthSum());
    }

    @Test
    public void get_edges() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 10);
        Edge<Vertex> e2 = new Edge<>(v1, v3, 5);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        Set<Edge<Vertex>> expected = Set.of(e1, e2);

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);

        assertEquals(expected, testGraph.getEdges());
    }

    @Test
    public void get_neighbors() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v1, v3);
        Edge<Vertex> e3 = new Edge<>(v4, v1);
        Edge<Vertex> e4 = new Edge<>(v2, v4);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addVertex(v4);

        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);
        testGraph.addEdge(e4);

        Map<Vertex, Edge<Vertex>> expected1 = new HashMap<>();
        expected1.put(v2, e1);
        expected1.put(v3, e2);
        expected1.put(v4, e3);

        Map<Vertex, Edge<Vertex>> expected2 = new HashMap<>();
        expected2.put(v1, e1);
        expected2.put(v4, e4);

        assertEquals(expected1, testGraph.getNeighbours(v1));
        assertEquals(expected2, testGraph.getNeighbours(v2));
    }

    @Test
    public void remove_edges() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v1, v3);
        Edge<Vertex> e3 = new Edge<>(v2, v3);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);

        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);

        testGraph.removeEdge(e2);
        testGraph.removeEdge(v2, v3);

        assertFalse(testGraph.hasEdge(e2));
        assertFalse(testGraph.hasEdge(e3));

        testGraph.addEdge(e3);
        assertTrue(testGraph.hasEdge(e3));
        testGraph.removeEdge(v3, v2);
        assertFalse(testGraph.hasEdge(e3));

        AdjacencyListGraph<Vertex, Edge<Vertex>> test = new AdjacencyListGraph<>();

    }

    @Test
    public void remove_vertex() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v1, v3);
        Edge<Vertex> e3 = new Edge<>(v2, v3);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);

        testGraph.removeVertex(v1);

        assertFalse(testGraph.hasVertex(v1));
        assertFalse(testGraph.hasEdge(v1, v2));
        assertFalse(testGraph.hasEdge(v1, v3));
    }


    @Test
    public void testCreateGraph() {

        Edge<Vertex> e1 = new Edge<>(v1, v2, 7);
        Edge<Vertex> e2 = new Edge<>(v1, v5, 3);
        Edge<Vertex> e3 = new Edge<>(v5, v4, 6);
        Edge<Vertex> e4 = new Edge<>(v5, v6, 9);
        Edge<Vertex> e5 = new Edge<>(v6, v7, 1);
        Edge<Vertex> e6 = new Edge<>(v7, v3, 1);
        Edge<Vertex> e7 = new Edge<>(v4, v2, 1);
        Edge<Vertex> e8 = new Edge<>(v2, v3, 2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> g = new AdjacencyListGraph<>();
        g.addVertex(v1);
        g.addVertex(v2);
        g.addVertex(v3);
        g.addVertex(v4);
        g.addVertex(v5);
        g.addVertex(v6);
        g.addVertex(v7);

        g.addEdge(e1);
        g.addEdge(e2);
        g.addEdge(e3);
        g.addEdge(e4);
        g.addEdge(e5);
        g.addEdge(e6);
        g.addEdge(e7);
        g.addEdge(e8);

        List<Vertex> maxEdgeTest1 = List.of(v1, v5, v4, v2, v3);
        List<Vertex> sumEdgeTest1 = List.of(v1, v2, v3);


        assertEquals(maxEdgeTest1, g.minimumCostPath(v1, v3, PathCostType.MAX_EDGE));
        assertEquals(sumEdgeTest1, g.minimumCostPath(v1, v3, PathCostType.SUM_EDGES));
        assertEquals(6,
            g.pathCost(g.minimumCostPath(v1, v3, PathCostType.MAX_EDGE), PathCostType.MAX_EDGE));
        assertEquals(9,
            g.pathCost(g.minimumCostPath(v1, v3, PathCostType.SUM_EDGES), PathCostType.SUM_EDGES));

        List<Vertex> maxEdgeTest2 = List.of(v1, v5, v4, v2, v3, v7, v6);
        List<Vertex> sumEdgeTest2 = List.of(v1, v2, v3, v7, v6);

        assertEquals(maxEdgeTest2, g.minimumCostPath(v1, v6, PathCostType.MAX_EDGE));
        assertEquals(sumEdgeTest2, g.minimumCostPath(v1, v6, PathCostType.SUM_EDGES));
    }

    @Test
    public void diameter_1() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);


        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);


        assertEquals(3, testGraph.getDiameter(PathCostType.SUM_EDGES));
        assertEquals(2, testGraph.getDiameter(PathCostType.MAX_EDGE));
        assertEquals(v2, testGraph.getCenter(PathCostType.SUM_EDGES));
        assertEquals(v1, testGraph.getCenter(PathCostType.MAX_EDGE));

    }

    @Test
    public void diameter_2() {

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);
        Edge<Vertex> e3 = new Edge<>(v5, v4, 1);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addVertex(v4);
        testGraph.addVertex(v5);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);

        assertEquals(3, testGraph.getDiameter(PathCostType.SUM_EDGES));
        assertEquals(2, testGraph.getDiameter(PathCostType.MAX_EDGE));
        assertEquals(v2, testGraph.getCenter(PathCostType.SUM_EDGES));
        assertEquals(v1, testGraph.getCenter(PathCostType.MAX_EDGE));
    }

    @Test
    public void get_components() {
        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 2);
        Edge<Vertex> e3 = new Edge<>(v5, v4, 1);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addVertex(v4);
        testGraph.addVertex(v5);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);

        Set<Set<Vertex>> test = new HashSet<>();
        Set<Vertex> innerTest1 = Set.of(v1, v2, v3);
        Set<Vertex> innerTest2 = Set.of(v4, v5);
        test.add(innerTest1);
        test.add(innerTest2);
        assertEquals(test, testGraph.getComponents());
    }

    @Test
    public void get_center() {
        Edge<Vertex> e1 = new Edge<>(v1, v7);
        Edge<Vertex> e2 = new Edge<>(v1, v4);
        Edge<Vertex> e3 = new Edge<>(v1, v2);
        Edge<Vertex> e4 = new Edge<>(v2, v3);
        Edge<Vertex> e5 = new Edge<>(v2, v5);
        Edge<Vertex> e6 = new Edge<>(v4, v5);
        Edge<Vertex> e7 = new Edge<>(v6, v3);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addVertex(v3);
        testGraph.addVertex(v4);
        testGraph.addVertex(v5);
        testGraph.addVertex(v6);
        testGraph.addVertex(v7);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);
        testGraph.addEdge(e3);
        testGraph.addEdge(e4);
        testGraph.addEdge(e5);
        testGraph.addEdge(e6);
        testGraph.addEdge(e7);

        assertEquals(4, testGraph.getDiameter(PathCostType.SUM_EDGES));
        assertEquals(1, testGraph.getDiameter(PathCostType.MAX_EDGE));
        assertEquals(v2, testGraph.getCenter(PathCostType.SUM_EDGES));
        assertEquals(v1, testGraph.getCenter(PathCostType.MAX_EDGE));

    }

}
