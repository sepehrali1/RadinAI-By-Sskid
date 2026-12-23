package com.google.api;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface BatchingConfigProtoOrBuilder extends MessageLiteOrBuilder {
    BatchingDescriptorProto getBatchDescriptor();

    BatchingSettingsProto getThresholds();

    boolean hasBatchDescriptor();

    boolean hasThresholds();
}
