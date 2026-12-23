package com.google.api;

import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public enum FlowControlLimitExceededBehaviorProto implements Internal.EnumLite {
    UNSET_BEHAVIOR(0),
    THROW_EXCEPTION(1),
    BLOCK(2),
    IGNORE(3),
    UNRECOGNIZED(-1);

    public static final int BLOCK_VALUE = 2;
    public static final int IGNORE_VALUE = 3;
    public static final int THROW_EXCEPTION_VALUE = 1;
    public static final int UNSET_BEHAVIOR_VALUE = 0;
    private static final Internal.EnumLiteMap<FlowControlLimitExceededBehaviorProto> internalValueMap = new Internal.EnumLiteMap<FlowControlLimitExceededBehaviorProto>() { // from class: com.google.api.FlowControlLimitExceededBehaviorProto.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public FlowControlLimitExceededBehaviorProto findValueByNumber(int i) {
            return FlowControlLimitExceededBehaviorProto.forNumber(i);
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
    public static FlowControlLimitExceededBehaviorProto valueOf(int i) {
        return forNumber(i);
    }

    public static FlowControlLimitExceededBehaviorProto forNumber(int i) {
        if (i == 0) {
            return UNSET_BEHAVIOR;
        }
        if (i == 1) {
            return THROW_EXCEPTION;
        }
        if (i == 2) {
            return BLOCK;
        }
        if (i != 3) {
            return null;
        }
        return IGNORE;
    }

    public static Internal.EnumLiteMap<FlowControlLimitExceededBehaviorProto> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return FlowControlLimitExceededBehaviorProtoVerifier.INSTANCE;
    }

    private static final class FlowControlLimitExceededBehaviorProtoVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new FlowControlLimitExceededBehaviorProtoVerifier();

        private FlowControlLimitExceededBehaviorProtoVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return FlowControlLimitExceededBehaviorProto.forNumber(i) != null;
        }
    }

    FlowControlLimitExceededBehaviorProto(int i) {
        this.value = i;
    }
}
