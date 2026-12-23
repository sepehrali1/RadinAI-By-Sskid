package io.grpc.internal;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import io.grpc.LongCounterMetricInstrument;
import io.grpc.LongUpDownCounterMetricInstrument;
import io.grpc.MetricInstrumentRegistry;
import io.grpc.MetricRecorder;

/* JADX INFO: loaded from: classes6.dex */
final class SubchannelMetrics {
    private static final LongCounterMetricInstrument connectionAttemptsFailed;
    private static final LongCounterMetricInstrument connectionAttemptsSucceeded;
    private static final LongCounterMetricInstrument disconnections;
    private static final LongUpDownCounterMetricInstrument openConnections;
    private final MetricRecorder metricRecorder;

    public SubchannelMetrics(MetricRecorder metricRecorder) {
        this.metricRecorder = metricRecorder;
    }

    static {
        MetricInstrumentRegistry defaultRegistry = MetricInstrumentRegistry.getDefaultRegistry();
        disconnections = defaultRegistry.registerLongCounter("grpc.subchannel.disconnections", "EXPERIMENTAL. Number of times the selected subchannel becomes disconnected", "{disconnection}", Lists.newArrayList("grpc.target"), Lists.newArrayList("grpc.lb.backend_service", "grpc.lb.locality", "grpc.disconnect_error"), false);
        connectionAttemptsSucceeded = defaultRegistry.registerLongCounter("grpc.subchannel.connection_attempts_succeeded", "EXPERIMENTAL. Number of successful connection attempts", "{attempt}", Lists.newArrayList("grpc.target"), Lists.newArrayList("grpc.lb.backend_service", "grpc.lb.locality"), false);
        connectionAttemptsFailed = defaultRegistry.registerLongCounter("grpc.subchannel.connection_attempts_failed", "EXPERIMENTAL. Number of failed connection attempts", "{attempt}", Lists.newArrayList("grpc.target"), Lists.newArrayList("grpc.lb.backend_service", "grpc.lb.locality"), false);
        openConnections = defaultRegistry.registerLongUpDownCounter("grpc.subchannel.open_connections", "EXPERIMENTAL. Number of open connections.", "{connection}", Lists.newArrayList("grpc.target"), Lists.newArrayList("grpc.security_level", "grpc.lb.backend_service", "grpc.lb.locality"), false);
    }

    public void recordConnectionAttemptSucceeded(String str, String str2, String str3, String str4) {
        this.metricRecorder.addLongCounter(connectionAttemptsSucceeded, 1L, ImmutableList.of(str), ImmutableList.of(str2, str3));
        this.metricRecorder.addLongUpDownCounter(openConnections, 1L, ImmutableList.of(str), ImmutableList.of(str4, str2, str3));
    }

    public void recordConnectionAttemptFailed(String str, String str2, String str3) {
        this.metricRecorder.addLongCounter(connectionAttemptsFailed, 1L, ImmutableList.of(str), ImmutableList.of(str2, str3));
    }

    public void recordDisconnection(String str, String str2, String str3, String str4, String str5) {
        this.metricRecorder.addLongCounter(disconnections, 1L, ImmutableList.of(str), ImmutableList.of(str2, str3, str4));
        this.metricRecorder.addLongUpDownCounter(openConnections, -1L, ImmutableList.of(str), ImmutableList.of(str5, str2, str3));
    }
}
