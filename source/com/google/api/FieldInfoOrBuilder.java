package com.google.api;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface FieldInfoOrBuilder extends MessageLiteOrBuilder {
    FieldInfo.Format getFormat();

    int getFormatValue();

    TypeReference getReferencedTypes(int i);

    int getReferencedTypesCount();

    List<TypeReference> getReferencedTypesList();
}
