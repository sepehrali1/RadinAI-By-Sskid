package com.google.common.graph;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractGraphBuilder<N> {
    final boolean directed;
    boolean allowsSelfLoops = false;
    ElementOrder<N> nodeOrder = ElementOrder.insertion();
    ElementOrder<N> incidentEdgeOrder = ElementOrder.unordered();
    Integer expectedNodeCount = null;

    AbstractGraphBuilder(boolean directed) {
        this.directed = directed;
    }
}
