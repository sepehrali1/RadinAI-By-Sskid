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
public final class BatchingConfigProto extends GeneratedMessageLite<BatchingConfigProto, Builder> implements BatchingConfigProtoOrBuilder {
    public static final int BATCH_DESCRIPTOR_FIELD_NUMBER = 2;
    private static final BatchingConfigProto DEFAULT_INSTANCE;
    private static volatile Parser<BatchingConfigProto> PARSER = null;
    public static final int THRESHOLDS_FIELD_NUMBER = 1;
    private BatchingDescriptorProto batchDescriptor_;
    private int bitField0_;
    private BatchingSettingsProto thresholds_;

    private BatchingConfigProto() {
    }

    @Override // com.google.api.BatchingConfigProtoOrBuilder
    public boolean hasThresholds() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.BatchingConfigProtoOrBuilder
    public BatchingSettingsProto getThresholds() {
        BatchingSettingsProto batchingSettingsProto = this.thresholds_;
        return batchingSettingsProto == null ? BatchingSettingsProto.getDefaultInstance() : batchingSettingsProto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThresholds(BatchingSettingsProto batchingSettingsProto) {
        Objects.requireNonNull(batchingSettingsProto);
        this.thresholds_ = batchingSettingsProto;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeThresholds(BatchingSettingsProto batchingSettingsProto) {
        Objects.requireNonNull(batchingSettingsProto);
        BatchingSettingsProto batchingSettingsProto2 = this.thresholds_;
        if (batchingSettingsProto2 != null && batchingSettingsProto2 != BatchingSettingsProto.getDefaultInstance()) {
            this.thresholds_ = BatchingSettingsProto.newBuilder(this.thresholds_).mergeFrom(batchingSettingsProto).buildPartial();
        } else {
            this.thresholds_ = batchingSettingsProto;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearThresholds() {
        this.thresholds_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.api.BatchingConfigProtoOrBuilder
    public boolean hasBatchDescriptor() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.api.BatchingConfigProtoOrBuilder
    public BatchingDescriptorProto getBatchDescriptor() {
        BatchingDescriptorProto batchingDescriptorProto = this.batchDescriptor_;
        return batchingDescriptorProto == null ? BatchingDescriptorProto.getDefaultInstance() : batchingDescriptorProto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatchDescriptor(BatchingDescriptorProto batchingDescriptorProto) {
        Objects.requireNonNull(batchingDescriptorProto);
        this.batchDescriptor_ = batchingDescriptorProto;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBatchDescriptor(BatchingDescriptorProto batchingDescriptorProto) {
        Objects.requireNonNull(batchingDescriptorProto);
        BatchingDescriptorProto batchingDescriptorProto2 = this.batchDescriptor_;
        if (batchingDescriptorProto2 != null && batchingDescriptorProto2 != BatchingDescriptorProto.getDefaultInstance()) {
            this.batchDescriptor_ = BatchingDescriptorProto.newBuilder(this.batchDescriptor_).mergeFrom(batchingDescriptorProto).buildPartial();
        } else {
            this.batchDescriptor_ = batchingDescriptorProto;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBatchDescriptor() {
        this.batchDescriptor_ = null;
        this.bitField0_ &= -3;
    }

    public static BatchingConfigProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static BatchingConfigProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BatchingConfigProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BatchingConfigProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BatchingConfigProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BatchingConfigProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BatchingConfigProto parseFrom(InputStream inputStream) throws IOException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchingConfigProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchingConfigProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BatchingConfigProto) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchingConfigProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingConfigProto) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchingConfigProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BatchingConfigProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingConfigProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(BatchingConfigProto batchingConfigProto) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(batchingConfigProto);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<BatchingConfigProto, Builder> implements BatchingConfigProtoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(BatchingConfigProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.BatchingConfigProtoOrBuilder
        public boolean hasThresholds() {
            return ((BatchingConfigProto) this.instance).hasThresholds();
        }

        @Override // com.google.api.BatchingConfigProtoOrBuilder
        public BatchingSettingsProto getThresholds() {
            return ((BatchingConfigProto) this.instance).getThresholds();
        }

        public Builder setThresholds(BatchingSettingsProto batchingSettingsProto) {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).setThresholds(batchingSettingsProto);
            return this;
        }

        public Builder setThresholds(BatchingSettingsProto.Builder builder) {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).setThresholds(builder.build());
            return this;
        }

        public Builder mergeThresholds(BatchingSettingsProto batchingSettingsProto) {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).mergeThresholds(batchingSettingsProto);
            return this;
        }

        public Builder clearThresholds() {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).clearThresholds();
            return this;
        }

        @Override // com.google.api.BatchingConfigProtoOrBuilder
        public boolean hasBatchDescriptor() {
            return ((BatchingConfigProto) this.instance).hasBatchDescriptor();
        }

        @Override // com.google.api.BatchingConfigProtoOrBuilder
        public BatchingDescriptorProto getBatchDescriptor() {
            return ((BatchingConfigProto) this.instance).getBatchDescriptor();
        }

        public Builder setBatchDescriptor(BatchingDescriptorProto batchingDescriptorProto) {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).setBatchDescriptor(batchingDescriptorProto);
            return this;
        }

        public Builder setBatchDescriptor(BatchingDescriptorProto.Builder builder) {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).setBatchDescriptor(builder.build());
            return this;
        }

        public Builder mergeBatchDescriptor(BatchingDescriptorProto batchingDescriptorProto) {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).mergeBatchDescriptor(batchingDescriptorProto);
            return this;
        }

        public Builder clearBatchDescriptor() {
            copyOnWrite();
            ((BatchingConfigProto) this.instance).clearBatchDescriptor();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.BatchingConfigProto$1, reason: invalid class name */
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
                return new BatchingConfigProto();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "thresholds_", "batchDescriptor_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchingConfigProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BatchingConfigProto.class) {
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
        BatchingConfigProto batchingConfigProto = new BatchingConfigProto();
        DEFAULT_INSTANCE = batchingConfigProto;
        GeneratedMessageLite.registerDefaultInstance(BatchingConfigProto.class, batchingConfigProto);
    }

    public static BatchingConfigProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BatchingConfigProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
