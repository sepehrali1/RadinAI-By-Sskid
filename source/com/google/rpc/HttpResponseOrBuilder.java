package com.google.rpc;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpResponseOrBuilder extends MessageLiteOrBuilder {
    ByteString getBody();

    HttpHeader getHeaders(int i);

    int getHeadersCount();

    List<HttpHeader> getHeadersList();

    String getReason();

    ByteString getReasonBytes();

    int getStatus();
}
