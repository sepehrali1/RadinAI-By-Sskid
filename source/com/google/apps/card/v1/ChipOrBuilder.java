package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface ChipOrBuilder extends MessageLiteOrBuilder {
    String getAltText();

    ByteString getAltTextBytes();

    boolean getDisabled();

    @Deprecated
    boolean getEnabled();

    Icon getIcon();

    String getLabel();

    ByteString getLabelBytes();

    OnClick getOnClick();

    boolean hasIcon();

    boolean hasOnClick();
}
