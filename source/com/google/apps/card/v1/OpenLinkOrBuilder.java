package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface OpenLinkOrBuilder extends MessageLiteOrBuilder {
    OpenLink.OnClose getOnClose();

    int getOnCloseValue();

    OpenLink.OpenAs getOpenAs();

    int getOpenAsValue();

    String getUrl();

    ByteString getUrlBytes();
}
