package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.type.Color;

/* JADX INFO: loaded from: classes5.dex */
public interface ButtonOrBuilder extends MessageLiteOrBuilder {
    String getAltText();

    ByteString getAltTextBytes();

    Color getColor();

    boolean getDisabled();

    Icon getIcon();

    OnClick getOnClick();

    String getText();

    ByteString getTextBytes();

    Button.Type getType();

    int getTypeValue();

    boolean hasColor();

    boolean hasIcon();

    boolean hasOnClick();
}
