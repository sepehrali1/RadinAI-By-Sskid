package com.google.cloud;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes5.dex */
public enum OperationResponseMapping implements Internal.EnumLite {
    UNDEFINED(0),
    NAME(1),
    STATUS(2),
    ERROR_CODE(3),
    ERROR_MESSAGE(4),
    UNRECOGNIZED(-1);

    public static final int ERROR_CODE_VALUE = 3;
    public static final int ERROR_MESSAGE_VALUE = 4;
    public static final int NAME_VALUE = 1;
    public static final int STATUS_VALUE = 2;
    public static final int UNDEFINED_VALUE = 0;
    private static final Internal.EnumLiteMap<OperationResponseMapping> internalValueMap = new Internal.EnumLiteMap<OperationResponseMapping>() { // from class: com.google.cloud.OperationResponseMapping.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public OperationResponseMapping findValueByNumber(int i) {
            return OperationResponseMapping.forNumber(i);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == UNRECOGNIZED) {
            return Internal.throwCannotGetNumberOfUnrecognized();
        }
        return this.value;
    }

    @Deprecated
    public static OperationResponseMapping valueOf(int i) {
        return forNumber(i);
    }

    public static OperationResponseMapping forNumber(int i) {
        if (i == 0) {
            return UNDEFINED;
        }
        if (i == 1) {
            return NAME;
        }
        if (i == 2) {
            return STATUS;
        }
        if (i == 3) {
            return ERROR_CODE;
        }
        if (i != 4) {
            return null;
        }
        return ERROR_MESSAGE;
    }

    public static Internal.EnumLiteMap<OperationResponseMapping> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return OperationResponseMappingVerifier.INSTANCE;
    }

    private static final class OperationResponseMappingVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new OperationResponseMappingVerifier();

        private OperationResponseMappingVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return OperationResponseMapping.forNumber(i) != null;
        }
    }

    OperationResponseMapping(int i) {
        this.value = i;
    }
}
