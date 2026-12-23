package io.grpc;

/* JADX INFO: loaded from: classes6.dex */
@FunctionalInterface
public interface ChannelConfigurator {
    void configureChannelBuilder(ManagedChannelBuilder<?> managedChannelBuilder);
}
