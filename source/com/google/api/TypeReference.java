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
public final class TypeReference extends GeneratedMessageLite<TypeReference, Builder> implements TypeReferenceOrBuilder {
    private static final TypeReference DEFAULT_INSTANCE;
    private static volatile Parser<TypeReference> PARSER = null;
    public static final int TYPE_NAME_FIELD_NUMBER = 1;
    private String typeName_ = "";

    private TypeReference() {
    }

    @Override // com.google.api.TypeReferenceOrBuilder
    public String getTypeName() {
        return this.typeName_;
    }

    @Override // com.google.api.TypeReferenceOrBuilder
    public ByteString getTypeNameBytes() {
        return ByteString.copyFromUtf8(this.typeName_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeName(String str) {
        Objects.requireNonNull(str);
        this.typeName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeName() {
        this.typeName_ = getDefaultInstance().getTypeName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.typeName_ = byteString.toStringUtf8();
    }

    public static TypeReference parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static TypeReference parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TypeReference parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TypeReference parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TypeReference parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TypeReference parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TypeReference parseFrom(InputStream inputStream) throws IOException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TypeReference parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TypeReference parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TypeReference) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TypeReference parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TypeReference) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TypeReference parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TypeReference parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TypeReference) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(TypeReference typeReference) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(typeReference);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<TypeReference, Builder> implements TypeReferenceOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(TypeReference.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.TypeReferenceOrBuilder
        public String getTypeName() {
            return ((TypeReference) this.instance).getTypeName();
        }

        @Override // com.google.api.TypeReferenceOrBuilder
        public ByteString getTypeNameBytes() {
            return ((TypeReference) this.instance).getTypeNameBytes();
        }

        public Builder setTypeName(String str) {
            copyOnWrite();
            ((TypeReference) this.instance).setTypeName(str);
            return this;
        }

        public Builder clearTypeName() {
            copyOnWrite();
            ((TypeReference) this.instance).clearTypeName();
            return this;
        }

        public Builder setTypeNameBytes(ByteString byteString) {
            copyOnWrite();
            ((TypeReference) this.instance).setTypeNameBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.TypeReference$1, reason: invalid class name */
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
                return new TypeReference();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"typeName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TypeReference> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TypeReference.class) {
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
        TypeReference typeReference = new TypeReference();
        DEFAULT_INSTANCE = typeReference;
        GeneratedMessageLite.registerDefaultInstance(TypeReference.class, typeReference);
    }

    public static TypeReference getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<TypeReference> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
