package com.google.common.graph;

import com.google.common.collect.ImmutableSet;
import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
abstract class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {
    final EdgeType edgeType;
    final ArchetypeGraph<N> graph;
    final N node;

    enum EdgeType {
        INCOMING,
        OUTGOING,
        BOTH
    }

    IncidentEdgeSet(ArchetypeGraph<N> graph, N node, EdgeType edgeType) {
        this.graph = graph;
        this.node = node;
        this.edgeType = edgeType;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        if (this.graph.isDirected()) {
            return (predecessorsOrEmpty(this.node).size() + successorsOrEmpty(this.node).size()) - ((this.edgeType == EdgeType.BOTH && predecessorsOrEmpty(this.node).contains(this.node)) ? 1 : 0);
        }
        return this.graph.adjacentNodes(this.node).size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof EndpointPair)) {
            return false;
        }
        EndpointPair endpointPair = (EndpointPair) obj;
        if (this.graph.isDirected() != endpointPair.isOrdered()) {
            return false;
        }
        if (this.graph.isDirected()) {
            Object objSource = endpointPair.source();
            Object objTarget = endpointPair.target();
            return (this.node.equals(objSource) && successorsOrEmpty(this.node).contains(objTarget)) || (this.node.equals(objTarget) && predecessorsOrEmpty(this.node).contains(objSource));
        }
        Set<N> setAdjacentNodes = this.graph.adjacentNodes(this.node);
        Object objNodeU = endpointPair.nodeU();
        Object objNodeV = endpointPair.nodeV();
        return (this.node.equals(objNodeV) && setAdjacentNodes.contains(objNodeU)) || (this.node.equals(objNodeU) && setAdjacentNodes.contains(objNodeV));
    }

    private Set<N> predecessorsOrEmpty(N node) {
        if (this.edgeType == EdgeType.INCOMING || this.edgeType == EdgeType.BOTH) {
            return this.graph.predecessors((Object) node);
        }
        return ImmutableSet.of();
    }

    private Set<N> successorsOrEmpty(N node) {
        if (this.edgeType == EdgeType.OUTGOING || this.edgeType == EdgeType.BOTH) {
            return this.graph.successors((Object) node);
        }
        return ImmutableSet.of();
    }
}
