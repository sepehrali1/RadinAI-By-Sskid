package com.google.shopping.type;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface CustomAttributeOrBuilder extends MessageLiteOrBuilder {
    CustomAttribute getGroupValues(int i);

    int getGroupValuesCount();

    List<CustomAttribute> getGroupValuesList();

    String getName();

    ByteString getNameBytes();

    String getValue();

    ByteString getValueBytes();

    boolean hasName();

    boolean hasValue();
}
