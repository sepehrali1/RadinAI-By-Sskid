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
public final class SelectiveGapicGeneration extends GeneratedMessageLite<SelectiveGapicGeneration, Builder> implements SelectiveGapicGenerationOrBuilder {
    private static final SelectiveGapicGeneration DEFAULT_INSTANCE;
    public static final int GENERATE_OMITTED_AS_INTERNAL_FIELD_NUMBER = 2;
    public static final int METHODS_FIELD_NUMBER = 1;
    private static volatile Parser<SelectiveGapicGeneration> PARSER;
    private boolean generateOmittedAsInternal_;
    private Internal.ProtobufList<String> methods_ = emptyProtobufList();

    private SelectiveGapicGeneration() {
    }

    @Override // com.google.api.SelectiveGapicGenerationOrBuilder
    public List<String> getMethodsList() {
        return this.methods_;
    }

    @Override // com.google.api.SelectiveGapicGenerationOrBuilder
    public int getMethodsCount() {
        return this.methods_.size();
    }

    @Override // com.google.api.SelectiveGapicGenerationOrBuilder
    public String getMethods(int i) {
        return this.methods_.get(i);
    }

    @Override // com.google.api.SelectiveGapicGenerationOrBuilder
    public ByteString getMethodsBytes(int i) {
        return ByteString.copyFromUtf8(this.methods_.get(i));
    }

    private void ensureMethodsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.methods_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.methods_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethods(int i, String str) {
        Objects.requireNonNull(str);
        ensureMethodsIsMutable();
        this.methods_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethods(String str) {
        Objects.requireNonNull(str);
        ensureMethodsIsMutable();
        this.methods_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMethods(Iterable<String> iterable) {
        ensureMethodsIsMutable();
        AbstractMessageLite.addAll(iterable, this.methods_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethods() {
        this.methods_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethodsBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureMethodsIsMutable();
        this.methods_.add(byteString.toStringUtf8());
    }

    @Override // com.google.api.SelectiveGapicGenerationOrBuilder
    public boolean getGenerateOmittedAsInternal() {
        return this.generateOmittedAsInternal_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGenerateOmittedAsInternal(boolean z) {
        this.generateOmittedAsInternal_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGenerateOmittedAsInternal() {
        this.generateOmittedAsInternal_ = false;
    }

    public static SelectiveGapicGeneration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static SelectiveGapicGeneration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static SelectiveGapicGeneration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SelectiveGapicGeneration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static SelectiveGapicGeneration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SelectiveGapicGeneration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static SelectiveGapicGeneration parseFrom(InputStream inputStream) throws IOException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SelectiveGapicGeneration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SelectiveGapicGeneration parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SelectiveGapicGeneration) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SelectiveGapicGeneration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SelectiveGapicGeneration) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static SelectiveGapicGeneration parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static SelectiveGapicGeneration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SelectiveGapicGeneration) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(SelectiveGapicGeneration selectiveGapicGeneration) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(selectiveGapicGeneration);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<SelectiveGapicGeneration, Builder> implements SelectiveGapicGenerationOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(SelectiveGapicGeneration.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.SelectiveGapicGenerationOrBuilder
        public List<String> getMethodsList() {
            return Collections.unmodifiableList(((SelectiveGapicGeneration) this.instance).getMethodsList());
        }

        @Override // com.google.api.SelectiveGapicGenerationOrBuilder
        public int getMethodsCount() {
            return ((SelectiveGapicGeneration) this.instance).getMethodsCount();
        }

        @Override // com.google.api.SelectiveGapicGenerationOrBuilder
        public String getMethods(int i) {
            return ((SelectiveGapicGeneration) this.instance).getMethods(i);
        }

        @Override // com.google.api.SelectiveGapicGenerationOrBuilder
        public ByteString getMethodsBytes(int i) {
            return ((SelectiveGapicGeneration) this.instance).getMethodsBytes(i);
        }

        public Builder setMethods(int i, String str) {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).setMethods(i, str);
            return this;
        }

        public Builder addMethods(String str) {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).addMethods(str);
            return this;
        }

        public Builder addAllMethods(Iterable<String> iterable) {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).addAllMethods(iterable);
            return this;
        }

        public Builder clearMethods() {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).clearMethods();
            return this;
        }

        public Builder addMethodsBytes(ByteString byteString) {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).addMethodsBytes(byteString);
            return this;
        }

        @Override // com.google.api.SelectiveGapicGenerationOrBuilder
        public boolean getGenerateOmittedAsInternal() {
            return ((SelectiveGapicGeneration) this.instance).getGenerateOmittedAsInternal();
        }

        public Builder setGenerateOmittedAsInternal(boolean z) {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).setGenerateOmittedAsInternal(z);
            return this;
        }

        public Builder clearGenerateOmittedAsInternal() {
            copyOnWrite();
            ((SelectiveGapicGeneration) this.instance).clearGenerateOmittedAsInternal();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.SelectiveGapicGeneration$1, reason: invalid class name */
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
                return new SelectiveGapicGeneration();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ț\u0002\u0007", new Object[]{"methods_", "generateOmittedAsInternal_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SelectiveGapicGeneration> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (SelectiveGapicGeneration.class) {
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
        SelectiveGapicGeneration selectiveGapicGeneration = new SelectiveGapicGeneration();
        DEFAULT_INSTANCE = selectiveGapicGeneration;
        GeneratedMessageLite.registerDefaultInstance(SelectiveGapicGeneration.class, selectiveGapicGeneration);
    }

    public static SelectiveGapicGeneration getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<SelectiveGapicGeneration> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
