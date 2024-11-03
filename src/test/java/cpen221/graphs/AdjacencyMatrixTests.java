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

    @Test
    public void has_vertex_edge() {
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertTrue(g.hasEdge(v1, v2));
        assertTrue(g.hasEdge(v2, v1));
        assertTrue(g.hasEdge(e1));
        assertFalse(g.hasEdge(v1, v3));
        assertFalse(g.hasEdge(e3));
        assertFalse(g.hasEdge(v1,v4));
        assertFalse(g.hasEdge(v4, v1));
        assertFalse(g.hasVertex(new Vertex(4)));
        assertTrue(g.hasVertex(v1));
    }

    @Test
    public void edge_length() {
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);

        Edge<Vertex> e1 = new Edge<>(v1, v2,5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);


        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(5, g.edgeLength(v1,v2));
        assertEquals(5, g.edgeLength(v2,v1));
        assertEquals(0, g.edgeLength(v1,v3));
        assertEquals(6, g.edgeLengthSum());
    }

    @Test
    public void fetch(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);

        Edge<Vertex> e1 = new Edge<>(v1, v2,5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2,e3);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        assertEquals(edgeSet, g.getEdges());
        assertEquals(vertexSet, g.getVertices());

        assertEquals(e1, g.getEdge(v1,v2));
        assertEquals(e1, g.getEdge(v2,v1));
    }

    @Test
    public void get_edges() {
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);

        Edge<Vertex> e1 = new Edge<>(v1, v2,5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2,e3);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        Set<Edge<Vertex>> expected = Set.of(e1,e3);

        assertEquals(expected, g.getEdges(v1));
        assertEquals(new HashSet<>(), g.getEdges(new Vertex(4)));
    }

    @Test
    public void get_neighbourhood(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);

        Edge<Vertex> e1 = new Edge<>(v1, v2,5);
        Edge<Vertex> e2 = new Edge<>(v2, v3);
        Edge<Vertex> e3 = new Edge<>(v3, v1);

        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2,e3);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3);


        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        Map<Vertex, Edge<Vertex>> expected = new HashMap<>();
        expected.put(v1, e1);
        expected.put(v3, e2);

        assertEquals(expected, g.getNeighbours(v2));
        assertEquals(new HashMap<>(), g.getNeighbours(v4));
    }

    @Test
    public void path_cost(){
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);

        Edge<Vertex> e1 = new Edge<>(v1, v2,5);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 4);
        Edge<Vertex> e3 = new Edge<>(v3, v4);

        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2,e3);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3);

        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        List<Vertex> path = new ArrayList<>();
        path.add(v1);
        path.add(v2);
        path.add(v3);

        assertEquals(9, g.pathCost(path, PathCostType.SUM_EDGES));
        assertEquals(5, g.pathCost(path, PathCostType.MAX_EDGE));
    }


    @Test
    public void matrix(){


        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);

        Edge<Vertex> e1 = new Edge<>(v1, v2);
        Edge<Vertex> e2 = new Edge<>(v1, v3);
        Edge<Vertex> e3 = new Edge<>(v1, v5);
        Edge<Vertex> e4 = new Edge<>(v2, v4);
        Edge<Vertex> e5 = new Edge<>(v4, v5);

        Set<Edge<Vertex>> edgeSet = Set.of(e1,e2,e3,e4,e5);
        Set<Vertex> vertexSet = Set.of(v1,v2,v3,v4,v5);


        AdjacencyMatrixGraph<Vertex, Edge<Vertex>> g = new AdjacencyMatrixGraph<>(vertexSet, edgeSet);

        System.out.println(g.toString());
    }

}
