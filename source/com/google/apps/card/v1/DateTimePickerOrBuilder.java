package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface DateTimePickerOrBuilder extends MessageLiteOrBuilder {
    String getLabel();

    ByteString getLabelBytes();

    String getName();

    ByteString getNameBytes();

    Action getOnChangeAction();

    int getTimezoneOffsetDate();

    DateTimePicker.DateTimePickerType getType();

    int getTypeValue();

    long getValueMsEpoch();

    boolean hasOnChangeAction();

    boolean hasValueMsEpoch();
}
