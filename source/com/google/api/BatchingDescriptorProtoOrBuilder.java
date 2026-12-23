package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface BatchingDescriptorProtoOrBuilder extends MessageLiteOrBuilder {
    String getBatchedField();

    ByteString getBatchedFieldBytes();

    String getDiscriminatorFields(int i);

    ByteString getDiscriminatorFieldsBytes(int i);

    int getDiscriminatorFieldsCount();

    List<String> getDiscriminatorFieldsList();

    String getSubresponseField();

    ByteString getSubresponseFieldBytes();
}
