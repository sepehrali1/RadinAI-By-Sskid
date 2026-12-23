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
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class DecoratedText extends GeneratedMessageLite<DecoratedText, Builder> implements DecoratedTextOrBuilder {
    public static final int BOTTOM_LABEL_FIELD_NUMBER = 6;
    public static final int BOTTOM_LABEL_TEXT_FIELD_NUMBER = 19;
    public static final int BUTTON_FIELD_NUMBER = 8;
    public static final int CONTENT_TEXT_FIELD_NUMBER = 18;
    private static final DecoratedText DEFAULT_INSTANCE;
    public static final int END_ICON_FIELD_NUMBER = 11;
    public static final int ICON_FIELD_NUMBER = 1;
    public static final int ON_CLICK_FIELD_NUMBER = 7;
    private static volatile Parser<DecoratedText> PARSER = null;
    public static final int START_ICON_FIELD_NUMBER = 12;
    public static final int START_ICON_VERTICAL_ALIGNMENT_FIELD_NUMBER = 13;
    public static final int SWITCH_CONTROL_FIELD_NUMBER = 9;
    public static final int TEXT_FIELD_NUMBER = 4;
    public static final int TOP_LABEL_FIELD_NUMBER = 3;
    public static final int TOP_LABEL_TEXT_FIELD_NUMBER = 17;
    public static final int WRAP_TEXT_FIELD_NUMBER = 5;
    private int bitField0_;
    private TextParagraph bottomLabelText_;
    private TextParagraph contentText_;
    private Object control_;
    private Icon icon_;
    private OnClick onClick_;
    private int startIconVerticalAlignment_;
    private Icon startIcon_;
    private TextParagraph topLabelText_;
    private boolean wrapText_;
    private int controlCase_ = 0;
    private String topLabel_ = "";
    private String text_ = "";
    private String bottomLabel_ = "";

    public interface SwitchControlOrBuilder extends MessageLiteOrBuilder {
        SwitchControl.ControlType getControlType();

        int getControlTypeValue();

        String getName();

        ByteString getNameBytes();

        Action getOnChangeAction();

        boolean getSelected();

        String getValue();

        ByteString getValueBytes();

        boolean hasOnChangeAction();
    }

    private DecoratedText() {
    }

    public static final class SwitchControl extends GeneratedMessageLite<SwitchControl, Builder> implements SwitchControlOrBuilder {
        public static final int CONTROL_TYPE_FIELD_NUMBER = 5;
        private static final SwitchControl DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int ON_CHANGE_ACTION_FIELD_NUMBER = 4;
        private static volatile Parser<SwitchControl> PARSER = null;
        public static final int SELECTED_FIELD_NUMBER = 3;
        public static final int VALUE_FIELD_NUMBER = 2;
        private int bitField0_;
        private int controlType_;
        private Action onChangeAction_;
        private boolean selected_;
        private String name_ = "";
        private String value_ = "";

        private SwitchControl() {
        }

        public enum ControlType implements Internal.EnumLite {
            SWITCH(0),
            CHECKBOX(1),
            CHECK_BOX(2),
            UNRECOGNIZED(-1);

            public static final int CHECKBOX_VALUE = 1;
            public static final int CHECK_BOX_VALUE = 2;
            public static final int SWITCH_VALUE = 0;
            private static final Internal.EnumLiteMap<ControlType> internalValueMap = new Internal.EnumLiteMap<ControlType>() { // from class: com.google.apps.card.v1.DecoratedText.SwitchControl.ControlType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public ControlType findValueByNumber(int i) {
                    return ControlType.forNumber(i);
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
            public static ControlType valueOf(int i) {
                return forNumber(i);
            }

            public static ControlType forNumber(int i) {
                if (i == 0) {
                    return SWITCH;
                }
                if (i == 1) {
                    return CHECKBOX;
                }
                if (i != 2) {
                    return null;
                }
                return CHECK_BOX;
            }

            public static Internal.EnumLiteMap<ControlType> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return ControlTypeVerifier.INSTANCE;
            }

            private static final class ControlTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new ControlTypeVerifier();

                private ControlTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i) {
                    return ControlType.forNumber(i) != null;
                }
            }

            ControlType(int i) {
                this.value = i;
            }
        }

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
        public String getName() {
            return this.name_;
        }

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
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

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
        public String getValue() {
            return this.value_;
        }

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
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

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
        public boolean getSelected() {
            return this.selected_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSelected(boolean z) {
            this.selected_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSelected() {
            this.selected_ = false;
        }

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
        public boolean hasOnChangeAction() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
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

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
        public int getControlTypeValue() {
            return this.controlType_;
        }

        @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
        public ControlType getControlType() {
            ControlType controlTypeForNumber = ControlType.forNumber(this.controlType_);
            return controlTypeForNumber == null ? ControlType.UNRECOGNIZED : controlTypeForNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setControlTypeValue(int i) {
            this.controlType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setControlType(ControlType controlType) {
            this.controlType_ = controlType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearControlType() {
            this.controlType_ = 0;
        }

        public static SwitchControl parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SwitchControl parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SwitchControl parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SwitchControl parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SwitchControl parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SwitchControl parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SwitchControl parseFrom(InputStream inputStream) throws IOException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SwitchControl parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SwitchControl parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SwitchControl) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SwitchControl parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SwitchControl) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SwitchControl parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SwitchControl parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SwitchControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SwitchControl switchControl) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(switchControl);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SwitchControl, Builder> implements SwitchControlOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SwitchControl.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public String getName() {
                return ((SwitchControl) this.instance).getName();
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public ByteString getNameBytes() {
                return ((SwitchControl) this.instance).getNameBytes();
            }

            public Builder setName(String str) {
                copyOnWrite();
                ((SwitchControl) this.instance).setName(str);
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ((SwitchControl) this.instance).clearName();
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                copyOnWrite();
                ((SwitchControl) this.instance).setNameBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public String getValue() {
                return ((SwitchControl) this.instance).getValue();
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public ByteString getValueBytes() {
                return ((SwitchControl) this.instance).getValueBytes();
            }

            public Builder setValue(String str) {
                copyOnWrite();
                ((SwitchControl) this.instance).setValue(str);
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                ((SwitchControl) this.instance).clearValue();
                return this;
            }

            public Builder setValueBytes(ByteString byteString) {
                copyOnWrite();
                ((SwitchControl) this.instance).setValueBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public boolean getSelected() {
                return ((SwitchControl) this.instance).getSelected();
            }

            public Builder setSelected(boolean z) {
                copyOnWrite();
                ((SwitchControl) this.instance).setSelected(z);
                return this;
            }

            public Builder clearSelected() {
                copyOnWrite();
                ((SwitchControl) this.instance).clearSelected();
                return this;
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public boolean hasOnChangeAction() {
                return ((SwitchControl) this.instance).hasOnChangeAction();
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public Action getOnChangeAction() {
                return ((SwitchControl) this.instance).getOnChangeAction();
            }

            public Builder setOnChangeAction(Action action) {
                copyOnWrite();
                ((SwitchControl) this.instance).setOnChangeAction(action);
                return this;
            }

            public Builder setOnChangeAction(Action.Builder builder) {
                copyOnWrite();
                ((SwitchControl) this.instance).setOnChangeAction(builder.build());
                return this;
            }

            public Builder mergeOnChangeAction(Action action) {
                copyOnWrite();
                ((SwitchControl) this.instance).mergeOnChangeAction(action);
                return this;
            }

            public Builder clearOnChangeAction() {
                copyOnWrite();
                ((SwitchControl) this.instance).clearOnChangeAction();
                return this;
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public int getControlTypeValue() {
                return ((SwitchControl) this.instance).getControlTypeValue();
            }

            public Builder setControlTypeValue(int i) {
                copyOnWrite();
                ((SwitchControl) this.instance).setControlTypeValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.DecoratedText.SwitchControlOrBuilder
            public ControlType getControlType() {
                return ((SwitchControl) this.instance).getControlType();
            }

            public Builder setControlType(ControlType controlType) {
                copyOnWrite();
                ((SwitchControl) this.instance).setControlType(controlType);
                return this;
            }

            public Builder clearControlType() {
                copyOnWrite();
                ((SwitchControl) this.instance).clearControlType();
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
                    return new SwitchControl();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004ဉ\u0000\u0005\f", new Object[]{"bitField0_", "name_", "value_", "selected_", "onChangeAction_", "controlType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SwitchControl> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SwitchControl.class) {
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
            SwitchControl switchControl = new SwitchControl();
            DEFAULT_INSTANCE = switchControl;
            GeneratedMessageLite.registerDefaultInstance(SwitchControl.class, switchControl);
        }

        public static SwitchControl getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SwitchControl> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.DecoratedText$1, reason: invalid class name */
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

    public enum ControlCase implements AbstractMessageLite.InternalOneOfEnum {
        BUTTON(8),
        SWITCH_CONTROL(9),
        END_ICON(11),
        CONTROL_NOT_SET(0);

        private final int value;

        ControlCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static ControlCase valueOf(int i) {
            return forNumber(i);
        }

        public static ControlCase forNumber(int i) {
            if (i == 0) {
                return CONTROL_NOT_SET;
            }
            if (i == 11) {
                return END_ICON;
            }
            if (i == 8) {
                return BUTTON;
            }
            if (i != 9) {
                return null;
            }
            return SWITCH_CONTROL;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public ControlCase getControlCase() {
        return ControlCase.forNumber(this.controlCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearControl() {
        this.controlCase_ = 0;
        this.control_ = null;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    @Deprecated
    public boolean hasIcon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    @Deprecated
    public Icon getIcon() {
        Icon icon = this.icon_;
        return icon == null ? Icon.getDefaultInstance() : icon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIcon(Icon icon) {
        Objects.requireNonNull(icon);
        this.icon_ = icon;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeIcon(Icon icon) {
        Objects.requireNonNull(icon);
        Icon icon2 = this.icon_;
        if (icon2 != null && icon2 != Icon.getDefaultInstance()) {
            this.icon_ = Icon.newBuilder(this.icon_).mergeFrom(icon).buildPartial();
        } else {
            this.icon_ = icon;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasStartIcon() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public Icon getStartIcon() {
        Icon icon = this.startIcon_;
        return icon == null ? Icon.getDefaultInstance() : icon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartIcon(Icon icon) {
        Objects.requireNonNull(icon);
        this.startIcon_ = icon;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStartIcon(Icon icon) {
        Objects.requireNonNull(icon);
        Icon icon2 = this.startIcon_;
        if (icon2 != null && icon2 != Icon.getDefaultInstance()) {
            this.startIcon_ = Icon.newBuilder(this.startIcon_).mergeFrom(icon).buildPartial();
        } else {
            this.startIcon_ = icon;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartIcon() {
        this.startIcon_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public int getStartIconVerticalAlignmentValue() {
        return this.startIconVerticalAlignment_;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public Widget.VerticalAlignment getStartIconVerticalAlignment() {
        Widget.VerticalAlignment verticalAlignmentForNumber = Widget.VerticalAlignment.forNumber(this.startIconVerticalAlignment_);
        return verticalAlignmentForNumber == null ? Widget.VerticalAlignment.UNRECOGNIZED : verticalAlignmentForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartIconVerticalAlignmentValue(int i) {
        this.startIconVerticalAlignment_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartIconVerticalAlignment(Widget.VerticalAlignment verticalAlignment) {
        this.startIconVerticalAlignment_ = verticalAlignment.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartIconVerticalAlignment() {
        this.startIconVerticalAlignment_ = 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public String getTopLabel() {
        return this.topLabel_;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public ByteString getTopLabelBytes() {
        return ByteString.copyFromUtf8(this.topLabel_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopLabel(String str) {
        Objects.requireNonNull(str);
        this.topLabel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTopLabel() {
        this.topLabel_ = getDefaultInstance().getTopLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopLabelBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.topLabel_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasTopLabelText() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public TextParagraph getTopLabelText() {
        TextParagraph textParagraph = this.topLabelText_;
        return textParagraph == null ? TextParagraph.getDefaultInstance() : textParagraph;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopLabelText(TextParagraph textParagraph) {
        Objects.requireNonNull(textParagraph);
        this.topLabelText_ = textParagraph;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTopLabelText(TextParagraph textParagraph) {
        Objects.requireNonNull(textParagraph);
        TextParagraph textParagraph2 = this.topLabelText_;
        if (textParagraph2 != null && textParagraph2 != TextParagraph.getDefaultInstance()) {
            this.topLabelText_ = TextParagraph.newBuilder(this.topLabelText_).mergeFrom(textParagraph).buildPartial();
        } else {
            this.topLabelText_ = textParagraph;
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTopLabelText() {
        this.topLabelText_ = null;
        this.bitField0_ &= -5;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public String getText() {
        return this.text_;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public ByteString getTextBytes() {
        return ByteString.copyFromUtf8(this.text_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        Objects.requireNonNull(str);
        this.text_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearText() {
        this.text_ = getDefaultInstance().getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.text_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasContentText() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public TextParagraph getContentText() {
        TextParagraph textParagraph = this.contentText_;
        return textParagraph == null ? TextParagraph.getDefaultInstance() : textParagraph;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentText(TextParagraph textParagraph) {
        Objects.requireNonNull(textParagraph);
        this.contentText_ = textParagraph;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeContentText(TextParagraph textParagraph) {
        Objects.requireNonNull(textParagraph);
        TextParagraph textParagraph2 = this.contentText_;
        if (textParagraph2 != null && textParagraph2 != TextParagraph.getDefaultInstance()) {
            this.contentText_ = TextParagraph.newBuilder(this.contentText_).mergeFrom(textParagraph).buildPartial();
        } else {
            this.contentText_ = textParagraph;
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContentText() {
        this.contentText_ = null;
        this.bitField0_ &= -9;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean getWrapText() {
        return this.wrapText_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWrapText(boolean z) {
        this.wrapText_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWrapText() {
        this.wrapText_ = false;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public String getBottomLabel() {
        return this.bottomLabel_;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public ByteString getBottomLabelBytes() {
        return ByteString.copyFromUtf8(this.bottomLabel_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottomLabel(String str) {
        Objects.requireNonNull(str);
        this.bottomLabel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBottomLabel() {
        this.bottomLabel_ = getDefaultInstance().getBottomLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottomLabelBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.bottomLabel_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasBottomLabelText() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public TextParagraph getBottomLabelText() {
        TextParagraph textParagraph = this.bottomLabelText_;
        return textParagraph == null ? TextParagraph.getDefaultInstance() : textParagraph;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottomLabelText(TextParagraph textParagraph) {
        Objects.requireNonNull(textParagraph);
        this.bottomLabelText_ = textParagraph;
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBottomLabelText(TextParagraph textParagraph) {
        Objects.requireNonNull(textParagraph);
        TextParagraph textParagraph2 = this.bottomLabelText_;
        if (textParagraph2 != null && textParagraph2 != TextParagraph.getDefaultInstance()) {
            this.bottomLabelText_ = TextParagraph.newBuilder(this.bottomLabelText_).mergeFrom(textParagraph).buildPartial();
        } else {
            this.bottomLabelText_ = textParagraph;
        }
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBottomLabelText() {
        this.bottomLabelText_ = null;
        this.bitField0_ &= -17;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasOnClick() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public OnClick getOnClick() {
        OnClick onClick = this.onClick_;
        return onClick == null ? OnClick.getDefaultInstance() : onClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnClick(OnClick onClick) {
        Objects.requireNonNull(onClick);
        this.onClick_ = onClick;
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOnClick(OnClick onClick) {
        Objects.requireNonNull(onClick);
        OnClick onClick2 = this.onClick_;
        if (onClick2 != null && onClick2 != OnClick.getDefaultInstance()) {
            this.onClick_ = OnClick.newBuilder(this.onClick_).mergeFrom(onClick).buildPartial();
        } else {
            this.onClick_ = onClick;
        }
        this.bitField0_ |= 32;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnClick() {
        this.onClick_ = null;
        this.bitField0_ &= -33;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasButton() {
        return this.controlCase_ == 8;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public Button getButton() {
        if (this.controlCase_ == 8) {
            return (Button) this.control_;
        }
        return Button.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButton(Button button) {
        Objects.requireNonNull(button);
        this.control_ = button;
        this.controlCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeButton(Button button) {
        Objects.requireNonNull(button);
        if (this.controlCase_ == 8 && this.control_ != Button.getDefaultInstance()) {
            this.control_ = Button.newBuilder((Button) this.control_).mergeFrom(button).buildPartial();
        } else {
            this.control_ = button;
        }
        this.controlCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearButton() {
        if (this.controlCase_ == 8) {
            this.controlCase_ = 0;
            this.control_ = null;
        }
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasSwitchControl() {
        return this.controlCase_ == 9;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public SwitchControl getSwitchControl() {
        if (this.controlCase_ == 9) {
            return (SwitchControl) this.control_;
        }
        return SwitchControl.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwitchControl(SwitchControl switchControl) {
        Objects.requireNonNull(switchControl);
        this.control_ = switchControl;
        this.controlCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSwitchControl(SwitchControl switchControl) {
        Objects.requireNonNull(switchControl);
        if (this.controlCase_ == 9 && this.control_ != SwitchControl.getDefaultInstance()) {
            this.control_ = SwitchControl.newBuilder((SwitchControl) this.control_).mergeFrom(switchControl).buildPartial();
        } else {
            this.control_ = switchControl;
        }
        this.controlCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSwitchControl() {
        if (this.controlCase_ == 9) {
            this.controlCase_ = 0;
            this.control_ = null;
        }
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public boolean hasEndIcon() {
        return this.controlCase_ == 11;
    }

    @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
    public Icon getEndIcon() {
        if (this.controlCase_ == 11) {
            return (Icon) this.control_;
        }
        return Icon.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndIcon(Icon icon) {
        Objects.requireNonNull(icon);
        this.control_ = icon;
        this.controlCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeEndIcon(Icon icon) {
        Objects.requireNonNull(icon);
        if (this.controlCase_ == 11 && this.control_ != Icon.getDefaultInstance()) {
            this.control_ = Icon.newBuilder((Icon) this.control_).mergeFrom(icon).buildPartial();
        } else {
            this.control_ = icon;
        }
        this.controlCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndIcon() {
        if (this.controlCase_ == 11) {
            this.controlCase_ = 0;
            this.control_ = null;
        }
    }

    public static DecoratedText parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DecoratedText parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DecoratedText parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DecoratedText parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DecoratedText parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DecoratedText parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DecoratedText parseFrom(InputStream inputStream) throws IOException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DecoratedText parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DecoratedText parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DecoratedText) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DecoratedText parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DecoratedText) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DecoratedText parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DecoratedText parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DecoratedText) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(DecoratedText decoratedText) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(decoratedText);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<DecoratedText, Builder> implements DecoratedTextOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DecoratedText.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public ControlCase getControlCase() {
            return ((DecoratedText) this.instance).getControlCase();
        }

        public Builder clearControl() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearControl();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        @Deprecated
        public boolean hasIcon() {
            return ((DecoratedText) this.instance).hasIcon();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        @Deprecated
        public Icon getIcon() {
            return ((DecoratedText) this.instance).getIcon();
        }

        @Deprecated
        public Builder setIcon(Icon icon) {
            copyOnWrite();
            ((DecoratedText) this.instance).setIcon(icon);
            return this;
        }

        @Deprecated
        public Builder setIcon(Icon.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setIcon(builder.build());
            return this;
        }

        @Deprecated
        public Builder mergeIcon(Icon icon) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeIcon(icon);
            return this;
        }

        @Deprecated
        public Builder clearIcon() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearIcon();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasStartIcon() {
            return ((DecoratedText) this.instance).hasStartIcon();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public Icon getStartIcon() {
            return ((DecoratedText) this.instance).getStartIcon();
        }

        public Builder setStartIcon(Icon icon) {
            copyOnWrite();
            ((DecoratedText) this.instance).setStartIcon(icon);
            return this;
        }

        public Builder setStartIcon(Icon.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setStartIcon(builder.build());
            return this;
        }

        public Builder mergeStartIcon(Icon icon) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeStartIcon(icon);
            return this;
        }

        public Builder clearStartIcon() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearStartIcon();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public int getStartIconVerticalAlignmentValue() {
            return ((DecoratedText) this.instance).getStartIconVerticalAlignmentValue();
        }

        public Builder setStartIconVerticalAlignmentValue(int i) {
            copyOnWrite();
            ((DecoratedText) this.instance).setStartIconVerticalAlignmentValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public Widget.VerticalAlignment getStartIconVerticalAlignment() {
            return ((DecoratedText) this.instance).getStartIconVerticalAlignment();
        }

        public Builder setStartIconVerticalAlignment(Widget.VerticalAlignment verticalAlignment) {
            copyOnWrite();
            ((DecoratedText) this.instance).setStartIconVerticalAlignment(verticalAlignment);
            return this;
        }

        public Builder clearStartIconVerticalAlignment() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearStartIconVerticalAlignment();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public String getTopLabel() {
            return ((DecoratedText) this.instance).getTopLabel();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public ByteString getTopLabelBytes() {
            return ((DecoratedText) this.instance).getTopLabelBytes();
        }

        public Builder setTopLabel(String str) {
            copyOnWrite();
            ((DecoratedText) this.instance).setTopLabel(str);
            return this;
        }

        public Builder clearTopLabel() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearTopLabel();
            return this;
        }

        public Builder setTopLabelBytes(ByteString byteString) {
            copyOnWrite();
            ((DecoratedText) this.instance).setTopLabelBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasTopLabelText() {
            return ((DecoratedText) this.instance).hasTopLabelText();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public TextParagraph getTopLabelText() {
            return ((DecoratedText) this.instance).getTopLabelText();
        }

        public Builder setTopLabelText(TextParagraph textParagraph) {
            copyOnWrite();
            ((DecoratedText) this.instance).setTopLabelText(textParagraph);
            return this;
        }

        public Builder setTopLabelText(TextParagraph.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setTopLabelText(builder.build());
            return this;
        }

        public Builder mergeTopLabelText(TextParagraph textParagraph) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeTopLabelText(textParagraph);
            return this;
        }

        public Builder clearTopLabelText() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearTopLabelText();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public String getText() {
            return ((DecoratedText) this.instance).getText();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public ByteString getTextBytes() {
            return ((DecoratedText) this.instance).getTextBytes();
        }

        public Builder setText(String str) {
            copyOnWrite();
            ((DecoratedText) this.instance).setText(str);
            return this;
        }

        public Builder clearText() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearText();
            return this;
        }

        public Builder setTextBytes(ByteString byteString) {
            copyOnWrite();
            ((DecoratedText) this.instance).setTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasContentText() {
            return ((DecoratedText) this.instance).hasContentText();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public TextParagraph getContentText() {
            return ((DecoratedText) this.instance).getContentText();
        }

        public Builder setContentText(TextParagraph textParagraph) {
            copyOnWrite();
            ((DecoratedText) this.instance).setContentText(textParagraph);
            return this;
        }

        public Builder setContentText(TextParagraph.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setContentText(builder.build());
            return this;
        }

        public Builder mergeContentText(TextParagraph textParagraph) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeContentText(textParagraph);
            return this;
        }

        public Builder clearContentText() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearContentText();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean getWrapText() {
            return ((DecoratedText) this.instance).getWrapText();
        }

        public Builder setWrapText(boolean z) {
            copyOnWrite();
            ((DecoratedText) this.instance).setWrapText(z);
            return this;
        }

        public Builder clearWrapText() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearWrapText();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public String getBottomLabel() {
            return ((DecoratedText) this.instance).getBottomLabel();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public ByteString getBottomLabelBytes() {
            return ((DecoratedText) this.instance).getBottomLabelBytes();
        }

        public Builder setBottomLabel(String str) {
            copyOnWrite();
            ((DecoratedText) this.instance).setBottomLabel(str);
            return this;
        }

        public Builder clearBottomLabel() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearBottomLabel();
            return this;
        }

        public Builder setBottomLabelBytes(ByteString byteString) {
            copyOnWrite();
            ((DecoratedText) this.instance).setBottomLabelBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasBottomLabelText() {
            return ((DecoratedText) this.instance).hasBottomLabelText();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public TextParagraph getBottomLabelText() {
            return ((DecoratedText) this.instance).getBottomLabelText();
        }

        public Builder setBottomLabelText(TextParagraph textParagraph) {
            copyOnWrite();
            ((DecoratedText) this.instance).setBottomLabelText(textParagraph);
            return this;
        }

        public Builder setBottomLabelText(TextParagraph.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setBottomLabelText(builder.build());
            return this;
        }

        public Builder mergeBottomLabelText(TextParagraph textParagraph) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeBottomLabelText(textParagraph);
            return this;
        }

        public Builder clearBottomLabelText() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearBottomLabelText();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasOnClick() {
            return ((DecoratedText) this.instance).hasOnClick();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public OnClick getOnClick() {
            return ((DecoratedText) this.instance).getOnClick();
        }

        public Builder setOnClick(OnClick onClick) {
            copyOnWrite();
            ((DecoratedText) this.instance).setOnClick(onClick);
            return this;
        }

        public Builder setOnClick(OnClick.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setOnClick(builder.build());
            return this;
        }

        public Builder mergeOnClick(OnClick onClick) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeOnClick(onClick);
            return this;
        }

        public Builder clearOnClick() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearOnClick();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasButton() {
            return ((DecoratedText) this.instance).hasButton();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public Button getButton() {
            return ((DecoratedText) this.instance).getButton();
        }

        public Builder setButton(Button button) {
            copyOnWrite();
            ((DecoratedText) this.instance).setButton(button);
            return this;
        }

        public Builder setButton(Button.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setButton(builder.build());
            return this;
        }

        public Builder mergeButton(Button button) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeButton(button);
            return this;
        }

        public Builder clearButton() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearButton();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasSwitchControl() {
            return ((DecoratedText) this.instance).hasSwitchControl();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public SwitchControl getSwitchControl() {
            return ((DecoratedText) this.instance).getSwitchControl();
        }

        public Builder setSwitchControl(SwitchControl switchControl) {
            copyOnWrite();
            ((DecoratedText) this.instance).setSwitchControl(switchControl);
            return this;
        }

        public Builder setSwitchControl(SwitchControl.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setSwitchControl(builder.build());
            return this;
        }

        public Builder mergeSwitchControl(SwitchControl switchControl) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeSwitchControl(switchControl);
            return this;
        }

        public Builder clearSwitchControl() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearSwitchControl();
            return this;
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public boolean hasEndIcon() {
            return ((DecoratedText) this.instance).hasEndIcon();
        }

        @Override // com.google.apps.card.v1.DecoratedTextOrBuilder
        public Icon getEndIcon() {
            return ((DecoratedText) this.instance).getEndIcon();
        }

        public Builder setEndIcon(Icon icon) {
            copyOnWrite();
            ((DecoratedText) this.instance).setEndIcon(icon);
            return this;
        }

        public Builder setEndIcon(Icon.Builder builder) {
            copyOnWrite();
            ((DecoratedText) this.instance).setEndIcon(builder.build());
            return this;
        }

        public Builder mergeEndIcon(Icon icon) {
            copyOnWrite();
            ((DecoratedText) this.instance).mergeEndIcon(icon);
            return this;
        }

        public Builder clearEndIcon() {
            copyOnWrite();
            ((DecoratedText) this.instance).clearEndIcon();
            return this;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new DecoratedText();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0001\u0001\u0001\u0013\u000e\u0000\u0000\u0000\u0001ဉ\u0000\u0003Ȉ\u0004Ȉ\u0005\u0007\u0006Ȉ\u0007ဉ\u0005\b<\u0000\t<\u0000\u000b<\u0000\fဉ\u0001\r\f\u0011ဉ\u0002\u0012ဉ\u0003\u0013ဉ\u0004", new Object[]{"control_", "controlCase_", "bitField0_", "icon_", "topLabel_", "text_", "wrapText_", "bottomLabel_", "onClick_", Button.class, SwitchControl.class, Icon.class, "startIcon_", "startIconVerticalAlignment_", "topLabelText_", "contentText_", "bottomLabelText_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DecoratedText> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DecoratedText.class) {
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
        DecoratedText decoratedText = new DecoratedText();
        DEFAULT_INSTANCE = decoratedText;
        GeneratedMessageLite.registerDefaultInstance(DecoratedText.class, decoratedText);
    }

    public static DecoratedText getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DecoratedText> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
