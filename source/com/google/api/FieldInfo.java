package com.google.api;

import com.google.protobuf.AbstractMessageLite;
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
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class FieldInfo extends GeneratedMessageLite<FieldInfo, Builder> implements FieldInfoOrBuilder {
    private static final FieldInfo DEFAULT_INSTANCE;
    public static final int FORMAT_FIELD_NUMBER = 1;
    private static volatile Parser<FieldInfo> PARSER = null;
    public static final int REFERENCED_TYPES_FIELD_NUMBER = 2;
    private int format_;
    private Internal.ProtobufList<TypeReference> referencedTypes_ = emptyProtobufList();

    private FieldInfo() {
    }

    public enum Format implements Internal.EnumLite {
        FORMAT_UNSPECIFIED(0),
        UUID4(1),
        IPV4(2),
        IPV6(3),
        IPV4_OR_IPV6(4),
        UNRECOGNIZED(-1);

        public static final int FORMAT_UNSPECIFIED_VALUE = 0;
        public static final int IPV4_OR_IPV6_VALUE = 4;
        public static final int IPV4_VALUE = 2;
        public static final int IPV6_VALUE = 3;
        public static final int UUID4_VALUE = 1;
        private static final Internal.EnumLiteMap<Format> internalValueMap = new Internal.EnumLiteMap<Format>() { // from class: com.google.api.FieldInfo.Format.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Format findValueByNumber(int i) {
                return Format.forNumber(i);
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
        public static Format valueOf(int i) {
            return forNumber(i);
        }

        public static Format forNumber(int i) {
            if (i == 0) {
                return FORMAT_UNSPECIFIED;
            }
            if (i == 1) {
                return UUID4;
            }
            if (i == 2) {
                return IPV4;
            }
            if (i == 3) {
                return IPV6;
            }
            if (i != 4) {
                return null;
            }
            return IPV4_OR_IPV6;
        }

        public static Internal.EnumLiteMap<Format> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return FormatVerifier.INSTANCE;
        }

        private static final class FormatVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new FormatVerifier();

            private FormatVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return Format.forNumber(i) != null;
            }
        }

        Format(int i) {
            this.value = i;
        }
    }

    @Override // com.google.api.FieldInfoOrBuilder
    public int getFormatValue() {
        return this.format_;
    }

    @Override // com.google.api.FieldInfoOrBuilder
    public Format getFormat() {
        Format formatForNumber = Format.forNumber(this.format_);
        return formatForNumber == null ? Format.UNRECOGNIZED : formatForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFormatValue(int i) {
        this.format_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFormat(Format format) {
        this.format_ = format.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFormat() {
        this.format_ = 0;
    }

    @Override // com.google.api.FieldInfoOrBuilder
    public List<TypeReference> getReferencedTypesList() {
        return this.referencedTypes_;
    }

    public List<? extends TypeReferenceOrBuilder> getReferencedTypesOrBuilderList() {
        return this.referencedTypes_;
    }

    @Override // com.google.api.FieldInfoOrBuilder
    public int getReferencedTypesCount() {
        return this.referencedTypes_.size();
    }

    @Override // com.google.api.FieldInfoOrBuilder
    public TypeReference getReferencedTypes(int i) {
        return this.referencedTypes_.get(i);
    }

    public TypeReferenceOrBuilder getReferencedTypesOrBuilder(int i) {
        return this.referencedTypes_.get(i);
    }

    private void ensureReferencedTypesIsMutable() {
        Internal.ProtobufList<TypeReference> protobufList = this.referencedTypes_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.referencedTypes_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReferencedTypes(int i, TypeReference typeReference) {
        Objects.requireNonNull(typeReference);
        ensureReferencedTypesIsMutable();
        this.referencedTypes_.set(i, typeReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReferencedTypes(TypeReference typeReference) {
        Objects.requireNonNull(typeReference);
        ensureReferencedTypesIsMutable();
        this.referencedTypes_.add(typeReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addReferencedTypes(int i, TypeReference typeReference) {
        Objects.requireNonNull(typeReference);
        ensureReferencedTypesIsMutable();
        this.referencedTypes_.add(i, typeReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllReferencedTypes(Iterable<? extends TypeReference> iterable) {
        ensureReferencedTypesIsMutable();
        AbstractMessageLite.addAll(iterable, this.referencedTypes_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReferencedTypes() {
        this.referencedTypes_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeReferencedTypes(int i) {
        ensureReferencedTypesIsMutable();
        this.referencedTypes_.remove(i);
    }

    public static FieldInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FieldInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FieldInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FieldInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FieldInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FieldInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FieldInfo parseFrom(InputStream inputStream) throws IOException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FieldInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FieldInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FieldInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FieldInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FieldInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FieldInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FieldInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FieldInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(FieldInfo fieldInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(fieldInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<FieldInfo, Builder> implements FieldInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(FieldInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.FieldInfoOrBuilder
        public int getFormatValue() {
            return ((FieldInfo) this.instance).getFormatValue();
        }

        public Builder setFormatValue(int i) {
            copyOnWrite();
            ((FieldInfo) this.instance).setFormatValue(i);
            return this;
        }

        @Override // com.google.api.FieldInfoOrBuilder
        public Format getFormat() {
            return ((FieldInfo) this.instance).getFormat();
        }

        public Builder setFormat(Format format) {
            copyOnWrite();
            ((FieldInfo) this.instance).setFormat(format);
            return this;
        }

        public Builder clearFormat() {
            copyOnWrite();
            ((FieldInfo) this.instance).clearFormat();
            return this;
        }

        @Override // com.google.api.FieldInfoOrBuilder
        public List<TypeReference> getReferencedTypesList() {
            return Collections.unmodifiableList(((FieldInfo) this.instance).getReferencedTypesList());
        }

        @Override // com.google.api.FieldInfoOrBuilder
        public int getReferencedTypesCount() {
            return ((FieldInfo) this.instance).getReferencedTypesCount();
        }

        @Override // com.google.api.FieldInfoOrBuilder
        public TypeReference getReferencedTypes(int i) {
            return ((FieldInfo) this.instance).getReferencedTypes(i);
        }

        public Builder setReferencedTypes(int i, TypeReference typeReference) {
            copyOnWrite();
            ((FieldInfo) this.instance).setReferencedTypes(i, typeReference);
            return this;
        }

        public Builder setReferencedTypes(int i, TypeReference.Builder builder) {
            copyOnWrite();
            ((FieldInfo) this.instance).setReferencedTypes(i, builder.build());
            return this;
        }

        public Builder addReferencedTypes(TypeReference typeReference) {
            copyOnWrite();
            ((FieldInfo) this.instance).addReferencedTypes(typeReference);
            return this;
        }

        public Builder addReferencedTypes(int i, TypeReference typeReference) {
            copyOnWrite();
            ((FieldInfo) this.instance).addReferencedTypes(i, typeReference);
            return this;
        }

        public Builder addReferencedTypes(TypeReference.Builder builder) {
            copyOnWrite();
            ((FieldInfo) this.instance).addReferencedTypes(builder.build());
            return this;
        }

        public Builder addReferencedTypes(int i, TypeReference.Builder builder) {
            copyOnWrite();
            ((FieldInfo) this.instance).addReferencedTypes(i, builder.build());
            return this;
        }

        public Builder addAllReferencedTypes(Iterable<? extends TypeReference> iterable) {
            copyOnWrite();
            ((FieldInfo) this.instance).addAllReferencedTypes(iterable);
            return this;
        }

        public Builder clearReferencedTypes() {
            copyOnWrite();
            ((FieldInfo) this.instance).clearReferencedTypes();
            return this;
        }

        public Builder removeReferencedTypes(int i) {
            copyOnWrite();
            ((FieldInfo) this.instance).removeReferencedTypes(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.FieldInfo$1, reason: invalid class name */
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
                return new FieldInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"format_", "referencedTypes_", TypeReference.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FieldInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FieldInfo.class) {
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
        FieldInfo fieldInfo = new FieldInfo();
        DEFAULT_INSTANCE = fieldInfo;
        GeneratedMessageLite.registerDefaultInstance(FieldInfo.class, fieldInfo);
    }

    public static FieldInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<FieldInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
