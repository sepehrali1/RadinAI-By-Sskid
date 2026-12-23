package com.google.api;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.Duration;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class MethodSettings extends GeneratedMessageLite<MethodSettings, Builder> implements MethodSettingsOrBuilder {
    public static final int AUTO_POPULATED_FIELDS_FIELD_NUMBER = 3;
    public static final int BATCHING_FIELD_NUMBER = 4;
    private static final MethodSettings DEFAULT_INSTANCE;
    public static final int LONG_RUNNING_FIELD_NUMBER = 2;
    private static volatile Parser<MethodSettings> PARSER = null;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private BatchingConfigProto batching_;
    private int bitField0_;
    private LongRunning longRunning_;
    private String selector_ = "";
    private Internal.ProtobufList<String> autoPopulatedFields_ = emptyProtobufList();

    public interface LongRunningOrBuilder extends MessageLiteOrBuilder {
        Duration getInitialPollDelay();

        Duration getMaxPollDelay();

        float getPollDelayMultiplier();

        Duration getTotalPollTimeout();

        boolean hasInitialPollDelay();

        boolean hasMaxPollDelay();

        boolean hasTotalPollTimeout();
    }

    private MethodSettings() {
    }

    public static final class LongRunning extends GeneratedMessageLite<LongRunning, Builder> implements LongRunningOrBuilder {
        private static final LongRunning DEFAULT_INSTANCE;
        public static final int INITIAL_POLL_DELAY_FIELD_NUMBER = 1;
        public static final int MAX_POLL_DELAY_FIELD_NUMBER = 3;
        private static volatile Parser<LongRunning> PARSER = null;
        public static final int POLL_DELAY_MULTIPLIER_FIELD_NUMBER = 2;
        public static final int TOTAL_POLL_TIMEOUT_FIELD_NUMBER = 4;
        private int bitField0_;
        private Duration initialPollDelay_;
        private Duration maxPollDelay_;
        private float pollDelayMultiplier_;
        private Duration totalPollTimeout_;

        private LongRunning() {
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public boolean hasInitialPollDelay() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public Duration getInitialPollDelay() {
            Duration duration = this.initialPollDelay_;
            return duration == null ? Duration.getDefaultInstance() : duration;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInitialPollDelay(Duration duration) {
            Objects.requireNonNull(duration);
            this.initialPollDelay_ = duration;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInitialPollDelay(Duration duration) {
            Objects.requireNonNull(duration);
            Duration duration2 = this.initialPollDelay_;
            if (duration2 != null && duration2 != Duration.getDefaultInstance()) {
                this.initialPollDelay_ = Duration.newBuilder(this.initialPollDelay_).mergeFrom(duration).buildPartial();
            } else {
                this.initialPollDelay_ = duration;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInitialPollDelay() {
            this.initialPollDelay_ = null;
            this.bitField0_ &= -2;
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public float getPollDelayMultiplier() {
            return this.pollDelayMultiplier_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPollDelayMultiplier(float f) {
            this.pollDelayMultiplier_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPollDelayMultiplier() {
            this.pollDelayMultiplier_ = 0.0f;
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public boolean hasMaxPollDelay() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public Duration getMaxPollDelay() {
            Duration duration = this.maxPollDelay_;
            return duration == null ? Duration.getDefaultInstance() : duration;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxPollDelay(Duration duration) {
            Objects.requireNonNull(duration);
            this.maxPollDelay_ = duration;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMaxPollDelay(Duration duration) {
            Objects.requireNonNull(duration);
            Duration duration2 = this.maxPollDelay_;
            if (duration2 != null && duration2 != Duration.getDefaultInstance()) {
                this.maxPollDelay_ = Duration.newBuilder(this.maxPollDelay_).mergeFrom(duration).buildPartial();
            } else {
                this.maxPollDelay_ = duration;
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxPollDelay() {
            this.maxPollDelay_ = null;
            this.bitField0_ &= -3;
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public boolean hasTotalPollTimeout() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.api.MethodSettings.LongRunningOrBuilder
        public Duration getTotalPollTimeout() {
            Duration duration = this.totalPollTimeout_;
            return duration == null ? Duration.getDefaultInstance() : duration;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTotalPollTimeout(Duration duration) {
            Objects.requireNonNull(duration);
            this.totalPollTimeout_ = duration;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTotalPollTimeout(Duration duration) {
            Objects.requireNonNull(duration);
            Duration duration2 = this.totalPollTimeout_;
            if (duration2 != null && duration2 != Duration.getDefaultInstance()) {
                this.totalPollTimeout_ = Duration.newBuilder(this.totalPollTimeout_).mergeFrom(duration).buildPartial();
            } else {
                this.totalPollTimeout_ = duration;
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTotalPollTimeout() {
            this.totalPollTimeout_ = null;
            this.bitField0_ &= -5;
        }

        public static LongRunning parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static LongRunning parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static LongRunning parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static LongRunning parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static LongRunning parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LongRunning parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static LongRunning parseFrom(InputStream inputStream) throws IOException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LongRunning parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LongRunning parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (LongRunning) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LongRunning parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LongRunning) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static LongRunning parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static LongRunning parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (LongRunning) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(LongRunning longRunning) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(longRunning);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<LongRunning, Builder> implements LongRunningOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LongRunning.DEFAULT_INSTANCE);
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public boolean hasInitialPollDelay() {
                return ((LongRunning) this.instance).hasInitialPollDelay();
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public Duration getInitialPollDelay() {
                return ((LongRunning) this.instance).getInitialPollDelay();
            }

            public Builder setInitialPollDelay(Duration duration) {
                copyOnWrite();
                ((LongRunning) this.instance).setInitialPollDelay(duration);
                return this;
            }

            public Builder setInitialPollDelay(Duration.Builder builder) {
                copyOnWrite();
                ((LongRunning) this.instance).setInitialPollDelay(builder.build());
                return this;
            }

            public Builder mergeInitialPollDelay(Duration duration) {
                copyOnWrite();
                ((LongRunning) this.instance).mergeInitialPollDelay(duration);
                return this;
            }

            public Builder clearInitialPollDelay() {
                copyOnWrite();
                ((LongRunning) this.instance).clearInitialPollDelay();
                return this;
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public float getPollDelayMultiplier() {
                return ((LongRunning) this.instance).getPollDelayMultiplier();
            }

            public Builder setPollDelayMultiplier(float f) {
                copyOnWrite();
                ((LongRunning) this.instance).setPollDelayMultiplier(f);
                return this;
            }

            public Builder clearPollDelayMultiplier() {
                copyOnWrite();
                ((LongRunning) this.instance).clearPollDelayMultiplier();
                return this;
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public boolean hasMaxPollDelay() {
                return ((LongRunning) this.instance).hasMaxPollDelay();
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public Duration getMaxPollDelay() {
                return ((LongRunning) this.instance).getMaxPollDelay();
            }

            public Builder setMaxPollDelay(Duration duration) {
                copyOnWrite();
                ((LongRunning) this.instance).setMaxPollDelay(duration);
                return this;
            }

            public Builder setMaxPollDelay(Duration.Builder builder) {
                copyOnWrite();
                ((LongRunning) this.instance).setMaxPollDelay(builder.build());
                return this;
            }

            public Builder mergeMaxPollDelay(Duration duration) {
                copyOnWrite();
                ((LongRunning) this.instance).mergeMaxPollDelay(duration);
                return this;
            }

            public Builder clearMaxPollDelay() {
                copyOnWrite();
                ((LongRunning) this.instance).clearMaxPollDelay();
                return this;
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public boolean hasTotalPollTimeout() {
                return ((LongRunning) this.instance).hasTotalPollTimeout();
            }

            @Override // com.google.api.MethodSettings.LongRunningOrBuilder
            public Duration getTotalPollTimeout() {
                return ((LongRunning) this.instance).getTotalPollTimeout();
            }

            public Builder setTotalPollTimeout(Duration duration) {
                copyOnWrite();
                ((LongRunning) this.instance).setTotalPollTimeout(duration);
                return this;
            }

            public Builder setTotalPollTimeout(Duration.Builder builder) {
                copyOnWrite();
                ((LongRunning) this.instance).setTotalPollTimeout(builder.build());
                return this;
            }

            public Builder mergeTotalPollTimeout(Duration duration) {
                copyOnWrite();
                ((LongRunning) this.instance).mergeTotalPollTimeout(duration);
                return this;
            }

            public Builder clearTotalPollTimeout() {
                copyOnWrite();
                ((LongRunning) this.instance).clearTotalPollTimeout();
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
                    return new LongRunning();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0001\u0003ဉ\u0001\u0004ဉ\u0002", new Object[]{"bitField0_", "initialPollDelay_", "pollDelayMultiplier_", "maxPollDelay_", "totalPollTimeout_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LongRunning> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (LongRunning.class) {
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
            LongRunning longRunning = new LongRunning();
            DEFAULT_INSTANCE = longRunning;
            GeneratedMessageLite.registerDefaultInstance(LongRunning.class, longRunning);
        }

        public static LongRunning getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<LongRunning> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.api.MethodSettings$1, reason: invalid class name */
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

    @Override // com.google.api.MethodSettingsOrBuilder
    public String getSelector() {
        return this.selector_;
    }

    @Override // com.google.api.MethodSettingsOrBuilder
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

    @Override // com.google.api.MethodSettingsOrBuilder
    public boolean hasLongRunning() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public LongRunning getLongRunning() {
        LongRunning longRunning = this.longRunning_;
        return longRunning == null ? LongRunning.getDefaultInstance() : longRunning;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLongRunning(LongRunning longRunning) {
        Objects.requireNonNull(longRunning);
        this.longRunning_ = longRunning;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLongRunning(LongRunning longRunning) {
        Objects.requireNonNull(longRunning);
        LongRunning longRunning2 = this.longRunning_;
        if (longRunning2 != null && longRunning2 != LongRunning.getDefaultInstance()) {
            this.longRunning_ = LongRunning.newBuilder(this.longRunning_).mergeFrom(longRunning).buildPartial();
        } else {
            this.longRunning_ = longRunning;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLongRunning() {
        this.longRunning_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public List<String> getAutoPopulatedFieldsList() {
        return this.autoPopulatedFields_;
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public int getAutoPopulatedFieldsCount() {
        return this.autoPopulatedFields_.size();
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public String getAutoPopulatedFields(int i) {
        return this.autoPopulatedFields_.get(i);
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public ByteString getAutoPopulatedFieldsBytes(int i) {
        return ByteString.copyFromUtf8(this.autoPopulatedFields_.get(i));
    }

    private void ensureAutoPopulatedFieldsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.autoPopulatedFields_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.autoPopulatedFields_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoPopulatedFields(int i, String str) {
        Objects.requireNonNull(str);
        ensureAutoPopulatedFieldsIsMutable();
        this.autoPopulatedFields_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAutoPopulatedFields(String str) {
        Objects.requireNonNull(str);
        ensureAutoPopulatedFieldsIsMutable();
        this.autoPopulatedFields_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAutoPopulatedFields(Iterable<String> iterable) {
        ensureAutoPopulatedFieldsIsMutable();
        AbstractMessageLite.addAll(iterable, this.autoPopulatedFields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAutoPopulatedFields() {
        this.autoPopulatedFields_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAutoPopulatedFieldsBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureAutoPopulatedFieldsIsMutable();
        this.autoPopulatedFields_.add(byteString.toStringUtf8());
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public boolean hasBatching() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.api.MethodSettingsOrBuilder
    public BatchingConfigProto getBatching() {
        BatchingConfigProto batchingConfigProto = this.batching_;
        return batchingConfigProto == null ? BatchingConfigProto.getDefaultInstance() : batchingConfigProto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatching(BatchingConfigProto batchingConfigProto) {
        Objects.requireNonNull(batchingConfigProto);
        this.batching_ = batchingConfigProto;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBatching(BatchingConfigProto batchingConfigProto) {
        Objects.requireNonNull(batchingConfigProto);
        BatchingConfigProto batchingConfigProto2 = this.batching_;
        if (batchingConfigProto2 != null && batchingConfigProto2 != BatchingConfigProto.getDefaultInstance()) {
            this.batching_ = BatchingConfigProto.newBuilder(this.batching_).mergeFrom(batchingConfigProto).buildPartial();
        } else {
            this.batching_ = batchingConfigProto;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBatching() {
        this.batching_ = null;
        this.bitField0_ &= -3;
    }

    public static MethodSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static MethodSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MethodSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static MethodSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MethodSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MethodSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MethodSettings parseFrom(InputStream inputStream) throws IOException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MethodSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MethodSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MethodSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MethodSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MethodSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MethodSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MethodSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MethodSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(MethodSettings methodSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(methodSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<MethodSettings, Builder> implements MethodSettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(MethodSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public String getSelector() {
            return ((MethodSettings) this.instance).getSelector();
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public ByteString getSelectorBytes() {
            return ((MethodSettings) this.instance).getSelectorBytes();
        }

        public Builder setSelector(String str) {
            copyOnWrite();
            ((MethodSettings) this.instance).setSelector(str);
            return this;
        }

        public Builder clearSelector() {
            copyOnWrite();
            ((MethodSettings) this.instance).clearSelector();
            return this;
        }

        public Builder setSelectorBytes(ByteString byteString) {
            copyOnWrite();
            ((MethodSettings) this.instance).setSelectorBytes(byteString);
            return this;
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public boolean hasLongRunning() {
            return ((MethodSettings) this.instance).hasLongRunning();
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public LongRunning getLongRunning() {
            return ((MethodSettings) this.instance).getLongRunning();
        }

        public Builder setLongRunning(LongRunning longRunning) {
            copyOnWrite();
            ((MethodSettings) this.instance).setLongRunning(longRunning);
            return this;
        }

        public Builder setLongRunning(LongRunning.Builder builder) {
            copyOnWrite();
            ((MethodSettings) this.instance).setLongRunning(builder.build());
            return this;
        }

        public Builder mergeLongRunning(LongRunning longRunning) {
            copyOnWrite();
            ((MethodSettings) this.instance).mergeLongRunning(longRunning);
            return this;
        }

        public Builder clearLongRunning() {
            copyOnWrite();
            ((MethodSettings) this.instance).clearLongRunning();
            return this;
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public List<String> getAutoPopulatedFieldsList() {
            return Collections.unmodifiableList(((MethodSettings) this.instance).getAutoPopulatedFieldsList());
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public int getAutoPopulatedFieldsCount() {
            return ((MethodSettings) this.instance).getAutoPopulatedFieldsCount();
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public String getAutoPopulatedFields(int i) {
            return ((MethodSettings) this.instance).getAutoPopulatedFields(i);
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public ByteString getAutoPopulatedFieldsBytes(int i) {
            return ((MethodSettings) this.instance).getAutoPopulatedFieldsBytes(i);
        }

        public Builder setAutoPopulatedFields(int i, String str) {
            copyOnWrite();
            ((MethodSettings) this.instance).setAutoPopulatedFields(i, str);
            return this;
        }

        public Builder addAutoPopulatedFields(String str) {
            copyOnWrite();
            ((MethodSettings) this.instance).addAutoPopulatedFields(str);
            return this;
        }

        public Builder addAllAutoPopulatedFields(Iterable<String> iterable) {
            copyOnWrite();
            ((MethodSettings) this.instance).addAllAutoPopulatedFields(iterable);
            return this;
        }

        public Builder clearAutoPopulatedFields() {
            copyOnWrite();
            ((MethodSettings) this.instance).clearAutoPopulatedFields();
            return this;
        }

        public Builder addAutoPopulatedFieldsBytes(ByteString byteString) {
            copyOnWrite();
            ((MethodSettings) this.instance).addAutoPopulatedFieldsBytes(byteString);
            return this;
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public boolean hasBatching() {
            return ((MethodSettings) this.instance).hasBatching();
        }

        @Override // com.google.api.MethodSettingsOrBuilder
        public BatchingConfigProto getBatching() {
            return ((MethodSettings) this.instance).getBatching();
        }

        public Builder setBatching(BatchingConfigProto batchingConfigProto) {
            copyOnWrite();
            ((MethodSettings) this.instance).setBatching(batchingConfigProto);
            return this;
        }

        public Builder setBatching(BatchingConfigProto.Builder builder) {
            copyOnWrite();
            ((MethodSettings) this.instance).setBatching(builder.build());
            return this;
        }

        public Builder mergeBatching(BatchingConfigProto batchingConfigProto) {
            copyOnWrite();
            ((MethodSettings) this.instance).mergeBatching(batchingConfigProto);
            return this;
        }

        public Builder clearBatching() {
            copyOnWrite();
            ((MethodSettings) this.instance).clearBatching();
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
                return new MethodSettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003Ț\u0004ဉ\u0001", new Object[]{"bitField0_", "selector_", "longRunning_", "autoPopulatedFields_", "batching_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MethodSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MethodSettings.class) {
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
        MethodSettings methodSettings = new MethodSettings();
        DEFAULT_INSTANCE = methodSettings;
        GeneratedMessageLite.registerDefaultInstance(MethodSettings.class, methodSettings);
    }

    public static MethodSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<MethodSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
