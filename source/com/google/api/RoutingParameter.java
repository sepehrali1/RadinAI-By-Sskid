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
public final class RoutingParameter extends GeneratedMessageLite<RoutingParameter, Builder> implements RoutingParameterOrBuilder {
    private static final RoutingParameter DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile Parser<RoutingParameter> PARSER = null;
    public static final int PATH_TEMPLATE_FIELD_NUMBER = 2;
    private String field_ = "";
    private String pathTemplate_ = "";

    private RoutingParameter() {
    }

    @Override // com.google.api.RoutingParameterOrBuilder
    public String getField() {
        return this.field_;
    }

    @Override // com.google.api.RoutingParameterOrBuilder
    public ByteString getFieldBytes() {
        return ByteString.copyFromUtf8(this.field_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setField(String str) {
        Objects.requireNonNull(str);
        this.field_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearField() {
        this.field_ = getDefaultInstance().getField();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.field_ = byteString.toStringUtf8();
    }

    @Override // com.google.api.RoutingParameterOrBuilder
    public String getPathTemplate() {
        return this.pathTemplate_;
    }

    @Override // com.google.api.RoutingParameterOrBuilder
    public ByteString getPathTemplateBytes() {
        return ByteString.copyFromUtf8(this.pathTemplate_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPathTemplate(String str) {
        Objects.requireNonNull(str);
        this.pathTemplate_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPathTemplate() {
        this.pathTemplate_ = getDefaultInstance().getPathTemplate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPathTemplateBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.pathTemplate_ = byteString.toStringUtf8();
    }

    public static RoutingParameter parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static RoutingParameter parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static RoutingParameter parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static RoutingParameter parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RoutingParameter parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RoutingParameter parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RoutingParameter parseFrom(InputStream inputStream) throws IOException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RoutingParameter parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RoutingParameter parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RoutingParameter) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RoutingParameter parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RoutingParameter) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RoutingParameter parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RoutingParameter parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RoutingParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(RoutingParameter routingParameter) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(routingParameter);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<RoutingParameter, Builder> implements RoutingParameterOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(RoutingParameter.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.RoutingParameterOrBuilder
        public String getField() {
            return ((RoutingParameter) this.instance).getField();
        }

        @Override // com.google.api.RoutingParameterOrBuilder
        public ByteString getFieldBytes() {
            return ((RoutingParameter) this.instance).getFieldBytes();
        }

        public Builder setField(String str) {
            copyOnWrite();
            ((RoutingParameter) this.instance).setField(str);
            return this;
        }

        public Builder clearField() {
            copyOnWrite();
            ((RoutingParameter) this.instance).clearField();
            return this;
        }

        public Builder setFieldBytes(ByteString byteString) {
            copyOnWrite();
            ((RoutingParameter) this.instance).setFieldBytes(byteString);
            return this;
        }

        @Override // com.google.api.RoutingParameterOrBuilder
        public String getPathTemplate() {
            return ((RoutingParameter) this.instance).getPathTemplate();
        }

        @Override // com.google.api.RoutingParameterOrBuilder
        public ByteString getPathTemplateBytes() {
            return ((RoutingParameter) this.instance).getPathTemplateBytes();
        }

        public Builder setPathTemplate(String str) {
            copyOnWrite();
            ((RoutingParameter) this.instance).setPathTemplate(str);
            return this;
        }

        public Builder clearPathTemplate() {
            copyOnWrite();
            ((RoutingParameter) this.instance).clearPathTemplate();
            return this;
        }

        public Builder setPathTemplateBytes(ByteString byteString) {
            copyOnWrite();
            ((RoutingParameter) this.instance).setPathTemplateBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.RoutingParameter$1, reason: invalid class name */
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
                return new RoutingParameter();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"field_", "pathTemplate_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<RoutingParameter> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (RoutingParameter.class) {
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
        RoutingParameter routingParameter = new RoutingParameter();
        DEFAULT_INSTANCE = routingParameter;
        GeneratedMessageLite.registerDefaultInstance(RoutingParameter.class, routingParameter);
    }

    public static RoutingParameter getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RoutingParameter> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
