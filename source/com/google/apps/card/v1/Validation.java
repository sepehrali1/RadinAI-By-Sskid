package com.google.apps.card.v1;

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

/* JADX INFO: loaded from: classes5.dex */
public final class Validation extends GeneratedMessageLite<Validation, Builder> implements ValidationOrBuilder {
    public static final int CHARACTER_LIMIT_FIELD_NUMBER = 1;
    private static final Validation DEFAULT_INSTANCE;
    public static final int INPUT_TYPE_FIELD_NUMBER = 2;
    private static volatile Parser<Validation> PARSER;
    private int characterLimit_;
    private int inputType_;

    private Validation() {
    }

    public enum InputType implements Internal.EnumLite {
        INPUT_TYPE_UNSPECIFIED(0),
        TEXT(1),
        INTEGER(2),
        FLOAT(3),
        EMAIL(4),
        EMOJI_PICKER(5),
        UNRECOGNIZED(-1);

        public static final int EMAIL_VALUE = 4;
        public static final int EMOJI_PICKER_VALUE = 5;
        public static final int FLOAT_VALUE = 3;
        public static final int INPUT_TYPE_UNSPECIFIED_VALUE = 0;
        public static final int INTEGER_VALUE = 2;
        public static final int TEXT_VALUE = 1;
        private static final Internal.EnumLiteMap<InputType> internalValueMap = new Internal.EnumLiteMap<InputType>() { // from class: com.google.apps.card.v1.Validation.InputType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public InputType findValueByNumber(int i) {
                return InputType.forNumber(i);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                return Internal.throwCannotGetNumberOfUnrecognized();
            }
            return this.value;
        }

        @Deprecated
        public static InputType valueOf(int i) {
            return forNumber(i);
        }

        public static InputType forNumber(int i) {
            if (i == 0) {
                return INPUT_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return TEXT;
            }
            if (i == 2) {
                return INTEGER;
            }
            if (i == 3) {
                return FLOAT;
            }
            if (i == 4) {
                return EMAIL;
            }
            if (i != 5) {
                return null;
            }
            return EMOJI_PICKER;
        }

        public static Internal.EnumLiteMap<InputType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return InputTypeVerifier.INSTANCE;
        }

        private static final class InputTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new InputTypeVerifier();

            private InputTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return InputType.forNumber(i) != null;
            }
        }

        InputType(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.ValidationOrBuilder
    public int getCharacterLimit() {
        return this.characterLimit_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCharacterLimit(int i) {
        this.characterLimit_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCharacterLimit() {
        this.characterLimit_ = 0;
    }

    @Override // com.google.apps.card.v1.ValidationOrBuilder
    public int getInputTypeValue() {
        return this.inputType_;
    }

    @Override // com.google.apps.card.v1.ValidationOrBuilder
    public InputType getInputType() {
        InputType inputTypeForNumber = InputType.forNumber(this.inputType_);
        return inputTypeForNumber == null ? InputType.UNRECOGNIZED : inputTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInputTypeValue(int i) {
        this.inputType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInputType(InputType inputType) {
        this.inputType_ = inputType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInputType() {
        this.inputType_ = 0;
    }

    public static Validation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Validation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Validation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Validation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Validation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Validation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Validation parseFrom(InputStream inputStream) throws IOException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Validation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Validation parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Validation) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Validation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Validation) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Validation parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Validation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Validation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Validation validation) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(validation);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Validation, Builder> implements ValidationOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Validation.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ValidationOrBuilder
        public int getCharacterLimit() {
            return ((Validation) this.instance).getCharacterLimit();
        }

        public Builder setCharacterLimit(int i) {
            copyOnWrite();
            ((Validation) this.instance).setCharacterLimit(i);
            return this;
        }

        public Builder clearCharacterLimit() {
            copyOnWrite();
            ((Validation) this.instance).clearCharacterLimit();
            return this;
        }

        @Override // com.google.apps.card.v1.ValidationOrBuilder
        public int getInputTypeValue() {
            return ((Validation) this.instance).getInputTypeValue();
        }

        public Builder setInputTypeValue(int i) {
            copyOnWrite();
            ((Validation) this.instance).setInputTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ValidationOrBuilder
        public InputType getInputType() {
            return ((Validation) this.instance).getInputType();
        }

        public Builder setInputType(InputType inputType) {
            copyOnWrite();
            ((Validation) this.instance).setInputType(inputType);
            return this;
        }

        public Builder clearInputType() {
            copyOnWrite();
            ((Validation) this.instance).clearInputType();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Validation$1, reason: invalid class name */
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
                return new Validation();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\f", new Object[]{"characterLimit_", "inputType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Validation> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Validation.class) {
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
        Validation validation = new Validation();
        DEFAULT_INSTANCE = validation;
        GeneratedMessageLite.registerDefaultInstance(Validation.class, validation);
    }

    public static Validation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Validation> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
