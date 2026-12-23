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
public final class RoutingRule extends GeneratedMessageLite<RoutingRule, Builder> implements RoutingRuleOrBuilder {
    private static final RoutingRule DEFAULT_INSTANCE;
    private static volatile Parser<RoutingRule> PARSER = null;
    public static final int ROUTING_PARAMETERS_FIELD_NUMBER = 2;
    private Internal.ProtobufList<RoutingParameter> routingParameters_ = emptyProtobufList();

    private RoutingRule() {
    }

    @Override // com.google.api.RoutingRuleOrBuilder
    public List<RoutingParameter> getRoutingParametersList() {
        return this.routingParameters_;
    }

    public List<? extends RoutingParameterOrBuilder> getRoutingParametersOrBuilderList() {
        return this.routingParameters_;
    }

    @Override // com.google.api.RoutingRuleOrBuilder
    public int getRoutingParametersCount() {
        return this.routingParameters_.size();
    }

    @Override // com.google.api.RoutingRuleOrBuilder
    public RoutingParameter getRoutingParameters(int i) {
        return this.routingParameters_.get(i);
    }

    public RoutingParameterOrBuilder getRoutingParametersOrBuilder(int i) {
        return this.routingParameters_.get(i);
    }

    private void ensureRoutingParametersIsMutable() {
        Internal.ProtobufList<RoutingParameter> protobufList = this.routingParameters_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.routingParameters_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRoutingParameters(int i, RoutingParameter routingParameter) {
        Objects.requireNonNull(routingParameter);
        ensureRoutingParametersIsMutable();
        this.routingParameters_.set(i, routingParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRoutingParameters(RoutingParameter routingParameter) {
        Objects.requireNonNull(routingParameter);
        ensureRoutingParametersIsMutable();
        this.routingParameters_.add(routingParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRoutingParameters(int i, RoutingParameter routingParameter) {
        Objects.requireNonNull(routingParameter);
        ensureRoutingParametersIsMutable();
        this.routingParameters_.add(i, routingParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRoutingParameters(Iterable<? extends RoutingParameter> iterable) {
        ensureRoutingParametersIsMutable();
        AbstractMessageLite.addAll(iterable, this.routingParameters_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRoutingParameters() {
        this.routingParameters_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRoutingParameters(int i) {
        ensureRoutingParametersIsMutable();
        this.routingParameters_.remove(i);
    }

    public static RoutingRule parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static RoutingRule parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static RoutingRule parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static RoutingRule parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RoutingRule parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RoutingRule parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RoutingRule parseFrom(InputStream inputStream) throws IOException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RoutingRule parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RoutingRule parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RoutingRule) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RoutingRule parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RoutingRule) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RoutingRule parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RoutingRule parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RoutingRule) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(RoutingRule routingRule) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(routingRule);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<RoutingRule, Builder> implements RoutingRuleOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(RoutingRule.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.RoutingRuleOrBuilder
        public List<RoutingParameter> getRoutingParametersList() {
            return Collections.unmodifiableList(((RoutingRule) this.instance).getRoutingParametersList());
        }

        @Override // com.google.api.RoutingRuleOrBuilder
        public int getRoutingParametersCount() {
            return ((RoutingRule) this.instance).getRoutingParametersCount();
        }

        @Override // com.google.api.RoutingRuleOrBuilder
        public RoutingParameter getRoutingParameters(int i) {
            return ((RoutingRule) this.instance).getRoutingParameters(i);
        }

        public Builder setRoutingParameters(int i, RoutingParameter routingParameter) {
            copyOnWrite();
            ((RoutingRule) this.instance).setRoutingParameters(i, routingParameter);
            return this;
        }

        public Builder setRoutingParameters(int i, RoutingParameter.Builder builder) {
            copyOnWrite();
            ((RoutingRule) this.instance).setRoutingParameters(i, builder.build());
            return this;
        }

        public Builder addRoutingParameters(RoutingParameter routingParameter) {
            copyOnWrite();
            ((RoutingRule) this.instance).addRoutingParameters(routingParameter);
            return this;
        }

        public Builder addRoutingParameters(int i, RoutingParameter routingParameter) {
            copyOnWrite();
            ((RoutingRule) this.instance).addRoutingParameters(i, routingParameter);
            return this;
        }

        public Builder addRoutingParameters(RoutingParameter.Builder builder) {
            copyOnWrite();
            ((RoutingRule) this.instance).addRoutingParameters(builder.build());
            return this;
        }

        public Builder addRoutingParameters(int i, RoutingParameter.Builder builder) {
            copyOnWrite();
            ((RoutingRule) this.instance).addRoutingParameters(i, builder.build());
            return this;
        }

        public Builder addAllRoutingParameters(Iterable<? extends RoutingParameter> iterable) {
            copyOnWrite();
            ((RoutingRule) this.instance).addAllRoutingParameters(iterable);
            return this;
        }

        public Builder clearRoutingParameters() {
            copyOnWrite();
            ((RoutingRule) this.instance).clearRoutingParameters();
            return this;
        }

        public Builder removeRoutingParameters(int i) {
            copyOnWrite();
            ((RoutingRule) this.instance).removeRoutingParameters(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.RoutingRule$1, reason: invalid class name */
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
                return new RoutingRule();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"routingParameters_", RoutingParameter.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<RoutingRule> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (RoutingRule.class) {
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
        RoutingRule routingRule = new RoutingRule();
        DEFAULT_INSTANCE = routingRule;
        GeneratedMessageLite.registerDefaultInstance(RoutingRule.class, routingRule);
    }

    public static RoutingRule getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<RoutingRule> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
