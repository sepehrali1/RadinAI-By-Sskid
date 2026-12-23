package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Struct;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface OrgPolicyViolationInfoOrBuilder extends MessageLiteOrBuilder {
    boolean containsResourceTags(String str);

    Struct getPayload();

    @Deprecated
    Map<String, String> getResourceTags();

    int getResourceTagsCount();

    Map<String, String> getResourceTagsMap();

    String getResourceTagsOrDefault(String str, String str2);

    String getResourceTagsOrThrow(String str);

    String getResourceType();

    ByteString getResourceTypeBytes();

    ViolationInfo getViolationInfo(int i);

    int getViolationInfoCount();

    List<ViolationInfo> getViolationInfoList();

    boolean hasPayload();
}
