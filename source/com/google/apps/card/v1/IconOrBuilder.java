package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface IconOrBuilder extends MessageLiteOrBuilder {
    String getAltText();

    ByteString getAltTextBytes();

    String getIconUrl();

    ByteString getIconUrlBytes();

    Icon.IconsCase getIconsCase();

    Widget.ImageType getImageType();

    int getImageTypeValue();

    String getKnownIcon();

    ByteString getKnownIconBytes();

    MaterialIcon getMaterialIcon();

    boolean hasIconUrl();

    boolean hasKnownIcon();

    boolean hasMaterialIcon();
}
