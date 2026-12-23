package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface FieldPolicyOrBuilder extends MessageLiteOrBuilder {
    String getResourcePermission();

    ByteString getResourcePermissionBytes();

    String getResourceType();

    ByteString getResourceTypeBytes();

    String getSelector();

    ByteString getSelectorBytes();
}
