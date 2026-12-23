package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface ImageComponentOrBuilder extends MessageLiteOrBuilder {
    String getAltText();

    ByteString getAltTextBytes();

    BorderStyle getBorderStyle();

    ImageCropStyle getCropStyle();

    String getImageUri();

    ByteString getImageUriBytes();

    boolean hasBorderStyle();

    boolean hasCropStyle();
}
