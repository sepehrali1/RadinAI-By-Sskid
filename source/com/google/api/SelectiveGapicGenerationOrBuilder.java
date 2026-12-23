package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface SelectiveGapicGenerationOrBuilder extends MessageLiteOrBuilder {
    boolean getGenerateOmittedAsInternal();

    String getMethods(int i);

    ByteString getMethodsBytes(int i);

    int getMethodsCount();

    List<String> getMethodsList();
}
