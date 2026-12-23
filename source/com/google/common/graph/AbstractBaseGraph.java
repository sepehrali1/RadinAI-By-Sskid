package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractBaseGraph<N> implements BaseGraph<N> {
    AbstractBaseGraph() {
    }

    protected long edgeCount() {
        Iterator<N> it = nodes().iterator();
        long jDegree = 0;
        while (it.hasNext()) {
            jDegree += (long) degree(it.next());
        }
        Preconditions.checkState((1 & jDegree) == 0);
        return jDegree >>> 1;
    }

    @Override // com.google.common.graph.BaseGraph
    public Set<EndpointPair<N>> edges() {
        return new AbstractSet<EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<EndpointPair<N>> iterator() {
                return EndpointPairIterator.of(AbstractBaseGraph.this);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Ints.saturatedCast(AbstractBaseGraph.this.edgeCount());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair<?> endpointPair = (EndpointPair) obj;
                return AbstractBaseGraph.this.isOrderingCompatible(endpointPair) && AbstractBaseGraph.this.nodes().contains(endpointPair.nodeU()) && AbstractBaseGraph.this.successors(endpointPair.nodeU()).contains(endpointPair.nodeV());
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    public ElementOrder<N> incidentEdgeOrder() {
        return ElementOrder.unordered();
    }

    @Override // com.google.common.graph.BaseGraph
    public Set<EndpointPair<N>> incidentEdges(N n) {
        Preconditions.checkNotNull(n);
        Preconditions.checkArgument(nodes().contains(n), "Node %s is not an element of this graph.", n);
        return (Set<EndpointPair<N>>) nodeInvalidatableSet(new AnonymousClass2(this, n, IncidentEdgeSet.EdgeType.BOTH), n);
    }

    /* JADX INFO: renamed from: com.google.common.graph.AbstractBaseGraph$2, reason: invalid class name */
    class AnonymousClass2 extends IncidentEdgeSet<N> {
        AnonymousClass2(ArchetypeGraph graph, Object node, IncidentEdgeSet.EdgeType edgeType) {
            super(graph, node, edgeType);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public UnmodifiableIterator<EndpointPair<N>> iterator() {
            if (this.graph.isDirected()) {
                return Iterators.unmodifiableIterator(Iterators.concat(Iterators.transform(this.graph.predecessors((Object) this.node).iterator(), new Function() { // from class: com.google.common.graph.AbstractBaseGraph$2$$ExternalSyntheticLambda0
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj) {
                        return this.f$0.m8937lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$2(obj);
                    }
                }), Iterators.transform(Sets.difference(this.graph.successors((Object) this.node), ImmutableSet.of(this.node)).iterator(), new Function() { // from class: com.google.common.graph.AbstractBaseGraph$2$$ExternalSyntheticLambda1
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj) {
                        return this.f$0.m8938lambda$iterator$1$comgooglecommongraphAbstractBaseGraph$2(obj);
                    }
                })));
            }
            return Iterators.unmodifiableIterator(Iterators.transform(this.graph.adjacentNodes(this.node).iterator(), new Function() { // from class: com.google.common.graph.AbstractBaseGraph$2$$ExternalSyntheticLambda2
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.f$0.m8939lambda$iterator$2$comgooglecommongraphAbstractBaseGraph$2(obj);
                }
            }));
        }

        /* JADX INFO: renamed from: lambda$iterator$0$com-google-common-graph-AbstractBaseGraph$2, reason: not valid java name */
        /* synthetic */ EndpointPair m8937lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$2(Object obj) {
            return EndpointPair.ordered(obj, this.node);
        }

        /* JADX INFO: renamed from: lambda$iterator$1$com-google-common-graph-AbstractBaseGraph$2, reason: not valid java name */
        /* synthetic */ EndpointPair m8938lambda$iterator$1$comgooglecommongraphAbstractBaseGraph$2(Object obj) {
            return EndpointPair.ordered(this.node, obj);
        }

        /* JADX INFO: renamed from: lambda$iterator$2$com-google-common-graph-AbstractBaseGraph$2, reason: not valid java name */
        /* synthetic */ EndpointPair m8939lambda$iterator$2$comgooglecommongraphAbstractBaseGraph$2(Object obj) {
            return EndpointPair.unordered(this.node, obj);
        }
    }

    @Override // com.google.common.graph.ArchetypeGraph
    public int degree(N node) {
        if (isDirected()) {
            return IntMath.saturatedAdd(predecessors((Object) node).size(), successors((Object) node).size());
        }
        Set<N> setAdjacentNodes = adjacentNodes(node);
        return IntMath.saturatedAdd(setAdjacentNodes.size(), (allowsSelfLoops() && setAdjacentNodes.contains(node)) ? 1 : 0);
    }

    @Override // com.google.common.graph.ArchetypeGraph
    public int inDegree(N node) {
        return isDirected() ? predecessors((Object) node).size() : degree(node);
    }

    @Override // com.google.common.graph.ArchetypeGraph
    public int outDegree(N node) {
        return isDirected() ? successors((Object) node).size() : degree(node);
    }

    @Override // com.google.common.graph.ArchetypeGraph
    public boolean hasEdgeConnecting(N nodeU, N nodeV) {
        Preconditions.checkNotNull(nodeU);
        Preconditions.checkNotNull(nodeV);
        return nodes().contains(nodeU) && successors((Object) nodeU).contains(nodeV);
    }

    @Override // com.google.common.graph.ArchetypeGraph
    public boolean hasEdgeConnecting(EndpointPair<N> endpoints) {
        Preconditions.checkNotNull(endpoints);
        if (!isOrderingCompatible(endpoints)) {
            return false;
        }
        N nNodeU = endpoints.nodeU();
        return nodes().contains(nNodeU) && successors((Object) nNodeU).contains(endpoints.nodeV());
    }

    @Override // com.google.common.graph.BaseGraph
    public Network<N, EndpointPair<N>> asNetwork() {
        return new AbstractNetwork<N, EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.3
            @Override // com.google.common.graph.Network
            public boolean allowsParallelEdges() {
                return false;
            }

            @Override // com.google.common.graph.ArchetypeGraph
            public Set<N> nodes() {
                return AbstractBaseGraph.this.nodes();
            }

            @Override // com.google.common.graph.Network
            public Set<EndpointPair<N>> edges() {
                return AbstractBaseGraph.this.edges();
            }

            @Override // com.google.common.graph.AbstractNetwork, com.google.common.graph.Network
            public Graph<N> asGraph() {
                BaseGraph baseGraph = AbstractBaseGraph.this;
                if (baseGraph instanceof Graph) {
                    return (Graph) baseGraph;
                }
                if (baseGraph instanceof ValueGraph) {
                    return ((ValueGraph) baseGraph).asGraph();
                }
                throw new UnsupportedOperationException("Unexpected graph type: " + AbstractBaseGraph.this.getClass());
            }

            @Override // com.google.common.graph.ArchetypeGraph
            public boolean isDirected() {
                return AbstractBaseGraph.this.isDirected();
            }

            @Override // com.google.common.graph.ArchetypeGraph
            public boolean allowsSelfLoops() {
                return AbstractBaseGraph.this.allowsSelfLoops();
            }

            @Override // com.google.common.graph.ArchetypeGraph
            public ElementOrder<N> nodeOrder() {
                return AbstractBaseGraph.this.nodeOrder();
            }

            @Override // com.google.common.graph.Network
            public ElementOrder<EndpointPair<N>> edgeOrder() {
                return ElementOrder.unordered();
            }

            @Override // com.google.common.graph.ArchetypeGraph
            public Set<N> adjacentNodes(N node) {
                return AbstractBaseGraph.this.adjacentNodes(node);
            }

            @Override // com.google.common.graph.ArchetypeGraph, com.google.common.graph.PredecessorsFunction
            public Set<N> predecessors(N node) {
                return AbstractBaseGraph.this.predecessors((Object) node);
            }

            @Override // com.google.common.graph.ArchetypeGraph, com.google.common.graph.SuccessorsFunction
            public Set<N> successors(N node) {
                return AbstractBaseGraph.this.successors((Object) node);
            }

            @Override // com.google.common.graph.Network
            public Set<EndpointPair<N>> incidentEdges(N node) {
                return AbstractBaseGraph.this.incidentEdges(node);
            }

            @Override // com.google.common.graph.Network
            public Set<EndpointPair<N>> inEdges(N n) {
                Preconditions.checkNotNull(n);
                Preconditions.checkArgument(nodes().contains(n));
                return (Set<EndpointPair<N>>) nodeInvalidatableSet(new AnonymousClass1(this, n, IncidentEdgeSet.EdgeType.INCOMING), n);
            }

            /* JADX INFO: renamed from: com.google.common.graph.AbstractBaseGraph$3$1, reason: invalid class name */
            class AnonymousClass1 extends IncidentEdgeSet<N> {
                AnonymousClass1(ArchetypeGraph graph, Object node, IncidentEdgeSet.EdgeType edgeType) {
                    super(graph, node, edgeType);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public UnmodifiableIterator<EndpointPair<N>> iterator() {
                    return Iterators.unmodifiableIterator(Iterators.transform(this.graph.predecessors((Object) this.node).iterator(), new Function() { // from class: com.google.common.graph.AbstractBaseGraph$3$1$$ExternalSyntheticLambda0
                        @Override // com.google.common.base.Function
                        public final Object apply(Object obj) {
                            return this.f$0.m8940lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$3$1(obj);
                        }
                    }));
                }

                /* JADX INFO: renamed from: lambda$iterator$0$com-google-common-graph-AbstractBaseGraph$3$1, reason: not valid java name */
                /* synthetic */ EndpointPair m8940lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$3$1(Object obj) {
                    if (this.graph.isDirected()) {
                        return EndpointPair.ordered(obj, this.node);
                    }
                    return EndpointPair.unordered(obj, this.node);
                }
            }

            @Override // com.google.common.graph.Network
            public Set<EndpointPair<N>> outEdges(N n) {
                Preconditions.checkNotNull(n);
                Preconditions.checkArgument(nodes().contains(n));
                return (Set<EndpointPair<N>>) nodeInvalidatableSet(new AnonymousClass2(this, n, IncidentEdgeSet.EdgeType.OUTGOING), n);
            }

            /* JADX INFO: renamed from: com.google.common.graph.AbstractBaseGraph$3$2, reason: invalid class name */
            class AnonymousClass2 extends IncidentEdgeSet<N> {
                AnonymousClass2(ArchetypeGraph graph, Object node, IncidentEdgeSet.EdgeType edgeType) {
                    super(graph, node, edgeType);
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public UnmodifiableIterator<EndpointPair<N>> iterator() {
                    return Iterators.unmodifiableIterator(Iterators.transform(this.graph.successors((Object) this.node).iterator(), new Function() { // from class: com.google.common.graph.AbstractBaseGraph$3$2$$ExternalSyntheticLambda0
                        @Override // com.google.common.base.Function
                        public final Object apply(Object obj) {
                            return this.f$0.m8941lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$3$2(obj);
                        }
                    }));
                }

                /* JADX INFO: renamed from: lambda$iterator$0$com-google-common-graph-AbstractBaseGraph$3$2, reason: not valid java name */
                /* synthetic */ EndpointPair m8941lambda$iterator$0$comgooglecommongraphAbstractBaseGraph$3$2(Object obj) {
                    if (this.graph.isDirected()) {
                        return EndpointPair.ordered(this.node, obj);
                    }
                    return EndpointPair.unordered(this.node, obj);
                }
            }

            @Override // com.google.common.graph.AbstractNetwork, com.google.common.graph.Network
            public Set<EndpointPair<N>> adjacentEdges(EndpointPair<N> endpointPair) {
                Preconditions.checkArgument(edges().contains(endpointPair));
                N nNodeU = endpointPair.nodeU();
                N nNodeV = endpointPair.nodeV();
                return (Set<EndpointPair<N>>) nodePairInvalidatableSet(Sets.difference(Sets.union(incidentEdges(nNodeU), incidentEdges(nNodeV)), ImmutableSet.of(endpointPair)), nNodeU, nNodeV);
            }

            @Override // com.google.common.graph.Network
            public EndpointPair<N> incidentNodes(EndpointPair<N> edge) {
                Preconditions.checkArgument(edges().contains(edge));
                return edge;
            }
        };
    }

    protected final void validateEndpoints(EndpointPair<?> endpoints) {
        Preconditions.checkNotNull(endpoints);
        Preconditions.checkArgument(isOrderingCompatible(endpoints), "Mismatch: endpoints' ordering is not compatible with directionality of the graph");
    }

    protected final boolean isOrderingCompatible(EndpointPair<?> endpoints) {
        return endpoints.isOrdered() == isDirected();
    }

    protected final <T> Set<T> nodeInvalidatableSet(Set<T> set, final N node) {
        return InvalidatableSet.of((Set) set, (Supplier<Boolean>) new Supplier() { // from class: com.google.common.graph.AbstractBaseGraph$$ExternalSyntheticLambda2
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return this.f$0.m8935xbbd68347(node);
            }
        }, (Supplier<String>) new Supplier() { // from class: com.google.common.graph.AbstractBaseGraph$$ExternalSyntheticLambda3
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return String.format("Node %s that was used to generate this set is no longer in the graph.", node);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$nodeInvalidatableSet$0$com-google-common-graph-AbstractBaseGraph, reason: not valid java name */
    /* synthetic */ Boolean m8935xbbd68347(Object obj) {
        return Boolean.valueOf(nodes().contains(obj));
    }

    protected final <T> Set<T> nodePairInvalidatableSet(Set<T> set, final N nodeU, final N nodeV) {
        return InvalidatableSet.of((Set) set, (Supplier<Boolean>) new Supplier() { // from class: com.google.common.graph.AbstractBaseGraph$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return this.f$0.m8936x43c7dfc1(nodeU, nodeV);
            }
        }, (Supplier<String>) new Supplier() { // from class: com.google.common.graph.AbstractBaseGraph$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return String.format("Node %s or node %s that were used to generate this set are no longer in the graph.", nodeU, nodeV);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$nodePairInvalidatableSet$0$com-google-common-graph-AbstractBaseGraph, reason: not valid java name */
    /* synthetic */ Boolean m8936x43c7dfc1(Object obj, Object obj2) {
        return Boolean.valueOf(nodes().contains(obj) && nodes().contains(obj2));
    }
}
