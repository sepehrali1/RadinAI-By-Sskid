package com.google.shopping.type;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes6.dex */
public interface PriceOrBuilder extends MessageLiteOrBuilder {
    long getAmountMicros();

    String getCurrencyCode();

    ByteString getCurrencyCodeBytes();

    boolean hasAmountMicros();

    boolean hasCurrencyCode();
}
