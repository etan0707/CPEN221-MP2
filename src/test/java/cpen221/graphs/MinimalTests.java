package cpen221.graphs;

import cpen221.graphs.graph.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Vector;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


import static org.junit.jupiter.api.Assertions.assertEquals;

public class MinimalTests {

    @Test
    public void testCreateGraph() {
        Vertex v1 = new Vertex(1);
        Vertex v2 = new Vertex(2);
        Vertex v3 = new Vertex(3);
        Vertex v4 = new Vertex(4);
        Vertex v5 = new Vertex(5);// -------

        Edge<Vertex> e1 = new Edge<>(v1, v2, 5);
        Edge<Vertex> e2 = new Edge<>(v2, v3, 7);
        Edge<Vertex> e3 = new Edge<>(v1, v4, 9);
        Edge<Vertex> e4 = new Edge<>(v2, v5, 1);////---
        Edge<Vertex> e5 = new Edge<>(v4, v5, 1);//----

        AdjacencyListGraph<Vertex, Edge<Vertex>> g = new AdjacencyListGraph<>();
        g.addVertex(v1);
        g.addVertex(v2);
        g.addVertex(v3);
        g.addVertex(v4);
        g.addVertex(v5); //------

        g.addEdge(e1);
        g.addEdge(e2);
        g.addEdge(e3);
        g.addEdge(e4);
        g.addEdge(e5);


        List<Vertex> vertices = new ArrayList<>();
        vertices.add(v1);
        vertices.add(v2);
        vertices.add(v3);

        g.minimumCostPath(v1, v3, PathCostType.SUM_EDGES);



        assertEquals(e2, g.getEdge(v2, v3));
        assertEquals(12,
            g.pathCost(vertices,PathCostType.SUM_EDGES));

        assertEquals(12,
                g.pathCost(
                        g.minimumCostPath(v1, v3, PathCostType.SUM_EDGES),
                        PathCostType.SUM_EDGES
                )
        );

        assertEquals(7,
            g.pathCost(
                g.minimumCostPath(v1, v3, PathCostType.MAX_EDGE),
                PathCostType.MAX_EDGE
            )
        );
    }

}
