package com.google.apps.card.v1;

import com.google.protobuf.AbstractMessageLite;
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
public final class OnClick extends GeneratedMessageLite<OnClick, Builder> implements OnClickOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 1;
    public static final int CARD_FIELD_NUMBER = 4;
    private static final OnClick DEFAULT_INSTANCE;
    public static final int OPEN_DYNAMIC_LINK_ACTION_FIELD_NUMBER = 3;
    public static final int OPEN_LINK_FIELD_NUMBER = 2;
    public static final int OVERFLOW_MENU_FIELD_NUMBER = 8;
    private static volatile Parser<OnClick> PARSER;
    private int dataCase_ = 0;
    private Object data_;

    private OnClick() {
    }

    public enum DataCase implements AbstractMessageLite.InternalOneOfEnum {
        ACTION(1),
        OPEN_LINK(2),
        OPEN_DYNAMIC_LINK_ACTION(3),
        CARD(4),
        OVERFLOW_MENU(8),
        DATA_NOT_SET(0);

        private final int value;

        DataCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static DataCase valueOf(int i) {
            return forNumber(i);
        }

        public static DataCase forNumber(int i) {
            if (i == 0) {
                return DATA_NOT_SET;
            }
            if (i == 1) {
                return ACTION;
            }
            if (i == 2) {
                return OPEN_LINK;
            }
            if (i == 3) {
                return OPEN_DYNAMIC_LINK_ACTION;
            }
            if (i == 4) {
                return CARD;
            }
            if (i != 8) {
                return null;
            }
            return OVERFLOW_MENU;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public DataCase getDataCase() {
        return DataCase.forNumber(this.dataCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.dataCase_ = 0;
        this.data_ = null;
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public boolean hasAction() {
        return this.dataCase_ == 1;
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public Action getAction() {
        if (this.dataCase_ == 1) {
            return (Action) this.data_;
        }
        return Action.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAction(Action action) {
        Objects.requireNonNull(action);
        this.data_ = action;
        this.dataCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAction(Action action) {
        Objects.requireNonNull(action);
        if (this.dataCase_ == 1 && this.data_ != Action.getDefaultInstance()) {
            this.data_ = Action.newBuilder((Action) this.data_).mergeFrom(action).buildPartial();
        } else {
            this.data_ = action;
        }
        this.dataCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAction() {
        if (this.dataCase_ == 1) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public boolean hasOpenLink() {
        return this.dataCase_ == 2;
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public OpenLink getOpenLink() {
        if (this.dataCase_ == 2) {
            return (OpenLink) this.data_;
        }
        return OpenLink.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenLink(OpenLink openLink) {
        Objects.requireNonNull(openLink);
        this.data_ = openLink;
        this.dataCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOpenLink(OpenLink openLink) {
        Objects.requireNonNull(openLink);
        if (this.dataCase_ == 2 && this.data_ != OpenLink.getDefaultInstance()) {
            this.data_ = OpenLink.newBuilder((OpenLink) this.data_).mergeFrom(openLink).buildPartial();
        } else {
            this.data_ = openLink;
        }
        this.dataCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOpenLink() {
        if (this.dataCase_ == 2) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public boolean hasOpenDynamicLinkAction() {
        return this.dataCase_ == 3;
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public Action getOpenDynamicLinkAction() {
        if (this.dataCase_ == 3) {
            return (Action) this.data_;
        }
        return Action.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenDynamicLinkAction(Action action) {
        Objects.requireNonNull(action);
        this.data_ = action;
        this.dataCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOpenDynamicLinkAction(Action action) {
        Objects.requireNonNull(action);
        if (this.dataCase_ == 3 && this.data_ != Action.getDefaultInstance()) {
            this.data_ = Action.newBuilder((Action) this.data_).mergeFrom(action).buildPartial();
        } else {
            this.data_ = action;
        }
        this.dataCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOpenDynamicLinkAction() {
        if (this.dataCase_ == 3) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public boolean hasCard() {
        return this.dataCase_ == 4;
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public Card getCard() {
        if (this.dataCase_ == 4) {
            return (Card) this.data_;
        }
        return Card.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCard(Card card) {
        Objects.requireNonNull(card);
        this.data_ = card;
        this.dataCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCard(Card card) {
        Objects.requireNonNull(card);
        if (this.dataCase_ == 4 && this.data_ != Card.getDefaultInstance()) {
            this.data_ = Card.newBuilder((Card) this.data_).mergeFrom(card).buildPartial();
        } else {
            this.data_ = card;
        }
        this.dataCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCard() {
        if (this.dataCase_ == 4) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public boolean hasOverflowMenu() {
        return this.dataCase_ == 8;
    }

    @Override // com.google.apps.card.v1.OnClickOrBuilder
    public OverflowMenu getOverflowMenu() {
        if (this.dataCase_ == 8) {
            return (OverflowMenu) this.data_;
        }
        return OverflowMenu.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverflowMenu(OverflowMenu overflowMenu) {
        Objects.requireNonNull(overflowMenu);
        this.data_ = overflowMenu;
        this.dataCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOverflowMenu(OverflowMenu overflowMenu) {
        Objects.requireNonNull(overflowMenu);
        if (this.dataCase_ == 8 && this.data_ != OverflowMenu.getDefaultInstance()) {
            this.data_ = OverflowMenu.newBuilder((OverflowMenu) this.data_).mergeFrom(overflowMenu).buildPartial();
        } else {
            this.data_ = overflowMenu;
        }
        this.dataCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOverflowMenu() {
        if (this.dataCase_ == 8) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    public static OnClick parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static OnClick parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OnClick parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OnClick parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OnClick parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OnClick parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OnClick parseFrom(InputStream inputStream) throws IOException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OnClick parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OnClick parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OnClick) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OnClick parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OnClick) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OnClick parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OnClick parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OnClick) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(OnClick onClick) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(onClick);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<OnClick, Builder> implements OnClickOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(OnClick.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public DataCase getDataCase() {
            return ((OnClick) this.instance).getDataCase();
        }

        public Builder clearData() {
            copyOnWrite();
            ((OnClick) this.instance).clearData();
            return this;
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public boolean hasAction() {
            return ((OnClick) this.instance).hasAction();
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public Action getAction() {
            return ((OnClick) this.instance).getAction();
        }

        public Builder setAction(Action action) {
            copyOnWrite();
            ((OnClick) this.instance).setAction(action);
            return this;
        }

        public Builder setAction(Action.Builder builder) {
            copyOnWrite();
            ((OnClick) this.instance).setAction(builder.build());
            return this;
        }

        public Builder mergeAction(Action action) {
            copyOnWrite();
            ((OnClick) this.instance).mergeAction(action);
            return this;
        }

        public Builder clearAction() {
            copyOnWrite();
            ((OnClick) this.instance).clearAction();
            return this;
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public boolean hasOpenLink() {
            return ((OnClick) this.instance).hasOpenLink();
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public OpenLink getOpenLink() {
            return ((OnClick) this.instance).getOpenLink();
        }

        public Builder setOpenLink(OpenLink openLink) {
            copyOnWrite();
            ((OnClick) this.instance).setOpenLink(openLink);
            return this;
        }

        public Builder setOpenLink(OpenLink.Builder builder) {
            copyOnWrite();
            ((OnClick) this.instance).setOpenLink(builder.build());
            return this;
        }

        public Builder mergeOpenLink(OpenLink openLink) {
            copyOnWrite();
            ((OnClick) this.instance).mergeOpenLink(openLink);
            return this;
        }

        public Builder clearOpenLink() {
            copyOnWrite();
            ((OnClick) this.instance).clearOpenLink();
            return this;
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public boolean hasOpenDynamicLinkAction() {
            return ((OnClick) this.instance).hasOpenDynamicLinkAction();
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public Action getOpenDynamicLinkAction() {
            return ((OnClick) this.instance).getOpenDynamicLinkAction();
        }

        public Builder setOpenDynamicLinkAction(Action action) {
            copyOnWrite();
            ((OnClick) this.instance).setOpenDynamicLinkAction(action);
            return this;
        }

        public Builder setOpenDynamicLinkAction(Action.Builder builder) {
            copyOnWrite();
            ((OnClick) this.instance).setOpenDynamicLinkAction(builder.build());
            return this;
        }

        public Builder mergeOpenDynamicLinkAction(Action action) {
            copyOnWrite();
            ((OnClick) this.instance).mergeOpenDynamicLinkAction(action);
            return this;
        }

        public Builder clearOpenDynamicLinkAction() {
            copyOnWrite();
            ((OnClick) this.instance).clearOpenDynamicLinkAction();
            return this;
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public boolean hasCard() {
            return ((OnClick) this.instance).hasCard();
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public Card getCard() {
            return ((OnClick) this.instance).getCard();
        }

        public Builder setCard(Card card) {
            copyOnWrite();
            ((OnClick) this.instance).setCard(card);
            return this;
        }

        public Builder setCard(Card.Builder builder) {
            copyOnWrite();
            ((OnClick) this.instance).setCard(builder.build());
            return this;
        }

        public Builder mergeCard(Card card) {
            copyOnWrite();
            ((OnClick) this.instance).mergeCard(card);
            return this;
        }

        public Builder clearCard() {
            copyOnWrite();
            ((OnClick) this.instance).clearCard();
            return this;
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public boolean hasOverflowMenu() {
            return ((OnClick) this.instance).hasOverflowMenu();
        }

        @Override // com.google.apps.card.v1.OnClickOrBuilder
        public OverflowMenu getOverflowMenu() {
            return ((OnClick) this.instance).getOverflowMenu();
        }

        public Builder setOverflowMenu(OverflowMenu overflowMenu) {
            copyOnWrite();
            ((OnClick) this.instance).setOverflowMenu(overflowMenu);
            return this;
        }

        public Builder setOverflowMenu(OverflowMenu.Builder builder) {
            copyOnWrite();
            ((OnClick) this.instance).setOverflowMenu(builder.build());
            return this;
        }

        public Builder mergeOverflowMenu(OverflowMenu overflowMenu) {
            copyOnWrite();
            ((OnClick) this.instance).mergeOverflowMenu(overflowMenu);
            return this;
        }

        public Builder clearOverflowMenu() {
            copyOnWrite();
            ((OnClick) this.instance).clearOverflowMenu();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.OnClick$1, reason: invalid class name */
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
                return new OnClick();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\b\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\b<\u0000", new Object[]{"data_", "dataCase_", Action.class, OpenLink.class, Action.class, Card.class, OverflowMenu.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OnClick> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OnClick.class) {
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
        OnClick onClick = new OnClick();
        DEFAULT_INSTANCE = onClick;
        GeneratedMessageLite.registerDefaultInstance(OnClick.class, onClick);
    }

    public static OnClick getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OnClick> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
