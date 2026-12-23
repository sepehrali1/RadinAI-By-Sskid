package com.google.protobuf;

/* JADX INFO: loaded from: classes6.dex */
@CheckReturnValue
final class NewInstanceSchemas {
    private static final NewInstanceSchema LITE_SCHEMA = new NewInstanceSchemaLite();

    static NewInstanceSchema lite() {
        return LITE_SCHEMA;
    }

    private NewInstanceSchemas() {
    }
}
