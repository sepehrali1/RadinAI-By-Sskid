package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.Duration;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class BatchingSettingsProto extends GeneratedMessageLite<BatchingSettingsProto, Builder> implements BatchingSettingsProtoOrBuilder {
    private static final BatchingSettingsProto DEFAULT_INSTANCE;
    public static final int DELAY_THRESHOLD_FIELD_NUMBER = 3;
    public static final int ELEMENT_COUNT_LIMIT_FIELD_NUMBER = 4;
    public static final int ELEMENT_COUNT_THRESHOLD_FIELD_NUMBER = 1;
    public static final int FLOW_CONTROL_BYTE_LIMIT_FIELD_NUMBER = 7;
    public static final int FLOW_CONTROL_ELEMENT_LIMIT_FIELD_NUMBER = 6;
    public static final int FLOW_CONTROL_LIMIT_EXCEEDED_BEHAVIOR_FIELD_NUMBER = 8;
    private static volatile Parser<BatchingSettingsProto> PARSER = null;
    public static final int REQUEST_BYTE_LIMIT_FIELD_NUMBER = 5;
    public static final int REQUEST_BYTE_THRESHOLD_FIELD_NUMBER = 2;
    private int bitField0_;
    private Duration delayThreshold_;
    private int elementCountLimit_;
    private int elementCountThreshold_;
    private int flowControlByteLimit_;
    private int flowControlElementLimit_;
    private int flowControlLimitExceededBehavior_;
    private int requestByteLimit_;
    private long requestByteThreshold_;

    private BatchingSettingsProto() {
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public int getElementCountThreshold() {
        return this.elementCountThreshold_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElementCountThreshold(int i) {
        this.elementCountThreshold_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearElementCountThreshold() {
        this.elementCountThreshold_ = 0;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public long getRequestByteThreshold() {
        return this.requestByteThreshold_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestByteThreshold(long j) {
        this.requestByteThreshold_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestByteThreshold() {
        this.requestByteThreshold_ = 0L;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public boolean hasDelayThreshold() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public Duration getDelayThreshold() {
        Duration duration = this.delayThreshold_;
        return duration == null ? Duration.getDefaultInstance() : duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelayThreshold(Duration duration) {
        Objects.requireNonNull(duration);
        this.delayThreshold_ = duration;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDelayThreshold(Duration duration) {
        Objects.requireNonNull(duration);
        Duration duration2 = this.delayThreshold_;
        if (duration2 != null && duration2 != Duration.getDefaultInstance()) {
            this.delayThreshold_ = Duration.newBuilder(this.delayThreshold_).mergeFrom(duration).buildPartial();
        } else {
            this.delayThreshold_ = duration;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDelayThreshold() {
        this.delayThreshold_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public int getElementCountLimit() {
        return this.elementCountLimit_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setElementCountLimit(int i) {
        this.elementCountLimit_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearElementCountLimit() {
        this.elementCountLimit_ = 0;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public int getRequestByteLimit() {
        return this.requestByteLimit_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestByteLimit(int i) {
        this.requestByteLimit_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestByteLimit() {
        this.requestByteLimit_ = 0;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public int getFlowControlElementLimit() {
        return this.flowControlElementLimit_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlowControlElementLimit(int i) {
        this.flowControlElementLimit_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlowControlElementLimit() {
        this.flowControlElementLimit_ = 0;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public int getFlowControlByteLimit() {
        return this.flowControlByteLimit_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlowControlByteLimit(int i) {
        this.flowControlByteLimit_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlowControlByteLimit() {
        this.flowControlByteLimit_ = 0;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public int getFlowControlLimitExceededBehaviorValue() {
        return this.flowControlLimitExceededBehavior_;
    }

    @Override // com.google.api.BatchingSettingsProtoOrBuilder
    public FlowControlLimitExceededBehaviorProto getFlowControlLimitExceededBehavior() {
        FlowControlLimitExceededBehaviorProto flowControlLimitExceededBehaviorProtoForNumber = FlowControlLimitExceededBehaviorProto.forNumber(this.flowControlLimitExceededBehavior_);
        return flowControlLimitExceededBehaviorProtoForNumber == null ? FlowControlLimitExceededBehaviorProto.UNRECOGNIZED : flowControlLimitExceededBehaviorProtoForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlowControlLimitExceededBehaviorValue(int i) {
        this.flowControlLimitExceededBehavior_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFlowControlLimitExceededBehavior(FlowControlLimitExceededBehaviorProto flowControlLimitExceededBehaviorProto) {
        this.flowControlLimitExceededBehavior_ = flowControlLimitExceededBehaviorProto.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFlowControlLimitExceededBehavior() {
        this.flowControlLimitExceededBehavior_ = 0;
    }

    public static BatchingSettingsProto parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static BatchingSettingsProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BatchingSettingsProto parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BatchingSettingsProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BatchingSettingsProto parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BatchingSettingsProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BatchingSettingsProto parseFrom(InputStream inputStream) throws IOException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchingSettingsProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchingSettingsProto parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BatchingSettingsProto) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BatchingSettingsProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingSettingsProto) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BatchingSettingsProto parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BatchingSettingsProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BatchingSettingsProto) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(BatchingSettingsProto batchingSettingsProto) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(batchingSettingsProto);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<BatchingSettingsProto, Builder> implements BatchingSettingsProtoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(BatchingSettingsProto.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public int getElementCountThreshold() {
            return ((BatchingSettingsProto) this.instance).getElementCountThreshold();
        }

        public Builder setElementCountThreshold(int i) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setElementCountThreshold(i);
            return this;
        }

        public Builder clearElementCountThreshold() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearElementCountThreshold();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public long getRequestByteThreshold() {
            return ((BatchingSettingsProto) this.instance).getRequestByteThreshold();
        }

        public Builder setRequestByteThreshold(long j) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setRequestByteThreshold(j);
            return this;
        }

        public Builder clearRequestByteThreshold() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearRequestByteThreshold();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public boolean hasDelayThreshold() {
            return ((BatchingSettingsProto) this.instance).hasDelayThreshold();
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public Duration getDelayThreshold() {
            return ((BatchingSettingsProto) this.instance).getDelayThreshold();
        }

        public Builder setDelayThreshold(Duration duration) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setDelayThreshold(duration);
            return this;
        }

        public Builder setDelayThreshold(Duration.Builder builder) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setDelayThreshold(builder.build());
            return this;
        }

        public Builder mergeDelayThreshold(Duration duration) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).mergeDelayThreshold(duration);
            return this;
        }

        public Builder clearDelayThreshold() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearDelayThreshold();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public int getElementCountLimit() {
            return ((BatchingSettingsProto) this.instance).getElementCountLimit();
        }

        public Builder setElementCountLimit(int i) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setElementCountLimit(i);
            return this;
        }

        public Builder clearElementCountLimit() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearElementCountLimit();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public int getRequestByteLimit() {
            return ((BatchingSettingsProto) this.instance).getRequestByteLimit();
        }

        public Builder setRequestByteLimit(int i) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setRequestByteLimit(i);
            return this;
        }

        public Builder clearRequestByteLimit() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearRequestByteLimit();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public int getFlowControlElementLimit() {
            return ((BatchingSettingsProto) this.instance).getFlowControlElementLimit();
        }

        public Builder setFlowControlElementLimit(int i) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setFlowControlElementLimit(i);
            return this;
        }

        public Builder clearFlowControlElementLimit() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearFlowControlElementLimit();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public int getFlowControlByteLimit() {
            return ((BatchingSettingsProto) this.instance).getFlowControlByteLimit();
        }

        public Builder setFlowControlByteLimit(int i) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setFlowControlByteLimit(i);
            return this;
        }

        public Builder clearFlowControlByteLimit() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearFlowControlByteLimit();
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public int getFlowControlLimitExceededBehaviorValue() {
            return ((BatchingSettingsProto) this.instance).getFlowControlLimitExceededBehaviorValue();
        }

        public Builder setFlowControlLimitExceededBehaviorValue(int i) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setFlowControlLimitExceededBehaviorValue(i);
            return this;
        }

        @Override // com.google.api.BatchingSettingsProtoOrBuilder
        public FlowControlLimitExceededBehaviorProto getFlowControlLimitExceededBehavior() {
            return ((BatchingSettingsProto) this.instance).getFlowControlLimitExceededBehavior();
        }

        public Builder setFlowControlLimitExceededBehavior(FlowControlLimitExceededBehaviorProto flowControlLimitExceededBehaviorProto) {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).setFlowControlLimitExceededBehavior(flowControlLimitExceededBehaviorProto);
            return this;
        }

        public Builder clearFlowControlLimitExceededBehavior() {
            copyOnWrite();
            ((BatchingSettingsProto) this.instance).clearFlowControlLimitExceededBehavior();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.BatchingSettingsProto$1, reason: invalid class name */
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
                return new BatchingSettingsProto();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003ဉ\u0000\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b\f", new Object[]{"bitField0_", "elementCountThreshold_", "requestByteThreshold_", "delayThreshold_", "elementCountLimit_", "requestByteLimit_", "flowControlElementLimit_", "flowControlByteLimit_", "flowControlLimitExceededBehavior_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchingSettingsProto> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BatchingSettingsProto.class) {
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
        BatchingSettingsProto batchingSettingsProto = new BatchingSettingsProto();
        DEFAULT_INSTANCE = batchingSettingsProto;
        GeneratedMessageLite.registerDefaultInstance(BatchingSettingsProto.class, batchingSettingsProto);
    }

    public static BatchingSettingsProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BatchingSettingsProto> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
