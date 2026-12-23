package com.google.type;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes6.dex */
public interface LocalizedTextOrBuilder extends MessageLiteOrBuilder {
    String getLanguageCode();

    ByteString getLanguageCodeBytes();

    String getText();

    ByteString getTextBytes();
}
