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
public final class CollapseControl extends GeneratedMessageLite<CollapseControl, Builder> implements CollapseControlOrBuilder {
    public static final int COLLAPSE_BUTTON_FIELD_NUMBER = 3;
    private static final CollapseControl DEFAULT_INSTANCE;
    public static final int EXPAND_BUTTON_FIELD_NUMBER = 2;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 1;
    private static volatile Parser<CollapseControl> PARSER;
    private int bitField0_;
    private Button collapseButton_;
    private Button expandButton_;
    private int horizontalAlignment_;

    private CollapseControl() {
    }

    @Override // com.google.apps.card.v1.CollapseControlOrBuilder
    public int getHorizontalAlignmentValue() {
        return this.horizontalAlignment_;
    }

    @Override // com.google.apps.card.v1.CollapseControlOrBuilder
    public Widget.HorizontalAlignment getHorizontalAlignment() {
        Widget.HorizontalAlignment horizontalAlignmentForNumber = Widget.HorizontalAlignment.forNumber(this.horizontalAlignment_);
        return horizontalAlignmentForNumber == null ? Widget.HorizontalAlignment.UNRECOGNIZED : horizontalAlignmentForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorizontalAlignmentValue(int i) {
        this.horizontalAlignment_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorizontalAlignment(Widget.HorizontalAlignment horizontalAlignment) {
        this.horizontalAlignment_ = horizontalAlignment.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHorizontalAlignment() {
        this.horizontalAlignment_ = 0;
    }

    @Override // com.google.apps.card.v1.CollapseControlOrBuilder
    public boolean hasExpandButton() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.CollapseControlOrBuilder
    public Button getExpandButton() {
        Button button = this.expandButton_;
        return button == null ? Button.getDefaultInstance() : button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExpandButton(Button button) {
        Objects.requireNonNull(button);
        this.expandButton_ = button;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeExpandButton(Button button) {
        Objects.requireNonNull(button);
        Button button2 = this.expandButton_;
        if (button2 != null && button2 != Button.getDefaultInstance()) {
            this.expandButton_ = Button.newBuilder(this.expandButton_).mergeFrom(button).buildPartial();
        } else {
            this.expandButton_ = button;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExpandButton() {
        this.expandButton_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.CollapseControlOrBuilder
    public boolean hasCollapseButton() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.CollapseControlOrBuilder
    public Button getCollapseButton() {
        Button button = this.collapseButton_;
        return button == null ? Button.getDefaultInstance() : button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollapseButton(Button button) {
        Objects.requireNonNull(button);
        this.collapseButton_ = button;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCollapseButton(Button button) {
        Objects.requireNonNull(button);
        Button button2 = this.collapseButton_;
        if (button2 != null && button2 != Button.getDefaultInstance()) {
            this.collapseButton_ = Button.newBuilder(this.collapseButton_).mergeFrom(button).buildPartial();
        } else {
            this.collapseButton_ = button;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCollapseButton() {
        this.collapseButton_ = null;
        this.bitField0_ &= -3;
    }

    public static CollapseControl parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static CollapseControl parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CollapseControl parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CollapseControl parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CollapseControl parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CollapseControl parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CollapseControl parseFrom(InputStream inputStream) throws IOException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CollapseControl parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CollapseControl parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CollapseControl) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CollapseControl parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CollapseControl) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CollapseControl parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CollapseControl parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CollapseControl) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(CollapseControl collapseControl) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(collapseControl);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<CollapseControl, Builder> implements CollapseControlOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(CollapseControl.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.CollapseControlOrBuilder
        public int getHorizontalAlignmentValue() {
            return ((CollapseControl) this.instance).getHorizontalAlignmentValue();
        }

        public Builder setHorizontalAlignmentValue(int i) {
            copyOnWrite();
            ((CollapseControl) this.instance).setHorizontalAlignmentValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.CollapseControlOrBuilder
        public Widget.HorizontalAlignment getHorizontalAlignment() {
            return ((CollapseControl) this.instance).getHorizontalAlignment();
        }

        public Builder setHorizontalAlignment(Widget.HorizontalAlignment horizontalAlignment) {
            copyOnWrite();
            ((CollapseControl) this.instance).setHorizontalAlignment(horizontalAlignment);
            return this;
        }

        public Builder clearHorizontalAlignment() {
            copyOnWrite();
            ((CollapseControl) this.instance).clearHorizontalAlignment();
            return this;
        }

        @Override // com.google.apps.card.v1.CollapseControlOrBuilder
        public boolean hasExpandButton() {
            return ((CollapseControl) this.instance).hasExpandButton();
        }

        @Override // com.google.apps.card.v1.CollapseControlOrBuilder
        public Button getExpandButton() {
            return ((CollapseControl) this.instance).getExpandButton();
        }

        public Builder setExpandButton(Button button) {
            copyOnWrite();
            ((CollapseControl) this.instance).setExpandButton(button);
            return this;
        }

        public Builder setExpandButton(Button.Builder builder) {
            copyOnWrite();
            ((CollapseControl) this.instance).setExpandButton(builder.build());
            return this;
        }

        public Builder mergeExpandButton(Button button) {
            copyOnWrite();
            ((CollapseControl) this.instance).mergeExpandButton(button);
            return this;
        }

        public Builder clearExpandButton() {
            copyOnWrite();
            ((CollapseControl) this.instance).clearExpandButton();
            return this;
        }

        @Override // com.google.apps.card.v1.CollapseControlOrBuilder
        public boolean hasCollapseButton() {
            return ((CollapseControl) this.instance).hasCollapseButton();
        }

        @Override // com.google.apps.card.v1.CollapseControlOrBuilder
        public Button getCollapseButton() {
            return ((CollapseControl) this.instance).getCollapseButton();
        }

        public Builder setCollapseButton(Button button) {
            copyOnWrite();
            ((CollapseControl) this.instance).setCollapseButton(button);
            return this;
        }

        public Builder setCollapseButton(Button.Builder builder) {
            copyOnWrite();
            ((CollapseControl) this.instance).setCollapseButton(builder.build());
            return this;
        }

        public Builder mergeCollapseButton(Button button) {
            copyOnWrite();
            ((CollapseControl) this.instance).mergeCollapseButton(button);
            return this;
        }

        public Builder clearCollapseButton() {
            copyOnWrite();
            ((CollapseControl) this.instance).clearCollapseButton();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.CollapseControl$1, reason: invalid class name */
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
                return new CollapseControl();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "horizontalAlignment_", "expandButton_", "collapseButton_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CollapseControl> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CollapseControl.class) {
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
        CollapseControl collapseControl = new CollapseControl();
        DEFAULT_INSTANCE = collapseControl;
        GeneratedMessageLite.registerDefaultInstance(CollapseControl.class, collapseControl);
    }

    public static CollapseControl getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CollapseControl> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
