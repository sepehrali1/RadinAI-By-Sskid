package com.google.apps.card.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import com.google.type.Color;

/* JADX INFO: loaded from: classes5.dex */
public interface BorderStyleOrBuilder extends MessageLiteOrBuilder {
    int getCornerRadius();

    Color getStrokeColor();

    BorderStyle.BorderType getType();

    int getTypeValue();

    boolean hasStrokeColor();
}
