package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ViolationInfo extends GeneratedMessageLite<ViolationInfo, Builder> implements ViolationInfoOrBuilder {
    public static final int CHECKED_VALUE_FIELD_NUMBER = 3;
    public static final int CONSTRAINT_FIELD_NUMBER = 1;
    private static final ViolationInfo DEFAULT_INSTANCE;
    public static final int ERROR_MESSAGE_FIELD_NUMBER = 2;
    private static volatile Parser<ViolationInfo> PARSER = null;
    public static final int POLICY_TYPE_FIELD_NUMBER = 4;
    private int policyType_;
    private String constraint_ = "";
    private String errorMessage_ = "";
    private String checkedValue_ = "";

    private ViolationInfo() {
    }

    public enum PolicyType implements Internal.EnumLite {
        POLICY_TYPE_UNSPECIFIED(0),
        BOOLEAN_CONSTRAINT(1),
        LIST_CONSTRAINT(2),
        CUSTOM_CONSTRAINT(3),
        UNRECOGNIZED(-1);

        public static final int BOOLEAN_CONSTRAINT_VALUE = 1;
        public static final int CUSTOM_CONSTRAINT_VALUE = 3;
        public static final int LIST_CONSTRAINT_VALUE = 2;
        public static final int POLICY_TYPE_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<PolicyType> internalValueMap = new Internal.EnumLiteMap<PolicyType>() { // from class: com.google.cloud.audit.ViolationInfo.PolicyType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PolicyType findValueByNumber(int i) {
                return PolicyType.forNumber(i);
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
        public static PolicyType valueOf(int i) {
            return forNumber(i);
        }

        public static PolicyType forNumber(int i) {
            if (i == 0) {
                return POLICY_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return BOOLEAN_CONSTRAINT;
            }
            if (i == 2) {
                return LIST_CONSTRAINT;
            }
            if (i != 3) {
                return null;
            }
            return CUSTOM_CONSTRAINT;
        }

        public static Internal.EnumLiteMap<PolicyType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PolicyTypeVerifier.INSTANCE;
        }

        private static final class PolicyTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new PolicyTypeVerifier();

            private PolicyTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return PolicyType.forNumber(i) != null;
            }
        }

        PolicyType(int i) {
            this.value = i;
        }
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public String getConstraint() {
        return this.constraint_;
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public ByteString getConstraintBytes() {
        return ByteString.copyFromUtf8(this.constraint_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConstraint(String str) {
        Objects.requireNonNull(str);
        this.constraint_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConstraint() {
        this.constraint_ = getDefaultInstance().getConstraint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setConstraintBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.constraint_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public String getErrorMessage() {
        return this.errorMessage_;
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public ByteString getErrorMessageBytes() {
        return ByteString.copyFromUtf8(this.errorMessage_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorMessage(String str) {
        Objects.requireNonNull(str);
        this.errorMessage_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearErrorMessage() {
        this.errorMessage_ = getDefaultInstance().getErrorMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setErrorMessageBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.errorMessage_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public String getCheckedValue() {
        return this.checkedValue_;
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public ByteString getCheckedValueBytes() {
        return ByteString.copyFromUtf8(this.checkedValue_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedValue(String str) {
        Objects.requireNonNull(str);
        this.checkedValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCheckedValue() {
        this.checkedValue_ = getDefaultInstance().getCheckedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckedValueBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.checkedValue_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public int getPolicyTypeValue() {
        return this.policyType_;
    }

    @Override // com.google.cloud.audit.ViolationInfoOrBuilder
    public PolicyType getPolicyType() {
        PolicyType policyTypeForNumber = PolicyType.forNumber(this.policyType_);
        return policyTypeForNumber == null ? PolicyType.UNRECOGNIZED : policyTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPolicyTypeValue(int i) {
        this.policyType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPolicyType(PolicyType policyType) {
        this.policyType_ = policyType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPolicyType() {
        this.policyType_ = 0;
    }

    public static ViolationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ViolationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ViolationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ViolationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ViolationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ViolationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ViolationInfo parseFrom(InputStream inputStream) throws IOException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ViolationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ViolationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ViolationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ViolationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ViolationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ViolationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ViolationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ViolationInfo violationInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(violationInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ViolationInfo, Builder> implements ViolationInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ViolationInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public String getConstraint() {
            return ((ViolationInfo) this.instance).getConstraint();
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public ByteString getConstraintBytes() {
            return ((ViolationInfo) this.instance).getConstraintBytes();
        }

        public Builder setConstraint(String str) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setConstraint(str);
            return this;
        }

        public Builder clearConstraint() {
            copyOnWrite();
            ((ViolationInfo) this.instance).clearConstraint();
            return this;
        }

        public Builder setConstraintBytes(ByteString byteString) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setConstraintBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public String getErrorMessage() {
            return ((ViolationInfo) this.instance).getErrorMessage();
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public ByteString getErrorMessageBytes() {
            return ((ViolationInfo) this.instance).getErrorMessageBytes();
        }

        public Builder setErrorMessage(String str) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setErrorMessage(str);
            return this;
        }

        public Builder clearErrorMessage() {
            copyOnWrite();
            ((ViolationInfo) this.instance).clearErrorMessage();
            return this;
        }

        public Builder setErrorMessageBytes(ByteString byteString) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setErrorMessageBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public String getCheckedValue() {
            return ((ViolationInfo) this.instance).getCheckedValue();
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public ByteString getCheckedValueBytes() {
            return ((ViolationInfo) this.instance).getCheckedValueBytes();
        }

        public Builder setCheckedValue(String str) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setCheckedValue(str);
            return this;
        }

        public Builder clearCheckedValue() {
            copyOnWrite();
            ((ViolationInfo) this.instance).clearCheckedValue();
            return this;
        }

        public Builder setCheckedValueBytes(ByteString byteString) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setCheckedValueBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public int getPolicyTypeValue() {
            return ((ViolationInfo) this.instance).getPolicyTypeValue();
        }

        public Builder setPolicyTypeValue(int i) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setPolicyTypeValue(i);
            return this;
        }

        @Override // com.google.cloud.audit.ViolationInfoOrBuilder
        public PolicyType getPolicyType() {
            return ((ViolationInfo) this.instance).getPolicyType();
        }

        public Builder setPolicyType(PolicyType policyType) {
            copyOnWrite();
            ((ViolationInfo) this.instance).setPolicyType(policyType);
            return this;
        }

        public Builder clearPolicyType() {
            copyOnWrite();
            ((ViolationInfo) this.instance).clearPolicyType();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.ViolationInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new ViolationInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f", new Object[]{"constraint_", "errorMessage_", "checkedValue_", "policyType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ViolationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ViolationInfo.class) {
                    defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                        PARSER = defaultInstanceBasedParser;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    static {
        ViolationInfo violationInfo = new ViolationInfo();
        DEFAULT_INSTANCE = violationInfo;
        GeneratedMessageLite.registerDefaultInstance(ViolationInfo.class, violationInfo);
    }

    public static ViolationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ViolationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
