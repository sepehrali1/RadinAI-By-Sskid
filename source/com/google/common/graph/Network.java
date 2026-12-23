package com.google.common.graph;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@DoNotMock("Use NetworkBuilder to create a real instance")
public interface Network<N, E> extends ArchetypeGraph<N> {
    Set<E> adjacentEdges(E edge);

    boolean allowsParallelEdges();

    Graph<N> asGraph();

    @Override // com.google.common.graph.ArchetypeGraph
    int degree(N node);

    E edgeConnectingOrNull(EndpointPair<N> endpoints);

    E edgeConnectingOrNull(N nodeU, N nodeV);

    ElementOrder<E> edgeOrder();

    Set<E> edges();

    Set<E> edgesConnecting(EndpointPair<N> endpoints);

    Set<E> edgesConnecting(N nodeU, N nodeV);

    boolean equals(Object object);

    @Override // com.google.common.graph.ArchetypeGraph
    boolean hasEdgeConnecting(EndpointPair<N> endpoints);

    @Override // com.google.common.graph.ArchetypeGraph
    boolean hasEdgeConnecting(N nodeU, N nodeV);

    int hashCode();

    @Override // com.google.common.graph.ArchetypeGraph
    int inDegree(N node);

    Set<E> inEdges(N node);

    Set<E> incidentEdges(N node);

    EndpointPair<N> incidentNodes(E edge);

    @Override // com.google.common.graph.ArchetypeGraph
    int outDegree(N node);

    Set<E> outEdges(N node);
}
