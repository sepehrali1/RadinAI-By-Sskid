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
public final class NodeSettings extends GeneratedMessageLite<NodeSettings, Builder> implements NodeSettingsOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final NodeSettings DEFAULT_INSTANCE;
    private static volatile Parser<NodeSettings> PARSER;
    private int bitField0_;
    private CommonLanguageSettings common_;

    private NodeSettings() {
    }

    @Override // com.google.api.NodeSettingsOrBuilder
    public boolean hasCommon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.NodeSettingsOrBuilder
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

    public static NodeSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static NodeSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static NodeSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static NodeSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static NodeSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static NodeSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static NodeSettings parseFrom(InputStream inputStream) throws IOException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static NodeSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static NodeSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NodeSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static NodeSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (NodeSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static NodeSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static NodeSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (NodeSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(NodeSettings nodeSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(nodeSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<NodeSettings, Builder> implements NodeSettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(NodeSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.NodeSettingsOrBuilder
        public boolean hasCommon() {
            return ((NodeSettings) this.instance).hasCommon();
        }

        @Override // com.google.api.NodeSettingsOrBuilder
        public CommonLanguageSettings getCommon() {
            return ((NodeSettings) this.instance).getCommon();
        }

        public Builder setCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((NodeSettings) this.instance).setCommon(commonLanguageSettings);
            return this;
        }

        public Builder setCommon(CommonLanguageSettings.Builder builder) {
            copyOnWrite();
            ((NodeSettings) this.instance).setCommon(builder.build());
            return this;
        }

        public Builder mergeCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((NodeSettings) this.instance).mergeCommon(commonLanguageSettings);
            return this;
        }

        public Builder clearCommon() {
            copyOnWrite();
            ((NodeSettings) this.instance).clearCommon();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.NodeSettings$1, reason: invalid class name */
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
                return new NodeSettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "common_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<NodeSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (NodeSettings.class) {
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
        NodeSettings nodeSettings = new NodeSettings();
        DEFAULT_INSTANCE = nodeSettings;
        GeneratedMessageLite.registerDefaultInstance(NodeSettings.class, nodeSettings);
    }

    public static NodeSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<NodeSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
