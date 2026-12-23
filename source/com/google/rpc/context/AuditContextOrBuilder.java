package com.google.rpc.context;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Struct;

/* JADX INFO: loaded from: classes6.dex */
public interface AuditContextOrBuilder extends MessageLiteOrBuilder {
    ByteString getAuditLog();

    Struct getScrubbedRequest();

    Struct getScrubbedResponse();

    int getScrubbedResponseItemCount();

    String getTargetResource();

    ByteString getTargetResourceBytes();

    boolean hasScrubbedRequest();

    boolean hasScrubbedResponse();
}
