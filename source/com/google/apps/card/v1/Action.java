package com.google.apps.card.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class Action extends GeneratedMessageLite<Action, Builder> implements ActionOrBuilder {
    public static final int ALL_WIDGETS_ARE_REQUIRED_FIELD_NUMBER = 7;
    private static final Action DEFAULT_INSTANCE;
    public static final int FUNCTION_FIELD_NUMBER = 1;
    public static final int INTERACTION_FIELD_NUMBER = 5;
    public static final int LOAD_INDICATOR_FIELD_NUMBER = 3;
    public static final int PARAMETERS_FIELD_NUMBER = 2;
    private static volatile Parser<Action> PARSER = null;
    public static final int PERSIST_VALUES_FIELD_NUMBER = 4;
    public static final int REQUIRED_WIDGETS_FIELD_NUMBER = 6;
    private boolean allWidgetsAreRequired_;
    private int interaction_;
    private int loadIndicator_;
    private boolean persistValues_;
    private String function_ = "";
    private Internal.ProtobufList<ActionParameter> parameters_ = emptyProtobufList();
    private Internal.ProtobufList<String> requiredWidgets_ = emptyProtobufList();

    public interface ActionParameterOrBuilder extends MessageLiteOrBuilder {
        String getKey();

        ByteString getKeyBytes();

        String getValue();

        ByteString getValueBytes();
    }

    private Action() {
    }

    public enum LoadIndicator implements Internal.EnumLite {
        SPINNER(0),
        NONE(1),
        UNRECOGNIZED(-1);

        public static final int NONE_VALUE = 1;
        public static final int SPINNER_VALUE = 0;
        private static final Internal.EnumLiteMap<LoadIndicator> internalValueMap = new Internal.EnumLiteMap<LoadIndicator>() { // from class: com.google.apps.card.v1.Action.LoadIndicator.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public LoadIndicator findValueByNumber(int i) {
                return LoadIndicator.forNumber(i);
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
        public static LoadIndicator valueOf(int i) {
            return forNumber(i);
        }

        public static LoadIndicator forNumber(int i) {
            if (i == 0) {
                return SPINNER;
            }
            if (i != 1) {
                return null;
            }
            return NONE;
        }

        public static Internal.EnumLiteMap<LoadIndicator> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return LoadIndicatorVerifier.INSTANCE;
        }

        private static final class LoadIndicatorVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new LoadIndicatorVerifier();

            private LoadIndicatorVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return LoadIndicator.forNumber(i) != null;
            }
        }

        LoadIndicator(int i) {
            this.value = i;
        }
    }

    public enum Interaction implements Internal.EnumLite {
        INTERACTION_UNSPECIFIED(0),
        OPEN_DIALOG(1),
        UNRECOGNIZED(-1);

        public static final int INTERACTION_UNSPECIFIED_VALUE = 0;
        public static final int OPEN_DIALOG_VALUE = 1;
        private static final Internal.EnumLiteMap<Interaction> internalValueMap = new Internal.EnumLiteMap<Interaction>() { // from class: com.google.apps.card.v1.Action.Interaction.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Interaction findValueByNumber(int i) {
                return Interaction.forNumber(i);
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
        public static Interaction valueOf(int i) {
            return forNumber(i);
        }

        public static Interaction forNumber(int i) {
            if (i == 0) {
                return INTERACTION_UNSPECIFIED;
            }
            if (i != 1) {
                return null;
            }
            return OPEN_DIALOG;
        }

        public static Internal.EnumLiteMap<Interaction> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return InteractionVerifier.INSTANCE;
        }

        private static final class InteractionVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new InteractionVerifier();

            private InteractionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return Interaction.forNumber(i) != null;
            }
        }

        Interaction(int i) {
            this.value = i;
        }
    }

    public static final class ActionParameter extends GeneratedMessageLite<ActionParameter, Builder> implements ActionParameterOrBuilder {
        private static final ActionParameter DEFAULT_INSTANCE;
        public static final int KEY_FIELD_NUMBER = 1;
        private static volatile Parser<ActionParameter> PARSER = null;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String key_ = "";
        private String value_ = "";

        private ActionParameter() {
        }

        @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
        public String getKey() {
            return this.key_;
        }

        @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
        public ByteString getKeyBytes() {
            return ByteString.copyFromUtf8(this.key_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKey(String str) {
            Objects.requireNonNull(str);
            this.key_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearKey() {
            this.key_ = getDefaultInstance().getKey();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setKeyBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.key_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
        public String getValue() {
            return this.value_;
        }

        @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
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

        public static ActionParameter parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ActionParameter parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ActionParameter parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ActionParameter parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ActionParameter parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ActionParameter parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ActionParameter parseFrom(InputStream inputStream) throws IOException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ActionParameter parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ActionParameter parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ActionParameter) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ActionParameter parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ActionParameter) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ActionParameter parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ActionParameter parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ActionParameter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ActionParameter actionParameter) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(actionParameter);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ActionParameter, Builder> implements ActionParameterOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ActionParameter.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
            public String getKey() {
                return ((ActionParameter) this.instance).getKey();
            }

            @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
            public ByteString getKeyBytes() {
                return ((ActionParameter) this.instance).getKeyBytes();
            }

            public Builder setKey(String str) {
                copyOnWrite();
                ((ActionParameter) this.instance).setKey(str);
                return this;
            }

            public Builder clearKey() {
                copyOnWrite();
                ((ActionParameter) this.instance).clearKey();
                return this;
            }

            public Builder setKeyBytes(ByteString byteString) {
                copyOnWrite();
                ((ActionParameter) this.instance).setKeyBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
            public String getValue() {
                return ((ActionParameter) this.instance).getValue();
            }

            @Override // com.google.apps.card.v1.Action.ActionParameterOrBuilder
            public ByteString getValueBytes() {
                return ((ActionParameter) this.instance).getValueBytes();
            }

            public Builder setValue(String str) {
                copyOnWrite();
                ((ActionParameter) this.instance).setValue(str);
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((ActionParameter) this.instance).clearValue();
                return this;
            }

            public Builder setValueBytes(ByteString byteString) {
                copyOnWrite();
                ((ActionParameter) this.instance).setValueBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i) {
                case 1:
                    return new ActionParameter();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"key_", "value_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ActionParameter> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ActionParameter.class) {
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
            ActionParameter actionParameter = new ActionParameter();
            DEFAULT_INSTANCE = actionParameter;
            GeneratedMessageLite.registerDefaultInstance(ActionParameter.class, actionParameter);
        }

        public static ActionParameter getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ActionParameter> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Action$1, reason: invalid class name */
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

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public String getFunction() {
        return this.function_;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public ByteString getFunctionBytes() {
        return ByteString.copyFromUtf8(this.function_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFunction(String str) {
        Objects.requireNonNull(str);
        this.function_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFunction() {
        this.function_ = getDefaultInstance().getFunction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFunctionBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.function_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public List<ActionParameter> getParametersList() {
        return this.parameters_;
    }

    public List<? extends ActionParameterOrBuilder> getParametersOrBuilderList() {
        return this.parameters_;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public int getParametersCount() {
        return this.parameters_.size();
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public ActionParameter getParameters(int i) {
        return this.parameters_.get(i);
    }

    public ActionParameterOrBuilder getParametersOrBuilder(int i) {
        return this.parameters_.get(i);
    }

    private void ensureParametersIsMutable() {
        Internal.ProtobufList<ActionParameter> protobufList = this.parameters_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.parameters_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParameters(int i, ActionParameter actionParameter) {
        Objects.requireNonNull(actionParameter);
        ensureParametersIsMutable();
        this.parameters_.set(i, actionParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addParameters(ActionParameter actionParameter) {
        Objects.requireNonNull(actionParameter);
        ensureParametersIsMutable();
        this.parameters_.add(actionParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addParameters(int i, ActionParameter actionParameter) {
        Objects.requireNonNull(actionParameter);
        ensureParametersIsMutable();
        this.parameters_.add(i, actionParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllParameters(Iterable<? extends ActionParameter> iterable) {
        ensureParametersIsMutable();
        AbstractMessageLite.addAll(iterable, this.parameters_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParameters() {
        this.parameters_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeParameters(int i) {
        ensureParametersIsMutable();
        this.parameters_.remove(i);
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public int getLoadIndicatorValue() {
        return this.loadIndicator_;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public LoadIndicator getLoadIndicator() {
        LoadIndicator loadIndicatorForNumber = LoadIndicator.forNumber(this.loadIndicator_);
        return loadIndicatorForNumber == null ? LoadIndicator.UNRECOGNIZED : loadIndicatorForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoadIndicatorValue(int i) {
        this.loadIndicator_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoadIndicator(LoadIndicator loadIndicator) {
        this.loadIndicator_ = loadIndicator.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLoadIndicator() {
        this.loadIndicator_ = 0;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public boolean getPersistValues() {
        return this.persistValues_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPersistValues(boolean z) {
        this.persistValues_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPersistValues() {
        this.persistValues_ = false;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public int getInteractionValue() {
        return this.interaction_;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public Interaction getInteraction() {
        Interaction interactionForNumber = Interaction.forNumber(this.interaction_);
        return interactionForNumber == null ? Interaction.UNRECOGNIZED : interactionForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInteractionValue(int i) {
        this.interaction_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setInteraction(Interaction interaction) {
        this.interaction_ = interaction.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearInteraction() {
        this.interaction_ = 0;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public List<String> getRequiredWidgetsList() {
        return this.requiredWidgets_;
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public int getRequiredWidgetsCount() {
        return this.requiredWidgets_.size();
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public String getRequiredWidgets(int i) {
        return this.requiredWidgets_.get(i);
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public ByteString getRequiredWidgetsBytes(int i) {
        return ByteString.copyFromUtf8(this.requiredWidgets_.get(i));
    }

    private void ensureRequiredWidgetsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.requiredWidgets_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.requiredWidgets_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequiredWidgets(int i, String str) {
        Objects.requireNonNull(str);
        ensureRequiredWidgetsIsMutable();
        this.requiredWidgets_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequiredWidgets(String str) {
        Objects.requireNonNull(str);
        ensureRequiredWidgetsIsMutable();
        this.requiredWidgets_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRequiredWidgets(Iterable<String> iterable) {
        ensureRequiredWidgetsIsMutable();
        AbstractMessageLite.addAll(iterable, this.requiredWidgets_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequiredWidgets() {
        this.requiredWidgets_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequiredWidgetsBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureRequiredWidgetsIsMutable();
        this.requiredWidgets_.add(byteString.toStringUtf8());
    }

    @Override // com.google.apps.card.v1.ActionOrBuilder
    public boolean getAllWidgetsAreRequired() {
        return this.allWidgetsAreRequired_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllWidgetsAreRequired(boolean z) {
        this.allWidgetsAreRequired_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllWidgetsAreRequired() {
        this.allWidgetsAreRequired_ = false;
    }

    public static Action parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Action parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Action parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Action parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Action parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Action parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Action parseFrom(InputStream inputStream) throws IOException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Action parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Action parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Action) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Action parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Action) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Action parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Action parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Action) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Action action) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(action);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Action, Builder> implements ActionOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Action.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public String getFunction() {
            return ((Action) this.instance).getFunction();
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public ByteString getFunctionBytes() {
            return ((Action) this.instance).getFunctionBytes();
        }

        public Builder setFunction(String str) {
            copyOnWrite();
            ((Action) this.instance).setFunction(str);
            return this;
        }

        public Builder clearFunction() {
            copyOnWrite();
            ((Action) this.instance).clearFunction();
            return this;
        }

        public Builder setFunctionBytes(ByteString byteString) {
            copyOnWrite();
            ((Action) this.instance).setFunctionBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public List<ActionParameter> getParametersList() {
            return Collections.unmodifiableList(((Action) this.instance).getParametersList());
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public int getParametersCount() {
            return ((Action) this.instance).getParametersCount();
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public ActionParameter getParameters(int i) {
            return ((Action) this.instance).getParameters(i);
        }

        public Builder setParameters(int i, ActionParameter actionParameter) {
            copyOnWrite();
            ((Action) this.instance).setParameters(i, actionParameter);
            return this;
        }

        public Builder setParameters(int i, ActionParameter.Builder builder) {
            copyOnWrite();
            ((Action) this.instance).setParameters(i, builder.build());
            return this;
        }

        public Builder addParameters(ActionParameter actionParameter) {
            copyOnWrite();
            ((Action) this.instance).addParameters(actionParameter);
            return this;
        }

        public Builder addParameters(int i, ActionParameter actionParameter) {
            copyOnWrite();
            ((Action) this.instance).addParameters(i, actionParameter);
            return this;
        }

        public Builder addParameters(ActionParameter.Builder builder) {
            copyOnWrite();
            ((Action) this.instance).addParameters(builder.build());
            return this;
        }

        public Builder addParameters(int i, ActionParameter.Builder builder) {
            copyOnWrite();
            ((Action) this.instance).addParameters(i, builder.build());
            return this;
        }

        public Builder addAllParameters(Iterable<? extends ActionParameter> iterable) {
            copyOnWrite();
            ((Action) this.instance).addAllParameters(iterable);
            return this;
        }

        public Builder clearParameters() {
            copyOnWrite();
            ((Action) this.instance).clearParameters();
            return this;
        }

        public Builder removeParameters(int i) {
            copyOnWrite();
            ((Action) this.instance).removeParameters(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public int getLoadIndicatorValue() {
            return ((Action) this.instance).getLoadIndicatorValue();
        }

        public Builder setLoadIndicatorValue(int i) {
            copyOnWrite();
            ((Action) this.instance).setLoadIndicatorValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public LoadIndicator getLoadIndicator() {
            return ((Action) this.instance).getLoadIndicator();
        }

        public Builder setLoadIndicator(LoadIndicator loadIndicator) {
            copyOnWrite();
            ((Action) this.instance).setLoadIndicator(loadIndicator);
            return this;
        }

        public Builder clearLoadIndicator() {
            copyOnWrite();
            ((Action) this.instance).clearLoadIndicator();
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public boolean getPersistValues() {
            return ((Action) this.instance).getPersistValues();
        }

        public Builder setPersistValues(boolean z) {
            copyOnWrite();
            ((Action) this.instance).setPersistValues(z);
            return this;
        }

        public Builder clearPersistValues() {
            copyOnWrite();
            ((Action) this.instance).clearPersistValues();
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public int getInteractionValue() {
            return ((Action) this.instance).getInteractionValue();
        }

        public Builder setInteractionValue(int i) {
            copyOnWrite();
            ((Action) this.instance).setInteractionValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public Interaction getInteraction() {
            return ((Action) this.instance).getInteraction();
        }

        public Builder setInteraction(Interaction interaction) {
            copyOnWrite();
            ((Action) this.instance).setInteraction(interaction);
            return this;
        }

        public Builder clearInteraction() {
            copyOnWrite();
            ((Action) this.instance).clearInteraction();
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public List<String> getRequiredWidgetsList() {
            return Collections.unmodifiableList(((Action) this.instance).getRequiredWidgetsList());
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public int getRequiredWidgetsCount() {
            return ((Action) this.instance).getRequiredWidgetsCount();
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public String getRequiredWidgets(int i) {
            return ((Action) this.instance).getRequiredWidgets(i);
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public ByteString getRequiredWidgetsBytes(int i) {
            return ((Action) this.instance).getRequiredWidgetsBytes(i);
        }

        public Builder setRequiredWidgets(int i, String str) {
            copyOnWrite();
            ((Action) this.instance).setRequiredWidgets(i, str);
            return this;
        }

        public Builder addRequiredWidgets(String str) {
            copyOnWrite();
            ((Action) this.instance).addRequiredWidgets(str);
            return this;
        }

        public Builder addAllRequiredWidgets(Iterable<String> iterable) {
            copyOnWrite();
            ((Action) this.instance).addAllRequiredWidgets(iterable);
            return this;
        }

        public Builder clearRequiredWidgets() {
            copyOnWrite();
            ((Action) this.instance).clearRequiredWidgets();
            return this;
        }

        public Builder addRequiredWidgetsBytes(ByteString byteString) {
            copyOnWrite();
            ((Action) this.instance).addRequiredWidgetsBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ActionOrBuilder
        public boolean getAllWidgetsAreRequired() {
            return ((Action) this.instance).getAllWidgetsAreRequired();
        }

        public Builder setAllWidgetsAreRequired(boolean z) {
            copyOnWrite();
            ((Action) this.instance).setAllWidgetsAreRequired(z);
            return this;
        }

        public Builder clearAllWidgetsAreRequired() {
            copyOnWrite();
            ((Action) this.instance).clearAllWidgetsAreRequired();
            return this;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new Action();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\f\u0004\u0007\u0005\f\u0006Ț\u0007\u0007", new Object[]{"function_", "parameters_", ActionParameter.class, "loadIndicator_", "persistValues_", "interaction_", "requiredWidgets_", "allWidgetsAreRequired_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Action> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Action.class) {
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
        Action action = new Action();
        DEFAULT_INSTANCE = action;
        GeneratedMessageLite.registerDefaultInstance(Action.class, action);
    }

    public static Action getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Action> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
