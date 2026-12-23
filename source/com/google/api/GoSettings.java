package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class GoSettings extends GeneratedMessageLite<GoSettings, Builder> implements GoSettingsOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final GoSettings DEFAULT_INSTANCE;
    private static volatile Parser<GoSettings> PARSER = null;
    public static final int RENAMED_SERVICES_FIELD_NUMBER = 2;
    private int bitField0_;
    private CommonLanguageSettings common_;
    private MapFieldLite<String, String> renamedServices_ = MapFieldLite.emptyMapField();

    private GoSettings() {
    }

    @Override // com.google.api.GoSettingsOrBuilder
    public boolean hasCommon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.GoSettingsOrBuilder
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

    private static final class RenamedServicesDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");

        private RenamedServicesDefaultEntryHolder() {
        }
    }

    private MapFieldLite<String, String> internalGetRenamedServices() {
        return this.renamedServices_;
    }

    private MapFieldLite<String, String> internalGetMutableRenamedServices() {
        if (!this.renamedServices_.isMutable()) {
            this.renamedServices_ = this.renamedServices_.mutableCopy();
        }
        return this.renamedServices_;
    }

    @Override // com.google.api.GoSettingsOrBuilder
    public int getRenamedServicesCount() {
        return internalGetRenamedServices().size();
    }

    @Override // com.google.api.GoSettingsOrBuilder
    public boolean containsRenamedServices(String str) {
        Objects.requireNonNull(str);
        return internalGetRenamedServices().containsKey(str);
    }

    @Override // com.google.api.GoSettingsOrBuilder
    @Deprecated
    public Map<String, String> getRenamedServices() {
        return getRenamedServicesMap();
    }

    @Override // com.google.api.GoSettingsOrBuilder
    public Map<String, String> getRenamedServicesMap() {
        return Collections.unmodifiableMap(internalGetRenamedServices());
    }

    @Override // com.google.api.GoSettingsOrBuilder
    public String getRenamedServicesOrDefault(String str, String str2) {
        Objects.requireNonNull(str);
        String str3 = internalGetRenamedServices().get(str);
        return str3 != null ? str3 : str2;
    }

    @Override // com.google.api.GoSettingsOrBuilder
    public String getRenamedServicesOrThrow(String str) {
        Objects.requireNonNull(str);
        String str2 = internalGetRenamedServices().get(str);
        if (str2 != null) {
            return str2;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableRenamedServicesMap() {
        return internalGetMutableRenamedServices();
    }

    public static GoSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static GoSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static GoSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GoSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static GoSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GoSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static GoSettings parseFrom(InputStream inputStream) throws IOException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GoSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GoSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GoSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GoSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GoSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GoSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static GoSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GoSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(GoSettings goSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(goSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<GoSettings, Builder> implements GoSettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(GoSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public boolean hasCommon() {
            return ((GoSettings) this.instance).hasCommon();
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public CommonLanguageSettings getCommon() {
            return ((GoSettings) this.instance).getCommon();
        }

        public Builder setCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((GoSettings) this.instance).setCommon(commonLanguageSettings);
            return this;
        }

        public Builder setCommon(CommonLanguageSettings.Builder builder) {
            copyOnWrite();
            ((GoSettings) this.instance).setCommon(builder.build());
            return this;
        }

        public Builder mergeCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((GoSettings) this.instance).mergeCommon(commonLanguageSettings);
            return this;
        }

        public Builder clearCommon() {
            copyOnWrite();
            ((GoSettings) this.instance).clearCommon();
            return this;
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public int getRenamedServicesCount() {
            return ((GoSettings) this.instance).getRenamedServicesMap().size();
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public boolean containsRenamedServices(String str) {
            Objects.requireNonNull(str);
            return ((GoSettings) this.instance).getRenamedServicesMap().containsKey(str);
        }

        public Builder clearRenamedServices() {
            copyOnWrite();
            ((GoSettings) this.instance).getMutableRenamedServicesMap().clear();
            return this;
        }

        public Builder removeRenamedServices(String str) {
            Objects.requireNonNull(str);
            copyOnWrite();
            ((GoSettings) this.instance).getMutableRenamedServicesMap().remove(str);
            return this;
        }

        @Override // com.google.api.GoSettingsOrBuilder
        @Deprecated
        public Map<String, String> getRenamedServices() {
            return getRenamedServicesMap();
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public Map<String, String> getRenamedServicesMap() {
            return Collections.unmodifiableMap(((GoSettings) this.instance).getRenamedServicesMap());
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public String getRenamedServicesOrDefault(String str, String str2) {
            Objects.requireNonNull(str);
            Map<String, String> renamedServicesMap = ((GoSettings) this.instance).getRenamedServicesMap();
            return renamedServicesMap.containsKey(str) ? renamedServicesMap.get(str) : str2;
        }

        @Override // com.google.api.GoSettingsOrBuilder
        public String getRenamedServicesOrThrow(String str) {
            Objects.requireNonNull(str);
            Map<String, String> renamedServicesMap = ((GoSettings) this.instance).getRenamedServicesMap();
            if (!renamedServicesMap.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return renamedServicesMap.get(str);
        }

        public Builder putRenamedServices(String str, String str2) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(str2);
            copyOnWrite();
            ((GoSettings) this.instance).getMutableRenamedServicesMap().put(str, str2);
            return this;
        }

        public Builder putAllRenamedServices(Map<String, String> map) {
            copyOnWrite();
            ((GoSettings) this.instance).getMutableRenamedServicesMap().putAll(map);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.GoSettings$1, reason: invalid class name */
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
                return new GoSettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဉ\u0000\u00022", new Object[]{"bitField0_", "common_", "renamedServices_", RenamedServicesDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GoSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (GoSettings.class) {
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
        GoSettings goSettings = new GoSettings();
        DEFAULT_INSTANCE = goSettings;
        GeneratedMessageLite.registerDefaultInstance(GoSettings.class, goSettings);
    }

    public static GoSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<GoSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
