package io.grpc;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class InternalTcpMetrics {
    public static final LongCounterMetricInstrument CONNECTIONS_CREATED_INSTRUMENT;
    public static final LongUpDownCounterMetricInstrument CONNECTION_COUNT_INSTRUMENT;
    public static final DoubleHistogramMetricInstrument MIN_RTT_INSTRUMENT;
    private static final List<String> OPTIONAL_LABELS;
    public static final LongCounterMetricInstrument PACKETS_RETRANSMITTED_INSTRUMENT;
    public static final LongCounterMetricInstrument RECURRING_RETRANSMITS_INSTRUMENT;

    private InternalTcpMetrics() {
    }

    static {
        List<String> listAsList = Arrays.asList("network.local.address", "network.local.port", "network.peer.address", "network.peer.port");
        OPTIONAL_LABELS = listAsList;
        MIN_RTT_INSTRUMENT = MetricInstrumentRegistry.getDefaultRegistry().registerDoubleHistogram("grpc.tcp.min_rtt", "Minimum round-trip time of a TCP connection", "s", Collections.emptyList(), Collections.emptyList(), listAsList, false);
        CONNECTIONS_CREATED_INSTRUMENT = MetricInstrumentRegistry.getDefaultRegistry().registerLongCounter("grpc.tcp.connections_created", "The total number of TCP connections established.", "{connection}", Collections.emptyList(), listAsList, false);
        CONNECTION_COUNT_INSTRUMENT = MetricInstrumentRegistry.getDefaultRegistry().registerLongUpDownCounter("grpc.tcp.connection_count", "The current number of active TCP connections.", "{connection}", Collections.emptyList(), listAsList, false);
        PACKETS_RETRANSMITTED_INSTRUMENT = MetricInstrumentRegistry.getDefaultRegistry().registerLongCounter("grpc.tcp.packets_retransmitted", "The total number of packets retransmitted for all TCP connections.", "{packet}", Collections.emptyList(), listAsList, false);
        RECURRING_RETRANSMITS_INSTRUMENT = MetricInstrumentRegistry.getDefaultRegistry().registerLongCounter("grpc.tcp.recurring_retransmits", "The total number of times the retransmit timer popped for all TCP connections.", "{timeout}", Collections.emptyList(), listAsList, false);
    }
}
