package com.google.cloud.audit;

import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Struct;
import com.google.rpc.Status;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface AuditLogOrBuilder extends MessageLiteOrBuilder {
    AuthenticationInfo getAuthenticationInfo();

    AuthorizationInfo getAuthorizationInfo(int i);

    int getAuthorizationInfoCount();

    List<AuthorizationInfo> getAuthorizationInfoList();

    Struct getMetadata();

    String getMethodName();

    ByteString getMethodNameBytes();

    long getNumResponseItems();

    PolicyViolationInfo getPolicyViolationInfo();

    Struct getRequest();

    RequestMetadata getRequestMetadata();

    ResourceLocation getResourceLocation();

    String getResourceName();

    ByteString getResourceNameBytes();

    Struct getResourceOriginalState();

    Struct getResponse();

    @Deprecated
    Any getServiceData();

    String getServiceName();

    ByteString getServiceNameBytes();

    Status getStatus();

    boolean hasAuthenticationInfo();

    boolean hasMetadata();

    boolean hasPolicyViolationInfo();

    boolean hasRequest();

    boolean hasRequestMetadata();

    boolean hasResourceLocation();

    boolean hasResourceOriginalState();

    boolean hasResponse();

    @Deprecated
    boolean hasServiceData();

    boolean hasStatus();
}
