package com.google.api;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class RoutingProto {
    public static final int ROUTING_FIELD_NUMBER = 72295729;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MethodOptions, RoutingRule> routing = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MethodOptions.getDefaultInstance(), RoutingRule.getDefaultInstance(), RoutingRule.getDefaultInstance(), null, ROUTING_FIELD_NUMBER, WireFormat.FieldType.MESSAGE, RoutingRule.class);

    private RoutingProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) routing);
    }
}
