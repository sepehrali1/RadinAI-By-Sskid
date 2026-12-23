package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class Chip extends GeneratedMessageLite<Chip, Builder> implements ChipOrBuilder {
    public static final int ALT_TEXT_FIELD_NUMBER = 5;
    private static final Chip DEFAULT_INSTANCE;
    public static final int DISABLED_FIELD_NUMBER = 6;
    public static final int ENABLED_FIELD_NUMBER = 4;
    public static final int ICON_FIELD_NUMBER = 1;
    public static final int LABEL_FIELD_NUMBER = 2;
    public static final int ON_CLICK_FIELD_NUMBER = 3;
    private static volatile Parser<Chip> PARSER;
    private int bitField0_;
    private boolean disabled_;
    private boolean enabled_;
    private Icon icon_;
    private OnClick onClick_;
    private String label_ = "";
    private String altText_ = "";

    private Chip() {
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
    public boolean hasIcon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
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

    @Override // com.google.apps.card.v1.ChipOrBuilder
    public String getLabel() {
        return this.label_;
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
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

    @Override // com.google.apps.card.v1.ChipOrBuilder
    public boolean hasOnClick() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
    public OnClick getOnClick() {
        OnClick onClick = this.onClick_;
        return onClick == null ? OnClick.getDefaultInstance() : onClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnClick(OnClick onClick) {
        Objects.requireNonNull(onClick);
        this.onClick_ = onClick;
        this.bitField0_ |= 2;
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
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnClick() {
        this.onClick_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
    @Deprecated
    public boolean getEnabled() {
        return this.enabled_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnabled(boolean z) {
        this.enabled_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnabled() {
        this.enabled_ = false;
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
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

    @Override // com.google.apps.card.v1.ChipOrBuilder
    public String getAltText() {
        return this.altText_;
    }

    @Override // com.google.apps.card.v1.ChipOrBuilder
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

    public static Chip parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Chip parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Chip parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Chip parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Chip parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Chip parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Chip parseFrom(InputStream inputStream) throws IOException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Chip parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Chip parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Chip) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Chip parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Chip) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Chip parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Chip parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Chip) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Chip chip) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(chip);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Chip, Builder> implements ChipOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Chip.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public boolean hasIcon() {
            return ((Chip) this.instance).hasIcon();
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public Icon getIcon() {
            return ((Chip) this.instance).getIcon();
        }

        public Builder setIcon(Icon icon) {
            copyOnWrite();
            ((Chip) this.instance).setIcon(icon);
            return this;
        }

        public Builder setIcon(Icon.Builder builder) {
            copyOnWrite();
            ((Chip) this.instance).setIcon(builder.build());
            return this;
        }

        public Builder mergeIcon(Icon icon) {
            copyOnWrite();
            ((Chip) this.instance).mergeIcon(icon);
            return this;
        }

        public Builder clearIcon() {
            copyOnWrite();
            ((Chip) this.instance).clearIcon();
            return this;
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public String getLabel() {
            return ((Chip) this.instance).getLabel();
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public ByteString getLabelBytes() {
            return ((Chip) this.instance).getLabelBytes();
        }

        public Builder setLabel(String str) {
            copyOnWrite();
            ((Chip) this.instance).setLabel(str);
            return this;
        }

        public Builder clearLabel() {
            copyOnWrite();
            ((Chip) this.instance).clearLabel();
            return this;
        }

        public Builder setLabelBytes(ByteString byteString) {
            copyOnWrite();
            ((Chip) this.instance).setLabelBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public boolean hasOnClick() {
            return ((Chip) this.instance).hasOnClick();
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public OnClick getOnClick() {
            return ((Chip) this.instance).getOnClick();
        }

        public Builder setOnClick(OnClick onClick) {
            copyOnWrite();
            ((Chip) this.instance).setOnClick(onClick);
            return this;
        }

        public Builder setOnClick(OnClick.Builder builder) {
            copyOnWrite();
            ((Chip) this.instance).setOnClick(builder.build());
            return this;
        }

        public Builder mergeOnClick(OnClick onClick) {
            copyOnWrite();
            ((Chip) this.instance).mergeOnClick(onClick);
            return this;
        }

        public Builder clearOnClick() {
            copyOnWrite();
            ((Chip) this.instance).clearOnClick();
            return this;
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        @Deprecated
        public boolean getEnabled() {
            return ((Chip) this.instance).getEnabled();
        }

        @Deprecated
        public Builder setEnabled(boolean z) {
            copyOnWrite();
            ((Chip) this.instance).setEnabled(z);
            return this;
        }

        @Deprecated
        public Builder clearEnabled() {
            copyOnWrite();
            ((Chip) this.instance).clearEnabled();
            return this;
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public boolean getDisabled() {
            return ((Chip) this.instance).getDisabled();
        }

        public Builder setDisabled(boolean z) {
            copyOnWrite();
            ((Chip) this.instance).setDisabled(z);
            return this;
        }

        public Builder clearDisabled() {
            copyOnWrite();
            ((Chip) this.instance).clearDisabled();
            return this;
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public String getAltText() {
            return ((Chip) this.instance).getAltText();
        }

        @Override // com.google.apps.card.v1.ChipOrBuilder
        public ByteString getAltTextBytes() {
            return ((Chip) this.instance).getAltTextBytes();
        }

        public Builder setAltText(String str) {
            copyOnWrite();
            ((Chip) this.instance).setAltText(str);
            return this;
        }

        public Builder clearAltText() {
            copyOnWrite();
            ((Chip) this.instance).clearAltText();
            return this;
        }

        public Builder setAltTextBytes(ByteString byteString) {
            copyOnWrite();
            ((Chip) this.instance).setAltTextBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Chip$1, reason: invalid class name */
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
                return new Chip();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003ဉ\u0001\u0004\u0007\u0005Ȉ\u0006\u0007", new Object[]{"bitField0_", "icon_", "label_", "onClick_", "enabled_", "altText_", "disabled_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Chip> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Chip.class) {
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
        Chip chip = new Chip();
        DEFAULT_INSTANCE = chip;
        GeneratedMessageLite.registerDefaultInstance(Chip.class, chip);
    }

    public static Chip getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Chip> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
