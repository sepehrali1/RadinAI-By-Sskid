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
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class TextInput extends GeneratedMessageLite<TextInput, Builder> implements TextInputOrBuilder {
    public static final int AUTO_COMPLETE_ACTION_FIELD_NUMBER = 8;
    private static final TextInput DEFAULT_INSTANCE;
    public static final int HINT_TEXT_FIELD_NUMBER = 3;
    public static final int INITIAL_SUGGESTIONS_FIELD_NUMBER = 7;
    public static final int LABEL_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ON_CHANGE_ACTION_FIELD_NUMBER = 6;
    private static volatile Parser<TextInput> PARSER = null;
    public static final int PLACEHOLDER_TEXT_FIELD_NUMBER = 12;
    public static final int TYPE_FIELD_NUMBER = 5;
    public static final int VALIDATION_FIELD_NUMBER = 11;
    public static final int VALUE_FIELD_NUMBER = 4;
    private Action autoCompleteAction_;
    private int bitField0_;
    private Suggestions initialSuggestions_;
    private Action onChangeAction_;
    private int type_;
    private Validation validation_;
    private String name_ = "";
    private String label_ = "";
    private String hintText_ = "";
    private String value_ = "";
    private String placeholderText_ = "";

    private TextInput() {
    }

    public enum Type implements Internal.EnumLite {
        SINGLE_LINE(0),
        MULTIPLE_LINE(1),
        UNRECOGNIZED(-1);

        public static final int MULTIPLE_LINE_VALUE = 1;
        public static final int SINGLE_LINE_VALUE = 0;
        private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.google.apps.card.v1.TextInput.Type.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Type findValueByNumber(int i) {
                return Type.forNumber(i);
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
        public static Type valueOf(int i) {
            return forNumber(i);
        }

        public static Type forNumber(int i) {
            if (i == 0) {
                return SINGLE_LINE;
            }
            if (i != 1) {
                return null;
            }
            return MULTIPLE_LINE;
        }

        public static Internal.EnumLiteMap<Type> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return TypeVerifier.INSTANCE;
        }

        private static final class TypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new TypeVerifier();

            private TypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return Type.forNumber(i) != null;
            }
        }

        Type(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        Objects.requireNonNull(str);
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public String getLabel() {
        return this.label_;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public ByteString getLabelBytes() {
        return ByteString.copyFromUtf8(this.label_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabel(String str) {
        Objects.requireNonNull(str);
        this.label_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLabel() {
        this.label_ = getDefaultInstance().getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabelBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.label_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public String getHintText() {
        return this.hintText_;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public ByteString getHintTextBytes() {
        return ByteString.copyFromUtf8(this.hintText_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintText(String str) {
        Objects.requireNonNull(str);
        this.hintText_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHintText() {
        this.hintText_ = getDefaultInstance().getHintText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHintTextBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.hintText_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public String getValue() {
        return this.value_;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public ByteString getValueBytes() {
        return ByteString.copyFromUtf8(this.value_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String str) {
        Objects.requireNonNull(str);
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.value_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public Type getType() {
        Type typeForNumber = Type.forNumber(this.type_);
        return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(Type type) {
        this.type_ = type.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public boolean hasOnChangeAction() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public Action getOnChangeAction() {
        Action action = this.onChangeAction_;
        return action == null ? Action.getDefaultInstance() : action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnChangeAction(Action action) {
        Objects.requireNonNull(action);
        this.onChangeAction_ = action;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOnChangeAction(Action action) {
        Objects.requireNonNull(action);
        Action action2 = this.onChangeAction_;
        if (action2 != null && action2 != Action.getDefaultInstance()) {
            this.onChangeAction_ = Action.newBuilder(this.onChangeAction_).mergeFrom(action).buildPartial();
        } else {
            this.onChangeAction_ = action;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnChangeAction() {
        this.onChangeAction_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public boolean hasInitialSuggestions() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public Suggestions getInitialSuggestions() {
        Suggestions suggestions = this.initialSuggestions_;
        return suggestions == null ? Suggestions.getDefaultInstance() : suggestions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInitialSuggestions(Suggestions suggestions) {
        Objects.requireNonNull(suggestions);
        this.initialSuggestions_ = suggestions;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeInitialSuggestions(Suggestions suggestions) {
        Objects.requireNonNull(suggestions);
        Suggestions suggestions2 = this.initialSuggestions_;
        if (suggestions2 != null && suggestions2 != Suggestions.getDefaultInstance()) {
            this.initialSuggestions_ = Suggestions.newBuilder(this.initialSuggestions_).mergeFrom(suggestions).buildPartial();
        } else {
            this.initialSuggestions_ = suggestions;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInitialSuggestions() {
        this.initialSuggestions_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public boolean hasAutoCompleteAction() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public Action getAutoCompleteAction() {
        Action action = this.autoCompleteAction_;
        return action == null ? Action.getDefaultInstance() : action;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoCompleteAction(Action action) {
        Objects.requireNonNull(action);
        this.autoCompleteAction_ = action;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAutoCompleteAction(Action action) {
        Objects.requireNonNull(action);
        Action action2 = this.autoCompleteAction_;
        if (action2 != null && action2 != Action.getDefaultInstance()) {
            this.autoCompleteAction_ = Action.newBuilder(this.autoCompleteAction_).mergeFrom(action).buildPartial();
        } else {
            this.autoCompleteAction_ = action;
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAutoCompleteAction() {
        this.autoCompleteAction_ = null;
        this.bitField0_ &= -5;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public boolean hasValidation() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public Validation getValidation() {
        Validation validation = this.validation_;
        return validation == null ? Validation.getDefaultInstance() : validation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValidation(Validation validation) {
        Objects.requireNonNull(validation);
        this.validation_ = validation;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeValidation(Validation validation) {
        Objects.requireNonNull(validation);
        Validation validation2 = this.validation_;
        if (validation2 != null && validation2 != Validation.getDefaultInstance()) {
            this.validation_ = Validation.newBuilder(this.validation_).mergeFrom(validation).buildPartial();
        } else {
            this.validation_ = validation;
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValidation() {
        this.validation_ = null;
        this.bitField0_ &= -9;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public String getPlaceholderText() {
        return this.placeholderText_;
    }

    @Override // com.google.apps.card.v1.TextInputOrBuilder
    public ByteString getPlaceholderTextBytes() {
        return ByteString.copyFromUtf8(this.placeholderText_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaceholderText(String str) {
        Objects.requireNonNull(str);
        this.placeholderText_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPlaceholderText() {
        this.placeholderText_ = getDefaultInstance().getPlaceholderText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaceholderTextBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.placeholderText_ = byteString.toStringUtf8();
    }

    public static TextInput parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static TextInput parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TextInput parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TextInput parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TextInput parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TextInput parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TextInput parseFrom(InputStream inputStream) throws IOException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TextInput parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TextInput parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TextInput) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TextInput parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TextInput) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TextInput parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TextInput parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TextInput) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(TextInput textInput) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(textInput);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<TextInput, Builder> implements TextInputOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(TextInput.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public String getName() {
            return ((TextInput) this.instance).getName();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public ByteString getNameBytes() {
            return ((TextInput) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((TextInput) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((TextInput) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((TextInput) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public String getLabel() {
            return ((TextInput) this.instance).getLabel();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public ByteString getLabelBytes() {
            return ((TextInput) this.instance).getLabelBytes();
        }

        public Builder setLabel(String str) {
            copyOnWrite();
            ((TextInput) this.instance).setLabel(str);
            return this;
        }

        public Builder clearLabel() {
            copyOnWrite();
            ((TextInput) this.instance).clearLabel();
            return this;
        }

        public Builder setLabelBytes(ByteString byteString) {
            copyOnWrite();
            ((TextInput) this.instance).setLabelBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public String getHintText() {
            return ((TextInput) this.instance).getHintText();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public ByteString getHintTextBytes() {
            return ((TextInput) this.instance).getHintTextBytes();
        }

        public Builder setHintText(String str) {
            copyOnWrite();
            ((TextInput) this.instance).setHintText(str);
            return this;
        }

        public Builder clearHintText() {
            copyOnWrite();
            ((TextInput) this.instance).clearHintText();
            return this;
        }

        public Builder setHintTextBytes(ByteString byteString) {
            copyOnWrite();
            ((TextInput) this.instance).setHintTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public String getValue() {
            return ((TextInput) this.instance).getValue();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public ByteString getValueBytes() {
            return ((TextInput) this.instance).getValueBytes();
        }

        public Builder setValue(String str) {
            copyOnWrite();
            ((TextInput) this.instance).setValue(str);
            return this;
        }

        public Builder clearValue() {
            copyOnWrite();
            ((TextInput) this.instance).clearValue();
            return this;
        }

        public Builder setValueBytes(ByteString byteString) {
            copyOnWrite();
            ((TextInput) this.instance).setValueBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public int getTypeValue() {
            return ((TextInput) this.instance).getTypeValue();
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((TextInput) this.instance).setTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public Type getType() {
            return ((TextInput) this.instance).getType();
        }

        public Builder setType(Type type) {
            copyOnWrite();
            ((TextInput) this.instance).setType(type);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((TextInput) this.instance).clearType();
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public boolean hasOnChangeAction() {
            return ((TextInput) this.instance).hasOnChangeAction();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public Action getOnChangeAction() {
            return ((TextInput) this.instance).getOnChangeAction();
        }

        public Builder setOnChangeAction(Action action) {
            copyOnWrite();
            ((TextInput) this.instance).setOnChangeAction(action);
            return this;
        }

        public Builder setOnChangeAction(Action.Builder builder) {
            copyOnWrite();
            ((TextInput) this.instance).setOnChangeAction(builder.build());
            return this;
        }

        public Builder mergeOnChangeAction(Action action) {
            copyOnWrite();
            ((TextInput) this.instance).mergeOnChangeAction(action);
            return this;
        }

        public Builder clearOnChangeAction() {
            copyOnWrite();
            ((TextInput) this.instance).clearOnChangeAction();
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public boolean hasInitialSuggestions() {
            return ((TextInput) this.instance).hasInitialSuggestions();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public Suggestions getInitialSuggestions() {
            return ((TextInput) this.instance).getInitialSuggestions();
        }

        public Builder setInitialSuggestions(Suggestions suggestions) {
            copyOnWrite();
            ((TextInput) this.instance).setInitialSuggestions(suggestions);
            return this;
        }

        public Builder setInitialSuggestions(Suggestions.Builder builder) {
            copyOnWrite();
            ((TextInput) this.instance).setInitialSuggestions(builder.build());
            return this;
        }

        public Builder mergeInitialSuggestions(Suggestions suggestions) {
            copyOnWrite();
            ((TextInput) this.instance).mergeInitialSuggestions(suggestions);
            return this;
        }

        public Builder clearInitialSuggestions() {
            copyOnWrite();
            ((TextInput) this.instance).clearInitialSuggestions();
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public boolean hasAutoCompleteAction() {
            return ((TextInput) this.instance).hasAutoCompleteAction();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public Action getAutoCompleteAction() {
            return ((TextInput) this.instance).getAutoCompleteAction();
        }

        public Builder setAutoCompleteAction(Action action) {
            copyOnWrite();
            ((TextInput) this.instance).setAutoCompleteAction(action);
            return this;
        }

        public Builder setAutoCompleteAction(Action.Builder builder) {
            copyOnWrite();
            ((TextInput) this.instance).setAutoCompleteAction(builder.build());
            return this;
        }

        public Builder mergeAutoCompleteAction(Action action) {
            copyOnWrite();
            ((TextInput) this.instance).mergeAutoCompleteAction(action);
            return this;
        }

        public Builder clearAutoCompleteAction() {
            copyOnWrite();
            ((TextInput) this.instance).clearAutoCompleteAction();
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public boolean hasValidation() {
            return ((TextInput) this.instance).hasValidation();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public Validation getValidation() {
            return ((TextInput) this.instance).getValidation();
        }

        public Builder setValidation(Validation validation) {
            copyOnWrite();
            ((TextInput) this.instance).setValidation(validation);
            return this;
        }

        public Builder setValidation(Validation.Builder builder) {
            copyOnWrite();
            ((TextInput) this.instance).setValidation(builder.build());
            return this;
        }

        public Builder mergeValidation(Validation validation) {
            copyOnWrite();
            ((TextInput) this.instance).mergeValidation(validation);
            return this;
        }

        public Builder clearValidation() {
            copyOnWrite();
            ((TextInput) this.instance).clearValidation();
            return this;
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public String getPlaceholderText() {
            return ((TextInput) this.instance).getPlaceholderText();
        }

        @Override // com.google.apps.card.v1.TextInputOrBuilder
        public ByteString getPlaceholderTextBytes() {
            return ((TextInput) this.instance).getPlaceholderTextBytes();
        }

        public Builder setPlaceholderText(String str) {
            copyOnWrite();
            ((TextInput) this.instance).setPlaceholderText(str);
            return this;
        }

        public Builder clearPlaceholderText() {
            copyOnWrite();
            ((TextInput) this.instance).clearPlaceholderText();
            return this;
        }

        public Builder setPlaceholderTextBytes(ByteString byteString) {
            copyOnWrite();
            ((TextInput) this.instance).setPlaceholderTextBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.TextInput$1, reason: invalid class name */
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
                return new TextInput();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\f\n\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\f\u0006ဉ\u0000\u0007ဉ\u0001\bဉ\u0002\u000bဉ\u0003\fȈ", new Object[]{"bitField0_", "name_", "label_", "hintText_", "value_", "type_", "onChangeAction_", "initialSuggestions_", "autoCompleteAction_", "validation_", "placeholderText_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TextInput> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TextInput.class) {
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
        TextInput textInput = new TextInput();
        DEFAULT_INSTANCE = textInput;
        GeneratedMessageLite.registerDefaultInstance(TextInput.class, textInput);
    }

    public static TextInput getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<TextInput> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
