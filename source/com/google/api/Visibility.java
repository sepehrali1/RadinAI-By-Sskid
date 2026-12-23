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
public final class Visibility extends GeneratedMessageLite<Visibility, Builder> implements VisibilityOrBuilder {
    private static final Visibility DEFAULT_INSTANCE;
    private static volatile Parser<Visibility> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 1;
    private Internal.ProtobufList<VisibilityRule> rules_ = emptyProtobufList();

    private Visibility() {
    }

    @Override // com.google.api.VisibilityOrBuilder
    public List<VisibilityRule> getRulesList() {
        return this.rules_;
    }

    public List<? extends VisibilityRuleOrBuilder> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // com.google.api.VisibilityOrBuilder
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // com.google.api.VisibilityOrBuilder
    public VisibilityRule getRules(int i) {
        return this.rules_.get(i);
    }

    public VisibilityRuleOrBuilder getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    private void ensureRulesIsMutable() {
        Internal.ProtobufList<VisibilityRule> protobufList = this.rules_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.rules_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, VisibilityRule visibilityRule) {
        Objects.requireNonNull(visibilityRule);
        ensureRulesIsMutable();
        this.rules_.set(i, visibilityRule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(VisibilityRule visibilityRule) {
        Objects.requireNonNull(visibilityRule);
        ensureRulesIsMutable();
        this.rules_.add(visibilityRule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, VisibilityRule visibilityRule) {
        Objects.requireNonNull(visibilityRule);
        ensureRulesIsMutable();
        this.rules_.add(i, visibilityRule);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends VisibilityRule> iterable) {
        ensureRulesIsMutable();
        AbstractMessageLite.addAll(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    public static Visibility parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Visibility parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Visibility parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Visibility parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Visibility parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Visibility parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Visibility parseFrom(InputStream inputStream) throws IOException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Visibility parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Visibility parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Visibility) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Visibility parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Visibility) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Visibility parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Visibility parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Visibility) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Visibility visibility) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(visibility);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Visibility, Builder> implements VisibilityOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Visibility.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.VisibilityOrBuilder
        public List<VisibilityRule> getRulesList() {
            return Collections.unmodifiableList(((Visibility) this.instance).getRulesList());
        }

        @Override // com.google.api.VisibilityOrBuilder
        public int getRulesCount() {
            return ((Visibility) this.instance).getRulesCount();
        }

        @Override // com.google.api.VisibilityOrBuilder
        public VisibilityRule getRules(int i) {
            return ((Visibility) this.instance).getRules(i);
        }

        public Builder setRules(int i, VisibilityRule visibilityRule) {
            copyOnWrite();
            ((Visibility) this.instance).setRules(i, visibilityRule);
            return this;
        }

        public Builder setRules(int i, VisibilityRule.Builder builder) {
            copyOnWrite();
            ((Visibility) this.instance).setRules(i, builder.build());
            return this;
        }

        public Builder addRules(VisibilityRule visibilityRule) {
            copyOnWrite();
            ((Visibility) this.instance).addRules(visibilityRule);
            return this;
        }

        public Builder addRules(int i, VisibilityRule visibilityRule) {
            copyOnWrite();
            ((Visibility) this.instance).addRules(i, visibilityRule);
            return this;
        }

        public Builder addRules(VisibilityRule.Builder builder) {
            copyOnWrite();
            ((Visibility) this.instance).addRules(builder.build());
            return this;
        }

        public Builder addRules(int i, VisibilityRule.Builder builder) {
            copyOnWrite();
            ((Visibility) this.instance).addRules(i, builder.build());
            return this;
        }

        public Builder addAllRules(Iterable<? extends VisibilityRule> iterable) {
            copyOnWrite();
            ((Visibility) this.instance).addAllRules(iterable);
            return this;
        }

        public Builder clearRules() {
            copyOnWrite();
            ((Visibility) this.instance).clearRules();
            return this;
        }

        public Builder removeRules(int i) {
            copyOnWrite();
            ((Visibility) this.instance).removeRules(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.Visibility$1, reason: invalid class name */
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
                return new Visibility();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"rules_", VisibilityRule.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Visibility> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Visibility.class) {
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
        Visibility visibility = new Visibility();
        DEFAULT_INSTANCE = visibility;
        GeneratedMessageLite.registerDefaultInstance(Visibility.class, visibility);
    }

    public static Visibility getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Visibility> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
