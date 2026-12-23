package com.google.api;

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

/* JADX INFO: loaded from: classes4.dex */
public final class FieldPolicy extends GeneratedMessageLite<FieldPolicy, Builder> implements FieldPolicyOrBuilder {
    private static final FieldPolicy DEFAULT_INSTANCE;
    private static volatile Parser<FieldPolicy> PARSER = null;
    public static final int RESOURCE_PERMISSION_FIELD_NUMBER = 2;
    public static final int RESOURCE_TYPE_FIELD_NUMBER = 3;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private String selector_ = "";
    private String resourcePermission_ = "";
    private String resourceType_ = "";

    private FieldPolicy() {
    }

    @Override // com.google.api.FieldPolicyOrBuilder
    public String getSelector() {
        return this.selector_;
    }

    @Override // com.google.api.FieldPolicyOrBuilder
    public ByteString getSelectorBytes() {
        return ByteString.copyFromUtf8(this.selector_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelector(String str) {
        Objects.requireNonNull(str);
        this.selector_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectorBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.selector_ = byteString.toStringUtf8();
    }

    @Override // com.google.api.FieldPolicyOrBuilder
    public String getResourcePermission() {
        return this.resourcePermission_;
    }

    @Override // com.google.api.FieldPolicyOrBuilder
    public ByteString getResourcePermissionBytes() {
        return ByteString.copyFromUtf8(this.resourcePermission_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourcePermission(String str) {
        Objects.requireNonNull(str);
        this.resourcePermission_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourcePermission() {
        this.resourcePermission_ = getDefaultInstance().getResourcePermission();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourcePermissionBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.resourcePermission_ = byteString.toStringUtf8();
    }

    @Override // com.google.api.FieldPolicyOrBuilder
    public String getResourceType() {
        return this.resourceType_;
    }

    @Override // com.google.api.FieldPolicyOrBuilder
    public ByteString getResourceTypeBytes() {
        return ByteString.copyFromUtf8(this.resourceType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceType(String str) {
        Objects.requireNonNull(str);
        this.resourceType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceType() {
        this.resourceType_ = getDefaultInstance().getResourceType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceTypeBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.resourceType_ = byteString.toStringUtf8();
    }

    public static FieldPolicy parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FieldPolicy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FieldPolicy parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FieldPolicy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FieldPolicy parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FieldPolicy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FieldPolicy parseFrom(InputStream inputStream) throws IOException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FieldPolicy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FieldPolicy parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FieldPolicy) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FieldPolicy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FieldPolicy) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FieldPolicy parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FieldPolicy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FieldPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(FieldPolicy fieldPolicy) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(fieldPolicy);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<FieldPolicy, Builder> implements FieldPolicyOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(FieldPolicy.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.FieldPolicyOrBuilder
        public String getSelector() {
            return ((FieldPolicy) this.instance).getSelector();
        }

        @Override // com.google.api.FieldPolicyOrBuilder
        public ByteString getSelectorBytes() {
            return ((FieldPolicy) this.instance).getSelectorBytes();
        }

        public Builder setSelector(String str) {
            copyOnWrite();
            ((FieldPolicy) this.instance).setSelector(str);
            return this;
        }

        public Builder clearSelector() {
            copyOnWrite();
            ((FieldPolicy) this.instance).clearSelector();
            return this;
        }

        public Builder setSelectorBytes(ByteString byteString) {
            copyOnWrite();
            ((FieldPolicy) this.instance).setSelectorBytes(byteString);
            return this;
        }

        @Override // com.google.api.FieldPolicyOrBuilder
        public String getResourcePermission() {
            return ((FieldPolicy) this.instance).getResourcePermission();
        }

        @Override // com.google.api.FieldPolicyOrBuilder
        public ByteString getResourcePermissionBytes() {
            return ((FieldPolicy) this.instance).getResourcePermissionBytes();
        }

        public Builder setResourcePermission(String str) {
            copyOnWrite();
            ((FieldPolicy) this.instance).setResourcePermission(str);
            return this;
        }

        public Builder clearResourcePermission() {
            copyOnWrite();
            ((FieldPolicy) this.instance).clearResourcePermission();
            return this;
        }

        public Builder setResourcePermissionBytes(ByteString byteString) {
            copyOnWrite();
            ((FieldPolicy) this.instance).setResourcePermissionBytes(byteString);
            return this;
        }

        @Override // com.google.api.FieldPolicyOrBuilder
        public String getResourceType() {
            return ((FieldPolicy) this.instance).getResourceType();
        }

        @Override // com.google.api.FieldPolicyOrBuilder
        public ByteString getResourceTypeBytes() {
            return ((FieldPolicy) this.instance).getResourceTypeBytes();
        }

        public Builder setResourceType(String str) {
            copyOnWrite();
            ((FieldPolicy) this.instance).setResourceType(str);
            return this;
        }

        public Builder clearResourceType() {
            copyOnWrite();
            ((FieldPolicy) this.instance).clearResourceType();
            return this;
        }

        public Builder setResourceTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((FieldPolicy) this.instance).setResourceTypeBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.FieldPolicy$1, reason: invalid class name */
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
                return new FieldPolicy();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"selector_", "resourcePermission_", "resourceType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FieldPolicy> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FieldPolicy.class) {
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
        FieldPolicy fieldPolicy = new FieldPolicy();
        DEFAULT_INSTANCE = fieldPolicy;
        GeneratedMessageLite.registerDefaultInstance(FieldPolicy.class, fieldPolicy);
    }

    public static FieldPolicy getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<FieldPolicy> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
