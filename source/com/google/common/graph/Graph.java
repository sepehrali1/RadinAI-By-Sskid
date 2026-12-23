package com.google.common.graph;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@DoNotMock("Use GraphBuilder to create a real instance")
public interface Graph<N> extends BaseGraph<N> {
    @Override // com.google.common.graph.ArchetypeGraph
    Set<N> adjacentNodes(N node);

    @Override // com.google.common.graph.ArchetypeGraph
    boolean allowsSelfLoops();

    @Override // com.google.common.graph.ArchetypeGraph
    int degree(N node);

    @Override // com.google.common.graph.BaseGraph
    Set<EndpointPair<N>> edges();

    boolean equals(Object object);

    @Override // com.google.common.graph.ArchetypeGraph
    boolean hasEdgeConnecting(EndpointPair<N> endpoints);

    @Override // com.google.common.graph.ArchetypeGraph
    boolean hasEdgeConnecting(N nodeU, N nodeV);

    int hashCode();

    @Override // com.google.common.graph.ArchetypeGraph
    int inDegree(N node);

    @Override // com.google.common.graph.BaseGraph
    ElementOrder<N> incidentEdgeOrder();

    @Override // com.google.common.graph.BaseGraph
    Set<EndpointPair<N>> incidentEdges(N node);

    @Override // com.google.common.graph.ArchetypeGraph
    boolean isDirected();

    @Override // com.google.common.graph.ArchetypeGraph
    ElementOrder<N> nodeOrder();

    @Override // com.google.common.graph.ArchetypeGraph
    Set<N> nodes();

    @Override // com.google.common.graph.ArchetypeGraph
    int outDegree(N node);

    @Override // com.google.common.graph.ArchetypeGraph, com.google.common.graph.PredecessorsFunction
    Set<N> predecessors(N node);

    @Override // com.google.common.graph.ArchetypeGraph, com.google.common.graph.SuccessorsFunction
    Set<N> successors(N node);
}
