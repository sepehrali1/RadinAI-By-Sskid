package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Struct;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface AuthenticationInfoOrBuilder extends MessageLiteOrBuilder {
    String getAuthoritySelector();

    ByteString getAuthoritySelectorBytes();

    String getPrincipalEmail();

    ByteString getPrincipalEmailBytes();

    String getPrincipalSubject();

    ByteString getPrincipalSubjectBytes();

    ServiceAccountDelegationInfo getServiceAccountDelegationInfo(int i);

    int getServiceAccountDelegationInfoCount();

    List<ServiceAccountDelegationInfo> getServiceAccountDelegationInfoList();

    String getServiceAccountKeyName();

    ByteString getServiceAccountKeyNameBytes();

    Struct getThirdPartyPrincipal();

    boolean hasThirdPartyPrincipal();
}
