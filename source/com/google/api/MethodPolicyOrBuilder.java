package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface MethodPolicyOrBuilder extends MessageLiteOrBuilder {
    FieldPolicy getRequestPolicies(int i);

    int getRequestPoliciesCount();

    List<FieldPolicy> getRequestPoliciesList();

    String getSelector();

    ByteString getSelectorBytes();
}
