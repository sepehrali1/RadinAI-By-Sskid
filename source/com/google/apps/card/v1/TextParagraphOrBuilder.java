package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface TextParagraphOrBuilder extends MessageLiteOrBuilder {
    int getMaxLines();

    String getText();

    ByteString getTextBytes();

    TextParagraph.TextSyntax getTextSyntax();

    int getTextSyntaxValue();
}
