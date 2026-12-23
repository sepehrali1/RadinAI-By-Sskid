package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class PolicyViolationInfo extends GeneratedMessageLite<PolicyViolationInfo, Builder> implements PolicyViolationInfoOrBuilder {
    private static final PolicyViolationInfo DEFAULT_INSTANCE;
    public static final int ORG_POLICY_VIOLATION_INFO_FIELD_NUMBER = 1;
    private static volatile Parser<PolicyViolationInfo> PARSER;
    private int bitField0_;
    private OrgPolicyViolationInfo orgPolicyViolationInfo_;

    private PolicyViolationInfo() {
    }

    @Override // com.google.cloud.audit.PolicyViolationInfoOrBuilder
    public boolean hasOrgPolicyViolationInfo() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.cloud.audit.PolicyViolationInfoOrBuilder
    public OrgPolicyViolationInfo getOrgPolicyViolationInfo() {
        OrgPolicyViolationInfo orgPolicyViolationInfo = this.orgPolicyViolationInfo_;
        return orgPolicyViolationInfo == null ? OrgPolicyViolationInfo.getDefaultInstance() : orgPolicyViolationInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrgPolicyViolationInfo(OrgPolicyViolationInfo orgPolicyViolationInfo) {
        Objects.requireNonNull(orgPolicyViolationInfo);
        this.orgPolicyViolationInfo_ = orgPolicyViolationInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOrgPolicyViolationInfo(OrgPolicyViolationInfo orgPolicyViolationInfo) {
        Objects.requireNonNull(orgPolicyViolationInfo);
        OrgPolicyViolationInfo orgPolicyViolationInfo2 = this.orgPolicyViolationInfo_;
        if (orgPolicyViolationInfo2 != null && orgPolicyViolationInfo2 != OrgPolicyViolationInfo.getDefaultInstance()) {
            this.orgPolicyViolationInfo_ = OrgPolicyViolationInfo.newBuilder(this.orgPolicyViolationInfo_).mergeFrom(orgPolicyViolationInfo).buildPartial();
        } else {
            this.orgPolicyViolationInfo_ = orgPolicyViolationInfo;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOrgPolicyViolationInfo() {
        this.orgPolicyViolationInfo_ = null;
        this.bitField0_ &= -2;
    }

    public static PolicyViolationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PolicyViolationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PolicyViolationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PolicyViolationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PolicyViolationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PolicyViolationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PolicyViolationInfo parseFrom(InputStream inputStream) throws IOException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PolicyViolationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PolicyViolationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PolicyViolationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PolicyViolationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PolicyViolationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PolicyViolationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PolicyViolationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(PolicyViolationInfo policyViolationInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(policyViolationInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<PolicyViolationInfo, Builder> implements PolicyViolationInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(PolicyViolationInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.PolicyViolationInfoOrBuilder
        public boolean hasOrgPolicyViolationInfo() {
            return ((PolicyViolationInfo) this.instance).hasOrgPolicyViolationInfo();
        }

        @Override // com.google.cloud.audit.PolicyViolationInfoOrBuilder
        public OrgPolicyViolationInfo getOrgPolicyViolationInfo() {
            return ((PolicyViolationInfo) this.instance).getOrgPolicyViolationInfo();
        }

        public Builder setOrgPolicyViolationInfo(OrgPolicyViolationInfo orgPolicyViolationInfo) {
            copyOnWrite();
            ((PolicyViolationInfo) this.instance).setOrgPolicyViolationInfo(orgPolicyViolationInfo);
            return this;
        }

        public Builder setOrgPolicyViolationInfo(OrgPolicyViolationInfo.Builder builder) {
            copyOnWrite();
            ((PolicyViolationInfo) this.instance).setOrgPolicyViolationInfo(builder.build());
            return this;
        }

        public Builder mergeOrgPolicyViolationInfo(OrgPolicyViolationInfo orgPolicyViolationInfo) {
            copyOnWrite();
            ((PolicyViolationInfo) this.instance).mergeOrgPolicyViolationInfo(orgPolicyViolationInfo);
            return this;
        }

        public Builder clearOrgPolicyViolationInfo() {
            copyOnWrite();
            ((PolicyViolationInfo) this.instance).clearOrgPolicyViolationInfo();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.PolicyViolationInfo$1, reason: invalid class name */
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
                return new PolicyViolationInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "orgPolicyViolationInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PolicyViolationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PolicyViolationInfo.class) {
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
        PolicyViolationInfo policyViolationInfo = new PolicyViolationInfo();
        DEFAULT_INSTANCE = policyViolationInfo;
        GeneratedMessageLite.registerDefaultInstance(PolicyViolationInfo.class, policyViolationInfo);
    }

    public static PolicyViolationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PolicyViolationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
