package com.google.protobuf;

/* JADX INFO: loaded from: classes6.dex */
@CheckReturnValue
final class ExtensionSchemas {
    private static final ExtensionSchema<?> LITE_SCHEMA = new ExtensionSchemaLite();

    static ExtensionSchema<?> lite() {
        return LITE_SCHEMA;
    }

    private ExtensionSchemas() {
    }
}
