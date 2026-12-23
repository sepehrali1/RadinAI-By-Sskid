package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.rpc.context.AttributeContext;

/* JADX INFO: loaded from: classes5.dex */
public interface AuthorizationInfoOrBuilder extends MessageLiteOrBuilder {
    boolean getGranted();

    String getPermission();

    ByteString getPermissionBytes();

    AuthorizationInfo.PermissionType getPermissionType();

    int getPermissionTypeValue();

    String getResource();

    AttributeContext.Resource getResourceAttributes();

    ByteString getResourceBytes();

    boolean hasResourceAttributes();
}
