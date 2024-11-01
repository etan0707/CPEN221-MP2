package cpen221.graphs;

import cpen221.graphs.graph.*;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class TestSuite {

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
    public void get_neighbors_1(){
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

        Map<Vertex, Edge<Vertex>> expected = new HashMap<>();
        expected.put(v2, e1);
        expected.put(v3, e2);
        expected.put(v4, e3);

        assertEquals(testGraph.getNeighbours(v1), expected);
    }

    @Test
    public void matrix(){


        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v1, v3);

        Set<Edge<Vertex>> edgeSet = new HashSet<>();
        edgeSet.add(e1);
        edgeSet.add(e2);

        Set<Vertex> vertexSet = new HashSet<>();
        vertexSet.add(v1);
        vertexSet.add(v2);
        vertexSet.add(v3);


        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);
    }





}
