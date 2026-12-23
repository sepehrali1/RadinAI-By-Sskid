package com.google.api;

import com.google.protobuf.Duration;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface BatchingSettingsProtoOrBuilder extends MessageLiteOrBuilder {
    Duration getDelayThreshold();

    int getElementCountLimit();

    int getElementCountThreshold();

    int getFlowControlByteLimit();

    int getFlowControlElementLimit();

    FlowControlLimitExceededBehaviorProto getFlowControlLimitExceededBehavior();

    int getFlowControlLimitExceededBehaviorValue();

    int getRequestByteLimit();

    long getRequestByteThreshold();

    boolean hasDelayThreshold();
}
