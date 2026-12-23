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
public final class PhpSettings extends GeneratedMessageLite<PhpSettings, Builder> implements PhpSettingsOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final PhpSettings DEFAULT_INSTANCE;
    public static final int LIBRARY_PACKAGE_FIELD_NUMBER = 2;
    private static volatile Parser<PhpSettings> PARSER;
    private int bitField0_;
    private CommonLanguageSettings common_;
    private String libraryPackage_ = "";

    private PhpSettings() {
    }

    @Override // com.google.api.PhpSettingsOrBuilder
    public boolean hasCommon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.PhpSettingsOrBuilder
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

    @Override // com.google.api.PhpSettingsOrBuilder
    public String getLibraryPackage() {
        return this.libraryPackage_;
    }

    @Override // com.google.api.PhpSettingsOrBuilder
    public ByteString getLibraryPackageBytes() {
        return ByteString.copyFromUtf8(this.libraryPackage_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLibraryPackage(String str) {
        Objects.requireNonNull(str);
        this.libraryPackage_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLibraryPackage() {
        this.libraryPackage_ = getDefaultInstance().getLibraryPackage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLibraryPackageBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.libraryPackage_ = byteString.toStringUtf8();
    }

    public static PhpSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PhpSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PhpSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PhpSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PhpSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PhpSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PhpSettings parseFrom(InputStream inputStream) throws IOException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PhpSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PhpSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PhpSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PhpSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhpSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PhpSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PhpSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhpSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(PhpSettings phpSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(phpSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<PhpSettings, Builder> implements PhpSettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(PhpSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.PhpSettingsOrBuilder
        public boolean hasCommon() {
            return ((PhpSettings) this.instance).hasCommon();
        }

        @Override // com.google.api.PhpSettingsOrBuilder
        public CommonLanguageSettings getCommon() {
            return ((PhpSettings) this.instance).getCommon();
        }

        public Builder setCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((PhpSettings) this.instance).setCommon(commonLanguageSettings);
            return this;
        }

        public Builder setCommon(CommonLanguageSettings.Builder builder) {
            copyOnWrite();
            ((PhpSettings) this.instance).setCommon(builder.build());
            return this;
        }

        public Builder mergeCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((PhpSettings) this.instance).mergeCommon(commonLanguageSettings);
            return this;
        }

        public Builder clearCommon() {
            copyOnWrite();
            ((PhpSettings) this.instance).clearCommon();
            return this;
        }

        @Override // com.google.api.PhpSettingsOrBuilder
        public String getLibraryPackage() {
            return ((PhpSettings) this.instance).getLibraryPackage();
        }

        @Override // com.google.api.PhpSettingsOrBuilder
        public ByteString getLibraryPackageBytes() {
            return ((PhpSettings) this.instance).getLibraryPackageBytes();
        }

        public Builder setLibraryPackage(String str) {
            copyOnWrite();
            ((PhpSettings) this.instance).setLibraryPackage(str);
            return this;
        }

        public Builder clearLibraryPackage() {
            copyOnWrite();
            ((PhpSettings) this.instance).clearLibraryPackage();
            return this;
        }

        public Builder setLibraryPackageBytes(ByteString byteString) {
            copyOnWrite();
            ((PhpSettings) this.instance).setLibraryPackageBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.PhpSettings$1, reason: invalid class name */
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
                return new PhpSettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ", new Object[]{"bitField0_", "common_", "libraryPackage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PhpSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PhpSettings.class) {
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
        PhpSettings phpSettings = new PhpSettings();
        DEFAULT_INSTANCE = phpSettings;
        GeneratedMessageLite.registerDefaultInstance(PhpSettings.class, phpSettings);
    }

    public static PhpSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PhpSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
