package com.google.shopping.type;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes6.dex */
public interface WeightOrBuilder extends MessageLiteOrBuilder {
    long getAmountMicros();

    Weight.WeightUnit getUnit();

    int getUnitValue();

    boolean hasAmountMicros();
}
