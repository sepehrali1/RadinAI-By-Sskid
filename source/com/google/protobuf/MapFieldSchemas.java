package com.google.protobuf;

/* JADX INFO: loaded from: classes6.dex */
@CheckReturnValue
final class MapFieldSchemas {
    private static final MapFieldSchema LITE_SCHEMA = new MapFieldSchemaLite();

    static MapFieldSchema lite() {
        return LITE_SCHEMA;
    }

    private MapFieldSchemas() {
    }
}
