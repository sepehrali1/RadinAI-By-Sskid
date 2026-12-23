package com.google.cloud.audit;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.Struct;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ServiceAccountDelegationInfo extends GeneratedMessageLite<ServiceAccountDelegationInfo, Builder> implements ServiceAccountDelegationInfoOrBuilder {
    private static final ServiceAccountDelegationInfo DEFAULT_INSTANCE;
    public static final int FIRST_PARTY_PRINCIPAL_FIELD_NUMBER = 1;
    private static volatile Parser<ServiceAccountDelegationInfo> PARSER = null;
    public static final int PRINCIPAL_SUBJECT_FIELD_NUMBER = 3;
    public static final int THIRD_PARTY_PRINCIPAL_FIELD_NUMBER = 2;
    private Object authority_;
    private int authorityCase_ = 0;
    private String principalSubject_ = "";

    public interface FirstPartyPrincipalOrBuilder extends MessageLiteOrBuilder {
        String getPrincipalEmail();

        ByteString getPrincipalEmailBytes();

        Struct getServiceMetadata();

        boolean hasServiceMetadata();
    }

    public interface ThirdPartyPrincipalOrBuilder extends MessageLiteOrBuilder {
        Struct getThirdPartyClaims();

        boolean hasThirdPartyClaims();
    }

    private ServiceAccountDelegationInfo() {
    }

    public static final class FirstPartyPrincipal extends GeneratedMessageLite<FirstPartyPrincipal, Builder> implements FirstPartyPrincipalOrBuilder {
        private static final FirstPartyPrincipal DEFAULT_INSTANCE;
        private static volatile Parser<FirstPartyPrincipal> PARSER = null;
        public static final int PRINCIPAL_EMAIL_FIELD_NUMBER = 1;
        public static final int SERVICE_METADATA_FIELD_NUMBER = 2;
        private int bitField0_;
        private String principalEmail_ = "";
        private Struct serviceMetadata_;

        private FirstPartyPrincipal() {
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
        public String getPrincipalEmail() {
            return this.principalEmail_;
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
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

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
        public boolean hasServiceMetadata() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
        public Struct getServiceMetadata() {
            Struct struct = this.serviceMetadata_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setServiceMetadata(Struct struct) {
            Objects.requireNonNull(struct);
            this.serviceMetadata_ = struct;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeServiceMetadata(Struct struct) {
            Objects.requireNonNull(struct);
            Struct struct2 = this.serviceMetadata_;
            if (struct2 != null && struct2 != Struct.getDefaultInstance()) {
                this.serviceMetadata_ = Struct.newBuilder(this.serviceMetadata_).mergeFrom(struct).buildPartial();
            } else {
                this.serviceMetadata_ = struct;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearServiceMetadata() {
            this.serviceMetadata_ = null;
            this.bitField0_ &= -2;
        }

        public static FirstPartyPrincipal parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static FirstPartyPrincipal parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static FirstPartyPrincipal parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static FirstPartyPrincipal parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static FirstPartyPrincipal parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FirstPartyPrincipal parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static FirstPartyPrincipal parseFrom(InputStream inputStream) throws IOException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FirstPartyPrincipal parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FirstPartyPrincipal parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FirstPartyPrincipal) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FirstPartyPrincipal parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FirstPartyPrincipal) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static FirstPartyPrincipal parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static FirstPartyPrincipal parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (FirstPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(FirstPartyPrincipal firstPartyPrincipal) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(firstPartyPrincipal);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<FirstPartyPrincipal, Builder> implements FirstPartyPrincipalOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FirstPartyPrincipal.DEFAULT_INSTANCE);
            }

            @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
            public String getPrincipalEmail() {
                return ((FirstPartyPrincipal) this.instance).getPrincipalEmail();
            }

            @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
            public ByteString getPrincipalEmailBytes() {
                return ((FirstPartyPrincipal) this.instance).getPrincipalEmailBytes();
            }

            public Builder setPrincipalEmail(String str) {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).setPrincipalEmail(str);
                return this;
            }

            public Builder clearPrincipalEmail() {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).clearPrincipalEmail();
                return this;
            }

            public Builder setPrincipalEmailBytes(ByteString byteString) {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).setPrincipalEmailBytes(byteString);
                return this;
            }

            @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
            public boolean hasServiceMetadata() {
                return ((FirstPartyPrincipal) this.instance).hasServiceMetadata();
            }

            @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.FirstPartyPrincipalOrBuilder
            public Struct getServiceMetadata() {
                return ((FirstPartyPrincipal) this.instance).getServiceMetadata();
            }

            public Builder setServiceMetadata(Struct struct) {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).setServiceMetadata(struct);
                return this;
            }

            public Builder setServiceMetadata(Struct.Builder builder) {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).setServiceMetadata(builder.build());
                return this;
            }

            public Builder mergeServiceMetadata(Struct struct) {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).mergeServiceMetadata(struct);
                return this;
            }

            public Builder clearServiceMetadata() {
                copyOnWrite();
                ((FirstPartyPrincipal) this.instance).clearServiceMetadata();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i) {
                case 1:
                    return new FirstPartyPrincipal();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "principalEmail_", "serviceMetadata_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FirstPartyPrincipal> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (FirstPartyPrincipal.class) {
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
            FirstPartyPrincipal firstPartyPrincipal = new FirstPartyPrincipal();
            DEFAULT_INSTANCE = firstPartyPrincipal;
            GeneratedMessageLite.registerDefaultInstance(FirstPartyPrincipal.class, firstPartyPrincipal);
        }

        public static FirstPartyPrincipal getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<FirstPartyPrincipal> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.ServiceAccountDelegationInfo$1, reason: invalid class name */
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

    public static final class ThirdPartyPrincipal extends GeneratedMessageLite<ThirdPartyPrincipal, Builder> implements ThirdPartyPrincipalOrBuilder {
        private static final ThirdPartyPrincipal DEFAULT_INSTANCE;
        private static volatile Parser<ThirdPartyPrincipal> PARSER = null;
        public static final int THIRD_PARTY_CLAIMS_FIELD_NUMBER = 1;
        private int bitField0_;
        private Struct thirdPartyClaims_;

        private ThirdPartyPrincipal() {
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.ThirdPartyPrincipalOrBuilder
        public boolean hasThirdPartyClaims() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.ThirdPartyPrincipalOrBuilder
        public Struct getThirdPartyClaims() {
            Struct struct = this.thirdPartyClaims_;
            return struct == null ? Struct.getDefaultInstance() : struct;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setThirdPartyClaims(Struct struct) {
            Objects.requireNonNull(struct);
            this.thirdPartyClaims_ = struct;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeThirdPartyClaims(Struct struct) {
            Objects.requireNonNull(struct);
            Struct struct2 = this.thirdPartyClaims_;
            if (struct2 != null && struct2 != Struct.getDefaultInstance()) {
                this.thirdPartyClaims_ = Struct.newBuilder(this.thirdPartyClaims_).mergeFrom(struct).buildPartial();
            } else {
                this.thirdPartyClaims_ = struct;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearThirdPartyClaims() {
            this.thirdPartyClaims_ = null;
            this.bitField0_ &= -2;
        }

        public static ThirdPartyPrincipal parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ThirdPartyPrincipal parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ThirdPartyPrincipal parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ThirdPartyPrincipal parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ThirdPartyPrincipal parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ThirdPartyPrincipal parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ThirdPartyPrincipal parseFrom(InputStream inputStream) throws IOException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ThirdPartyPrincipal parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ThirdPartyPrincipal parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ThirdPartyPrincipal) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ThirdPartyPrincipal parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ThirdPartyPrincipal) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ThirdPartyPrincipal parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ThirdPartyPrincipal parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ThirdPartyPrincipal) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ThirdPartyPrincipal thirdPartyPrincipal) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(thirdPartyPrincipal);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ThirdPartyPrincipal, Builder> implements ThirdPartyPrincipalOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ThirdPartyPrincipal.DEFAULT_INSTANCE);
            }

            @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.ThirdPartyPrincipalOrBuilder
            public boolean hasThirdPartyClaims() {
                return ((ThirdPartyPrincipal) this.instance).hasThirdPartyClaims();
            }

            @Override // com.google.cloud.audit.ServiceAccountDelegationInfo.ThirdPartyPrincipalOrBuilder
            public Struct getThirdPartyClaims() {
                return ((ThirdPartyPrincipal) this.instance).getThirdPartyClaims();
            }

            public Builder setThirdPartyClaims(Struct struct) {
                copyOnWrite();
                ((ThirdPartyPrincipal) this.instance).setThirdPartyClaims(struct);
                return this;
            }

            public Builder setThirdPartyClaims(Struct.Builder builder) {
                copyOnWrite();
                ((ThirdPartyPrincipal) this.instance).setThirdPartyClaims(builder.build());
                return this;
            }

            public Builder mergeThirdPartyClaims(Struct struct) {
                copyOnWrite();
                ((ThirdPartyPrincipal) this.instance).mergeThirdPartyClaims(struct);
                return this;
            }

            public Builder clearThirdPartyClaims() {
                copyOnWrite();
                ((ThirdPartyPrincipal) this.instance).clearThirdPartyClaims();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i) {
                case 1:
                    return new ThirdPartyPrincipal();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "thirdPartyClaims_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ThirdPartyPrincipal> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ThirdPartyPrincipal.class) {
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
            ThirdPartyPrincipal thirdPartyPrincipal = new ThirdPartyPrincipal();
            DEFAULT_INSTANCE = thirdPartyPrincipal;
            GeneratedMessageLite.registerDefaultInstance(ThirdPartyPrincipal.class, thirdPartyPrincipal);
        }

        public static ThirdPartyPrincipal getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ThirdPartyPrincipal> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    public enum AuthorityCase implements AbstractMessageLite.InternalOneOfEnum {
        FIRST_PARTY_PRINCIPAL(1),
        THIRD_PARTY_PRINCIPAL(2),
        AUTHORITY_NOT_SET(0);

        private final int value;

        AuthorityCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static AuthorityCase valueOf(int i) {
            return forNumber(i);
        }

        public static AuthorityCase forNumber(int i) {
            if (i == 0) {
                return AUTHORITY_NOT_SET;
            }
            if (i == 1) {
                return FIRST_PARTY_PRINCIPAL;
            }
            if (i != 2) {
                return null;
            }
            return THIRD_PARTY_PRINCIPAL;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
    public AuthorityCase getAuthorityCase() {
        return AuthorityCase.forNumber(this.authorityCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuthority() {
        this.authorityCase_ = 0;
        this.authority_ = null;
    }

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
    public String getPrincipalSubject() {
        return this.principalSubject_;
    }

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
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

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
    public boolean hasFirstPartyPrincipal() {
        return this.authorityCase_ == 1;
    }

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
    public FirstPartyPrincipal getFirstPartyPrincipal() {
        if (this.authorityCase_ == 1) {
            return (FirstPartyPrincipal) this.authority_;
        }
        return FirstPartyPrincipal.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFirstPartyPrincipal(FirstPartyPrincipal firstPartyPrincipal) {
        Objects.requireNonNull(firstPartyPrincipal);
        this.authority_ = firstPartyPrincipal;
        this.authorityCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeFirstPartyPrincipal(FirstPartyPrincipal firstPartyPrincipal) {
        Objects.requireNonNull(firstPartyPrincipal);
        if (this.authorityCase_ == 1 && this.authority_ != FirstPartyPrincipal.getDefaultInstance()) {
            this.authority_ = FirstPartyPrincipal.newBuilder((FirstPartyPrincipal) this.authority_).mergeFrom(firstPartyPrincipal).buildPartial();
        } else {
            this.authority_ = firstPartyPrincipal;
        }
        this.authorityCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFirstPartyPrincipal() {
        if (this.authorityCase_ == 1) {
            this.authorityCase_ = 0;
            this.authority_ = null;
        }
    }

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
    public boolean hasThirdPartyPrincipal() {
        return this.authorityCase_ == 2;
    }

    @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
    public ThirdPartyPrincipal getThirdPartyPrincipal() {
        if (this.authorityCase_ == 2) {
            return (ThirdPartyPrincipal) this.authority_;
        }
        return ThirdPartyPrincipal.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThirdPartyPrincipal(ThirdPartyPrincipal thirdPartyPrincipal) {
        Objects.requireNonNull(thirdPartyPrincipal);
        this.authority_ = thirdPartyPrincipal;
        this.authorityCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeThirdPartyPrincipal(ThirdPartyPrincipal thirdPartyPrincipal) {
        Objects.requireNonNull(thirdPartyPrincipal);
        if (this.authorityCase_ == 2 && this.authority_ != ThirdPartyPrincipal.getDefaultInstance()) {
            this.authority_ = ThirdPartyPrincipal.newBuilder((ThirdPartyPrincipal) this.authority_).mergeFrom(thirdPartyPrincipal).buildPartial();
        } else {
            this.authority_ = thirdPartyPrincipal;
        }
        this.authorityCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearThirdPartyPrincipal() {
        if (this.authorityCase_ == 2) {
            this.authorityCase_ = 0;
            this.authority_ = null;
        }
    }

    public static ServiceAccountDelegationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ServiceAccountDelegationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ServiceAccountDelegationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ServiceAccountDelegationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ServiceAccountDelegationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ServiceAccountDelegationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ServiceAccountDelegationInfo parseFrom(InputStream inputStream) throws IOException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ServiceAccountDelegationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ServiceAccountDelegationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ServiceAccountDelegationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ServiceAccountDelegationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceAccountDelegationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ServiceAccountDelegationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ServiceAccountDelegationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceAccountDelegationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ServiceAccountDelegationInfo serviceAccountDelegationInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(serviceAccountDelegationInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ServiceAccountDelegationInfo, Builder> implements ServiceAccountDelegationInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ServiceAccountDelegationInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public AuthorityCase getAuthorityCase() {
            return ((ServiceAccountDelegationInfo) this.instance).getAuthorityCase();
        }

        public Builder clearAuthority() {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).clearAuthority();
            return this;
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public String getPrincipalSubject() {
            return ((ServiceAccountDelegationInfo) this.instance).getPrincipalSubject();
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public ByteString getPrincipalSubjectBytes() {
            return ((ServiceAccountDelegationInfo) this.instance).getPrincipalSubjectBytes();
        }

        public Builder setPrincipalSubject(String str) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).setPrincipalSubject(str);
            return this;
        }

        public Builder clearPrincipalSubject() {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).clearPrincipalSubject();
            return this;
        }

        public Builder setPrincipalSubjectBytes(ByteString byteString) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).setPrincipalSubjectBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public boolean hasFirstPartyPrincipal() {
            return ((ServiceAccountDelegationInfo) this.instance).hasFirstPartyPrincipal();
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public FirstPartyPrincipal getFirstPartyPrincipal() {
            return ((ServiceAccountDelegationInfo) this.instance).getFirstPartyPrincipal();
        }

        public Builder setFirstPartyPrincipal(FirstPartyPrincipal firstPartyPrincipal) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).setFirstPartyPrincipal(firstPartyPrincipal);
            return this;
        }

        public Builder setFirstPartyPrincipal(FirstPartyPrincipal.Builder builder) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).setFirstPartyPrincipal(builder.build());
            return this;
        }

        public Builder mergeFirstPartyPrincipal(FirstPartyPrincipal firstPartyPrincipal) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).mergeFirstPartyPrincipal(firstPartyPrincipal);
            return this;
        }

        public Builder clearFirstPartyPrincipal() {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).clearFirstPartyPrincipal();
            return this;
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public boolean hasThirdPartyPrincipal() {
            return ((ServiceAccountDelegationInfo) this.instance).hasThirdPartyPrincipal();
        }

        @Override // com.google.cloud.audit.ServiceAccountDelegationInfoOrBuilder
        public ThirdPartyPrincipal getThirdPartyPrincipal() {
            return ((ServiceAccountDelegationInfo) this.instance).getThirdPartyPrincipal();
        }

        public Builder setThirdPartyPrincipal(ThirdPartyPrincipal thirdPartyPrincipal) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).setThirdPartyPrincipal(thirdPartyPrincipal);
            return this;
        }

        public Builder setThirdPartyPrincipal(ThirdPartyPrincipal.Builder builder) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).setThirdPartyPrincipal(builder.build());
            return this;
        }

        public Builder mergeThirdPartyPrincipal(ThirdPartyPrincipal thirdPartyPrincipal) {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).mergeThirdPartyPrincipal(thirdPartyPrincipal);
            return this;
        }

        public Builder clearThirdPartyPrincipal() {
            copyOnWrite();
            ((ServiceAccountDelegationInfo) this.instance).clearThirdPartyPrincipal();
            return this;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new ServiceAccountDelegationInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003Ȉ", new Object[]{"authority_", "authorityCase_", FirstPartyPrincipal.class, ThirdPartyPrincipal.class, "principalSubject_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ServiceAccountDelegationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ServiceAccountDelegationInfo.class) {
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
        ServiceAccountDelegationInfo serviceAccountDelegationInfo = new ServiceAccountDelegationInfo();
        DEFAULT_INSTANCE = serviceAccountDelegationInfo;
        GeneratedMessageLite.registerDefaultInstance(ServiceAccountDelegationInfo.class, serviceAccountDelegationInfo);
    }

    public static ServiceAccountDelegationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ServiceAccountDelegationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
