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

public class AdjacencyListTests {

    private AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph;

    @Test
    public void does_not_contain_vertices(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Edge<Vertex> edge = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> g = new AdjacencyListGraph<>();
        g.addVertex(v1);

        assertFalse(g.removeVertex(v2));
        assertFalse(g.removeEdge(edge));
        assertFalse(g.removeEdge(v1, v2));
        assertFalse(g.addEdge(edge));


    }

    @Test
    public void add_vertex(){
        Vertex v1 = new Vertex(1);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        assertTrue(testGraph.addVertex(v1));
    }

    @Test
    public void add_vertex_2(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(1);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();
        testGraph.addVertex(v1);


        assertFalse(testGraph.addVertex(v2));
    }
    @Test
    public void has_edge_1(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);


        Edge<Vertex> e1 = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);

        testGraph.addEdge(e1);

        assertTrue(testGraph.hasEdge(v1, v2));
        assertTrue(testGraph.hasEdge(e1));
    }
    @Test
    public void has_edge_2(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);


        Edge<Vertex> e1 = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);

        testGraph.addEdge(e1);

        assertFalse(testGraph.hasEdge(v1, v3));
    }

    @Test
    public void get_edges_1(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);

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
    public void get_edge(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);

        Edge<Vertex> e1 = new Edge<>(v1, v2);

        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addEdge(e1);

        assertTrue(testGraph.hasEdge(v2, v1));
        assertEquals(testGraph.getEdge(v2, v1), e1);
        assertEquals(testGraph.getEdge(v1,v2), e1);
    }

    @Test
    public void edge_length(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Edge<Vertex> e1 = new Edge<>(v1, v2, 10);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 1);
        AdjacencyListGraph<Vertex, Edge<Vertex>> testGraph = new AdjacencyListGraph<>();

        testGraph.addVertex(v1);
        testGraph.addVertex(v2);
        testGraph.addEdge(e1);
        testGraph.addEdge(e2);

        assertEquals(10, testGraph.edgeLength(v1,v2));
        assertEquals(10, testGraph.edgeLength(v2,v1));
        assertEquals(0, testGraph.edgeLength(v1,v3));

    }

    @Test
    public void edge_length_sum(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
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
    public void get_edges(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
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
    public void get_neighbors(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);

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
    public void remove_edges(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);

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
    public void remove_vertex(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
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
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);
        Vertex v6 = new Vertex(6);
        Vertex v7 = new Vertex(7);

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

        List<Vertex> maxEdgeTest = new ArrayList<>();
        maxEdgeTest.add(v1);
        maxEdgeTest.add(v5);
        maxEdgeTest.add(v4);
        maxEdgeTest.add(v2);
        maxEdgeTest.add(v3);

        List<Vertex> sumEdgeTest = new ArrayList<>();
        sumEdgeTest.add(v1);
        sumEdgeTest.add(v2);
        sumEdgeTest.add(v3);

        List<Vertex> maxEdge = g.minimumCostPath(v1,v3,PathCostType.MAX_EDGE);

        List<Vertex> sumEdge = g.minimumCostPath(v1,v3,PathCostType.SUM_EDGES);

        assertEquals(maxEdgeTest, maxEdge);
        assertEquals(sumEdgeTest, sumEdge);
        assertEquals(6, g.pathCost(maxEdge, PathCostType.MAX_EDGE));
        assertEquals(9, g.pathCost(sumEdge, PathCostType.SUM_EDGES));

        maxEdgeTest.clear();
        sumEdgeTest.clear();
        maxEdge.clear();
        sumEdge.clear();

        maxEdgeTest.add(v1);
        maxEdgeTest.add(v5);
        maxEdgeTest.add(v4);
        maxEdgeTest.add(v2);
        maxEdgeTest.add(v3);
        maxEdgeTest.add(v7);
        maxEdgeTest.add(v6);

        sumEdgeTest.add(v1);
        sumEdgeTest.add(v2);
        sumEdgeTest.add(v3);
        sumEdgeTest.add(v7);
        sumEdgeTest.add(v6);

        maxEdge = g.minimumCostPath(v1,v6,PathCostType.MAX_EDGE);

        assertEquals(maxEdgeTest, maxEdge);
        assertEquals(sumEdgeTest,g.minimumCostPath(v1,v6,PathCostType.SUM_EDGES));
    }

    @Test
    public void diameter_1(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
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
    public void diameter_2(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);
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
    public void get_components(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);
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
}
