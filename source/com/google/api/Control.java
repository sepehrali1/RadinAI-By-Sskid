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
public final class Control extends GeneratedMessageLite<Control, Builder> implements ControlOrBuilder {
    private static final Control DEFAULT_INSTANCE;
    public static final int ENVIRONMENT_FIELD_NUMBER = 1;
    public static final int METHOD_POLICIES_FIELD_NUMBER = 4;
    private static volatile Parser<Control> PARSER;
    private String environment_ = "";
    private Internal.ProtobufList<MethodPolicy> methodPolicies_ = emptyProtobufList();

    private Control() {
    }

    @Override // com.google.api.ControlOrBuilder
    public String getEnvironment() {
        return this.environment_;
    }

    @Override // com.google.api.ControlOrBuilder
    public ByteString getEnvironmentBytes() {
        return ByteString.copyFromUtf8(this.environment_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnvironment(String str) {
        Objects.requireNonNull(str);
        this.environment_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnvironment() {
        this.environment_ = getDefaultInstance().getEnvironment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnvironmentBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.environment_ = byteString.toStringUtf8();
    }

    @Override // com.google.api.ControlOrBuilder
    public List<MethodPolicy> getMethodPoliciesList() {
        return this.methodPolicies_;
    }

    public List<? extends MethodPolicyOrBuilder> getMethodPoliciesOrBuilderList() {
        return this.methodPolicies_;
    }

    @Override // com.google.api.ControlOrBuilder
    public int getMethodPoliciesCount() {
        return this.methodPolicies_.size();
    }

    @Override // com.google.api.ControlOrBuilder
    public MethodPolicy getMethodPolicies(int i) {
        return this.methodPolicies_.get(i);
    }

    public MethodPolicyOrBuilder getMethodPoliciesOrBuilder(int i) {
        return this.methodPolicies_.get(i);
    }

    private void ensureMethodPoliciesIsMutable() {
        Internal.ProtobufList<MethodPolicy> protobufList = this.methodPolicies_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.methodPolicies_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethodPolicies(int i, MethodPolicy methodPolicy) {
        Objects.requireNonNull(methodPolicy);
        ensureMethodPoliciesIsMutable();
        this.methodPolicies_.set(i, methodPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethodPolicies(MethodPolicy methodPolicy) {
        Objects.requireNonNull(methodPolicy);
        ensureMethodPoliciesIsMutable();
        this.methodPolicies_.add(methodPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethodPolicies(int i, MethodPolicy methodPolicy) {
        Objects.requireNonNull(methodPolicy);
        ensureMethodPoliciesIsMutable();
        this.methodPolicies_.add(i, methodPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMethodPolicies(Iterable<? extends MethodPolicy> iterable) {
        ensureMethodPoliciesIsMutable();
        AbstractMessageLite.addAll(iterable, this.methodPolicies_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethodPolicies() {
        this.methodPolicies_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMethodPolicies(int i) {
        ensureMethodPoliciesIsMutable();
        this.methodPolicies_.remove(i);
    }

    public static Control parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Control parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Control parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Control parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Control parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Control parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Control parseFrom(InputStream inputStream) throws IOException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Control parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Control parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Control) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Control parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Control) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Control parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Control parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Control) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Control control) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(control);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Control, Builder> implements ControlOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Control.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.ControlOrBuilder
        public String getEnvironment() {
            return ((Control) this.instance).getEnvironment();
        }

        @Override // com.google.api.ControlOrBuilder
        public ByteString getEnvironmentBytes() {
            return ((Control) this.instance).getEnvironmentBytes();
        }

        public Builder setEnvironment(String str) {
            copyOnWrite();
            ((Control) this.instance).setEnvironment(str);
            return this;
        }

        public Builder clearEnvironment() {
            copyOnWrite();
            ((Control) this.instance).clearEnvironment();
            return this;
        }

        public Builder setEnvironmentBytes(ByteString byteString) {
            copyOnWrite();
            ((Control) this.instance).setEnvironmentBytes(byteString);
            return this;
        }

        @Override // com.google.api.ControlOrBuilder
        public List<MethodPolicy> getMethodPoliciesList() {
            return Collections.unmodifiableList(((Control) this.instance).getMethodPoliciesList());
        }

        @Override // com.google.api.ControlOrBuilder
        public int getMethodPoliciesCount() {
            return ((Control) this.instance).getMethodPoliciesCount();
        }

        @Override // com.google.api.ControlOrBuilder
        public MethodPolicy getMethodPolicies(int i) {
            return ((Control) this.instance).getMethodPolicies(i);
        }

        public Builder setMethodPolicies(int i, MethodPolicy methodPolicy) {
            copyOnWrite();
            ((Control) this.instance).setMethodPolicies(i, methodPolicy);
            return this;
        }

        public Builder setMethodPolicies(int i, MethodPolicy.Builder builder) {
            copyOnWrite();
            ((Control) this.instance).setMethodPolicies(i, builder.build());
            return this;
        }

        public Builder addMethodPolicies(MethodPolicy methodPolicy) {
            copyOnWrite();
            ((Control) this.instance).addMethodPolicies(methodPolicy);
            return this;
        }

        public Builder addMethodPolicies(int i, MethodPolicy methodPolicy) {
            copyOnWrite();
            ((Control) this.instance).addMethodPolicies(i, methodPolicy);
            return this;
        }

        public Builder addMethodPolicies(MethodPolicy.Builder builder) {
            copyOnWrite();
            ((Control) this.instance).addMethodPolicies(builder.build());
            return this;
        }

        public Builder addMethodPolicies(int i, MethodPolicy.Builder builder) {
            copyOnWrite();
            ((Control) this.instance).addMethodPolicies(i, builder.build());
            return this;
        }

        public Builder addAllMethodPolicies(Iterable<? extends MethodPolicy> iterable) {
            copyOnWrite();
            ((Control) this.instance).addAllMethodPolicies(iterable);
            return this;
        }

        public Builder clearMethodPolicies() {
            copyOnWrite();
            ((Control) this.instance).clearMethodPolicies();
            return this;
        }

        public Builder removeMethodPolicies(int i) {
            copyOnWrite();
            ((Control) this.instance).removeMethodPolicies(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.Control$1, reason: invalid class name */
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
                return new Control();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0004\u0002\u0000\u0001\u0000\u0001Ȉ\u0004\u001b", new Object[]{"environment_", "methodPolicies_", MethodPolicy.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Control> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Control.class) {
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
        Control control = new Control();
        DEFAULT_INSTANCE = control;
        GeneratedMessageLite.registerDefaultInstance(Control.class, control);
    }

    public static Control getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Control> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
