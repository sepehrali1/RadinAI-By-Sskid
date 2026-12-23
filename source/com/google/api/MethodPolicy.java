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
public final class MethodPolicy extends GeneratedMessageLite<MethodPolicy, Builder> implements MethodPolicyOrBuilder {
    private static final MethodPolicy DEFAULT_INSTANCE;
    private static volatile Parser<MethodPolicy> PARSER = null;
    public static final int REQUEST_POLICIES_FIELD_NUMBER = 2;
    public static final int SELECTOR_FIELD_NUMBER = 9;
    private String selector_ = "";
    private Internal.ProtobufList<FieldPolicy> requestPolicies_ = emptyProtobufList();

    private MethodPolicy() {
    }

    @Override // com.google.api.MethodPolicyOrBuilder
    public String getSelector() {
        return this.selector_;
    }

    @Override // com.google.api.MethodPolicyOrBuilder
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

    @Override // com.google.api.MethodPolicyOrBuilder
    public List<FieldPolicy> getRequestPoliciesList() {
        return this.requestPolicies_;
    }

    public List<? extends FieldPolicyOrBuilder> getRequestPoliciesOrBuilderList() {
        return this.requestPolicies_;
    }

    @Override // com.google.api.MethodPolicyOrBuilder
    public int getRequestPoliciesCount() {
        return this.requestPolicies_.size();
    }

    @Override // com.google.api.MethodPolicyOrBuilder
    public FieldPolicy getRequestPolicies(int i) {
        return this.requestPolicies_.get(i);
    }

    public FieldPolicyOrBuilder getRequestPoliciesOrBuilder(int i) {
        return this.requestPolicies_.get(i);
    }

    private void ensureRequestPoliciesIsMutable() {
        Internal.ProtobufList<FieldPolicy> protobufList = this.requestPolicies_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.requestPolicies_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestPolicies(int i, FieldPolicy fieldPolicy) {
        Objects.requireNonNull(fieldPolicy);
        ensureRequestPoliciesIsMutable();
        this.requestPolicies_.set(i, fieldPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequestPolicies(FieldPolicy fieldPolicy) {
        Objects.requireNonNull(fieldPolicy);
        ensureRequestPoliciesIsMutable();
        this.requestPolicies_.add(fieldPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequestPolicies(int i, FieldPolicy fieldPolicy) {
        Objects.requireNonNull(fieldPolicy);
        ensureRequestPoliciesIsMutable();
        this.requestPolicies_.add(i, fieldPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRequestPolicies(Iterable<? extends FieldPolicy> iterable) {
        ensureRequestPoliciesIsMutable();
        AbstractMessageLite.addAll(iterable, this.requestPolicies_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestPolicies() {
        this.requestPolicies_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequestPolicies(int i) {
        ensureRequestPoliciesIsMutable();
        this.requestPolicies_.remove(i);
    }

    public static MethodPolicy parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static MethodPolicy parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static MethodPolicy parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static MethodPolicy parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static MethodPolicy parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static MethodPolicy parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static MethodPolicy parseFrom(InputStream inputStream) throws IOException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MethodPolicy parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MethodPolicy parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MethodPolicy) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static MethodPolicy parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MethodPolicy) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static MethodPolicy parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static MethodPolicy parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (MethodPolicy) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(MethodPolicy methodPolicy) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(methodPolicy);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<MethodPolicy, Builder> implements MethodPolicyOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(MethodPolicy.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.MethodPolicyOrBuilder
        public String getSelector() {
            return ((MethodPolicy) this.instance).getSelector();
        }

        @Override // com.google.api.MethodPolicyOrBuilder
        public ByteString getSelectorBytes() {
            return ((MethodPolicy) this.instance).getSelectorBytes();
        }

        public Builder setSelector(String str) {
            copyOnWrite();
            ((MethodPolicy) this.instance).setSelector(str);
            return this;
        }

        public Builder clearSelector() {
            copyOnWrite();
            ((MethodPolicy) this.instance).clearSelector();
            return this;
        }

        public Builder setSelectorBytes(ByteString byteString) {
            copyOnWrite();
            ((MethodPolicy) this.instance).setSelectorBytes(byteString);
            return this;
        }

        @Override // com.google.api.MethodPolicyOrBuilder
        public List<FieldPolicy> getRequestPoliciesList() {
            return Collections.unmodifiableList(((MethodPolicy) this.instance).getRequestPoliciesList());
        }

        @Override // com.google.api.MethodPolicyOrBuilder
        public int getRequestPoliciesCount() {
            return ((MethodPolicy) this.instance).getRequestPoliciesCount();
        }

        @Override // com.google.api.MethodPolicyOrBuilder
        public FieldPolicy getRequestPolicies(int i) {
            return ((MethodPolicy) this.instance).getRequestPolicies(i);
        }

        public Builder setRequestPolicies(int i, FieldPolicy fieldPolicy) {
            copyOnWrite();
            ((MethodPolicy) this.instance).setRequestPolicies(i, fieldPolicy);
            return this;
        }

        public Builder setRequestPolicies(int i, FieldPolicy.Builder builder) {
            copyOnWrite();
            ((MethodPolicy) this.instance).setRequestPolicies(i, builder.build());
            return this;
        }

        public Builder addRequestPolicies(FieldPolicy fieldPolicy) {
            copyOnWrite();
            ((MethodPolicy) this.instance).addRequestPolicies(fieldPolicy);
            return this;
        }

        public Builder addRequestPolicies(int i, FieldPolicy fieldPolicy) {
            copyOnWrite();
            ((MethodPolicy) this.instance).addRequestPolicies(i, fieldPolicy);
            return this;
        }

        public Builder addRequestPolicies(FieldPolicy.Builder builder) {
            copyOnWrite();
            ((MethodPolicy) this.instance).addRequestPolicies(builder.build());
            return this;
        }

        public Builder addRequestPolicies(int i, FieldPolicy.Builder builder) {
            copyOnWrite();
            ((MethodPolicy) this.instance).addRequestPolicies(i, builder.build());
            return this;
        }

        public Builder addAllRequestPolicies(Iterable<? extends FieldPolicy> iterable) {
            copyOnWrite();
            ((MethodPolicy) this.instance).addAllRequestPolicies(iterable);
            return this;
        }

        public Builder clearRequestPolicies() {
            copyOnWrite();
            ((MethodPolicy) this.instance).clearRequestPolicies();
            return this;
        }

        public Builder removeRequestPolicies(int i) {
            copyOnWrite();
            ((MethodPolicy) this.instance).removeRequestPolicies(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.MethodPolicy$1, reason: invalid class name */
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
                return new MethodPolicy();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\t\u0002\u0000\u0001\u0000\u0002\u001b\tȈ", new Object[]{"requestPolicies_", FieldPolicy.class, "selector_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<MethodPolicy> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MethodPolicy.class) {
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
        MethodPolicy methodPolicy = new MethodPolicy();
        DEFAULT_INSTANCE = methodPolicy;
        GeneratedMessageLite.registerDefaultInstance(MethodPolicy.class, methodPolicy);
    }

    public static MethodPolicy getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<MethodPolicy> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
