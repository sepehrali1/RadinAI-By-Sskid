package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class PythonSettings extends GeneratedMessageLite<PythonSettings, Builder> implements PythonSettingsOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final PythonSettings DEFAULT_INSTANCE;
    public static final int EXPERIMENTAL_FEATURES_FIELD_NUMBER = 2;
    private static volatile Parser<PythonSettings> PARSER;
    private int bitField0_;
    private CommonLanguageSettings common_;
    private ExperimentalFeatures experimentalFeatures_;

    public interface ExperimentalFeaturesOrBuilder extends MessageLiteOrBuilder {
        boolean getProtobufPythonicTypesEnabled();

        boolean getRestAsyncIoEnabled();

        boolean getUnversionedPackageDisabled();
    }

    private PythonSettings() {
    }

    public static final class ExperimentalFeatures extends GeneratedMessageLite<ExperimentalFeatures, Builder> implements ExperimentalFeaturesOrBuilder {
        private static final ExperimentalFeatures DEFAULT_INSTANCE;
        private static volatile Parser<ExperimentalFeatures> PARSER = null;
        public static final int PROTOBUF_PYTHONIC_TYPES_ENABLED_FIELD_NUMBER = 2;
        public static final int REST_ASYNC_IO_ENABLED_FIELD_NUMBER = 1;
        public static final int UNVERSIONED_PACKAGE_DISABLED_FIELD_NUMBER = 3;
        private boolean protobufPythonicTypesEnabled_;
        private boolean restAsyncIoEnabled_;
        private boolean unversionedPackageDisabled_;

        private ExperimentalFeatures() {
        }

        @Override // com.google.api.PythonSettings.ExperimentalFeaturesOrBuilder
        public boolean getRestAsyncIoEnabled() {
            return this.restAsyncIoEnabled_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRestAsyncIoEnabled(boolean z) {
            this.restAsyncIoEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRestAsyncIoEnabled() {
            this.restAsyncIoEnabled_ = false;
        }

        @Override // com.google.api.PythonSettings.ExperimentalFeaturesOrBuilder
        public boolean getProtobufPythonicTypesEnabled() {
            return this.protobufPythonicTypesEnabled_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProtobufPythonicTypesEnabled(boolean z) {
            this.protobufPythonicTypesEnabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearProtobufPythonicTypesEnabled() {
            this.protobufPythonicTypesEnabled_ = false;
        }

        @Override // com.google.api.PythonSettings.ExperimentalFeaturesOrBuilder
        public boolean getUnversionedPackageDisabled() {
            return this.unversionedPackageDisabled_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUnversionedPackageDisabled(boolean z) {
            this.unversionedPackageDisabled_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUnversionedPackageDisabled() {
            this.unversionedPackageDisabled_ = false;
        }

        public static ExperimentalFeatures parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ExperimentalFeatures parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ExperimentalFeatures parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ExperimentalFeatures parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ExperimentalFeatures parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ExperimentalFeatures parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ExperimentalFeatures parseFrom(InputStream inputStream) throws IOException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExperimentalFeatures parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExperimentalFeatures parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ExperimentalFeatures) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ExperimentalFeatures parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExperimentalFeatures) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ExperimentalFeatures parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ExperimentalFeatures parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ExperimentalFeatures) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ExperimentalFeatures experimentalFeatures) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(experimentalFeatures);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ExperimentalFeatures, Builder> implements ExperimentalFeaturesOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ExperimentalFeatures.DEFAULT_INSTANCE);
            }

            @Override // com.google.api.PythonSettings.ExperimentalFeaturesOrBuilder
            public boolean getRestAsyncIoEnabled() {
                return ((ExperimentalFeatures) this.instance).getRestAsyncIoEnabled();
            }

            public Builder setRestAsyncIoEnabled(boolean z) {
                copyOnWrite();
                ((ExperimentalFeatures) this.instance).setRestAsyncIoEnabled(z);
                return this;
            }

            public Builder clearRestAsyncIoEnabled() {
                copyOnWrite();
                ((ExperimentalFeatures) this.instance).clearRestAsyncIoEnabled();
                return this;
            }

            @Override // com.google.api.PythonSettings.ExperimentalFeaturesOrBuilder
            public boolean getProtobufPythonicTypesEnabled() {
                return ((ExperimentalFeatures) this.instance).getProtobufPythonicTypesEnabled();
            }

            public Builder setProtobufPythonicTypesEnabled(boolean z) {
                copyOnWrite();
                ((ExperimentalFeatures) this.instance).setProtobufPythonicTypesEnabled(z);
                return this;
            }

            public Builder clearProtobufPythonicTypesEnabled() {
                copyOnWrite();
                ((ExperimentalFeatures) this.instance).clearProtobufPythonicTypesEnabled();
                return this;
            }

            @Override // com.google.api.PythonSettings.ExperimentalFeaturesOrBuilder
            public boolean getUnversionedPackageDisabled() {
                return ((ExperimentalFeatures) this.instance).getUnversionedPackageDisabled();
            }

            public Builder setUnversionedPackageDisabled(boolean z) {
                copyOnWrite();
                ((ExperimentalFeatures) this.instance).setUnversionedPackageDisabled(z);
                return this;
            }

            public Builder clearUnversionedPackageDisabled() {
                copyOnWrite();
                ((ExperimentalFeatures) this.instance).clearUnversionedPackageDisabled();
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
                    return new ExperimentalFeatures();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007", new Object[]{"restAsyncIoEnabled_", "protobufPythonicTypesEnabled_", "unversionedPackageDisabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ExperimentalFeatures> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ExperimentalFeatures.class) {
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
            ExperimentalFeatures experimentalFeatures = new ExperimentalFeatures();
            DEFAULT_INSTANCE = experimentalFeatures;
            GeneratedMessageLite.registerDefaultInstance(ExperimentalFeatures.class, experimentalFeatures);
        }

        public static ExperimentalFeatures getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ExperimentalFeatures> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.api.PythonSettings$1, reason: invalid class name */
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

    @Override // com.google.api.PythonSettingsOrBuilder
    public boolean hasCommon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.PythonSettingsOrBuilder
    public CommonLanguageSettings getCommon() {
        CommonLanguageSettings commonLanguageSettings = this.common_;
        return commonLanguageSettings == null ? CommonLanguageSettings.getDefaultInstance() : commonLanguageSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCommon(CommonLanguageSettings commonLanguageSettings) {
        Objects.requireNonNull(commonLanguageSettings);
        this.common_ = commonLanguageSettings;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCommon(CommonLanguageSettings commonLanguageSettings) {
        Objects.requireNonNull(commonLanguageSettings);
        CommonLanguageSettings commonLanguageSettings2 = this.common_;
        if (commonLanguageSettings2 != null && commonLanguageSettings2 != CommonLanguageSettings.getDefaultInstance()) {
            this.common_ = CommonLanguageSettings.newBuilder(this.common_).mergeFrom(commonLanguageSettings).buildPartial();
        } else {
            this.common_ = commonLanguageSettings;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCommon() {
        this.common_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.api.PythonSettingsOrBuilder
    public boolean hasExperimentalFeatures() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.api.PythonSettingsOrBuilder
    public ExperimentalFeatures getExperimentalFeatures() {
        ExperimentalFeatures experimentalFeatures = this.experimentalFeatures_;
        return experimentalFeatures == null ? ExperimentalFeatures.getDefaultInstance() : experimentalFeatures;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExperimentalFeatures(ExperimentalFeatures experimentalFeatures) {
        Objects.requireNonNull(experimentalFeatures);
        this.experimentalFeatures_ = experimentalFeatures;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeExperimentalFeatures(ExperimentalFeatures experimentalFeatures) {
        Objects.requireNonNull(experimentalFeatures);
        ExperimentalFeatures experimentalFeatures2 = this.experimentalFeatures_;
        if (experimentalFeatures2 != null && experimentalFeatures2 != ExperimentalFeatures.getDefaultInstance()) {
            this.experimentalFeatures_ = ExperimentalFeatures.newBuilder(this.experimentalFeatures_).mergeFrom(experimentalFeatures).buildPartial();
        } else {
            this.experimentalFeatures_ = experimentalFeatures;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExperimentalFeatures() {
        this.experimentalFeatures_ = null;
        this.bitField0_ &= -3;
    }

    public static PythonSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PythonSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PythonSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PythonSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PythonSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PythonSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PythonSettings parseFrom(InputStream inputStream) throws IOException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PythonSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PythonSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PythonSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PythonSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PythonSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PythonSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PythonSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PythonSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(PythonSettings pythonSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(pythonSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<PythonSettings, Builder> implements PythonSettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(PythonSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.PythonSettingsOrBuilder
        public boolean hasCommon() {
            return ((PythonSettings) this.instance).hasCommon();
        }

        @Override // com.google.api.PythonSettingsOrBuilder
        public CommonLanguageSettings getCommon() {
            return ((PythonSettings) this.instance).getCommon();
        }

        public Builder setCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((PythonSettings) this.instance).setCommon(commonLanguageSettings);
            return this;
        }

        public Builder setCommon(CommonLanguageSettings.Builder builder) {
            copyOnWrite();
            ((PythonSettings) this.instance).setCommon(builder.build());
            return this;
        }

        public Builder mergeCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((PythonSettings) this.instance).mergeCommon(commonLanguageSettings);
            return this;
        }

        public Builder clearCommon() {
            copyOnWrite();
            ((PythonSettings) this.instance).clearCommon();
            return this;
        }

        @Override // com.google.api.PythonSettingsOrBuilder
        public boolean hasExperimentalFeatures() {
            return ((PythonSettings) this.instance).hasExperimentalFeatures();
        }

        @Override // com.google.api.PythonSettingsOrBuilder
        public ExperimentalFeatures getExperimentalFeatures() {
            return ((PythonSettings) this.instance).getExperimentalFeatures();
        }

        public Builder setExperimentalFeatures(ExperimentalFeatures experimentalFeatures) {
            copyOnWrite();
            ((PythonSettings) this.instance).setExperimentalFeatures(experimentalFeatures);
            return this;
        }

        public Builder setExperimentalFeatures(ExperimentalFeatures.Builder builder) {
            copyOnWrite();
            ((PythonSettings) this.instance).setExperimentalFeatures(builder.build());
            return this;
        }

        public Builder mergeExperimentalFeatures(ExperimentalFeatures experimentalFeatures) {
            copyOnWrite();
            ((PythonSettings) this.instance).mergeExperimentalFeatures(experimentalFeatures);
            return this;
        }

        public Builder clearExperimentalFeatures() {
            copyOnWrite();
            ((PythonSettings) this.instance).clearExperimentalFeatures();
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
                return new PythonSettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "common_", "experimentalFeatures_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PythonSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PythonSettings.class) {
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
        PythonSettings pythonSettings = new PythonSettings();
        DEFAULT_INSTANCE = pythonSettings;
        GeneratedMessageLite.registerDefaultInstance(PythonSettings.class, pythonSettings);
    }

    public static PythonSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PythonSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
