package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.type.Color;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class Button extends GeneratedMessageLite<Button, Builder> implements ButtonOrBuilder {
    public static final int ALT_TEXT_FIELD_NUMBER = 6;
    public static final int COLOR_FIELD_NUMBER = 3;
    private static final Button DEFAULT_INSTANCE;
    public static final int DISABLED_FIELD_NUMBER = 5;
    public static final int ICON_FIELD_NUMBER = 2;
    public static final int ON_CLICK_FIELD_NUMBER = 4;
    private static volatile Parser<Button> PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 7;
    private int bitField0_;
    private Color color_;
    private boolean disabled_;
    private Icon icon_;
    private OnClick onClick_;
    private int type_;
    private String text_ = "";
    private String altText_ = "";

    private Button() {
    }

    public enum Type implements Internal.EnumLite {
        TYPE_UNSPECIFIED(0),
        OUTLINED(1),
        FILLED(2),
        FILLED_TONAL(3),
        BORDERLESS(4),
        UNRECOGNIZED(-1);

        public static final int BORDERLESS_VALUE = 4;
        public static final int FILLED_TONAL_VALUE = 3;
        public static final int FILLED_VALUE = 2;
        public static final int OUTLINED_VALUE = 1;
        public static final int TYPE_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.google.apps.card.v1.Button.Type.1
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
                return TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return OUTLINED;
            }
            if (i == 2) {
                return FILLED;
            }
            if (i == 3) {
                return FILLED_TONAL;
            }
            if (i != 4) {
                return null;
            }
            return BORDERLESS;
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

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public String getText() {
        return this.text_;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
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

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public boolean hasIcon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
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

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public boolean hasColor() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public Color getColor() {
        Color color = this.color_;
        return color == null ? Color.getDefaultInstance() : color;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColor(Color color) {
        Objects.requireNonNull(color);
        this.color_ = color;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeColor(Color color) {
        Objects.requireNonNull(color);
        Color color2 = this.color_;
        if (color2 != null && color2 != Color.getDefaultInstance()) {
            this.color_ = Color.newBuilder(this.color_).mergeFrom(color).buildPartial();
        } else {
            this.color_ = color;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColor() {
        this.color_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public boolean hasOnClick() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public OnClick getOnClick() {
        OnClick onClick = this.onClick_;
        return onClick == null ? OnClick.getDefaultInstance() : onClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnClick(OnClick onClick) {
        Objects.requireNonNull(onClick);
        this.onClick_ = onClick;
        this.bitField0_ |= 4;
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
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnClick() {
        this.onClick_ = null;
        this.bitField0_ &= -5;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public boolean getDisabled() {
        return this.disabled_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisabled(boolean z) {
        this.disabled_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDisabled() {
        this.disabled_ = false;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public String getAltText() {
        return this.altText_;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public ByteString getAltTextBytes() {
        return ByteString.copyFromUtf8(this.altText_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAltText(String str) {
        Objects.requireNonNull(str);
        this.altText_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAltText() {
        this.altText_ = getDefaultInstance().getAltText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAltTextBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.altText_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.apps.card.v1.ButtonOrBuilder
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

    public static Button parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Button parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Button parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Button parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Button parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Button parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Button parseFrom(InputStream inputStream) throws IOException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Button parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Button parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Button) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Button parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Button) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Button parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Button parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Button) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Button button) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(button);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Button, Builder> implements ButtonOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Button.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public String getText() {
            return ((Button) this.instance).getText();
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public ByteString getTextBytes() {
            return ((Button) this.instance).getTextBytes();
        }

        public Builder setText(String str) {
            copyOnWrite();
            ((Button) this.instance).setText(str);
            return this;
        }

        public Builder clearText() {
            copyOnWrite();
            ((Button) this.instance).clearText();
            return this;
        }

        public Builder setTextBytes(ByteString byteString) {
            copyOnWrite();
            ((Button) this.instance).setTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public boolean hasIcon() {
            return ((Button) this.instance).hasIcon();
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public Icon getIcon() {
            return ((Button) this.instance).getIcon();
        }

        public Builder setIcon(Icon icon) {
            copyOnWrite();
            ((Button) this.instance).setIcon(icon);
            return this;
        }

        public Builder setIcon(Icon.Builder builder) {
            copyOnWrite();
            ((Button) this.instance).setIcon(builder.build());
            return this;
        }

        public Builder mergeIcon(Icon icon) {
            copyOnWrite();
            ((Button) this.instance).mergeIcon(icon);
            return this;
        }

        public Builder clearIcon() {
            copyOnWrite();
            ((Button) this.instance).clearIcon();
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public boolean hasColor() {
            return ((Button) this.instance).hasColor();
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public Color getColor() {
            return ((Button) this.instance).getColor();
        }

        public Builder setColor(Color color) {
            copyOnWrite();
            ((Button) this.instance).setColor(color);
            return this;
        }

        public Builder setColor(Color.Builder builder) {
            copyOnWrite();
            ((Button) this.instance).setColor(builder.build());
            return this;
        }

        public Builder mergeColor(Color color) {
            copyOnWrite();
            ((Button) this.instance).mergeColor(color);
            return this;
        }

        public Builder clearColor() {
            copyOnWrite();
            ((Button) this.instance).clearColor();
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public boolean hasOnClick() {
            return ((Button) this.instance).hasOnClick();
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public OnClick getOnClick() {
            return ((Button) this.instance).getOnClick();
        }

        public Builder setOnClick(OnClick onClick) {
            copyOnWrite();
            ((Button) this.instance).setOnClick(onClick);
            return this;
        }

        public Builder setOnClick(OnClick.Builder builder) {
            copyOnWrite();
            ((Button) this.instance).setOnClick(builder.build());
            return this;
        }

        public Builder mergeOnClick(OnClick onClick) {
            copyOnWrite();
            ((Button) this.instance).mergeOnClick(onClick);
            return this;
        }

        public Builder clearOnClick() {
            copyOnWrite();
            ((Button) this.instance).clearOnClick();
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public boolean getDisabled() {
            return ((Button) this.instance).getDisabled();
        }

        public Builder setDisabled(boolean z) {
            copyOnWrite();
            ((Button) this.instance).setDisabled(z);
            return this;
        }

        public Builder clearDisabled() {
            copyOnWrite();
            ((Button) this.instance).clearDisabled();
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public String getAltText() {
            return ((Button) this.instance).getAltText();
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public ByteString getAltTextBytes() {
            return ((Button) this.instance).getAltTextBytes();
        }

        public Builder setAltText(String str) {
            copyOnWrite();
            ((Button) this.instance).setAltText(str);
            return this;
        }

        public Builder clearAltText() {
            copyOnWrite();
            ((Button) this.instance).clearAltText();
            return this;
        }

        public Builder setAltTextBytes(ByteString byteString) {
            copyOnWrite();
            ((Button) this.instance).setAltTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public int getTypeValue() {
            return ((Button) this.instance).getTypeValue();
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((Button) this.instance).setTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ButtonOrBuilder
        public Type getType() {
            return ((Button) this.instance).getType();
        }

        public Builder setType(Type type) {
            copyOnWrite();
            ((Button) this.instance).setType(type);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((Button) this.instance).clearType();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Button$1, reason: invalid class name */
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
                return new Button();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005\u0007\u0006Ȉ\u0007\f", new Object[]{"bitField0_", "text_", "icon_", "color_", "onClick_", "disabled_", "altText_", "type_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Button> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Button.class) {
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
        Button button = new Button();
        DEFAULT_INSTANCE = button;
        GeneratedMessageLite.registerDefaultInstance(Button.class, button);
    }

    public static Button getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Button> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
