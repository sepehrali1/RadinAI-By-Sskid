package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface MethodSettingsOrBuilder extends MessageLiteOrBuilder {
    String getAutoPopulatedFields(int i);

    ByteString getAutoPopulatedFieldsBytes(int i);

    int getAutoPopulatedFieldsCount();

    List<String> getAutoPopulatedFieldsList();

    BatchingConfigProto getBatching();

    MethodSettings.LongRunning getLongRunning();

    String getSelector();

    ByteString getSelectorBytes();

    boolean hasBatching();

    boolean hasLongRunning();
}
