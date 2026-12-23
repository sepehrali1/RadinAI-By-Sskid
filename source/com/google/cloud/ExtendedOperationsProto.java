package com.google.cloud;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;

/* JADX INFO: loaded from: classes5.dex */
public final class ExtendedOperationsProto {
    public static final int OPERATION_FIELD_FIELD_NUMBER = 1149;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, OperationResponseMapping> operationField = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), OperationResponseMapping.UNDEFINED, null, OperationResponseMapping.internalGetValueMap(), OPERATION_FIELD_FIELD_NUMBER, WireFormat.FieldType.ENUM, OperationResponseMapping.class);
    public static final int OPERATION_REQUEST_FIELD_FIELD_NUMBER = 1150;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, String> operationRequestField = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), "", null, null, OPERATION_REQUEST_FIELD_FIELD_NUMBER, WireFormat.FieldType.STRING, String.class);
    public static final int OPERATION_RESPONSE_FIELD_FIELD_NUMBER = 1151;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, String> operationResponseField = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), "", null, null, OPERATION_RESPONSE_FIELD_FIELD_NUMBER, WireFormat.FieldType.STRING, String.class);
    public static final int OPERATION_SERVICE_FIELD_NUMBER = 1249;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MethodOptions, String> operationService = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MethodOptions.getDefaultInstance(), "", null, null, OPERATION_SERVICE_FIELD_NUMBER, WireFormat.FieldType.STRING, String.class);
    public static final int OPERATION_POLLING_METHOD_FIELD_NUMBER = 1250;
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MethodOptions, Boolean> operationPollingMethod = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MethodOptions.getDefaultInstance(), false, null, null, OPERATION_POLLING_METHOD_FIELD_NUMBER, WireFormat.FieldType.BOOL, Boolean.class);

    private ExtendedOperationsProto() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) operationField);
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) operationRequestField);
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) operationResponseField);
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) operationService);
        extensionRegistryLite.add((GeneratedMessageLite.GeneratedExtension<?, ?>) operationPollingMethod);
    }
}
