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
public final class BatchingDescriptorProto extends GeneratedMessageLite<BatchingDescriptorProto, Builder> implements BatchingDescriptorProtoOrBuilder {
    public static final int BATCHED_FIELD_FIELD_NUMBER = 1;
    private static final BatchingDescriptorProto DEFAULT_INSTANCE;
    public static final int DISCRIMINATOR_FIELDS_FIELD_NUMBER = 2;
    private static volatile Parser<BatchingDescriptorProto> PARSER = null;
    public static final int SUBRESPONSE_FIELD_FIELD_NUMBER = 3;
    private String batchedField_ = "";
    private Internal.ProtobufList<String> discriminatorFields_ = emptyProtobufList();
    private String subresponseField_ = "";

    private BatchingDescriptorProto() {
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public String getBatchedField() {
        return this.batchedField_;
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public ByteString getBatchedFieldBytes() {
        return ByteString.copyFromUtf8(this.batchedField_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatchedField(String str) {
        Objects.requireNonNull(str);
        this.batchedField_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBatchedField() {
        this.batchedField_ = getDefaultInstance().getBatchedField();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatchedFieldBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.batchedField_ = byteString.toStringUtf8();
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public List<String> getDiscriminatorFieldsList() {
        return this.discriminatorFields_;
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public int getDiscriminatorFieldsCount() {
        return this.discriminatorFields_.size();
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public String getDiscriminatorFields(int i) {
        return this.discriminatorFields_.get(i);
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public ByteString getDiscriminatorFieldsBytes(int i) {
        return ByteString.copyFromUtf8(this.discriminatorFields_.get(i));
    }

    private void ensureDiscriminatorFieldsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.discriminatorFields_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.discriminatorFields_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDiscriminatorFields(int i, String str) {
        Objects.requireNonNull(str);
        ensureDiscriminatorFieldsIsMutable();
        this.discriminatorFields_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDiscriminatorFields(String str) {
        Objects.requireNonNull(str);
        ensureDiscriminatorFieldsIsMutable();
        this.discriminatorFields_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDiscriminatorFields(Iterable<String> iterable) {
        ensureDiscriminatorFieldsIsMutable();
        AbstractMessageLite.addAll(iterable, this.discriminatorFields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDiscriminatorFields() {
        this.discriminatorFields_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDiscriminatorFieldsBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureDiscriminatorFieldsIsMutable();
        this.discriminatorFields_.add(byteString.toStringUtf8());
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public String getSubresponseField() {
        return this.subresponseField_;
    }

    @Override // com.google.api.BatchingDescriptorProtoOrBuilder
    public ByteString getSubresponseFieldBytes() {
        return ByteString.copyFromUtf8(this.subresponseField_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSubresponseField(String str) {
        Objects.requireNonNull(str);
        this.subresponseField_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSubresponseField() {
        this.subresponseField_ = getDefaultInstance().getSubresponseField();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSubresponseFieldBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.subresponseField_ = byteString.toStringUtf8();
    }

    public static BatchingDescriptorProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static BatchingDescriptorProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BatchingDescriptorProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BatchingDescriptorProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BatchingDescriptorProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BatchingDescriptorProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BatchingDescriptorProto parseFrom(InputStream inputStream) throws IOException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchingDescriptorProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchingDescriptorProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BatchingDescriptorProto) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchingDescriptorProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingDescriptorProto) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchingDescriptorProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BatchingDescriptorProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingDescriptorProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(BatchingDescriptorProto batchingDescriptorProto) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(batchingDescriptorProto);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<BatchingDescriptorProto, Builder> implements BatchingDescriptorProtoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(BatchingDescriptorProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public String getBatchedField() {
            return ((BatchingDescriptorProto) this.instance).getBatchedField();
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public ByteString getBatchedFieldBytes() {
            return ((BatchingDescriptorProto) this.instance).getBatchedFieldBytes();
        }

        public Builder setBatchedField(String str) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).setBatchedField(str);
            return this;
        }

        public Builder clearBatchedField() {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).clearBatchedField();
            return this;
        }

        public Builder setBatchedFieldBytes(ByteString byteString) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).setBatchedFieldBytes(byteString);
            return this;
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public List<String> getDiscriminatorFieldsList() {
            return Collections.unmodifiableList(((BatchingDescriptorProto) this.instance).getDiscriminatorFieldsList());
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public int getDiscriminatorFieldsCount() {
            return ((BatchingDescriptorProto) this.instance).getDiscriminatorFieldsCount();
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public String getDiscriminatorFields(int i) {
            return ((BatchingDescriptorProto) this.instance).getDiscriminatorFields(i);
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public ByteString getDiscriminatorFieldsBytes(int i) {
            return ((BatchingDescriptorProto) this.instance).getDiscriminatorFieldsBytes(i);
        }

        public Builder setDiscriminatorFields(int i, String str) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).setDiscriminatorFields(i, str);
            return this;
        }

        public Builder addDiscriminatorFields(String str) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).addDiscriminatorFields(str);
            return this;
        }

        public Builder addAllDiscriminatorFields(Iterable<String> iterable) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).addAllDiscriminatorFields(iterable);
            return this;
        }

        public Builder clearDiscriminatorFields() {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).clearDiscriminatorFields();
            return this;
        }

        public Builder addDiscriminatorFieldsBytes(ByteString byteString) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).addDiscriminatorFieldsBytes(byteString);
            return this;
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public String getSubresponseField() {
            return ((BatchingDescriptorProto) this.instance).getSubresponseField();
        }

        @Override // com.google.api.BatchingDescriptorProtoOrBuilder
        public ByteString getSubresponseFieldBytes() {
            return ((BatchingDescriptorProto) this.instance).getSubresponseFieldBytes();
        }

        public Builder setSubresponseField(String str) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).setSubresponseField(str);
            return this;
        }

        public Builder clearSubresponseField() {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).clearSubresponseField();
            return this;
        }

        public Builder setSubresponseFieldBytes(ByteString byteString) {
            copyOnWrite();
            ((BatchingDescriptorProto) this.instance).setSubresponseFieldBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.BatchingDescriptorProto$1, reason: invalid class name */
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
                return new BatchingDescriptorProto();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003Ȉ", new Object[]{"batchedField_", "discriminatorFields_", "subresponseField_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchingDescriptorProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BatchingDescriptorProto.class) {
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
        BatchingDescriptorProto batchingDescriptorProto = new BatchingDescriptorProto();
        DEFAULT_INSTANCE = batchingDescriptorProto;
        GeneratedMessageLite.registerDefaultInstance(BatchingDescriptorProto.class, batchingDescriptorProto);
    }

    public static BatchingDescriptorProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BatchingDescriptorProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
