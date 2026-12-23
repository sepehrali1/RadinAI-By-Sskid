package com.google.cloud.audit;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.Struct;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class AuthenticationInfo extends GeneratedMessageLite<AuthenticationInfo, Builder> implements AuthenticationInfoOrBuilder {
    public static final int AUTHORITY_SELECTOR_FIELD_NUMBER = 2;
    private static final AuthenticationInfo DEFAULT_INSTANCE;
    private static volatile Parser<AuthenticationInfo> PARSER = null;
    public static final int PRINCIPAL_EMAIL_FIELD_NUMBER = 1;
    public static final int PRINCIPAL_SUBJECT_FIELD_NUMBER = 8;
    public static final int SERVICE_ACCOUNT_DELEGATION_INFO_FIELD_NUMBER = 6;
    public static final int SERVICE_ACCOUNT_KEY_NAME_FIELD_NUMBER = 5;
    public static final int THIRD_PARTY_PRINCIPAL_FIELD_NUMBER = 4;
    private int bitField0_;
    private Struct thirdPartyPrincipal_;
    private String principalEmail_ = "";
    private String authoritySelector_ = "";
    private String serviceAccountKeyName_ = "";
    private Internal.ProtobufList<ServiceAccountDelegationInfo> serviceAccountDelegationInfo_ = emptyProtobufList();
    private String principalSubject_ = "";

    private AuthenticationInfo() {
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public String getPrincipalEmail() {
        return this.principalEmail_;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public ByteString getPrincipalEmailBytes() {
        return ByteString.copyFromUtf8(this.principalEmail_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrincipalEmail(String str) {
        Objects.requireNonNull(str);
        this.principalEmail_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrincipalEmail() {
        this.principalEmail_ = getDefaultInstance().getPrincipalEmail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrincipalEmailBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.principalEmail_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public String getAuthoritySelector() {
        return this.authoritySelector_;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public ByteString getAuthoritySelectorBytes() {
        return ByteString.copyFromUtf8(this.authoritySelector_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuthoritySelector(String str) {
        Objects.requireNonNull(str);
        this.authoritySelector_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthoritySelector() {
        this.authoritySelector_ = getDefaultInstance().getAuthoritySelector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuthoritySelectorBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.authoritySelector_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public boolean hasThirdPartyPrincipal() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public Struct getThirdPartyPrincipal() {
        Struct struct = this.thirdPartyPrincipal_;
        return struct == null ? Struct.getDefaultInstance() : struct;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThirdPartyPrincipal(Struct struct) {
        Objects.requireNonNull(struct);
        this.thirdPartyPrincipal_ = struct;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeThirdPartyPrincipal(Struct struct) {
        Objects.requireNonNull(struct);
        Struct struct2 = this.thirdPartyPrincipal_;
        if (struct2 != null && struct2 != Struct.getDefaultInstance()) {
            this.thirdPartyPrincipal_ = Struct.newBuilder(this.thirdPartyPrincipal_).mergeFrom(struct).buildPartial();
        } else {
            this.thirdPartyPrincipal_ = struct;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearThirdPartyPrincipal() {
        this.thirdPartyPrincipal_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public String getServiceAccountKeyName() {
        return this.serviceAccountKeyName_;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public ByteString getServiceAccountKeyNameBytes() {
        return ByteString.copyFromUtf8(this.serviceAccountKeyName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceAccountKeyName(String str) {
        Objects.requireNonNull(str);
        this.serviceAccountKeyName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServiceAccountKeyName() {
        this.serviceAccountKeyName_ = getDefaultInstance().getServiceAccountKeyName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceAccountKeyNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.serviceAccountKeyName_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public List<ServiceAccountDelegationInfo> getServiceAccountDelegationInfoList() {
        return this.serviceAccountDelegationInfo_;
    }

    public List<? extends ServiceAccountDelegationInfoOrBuilder> getServiceAccountDelegationInfoOrBuilderList() {
        return this.serviceAccountDelegationInfo_;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public int getServiceAccountDelegationInfoCount() {
        return this.serviceAccountDelegationInfo_.size();
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public ServiceAccountDelegationInfo getServiceAccountDelegationInfo(int i) {
        return this.serviceAccountDelegationInfo_.get(i);
    }

    public ServiceAccountDelegationInfoOrBuilder getServiceAccountDelegationInfoOrBuilder(int i) {
        return this.serviceAccountDelegationInfo_.get(i);
    }

    private void ensureServiceAccountDelegationInfoIsMutable() {
        Internal.ProtobufList<ServiceAccountDelegationInfo> protobufList = this.serviceAccountDelegationInfo_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.serviceAccountDelegationInfo_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServiceAccountDelegationInfo(int i, ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
        Objects.requireNonNull(serviceAccountDelegationInfo);
        ensureServiceAccountDelegationInfoIsMutable();
        this.serviceAccountDelegationInfo_.set(i, serviceAccountDelegationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addServiceAccountDelegationInfo(ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
        Objects.requireNonNull(serviceAccountDelegationInfo);
        ensureServiceAccountDelegationInfoIsMutable();
        this.serviceAccountDelegationInfo_.add(serviceAccountDelegationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addServiceAccountDelegationInfo(int i, ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
        Objects.requireNonNull(serviceAccountDelegationInfo);
        ensureServiceAccountDelegationInfoIsMutable();
        this.serviceAccountDelegationInfo_.add(i, serviceAccountDelegationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllServiceAccountDelegationInfo(Iterable<? extends ServiceAccountDelegationInfo> iterable) {
        ensureServiceAccountDelegationInfoIsMutable();
        AbstractMessageLite.addAll(iterable, this.serviceAccountDelegationInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServiceAccountDelegationInfo() {
        this.serviceAccountDelegationInfo_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeServiceAccountDelegationInfo(int i) {
        ensureServiceAccountDelegationInfoIsMutable();
        this.serviceAccountDelegationInfo_.remove(i);
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public String getPrincipalSubject() {
        return this.principalSubject_;
    }

    @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
    public ByteString getPrincipalSubjectBytes() {
        return ByteString.copyFromUtf8(this.principalSubject_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrincipalSubject(String str) {
        Objects.requireNonNull(str);
        this.principalSubject_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrincipalSubject() {
        this.principalSubject_ = getDefaultInstance().getPrincipalSubject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrincipalSubjectBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.principalSubject_ = byteString.toStringUtf8();
    }

    public static AuthenticationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static AuthenticationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AuthenticationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AuthenticationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AuthenticationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AuthenticationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AuthenticationInfo parseFrom(InputStream inputStream) throws IOException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthenticationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthenticationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AuthenticationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthenticationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuthenticationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthenticationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AuthenticationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuthenticationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AuthenticationInfo authenticationInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(authenticationInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<AuthenticationInfo, Builder> implements AuthenticationInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(AuthenticationInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public String getPrincipalEmail() {
            return ((AuthenticationInfo) this.instance).getPrincipalEmail();
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public ByteString getPrincipalEmailBytes() {
            return ((AuthenticationInfo) this.instance).getPrincipalEmailBytes();
        }

        public Builder setPrincipalEmail(String str) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setPrincipalEmail(str);
            return this;
        }

        public Builder clearPrincipalEmail() {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).clearPrincipalEmail();
            return this;
        }

        public Builder setPrincipalEmailBytes(ByteString byteString) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setPrincipalEmailBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public String getAuthoritySelector() {
            return ((AuthenticationInfo) this.instance).getAuthoritySelector();
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public ByteString getAuthoritySelectorBytes() {
            return ((AuthenticationInfo) this.instance).getAuthoritySelectorBytes();
        }

        public Builder setAuthoritySelector(String str) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setAuthoritySelector(str);
            return this;
        }

        public Builder clearAuthoritySelector() {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).clearAuthoritySelector();
            return this;
        }

        public Builder setAuthoritySelectorBytes(ByteString byteString) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setAuthoritySelectorBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public boolean hasThirdPartyPrincipal() {
            return ((AuthenticationInfo) this.instance).hasThirdPartyPrincipal();
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public Struct getThirdPartyPrincipal() {
            return ((AuthenticationInfo) this.instance).getThirdPartyPrincipal();
        }

        public Builder setThirdPartyPrincipal(Struct struct) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setThirdPartyPrincipal(struct);
            return this;
        }

        public Builder setThirdPartyPrincipal(Struct.Builder builder) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setThirdPartyPrincipal(builder.build());
            return this;
        }

        public Builder mergeThirdPartyPrincipal(Struct struct) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).mergeThirdPartyPrincipal(struct);
            return this;
        }

        public Builder clearThirdPartyPrincipal() {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).clearThirdPartyPrincipal();
            return this;
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public String getServiceAccountKeyName() {
            return ((AuthenticationInfo) this.instance).getServiceAccountKeyName();
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public ByteString getServiceAccountKeyNameBytes() {
            return ((AuthenticationInfo) this.instance).getServiceAccountKeyNameBytes();
        }

        public Builder setServiceAccountKeyName(String str) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setServiceAccountKeyName(str);
            return this;
        }

        public Builder clearServiceAccountKeyName() {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).clearServiceAccountKeyName();
            return this;
        }

        public Builder setServiceAccountKeyNameBytes(ByteString byteString) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setServiceAccountKeyNameBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public List<ServiceAccountDelegationInfo> getServiceAccountDelegationInfoList() {
            return Collections.unmodifiableList(((AuthenticationInfo) this.instance).getServiceAccountDelegationInfoList());
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public int getServiceAccountDelegationInfoCount() {
            return ((AuthenticationInfo) this.instance).getServiceAccountDelegationInfoCount();
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public ServiceAccountDelegationInfo getServiceAccountDelegationInfo(int i) {
            return ((AuthenticationInfo) this.instance).getServiceAccountDelegationInfo(i);
        }

        public Builder setServiceAccountDelegationInfo(int i, ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setServiceAccountDelegationInfo(i, serviceAccountDelegationInfo);
            return this;
        }

        public Builder setServiceAccountDelegationInfo(int i, ServiceAccountDelegationInfo.Builder builder) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setServiceAccountDelegationInfo(i, builder.build());
            return this;
        }

        public Builder addServiceAccountDelegationInfo(ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).addServiceAccountDelegationInfo(serviceAccountDelegationInfo);
            return this;
        }

        public Builder addServiceAccountDelegationInfo(int i, ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).addServiceAccountDelegationInfo(i, serviceAccountDelegationInfo);
            return this;
        }

        public Builder addServiceAccountDelegationInfo(ServiceAccountDelegationInfo.Builder builder) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).addServiceAccountDelegationInfo(builder.build());
            return this;
        }

        public Builder addServiceAccountDelegationInfo(int i, ServiceAccountDelegationInfo.Builder builder) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).addServiceAccountDelegationInfo(i, builder.build());
            return this;
        }

        public Builder addAllServiceAccountDelegationInfo(Iterable<? extends ServiceAccountDelegationInfo> iterable) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).addAllServiceAccountDelegationInfo(iterable);
            return this;
        }

        public Builder clearServiceAccountDelegationInfo() {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).clearServiceAccountDelegationInfo();
            return this;
        }

        public Builder removeServiceAccountDelegationInfo(int i) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).removeServiceAccountDelegationInfo(i);
            return this;
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public String getPrincipalSubject() {
            return ((AuthenticationInfo) this.instance).getPrincipalSubject();
        }

        @Override // com.google.cloud.audit.AuthenticationInfoOrBuilder
        public ByteString getPrincipalSubjectBytes() {
            return ((AuthenticationInfo) this.instance).getPrincipalSubjectBytes();
        }

        public Builder setPrincipalSubject(String str) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setPrincipalSubject(str);
            return this;
        }

        public Builder clearPrincipalSubject() {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).clearPrincipalSubject();
            return this;
        }

        public Builder setPrincipalSubjectBytes(ByteString byteString) {
            copyOnWrite();
            ((AuthenticationInfo) this.instance).setPrincipalSubjectBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.AuthenticationInfo$1, reason: invalid class name */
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
                return new AuthenticationInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\b\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0004ဉ\u0000\u0005Ȉ\u0006\u001b\bȈ", new Object[]{"bitField0_", "principalEmail_", "authoritySelector_", "thirdPartyPrincipal_", "serviceAccountKeyName_", "serviceAccountDelegationInfo_", ServiceAccountDelegationInfo.class, "principalSubject_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AuthenticationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (AuthenticationInfo.class) {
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
        AuthenticationInfo authenticationInfo = new AuthenticationInfo();
        DEFAULT_INSTANCE = authenticationInfo;
        GeneratedMessageLite.registerDefaultInstance(AuthenticationInfo.class, authenticationInfo);
    }

    public static AuthenticationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AuthenticationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
