package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.rpc.context.AttributeContext;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class AuthorizationInfo extends GeneratedMessageLite<AuthorizationInfo, Builder> implements AuthorizationInfoOrBuilder {
    private static final AuthorizationInfo DEFAULT_INSTANCE;
    public static final int GRANTED_FIELD_NUMBER = 3;
    private static volatile Parser<AuthorizationInfo> PARSER = null;
    public static final int PERMISSION_FIELD_NUMBER = 2;
    public static final int PERMISSION_TYPE_FIELD_NUMBER = 7;
    public static final int RESOURCE_ATTRIBUTES_FIELD_NUMBER = 5;
    public static final int RESOURCE_FIELD_NUMBER = 1;
    private int bitField0_;
    private boolean granted_;
    private int permissionType_;
    private AttributeContext.Resource resourceAttributes_;
    private String resource_ = "";
    private String permission_ = "";

    private AuthorizationInfo() {
    }

    public enum PermissionType implements Internal.EnumLite {
        PERMISSION_TYPE_UNSPECIFIED(0),
        ADMIN_READ(1),
        ADMIN_WRITE(2),
        DATA_READ(3),
        DATA_WRITE(4),
        UNRECOGNIZED(-1);

        public static final int ADMIN_READ_VALUE = 1;
        public static final int ADMIN_WRITE_VALUE = 2;
        public static final int DATA_READ_VALUE = 3;
        public static final int DATA_WRITE_VALUE = 4;
        public static final int PERMISSION_TYPE_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<PermissionType> internalValueMap = new Internal.EnumLiteMap<PermissionType>() { // from class: com.google.cloud.audit.AuthorizationInfo.PermissionType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PermissionType findValueByNumber(int i) {
                return PermissionType.forNumber(i);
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
        public static PermissionType valueOf(int i) {
            return forNumber(i);
        }

        public static PermissionType forNumber(int i) {
            if (i == 0) {
                return PERMISSION_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return ADMIN_READ;
            }
            if (i == 2) {
                return ADMIN_WRITE;
            }
            if (i == 3) {
                return DATA_READ;
            }
            if (i != 4) {
                return null;
            }
            return DATA_WRITE;
        }

        public static Internal.EnumLiteMap<PermissionType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return PermissionTypeVerifier.INSTANCE;
        }

        private static final class PermissionTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new PermissionTypeVerifier();

            private PermissionTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return PermissionType.forNumber(i) != null;
            }
        }

        PermissionType(int i) {
            this.value = i;
        }
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public String getResource() {
        return this.resource_;
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public ByteString getResourceBytes() {
        return ByteString.copyFromUtf8(this.resource_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResource(String str) {
        Objects.requireNonNull(str);
        this.resource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResource() {
        this.resource_ = getDefaultInstance().getResource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.resource_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public String getPermission() {
        return this.permission_;
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public ByteString getPermissionBytes() {
        return ByteString.copyFromUtf8(this.permission_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermission(String str) {
        Objects.requireNonNull(str);
        this.permission_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPermission() {
        this.permission_ = getDefaultInstance().getPermission();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermissionBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.permission_ = byteString.toStringUtf8();
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public boolean getGranted() {
        return this.granted_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGranted(boolean z) {
        this.granted_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGranted() {
        this.granted_ = false;
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public boolean hasResourceAttributes() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public AttributeContext.Resource getResourceAttributes() {
        AttributeContext.Resource resource = this.resourceAttributes_;
        return resource == null ? AttributeContext.Resource.getDefaultInstance() : resource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceAttributes(AttributeContext.Resource resource) {
        Objects.requireNonNull(resource);
        this.resourceAttributes_ = resource;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResourceAttributes(AttributeContext.Resource resource) {
        Objects.requireNonNull(resource);
        AttributeContext.Resource resource2 = this.resourceAttributes_;
        if (resource2 != null && resource2 != AttributeContext.Resource.getDefaultInstance()) {
            this.resourceAttributes_ = AttributeContext.Resource.newBuilder(this.resourceAttributes_).mergeFrom(resource).buildPartial();
        } else {
            this.resourceAttributes_ = resource;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceAttributes() {
        this.resourceAttributes_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public int getPermissionTypeValue() {
        return this.permissionType_;
    }

    @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
    public PermissionType getPermissionType() {
        PermissionType permissionTypeForNumber = PermissionType.forNumber(this.permissionType_);
        return permissionTypeForNumber == null ? PermissionType.UNRECOGNIZED : permissionTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermissionTypeValue(int i) {
        this.permissionType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPermissionType(PermissionType permissionType) {
        this.permissionType_ = permissionType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPermissionType() {
        this.permissionType_ = 0;
    }

    public static AuthorizationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static AuthorizationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AuthorizationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AuthorizationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AuthorizationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AuthorizationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AuthorizationInfo parseFrom(InputStream inputStream) throws IOException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthorizationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthorizationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AuthorizationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuthorizationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuthorizationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuthorizationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AuthorizationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuthorizationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AuthorizationInfo authorizationInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(authorizationInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<AuthorizationInfo, Builder> implements AuthorizationInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(AuthorizationInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public String getResource() {
            return ((AuthorizationInfo) this.instance).getResource();
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public ByteString getResourceBytes() {
            return ((AuthorizationInfo) this.instance).getResourceBytes();
        }

        public Builder setResource(String str) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setResource(str);
            return this;
        }

        public Builder clearResource() {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).clearResource();
            return this;
        }

        public Builder setResourceBytes(ByteString byteString) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setResourceBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public String getPermission() {
            return ((AuthorizationInfo) this.instance).getPermission();
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public ByteString getPermissionBytes() {
            return ((AuthorizationInfo) this.instance).getPermissionBytes();
        }

        public Builder setPermission(String str) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setPermission(str);
            return this;
        }

        public Builder clearPermission() {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).clearPermission();
            return this;
        }

        public Builder setPermissionBytes(ByteString byteString) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setPermissionBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public boolean getGranted() {
            return ((AuthorizationInfo) this.instance).getGranted();
        }

        public Builder setGranted(boolean z) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setGranted(z);
            return this;
        }

        public Builder clearGranted() {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).clearGranted();
            return this;
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public boolean hasResourceAttributes() {
            return ((AuthorizationInfo) this.instance).hasResourceAttributes();
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public AttributeContext.Resource getResourceAttributes() {
            return ((AuthorizationInfo) this.instance).getResourceAttributes();
        }

        public Builder setResourceAttributes(AttributeContext.Resource resource) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setResourceAttributes(resource);
            return this;
        }

        public Builder setResourceAttributes(AttributeContext.Resource.Builder builder) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setResourceAttributes(builder.build());
            return this;
        }

        public Builder mergeResourceAttributes(AttributeContext.Resource resource) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).mergeResourceAttributes(resource);
            return this;
        }

        public Builder clearResourceAttributes() {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).clearResourceAttributes();
            return this;
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public int getPermissionTypeValue() {
            return ((AuthorizationInfo) this.instance).getPermissionTypeValue();
        }

        public Builder setPermissionTypeValue(int i) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setPermissionTypeValue(i);
            return this;
        }

        @Override // com.google.cloud.audit.AuthorizationInfoOrBuilder
        public PermissionType getPermissionType() {
            return ((AuthorizationInfo) this.instance).getPermissionType();
        }

        public Builder setPermissionType(PermissionType permissionType) {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).setPermissionType(permissionType);
            return this;
        }

        public Builder clearPermissionType() {
            copyOnWrite();
            ((AuthorizationInfo) this.instance).clearPermissionType();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.AuthorizationInfo$1, reason: invalid class name */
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
                return new AuthorizationInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0005ဉ\u0000\u0007\f", new Object[]{"bitField0_", "resource_", "permission_", "granted_", "resourceAttributes_", "permissionType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AuthorizationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (AuthorizationInfo.class) {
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
        AuthorizationInfo authorizationInfo = new AuthorizationInfo();
        DEFAULT_INSTANCE = authorizationInfo;
        GeneratedMessageLite.registerDefaultInstance(AuthorizationInfo.class, authorizationInfo);
    }

    public static AuthorizationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AuthorizationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
