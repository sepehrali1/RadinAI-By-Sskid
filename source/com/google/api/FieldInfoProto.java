package com.google.api;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class FieldInfoProto {
    public static final int FIELD_INFO_FIELD_NUMBER = 291403980;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, FieldInfo> fieldInfo = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), FieldInfo.getDefaultInstance(), FieldInfo.getDefaultInstance(), null, FIELD_INFO_FIELD_NUMBER, WireFormat.FieldType.MESSAGE, FieldInfo.class);

    private FieldInfoProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) fieldInfo);
    }
}
