package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface JwtLocationOrBuilder extends MessageLiteOrBuilder {
    String getCookie();

    ByteString getCookieBytes();

    String getHeader();

    ByteString getHeaderBytes();

    JwtLocation.InCase getInCase();

    String getQuery();

    ByteString getQueryBytes();

    String getValuePrefix();

    ByteString getValuePrefixBytes();

    boolean hasCookie();

    boolean hasHeader();

    boolean hasQuery();
}
