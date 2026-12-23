package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface ImageOrBuilder extends MessageLiteOrBuilder {
    String getAltText();

    ByteString getAltTextBytes();

    String getImageUrl();

    ByteString getImageUrlBytes();

    OnClick getOnClick();

    boolean hasOnClick();
}
