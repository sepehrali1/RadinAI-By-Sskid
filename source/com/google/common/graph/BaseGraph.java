package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
interface BaseGraph<N> extends ArchetypeGraph<N> {
    Network<N, EndpointPair<N>> asNetwork();

    Set<EndpointPair<N>> edges();

    ElementOrder<N> incidentEdgeOrder();

    Set<EndpointPair<N>> incidentEdges(N node);
}
