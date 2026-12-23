package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface ViolationInfoOrBuilder extends MessageLiteOrBuilder {
    String getCheckedValue();

    ByteString getCheckedValueBytes();

    String getConstraint();

    ByteString getConstraintBytes();

    String getErrorMessage();

    ByteString getErrorMessageBytes();

    ViolationInfo.PolicyType getPolicyType();

    int getPolicyTypeValue();
}
