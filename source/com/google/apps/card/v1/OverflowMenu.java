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
public final class OverflowMenu extends GeneratedMessageLite<OverflowMenu, Builder> implements OverflowMenuOrBuilder {
    private static final OverflowMenu DEFAULT_INSTANCE;
    public static final int ITEMS_FIELD_NUMBER = 1;
    private static volatile Parser<OverflowMenu> PARSER;
    private Internal.ProtobufList<OverflowMenuItem> items_ = emptyProtobufList();

    public interface OverflowMenuItemOrBuilder extends MessageLiteOrBuilder {
        boolean getDisabled();

        OnClick getOnClick();

        Icon getStartIcon();

        String getText();

        ByteString getTextBytes();

        boolean hasOnClick();

        boolean hasStartIcon();
    }

    private OverflowMenu() {
    }

    public static final class OverflowMenuItem extends GeneratedMessageLite<OverflowMenuItem, Builder> implements OverflowMenuItemOrBuilder {
        private static final OverflowMenuItem DEFAULT_INSTANCE;
        public static final int DISABLED_FIELD_NUMBER = 4;
        public static final int ON_CLICK_FIELD_NUMBER = 3;
        private static volatile Parser<OverflowMenuItem> PARSER = null;
        public static final int START_ICON_FIELD_NUMBER = 1;
        public static final int TEXT_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean disabled_;
        private OnClick onClick_;
        private Icon startIcon_;
        private String text_ = "";

        private OverflowMenuItem() {
        }

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
        public boolean hasStartIcon() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
        public Icon getStartIcon() {
            Icon icon = this.startIcon_;
            return icon == null ? Icon.getDefaultInstance() : icon;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartIcon(Icon icon) {
            Objects.requireNonNull(icon);
            this.startIcon_ = icon;
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStartIcon() {
            this.startIcon_ = null;
            this.bitField0_ &= -2;
        }

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
        public String getText() {
            return this.text_;
        }

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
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

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
        public boolean hasOnClick() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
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

        @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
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

        public static OverflowMenuItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static OverflowMenuItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OverflowMenuItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OverflowMenuItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OverflowMenuItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OverflowMenuItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OverflowMenuItem parseFrom(InputStream inputStream) throws IOException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OverflowMenuItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OverflowMenuItem parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OverflowMenuItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OverflowMenuItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OverflowMenuItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OverflowMenuItem parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OverflowMenuItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OverflowMenuItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(OverflowMenuItem overflowMenuItem) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(overflowMenuItem);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<OverflowMenuItem, Builder> implements OverflowMenuItemOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(OverflowMenuItem.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public boolean hasStartIcon() {
                return ((OverflowMenuItem) this.instance).hasStartIcon();
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public Icon getStartIcon() {
                return ((OverflowMenuItem) this.instance).getStartIcon();
            }

            public Builder setStartIcon(Icon icon) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setStartIcon(icon);
                return this;
            }

            public Builder setStartIcon(Icon.Builder builder) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setStartIcon(builder.build());
                return this;
            }

            public Builder mergeStartIcon(Icon icon) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).mergeStartIcon(icon);
                return this;
            }

            public Builder clearStartIcon() {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).clearStartIcon();
                return this;
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public String getText() {
                return ((OverflowMenuItem) this.instance).getText();
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public ByteString getTextBytes() {
                return ((OverflowMenuItem) this.instance).getTextBytes();
            }

            public Builder setText(String str) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setText(str);
                return this;
            }

            public Builder clearText() {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).clearText();
                return this;
            }

            public Builder setTextBytes(ByteString byteString) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setTextBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public boolean hasOnClick() {
                return ((OverflowMenuItem) this.instance).hasOnClick();
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public OnClick getOnClick() {
                return ((OverflowMenuItem) this.instance).getOnClick();
            }

            public Builder setOnClick(OnClick onClick) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setOnClick(onClick);
                return this;
            }

            public Builder setOnClick(OnClick.Builder builder) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setOnClick(builder.build());
                return this;
            }

            public Builder mergeOnClick(OnClick onClick) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).mergeOnClick(onClick);
                return this;
            }

            public Builder clearOnClick() {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).clearOnClick();
                return this;
            }

            @Override // com.google.apps.card.v1.OverflowMenu.OverflowMenuItemOrBuilder
            public boolean getDisabled() {
                return ((OverflowMenuItem) this.instance).getDisabled();
            }

            public Builder setDisabled(boolean z) {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).setDisabled(z);
                return this;
            }

            public Builder clearDisabled() {
                copyOnWrite();
                ((OverflowMenuItem) this.instance).clearDisabled();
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
                    return new OverflowMenuItem();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003ဉ\u0001\u0004\u0007", new Object[]{"bitField0_", "startIcon_", "text_", "onClick_", "disabled_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OverflowMenuItem> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OverflowMenuItem.class) {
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
            OverflowMenuItem overflowMenuItem = new OverflowMenuItem();
            DEFAULT_INSTANCE = overflowMenuItem;
            GeneratedMessageLite.registerDefaultInstance(OverflowMenuItem.class, overflowMenuItem);
        }

        public static OverflowMenuItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<OverflowMenuItem> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.OverflowMenu$1, reason: invalid class name */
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

    @Override // com.google.apps.card.v1.OverflowMenuOrBuilder
    public List<OverflowMenuItem> getItemsList() {
        return this.items_;
    }

    public List<? extends OverflowMenuItemOrBuilder> getItemsOrBuilderList() {
        return this.items_;
    }

    @Override // com.google.apps.card.v1.OverflowMenuOrBuilder
    public int getItemsCount() {
        return this.items_.size();
    }

    @Override // com.google.apps.card.v1.OverflowMenuOrBuilder
    public OverflowMenuItem getItems(int i) {
        return this.items_.get(i);
    }

    public OverflowMenuItemOrBuilder getItemsOrBuilder(int i) {
        return this.items_.get(i);
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<OverflowMenuItem> protobufList = this.items_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItems(int i, OverflowMenuItem overflowMenuItem) {
        Objects.requireNonNull(overflowMenuItem);
        ensureItemsIsMutable();
        this.items_.set(i, overflowMenuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(OverflowMenuItem overflowMenuItem) {
        Objects.requireNonNull(overflowMenuItem);
        ensureItemsIsMutable();
        this.items_.add(overflowMenuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(int i, OverflowMenuItem overflowMenuItem) {
        Objects.requireNonNull(overflowMenuItem);
        ensureItemsIsMutable();
        this.items_.add(i, overflowMenuItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItems(Iterable<? extends OverflowMenuItem> iterable) {
        ensureItemsIsMutable();
        AbstractMessageLite.addAll(iterable, this.items_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearItems() {
        this.items_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItems(int i) {
        ensureItemsIsMutable();
        this.items_.remove(i);
    }

    public static OverflowMenu parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static OverflowMenu parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OverflowMenu parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OverflowMenu parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OverflowMenu parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OverflowMenu parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OverflowMenu parseFrom(InputStream inputStream) throws IOException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OverflowMenu parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OverflowMenu parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OverflowMenu) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OverflowMenu parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OverflowMenu) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OverflowMenu parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OverflowMenu parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OverflowMenu) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(OverflowMenu overflowMenu) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(overflowMenu);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<OverflowMenu, Builder> implements OverflowMenuOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(OverflowMenu.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.OverflowMenuOrBuilder
        public List<OverflowMenuItem> getItemsList() {
            return Collections.unmodifiableList(((OverflowMenu) this.instance).getItemsList());
        }

        @Override // com.google.apps.card.v1.OverflowMenuOrBuilder
        public int getItemsCount() {
            return ((OverflowMenu) this.instance).getItemsCount();
        }

        @Override // com.google.apps.card.v1.OverflowMenuOrBuilder
        public OverflowMenuItem getItems(int i) {
            return ((OverflowMenu) this.instance).getItems(i);
        }

        public Builder setItems(int i, OverflowMenuItem overflowMenuItem) {
            copyOnWrite();
            ((OverflowMenu) this.instance).setItems(i, overflowMenuItem);
            return this;
        }

        public Builder setItems(int i, OverflowMenuItem.Builder builder) {
            copyOnWrite();
            ((OverflowMenu) this.instance).setItems(i, builder.build());
            return this;
        }

        public Builder addItems(OverflowMenuItem overflowMenuItem) {
            copyOnWrite();
            ((OverflowMenu) this.instance).addItems(overflowMenuItem);
            return this;
        }

        public Builder addItems(int i, OverflowMenuItem overflowMenuItem) {
            copyOnWrite();
            ((OverflowMenu) this.instance).addItems(i, overflowMenuItem);
            return this;
        }

        public Builder addItems(OverflowMenuItem.Builder builder) {
            copyOnWrite();
            ((OverflowMenu) this.instance).addItems(builder.build());
            return this;
        }

        public Builder addItems(int i, OverflowMenuItem.Builder builder) {
            copyOnWrite();
            ((OverflowMenu) this.instance).addItems(i, builder.build());
            return this;
        }

        public Builder addAllItems(Iterable<? extends OverflowMenuItem> iterable) {
            copyOnWrite();
            ((OverflowMenu) this.instance).addAllItems(iterable);
            return this;
        }

        public Builder clearItems() {
            copyOnWrite();
            ((OverflowMenu) this.instance).clearItems();
            return this;
        }

        public Builder removeItems(int i) {
            copyOnWrite();
            ((OverflowMenu) this.instance).removeItems(i);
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
                return new OverflowMenu();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"items_", OverflowMenuItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OverflowMenu> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OverflowMenu.class) {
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
        OverflowMenu overflowMenu = new OverflowMenu();
        DEFAULT_INSTANCE = overflowMenu;
        GeneratedMessageLite.registerDefaultInstance(OverflowMenu.class, overflowMenu);
    }

    public static OverflowMenu getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OverflowMenu> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
