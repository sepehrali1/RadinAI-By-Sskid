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
public final class Card extends GeneratedMessageLite<Card, Builder> implements CardOrBuilder {
    public static final int CARD_ACTIONS_FIELD_NUMBER = 3;
    private static final Card DEFAULT_INSTANCE;
    public static final int DISPLAY_STYLE_FIELD_NUMBER = 6;
    public static final int FIXED_FOOTER_FIELD_NUMBER = 5;
    public static final int HEADER_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    private static volatile Parser<Card> PARSER = null;
    public static final int PEEK_CARD_HEADER_FIELD_NUMBER = 7;
    public static final int SECTIONS_FIELD_NUMBER = 2;
    public static final int SECTION_DIVIDER_STYLE_FIELD_NUMBER = 9;
    private int bitField0_;
    private int displayStyle_;
    private CardFixedFooter fixedFooter_;
    private CardHeader header_;
    private CardHeader peekCardHeader_;
    private int sectionDividerStyle_;
    private Internal.ProtobufList<Section> sections_ = emptyProtobufList();
    private Internal.ProtobufList<CardAction> cardActions_ = emptyProtobufList();
    private String name_ = "";

    public interface CardActionOrBuilder extends MessageLiteOrBuilder {
        String getActionLabel();

        ByteString getActionLabelBytes();

        OnClick getOnClick();

        boolean hasOnClick();
    }

    public interface CardFixedFooterOrBuilder extends MessageLiteOrBuilder {
        Button getPrimaryButton();

        Button getSecondaryButton();

        boolean hasPrimaryButton();

        boolean hasSecondaryButton();
    }

    public interface CardHeaderOrBuilder extends MessageLiteOrBuilder {
        String getImageAltText();

        ByteString getImageAltTextBytes();

        Widget.ImageType getImageType();

        int getImageTypeValue();

        String getImageUrl();

        ByteString getImageUrlBytes();

        String getSubtitle();

        ByteString getSubtitleBytes();

        String getTitle();

        ByteString getTitleBytes();
    }

    public interface NestedWidgetOrBuilder extends MessageLiteOrBuilder {
        ButtonList getButtonList();

        NestedWidget.DataCase getDataCase();

        Image getImage();

        TextParagraph getTextParagraph();

        boolean hasButtonList();

        boolean hasImage();

        boolean hasTextParagraph();
    }

    public interface SectionOrBuilder extends MessageLiteOrBuilder {
        CollapseControl getCollapseControl();

        boolean getCollapsible();

        String getHeader();

        ByteString getHeaderBytes();

        int getUncollapsibleWidgetsCount();

        Widget getWidgets(int i);

        int getWidgetsCount();

        List<Widget> getWidgetsList();

        boolean hasCollapseControl();
    }

    private Card() {
    }

    public enum DividerStyle implements Internal.EnumLite {
        DIVIDER_STYLE_UNSPECIFIED(0),
        SOLID_DIVIDER(1),
        NO_DIVIDER(2),
        UNRECOGNIZED(-1);

        public static final int DIVIDER_STYLE_UNSPECIFIED_VALUE = 0;
        public static final int NO_DIVIDER_VALUE = 2;
        public static final int SOLID_DIVIDER_VALUE = 1;
        private static final Internal.EnumLiteMap<DividerStyle> internalValueMap = new Internal.EnumLiteMap<DividerStyle>() { // from class: com.google.apps.card.v1.Card.DividerStyle.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DividerStyle findValueByNumber(int i) {
                return DividerStyle.forNumber(i);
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
        public static DividerStyle valueOf(int i) {
            return forNumber(i);
        }

        public static DividerStyle forNumber(int i) {
            if (i == 0) {
                return DIVIDER_STYLE_UNSPECIFIED;
            }
            if (i == 1) {
                return SOLID_DIVIDER;
            }
            if (i != 2) {
                return null;
            }
            return NO_DIVIDER;
        }

        public static Internal.EnumLiteMap<DividerStyle> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DividerStyleVerifier.INSTANCE;
        }

        private static final class DividerStyleVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DividerStyleVerifier();

            private DividerStyleVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DividerStyle.forNumber(i) != null;
            }
        }

        DividerStyle(int i) {
            this.value = i;
        }
    }

    public enum DisplayStyle implements Internal.EnumLite {
        DISPLAY_STYLE_UNSPECIFIED(0),
        PEEK(1),
        REPLACE(2),
        UNRECOGNIZED(-1);

        public static final int DISPLAY_STYLE_UNSPECIFIED_VALUE = 0;
        public static final int PEEK_VALUE = 1;
        public static final int REPLACE_VALUE = 2;
        private static final Internal.EnumLiteMap<DisplayStyle> internalValueMap = new Internal.EnumLiteMap<DisplayStyle>() { // from class: com.google.apps.card.v1.Card.DisplayStyle.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DisplayStyle findValueByNumber(int i) {
                return DisplayStyle.forNumber(i);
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
        public static DisplayStyle valueOf(int i) {
            return forNumber(i);
        }

        public static DisplayStyle forNumber(int i) {
            if (i == 0) {
                return DISPLAY_STYLE_UNSPECIFIED;
            }
            if (i == 1) {
                return PEEK;
            }
            if (i != 2) {
                return null;
            }
            return REPLACE;
        }

        public static Internal.EnumLiteMap<DisplayStyle> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DisplayStyleVerifier.INSTANCE;
        }

        private static final class DisplayStyleVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DisplayStyleVerifier();

            private DisplayStyleVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DisplayStyle.forNumber(i) != null;
            }
        }

        DisplayStyle(int i) {
            this.value = i;
        }
    }

    public static final class CardHeader extends GeneratedMessageLite<CardHeader, Builder> implements CardHeaderOrBuilder {
        private static final CardHeader DEFAULT_INSTANCE;
        public static final int IMAGE_ALT_TEXT_FIELD_NUMBER = 5;
        public static final int IMAGE_TYPE_FIELD_NUMBER = 3;
        public static final int IMAGE_URL_FIELD_NUMBER = 4;
        private static volatile Parser<CardHeader> PARSER = null;
        public static final int SUBTITLE_FIELD_NUMBER = 2;
        public static final int TITLE_FIELD_NUMBER = 1;
        private int imageType_;
        private String title_ = "";
        private String subtitle_ = "";
        private String imageUrl_ = "";
        private String imageAltText_ = "";

        private CardHeader() {
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public String getTitle() {
            return this.title_;
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public ByteString getTitleBytes() {
            return ByteString.copyFromUtf8(this.title_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTitle(String str) {
            Objects.requireNonNull(str);
            this.title_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTitle() {
            this.title_ = getDefaultInstance().getTitle();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTitleBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.title_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public String getSubtitle() {
            return this.subtitle_;
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public ByteString getSubtitleBytes() {
            return ByteString.copyFromUtf8(this.subtitle_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubtitle(String str) {
            Objects.requireNonNull(str);
            this.subtitle_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSubtitle() {
            this.subtitle_ = getDefaultInstance().getSubtitle();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubtitleBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.subtitle_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public int getImageTypeValue() {
            return this.imageType_;
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public Widget.ImageType getImageType() {
            Widget.ImageType imageTypeForNumber = Widget.ImageType.forNumber(this.imageType_);
            return imageTypeForNumber == null ? Widget.ImageType.UNRECOGNIZED : imageTypeForNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageTypeValue(int i) {
            this.imageType_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageType(Widget.ImageType imageType) {
            this.imageType_ = imageType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImageType() {
            this.imageType_ = 0;
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public String getImageUrl() {
            return this.imageUrl_;
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public ByteString getImageUrlBytes() {
            return ByteString.copyFromUtf8(this.imageUrl_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageUrl(String str) {
            Objects.requireNonNull(str);
            this.imageUrl_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImageUrl() {
            this.imageUrl_ = getDefaultInstance().getImageUrl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageUrlBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.imageUrl_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public String getImageAltText() {
            return this.imageAltText_;
        }

        @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
        public ByteString getImageAltTextBytes() {
            return ByteString.copyFromUtf8(this.imageAltText_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageAltText(String str) {
            Objects.requireNonNull(str);
            this.imageAltText_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImageAltText() {
            this.imageAltText_ = getDefaultInstance().getImageAltText();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImageAltTextBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.imageAltText_ = byteString.toStringUtf8();
        }

        public static CardHeader parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static CardHeader parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CardHeader parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CardHeader parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CardHeader parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CardHeader parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CardHeader parseFrom(InputStream inputStream) throws IOException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CardHeader parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CardHeader parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CardHeader) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CardHeader parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardHeader) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CardHeader parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CardHeader parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardHeader) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CardHeader cardHeader) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(cardHeader);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<CardHeader, Builder> implements CardHeaderOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CardHeader.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public String getTitle() {
                return ((CardHeader) this.instance).getTitle();
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public ByteString getTitleBytes() {
                return ((CardHeader) this.instance).getTitleBytes();
            }

            public Builder setTitle(String str) {
                copyOnWrite();
                ((CardHeader) this.instance).setTitle(str);
                return this;
            }

            public Builder clearTitle() {
                copyOnWrite();
                ((CardHeader) this.instance).clearTitle();
                return this;
            }

            public Builder setTitleBytes(ByteString byteString) {
                copyOnWrite();
                ((CardHeader) this.instance).setTitleBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public String getSubtitle() {
                return ((CardHeader) this.instance).getSubtitle();
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public ByteString getSubtitleBytes() {
                return ((CardHeader) this.instance).getSubtitleBytes();
            }

            public Builder setSubtitle(String str) {
                copyOnWrite();
                ((CardHeader) this.instance).setSubtitle(str);
                return this;
            }

            public Builder clearSubtitle() {
                copyOnWrite();
                ((CardHeader) this.instance).clearSubtitle();
                return this;
            }

            public Builder setSubtitleBytes(ByteString byteString) {
                copyOnWrite();
                ((CardHeader) this.instance).setSubtitleBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public int getImageTypeValue() {
                return ((CardHeader) this.instance).getImageTypeValue();
            }

            public Builder setImageTypeValue(int i) {
                copyOnWrite();
                ((CardHeader) this.instance).setImageTypeValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public Widget.ImageType getImageType() {
                return ((CardHeader) this.instance).getImageType();
            }

            public Builder setImageType(Widget.ImageType imageType) {
                copyOnWrite();
                ((CardHeader) this.instance).setImageType(imageType);
                return this;
            }

            public Builder clearImageType() {
                copyOnWrite();
                ((CardHeader) this.instance).clearImageType();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public String getImageUrl() {
                return ((CardHeader) this.instance).getImageUrl();
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public ByteString getImageUrlBytes() {
                return ((CardHeader) this.instance).getImageUrlBytes();
            }

            public Builder setImageUrl(String str) {
                copyOnWrite();
                ((CardHeader) this.instance).setImageUrl(str);
                return this;
            }

            public Builder clearImageUrl() {
                copyOnWrite();
                ((CardHeader) this.instance).clearImageUrl();
                return this;
            }

            public Builder setImageUrlBytes(ByteString byteString) {
                copyOnWrite();
                ((CardHeader) this.instance).setImageUrlBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public String getImageAltText() {
                return ((CardHeader) this.instance).getImageAltText();
            }

            @Override // com.google.apps.card.v1.Card.CardHeaderOrBuilder
            public ByteString getImageAltTextBytes() {
                return ((CardHeader) this.instance).getImageAltTextBytes();
            }

            public Builder setImageAltText(String str) {
                copyOnWrite();
                ((CardHeader) this.instance).setImageAltText(str);
                return this;
            }

            public Builder clearImageAltText() {
                copyOnWrite();
                ((CardHeader) this.instance).clearImageAltText();
                return this;
            }

            public Builder setImageAltTextBytes(ByteString byteString) {
                copyOnWrite();
                ((CardHeader) this.instance).setImageAltTextBytes(byteString);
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
                    return new CardHeader();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004Ȉ\u0005Ȉ", new Object[]{"title_", "subtitle_", "imageType_", "imageUrl_", "imageAltText_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CardHeader> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CardHeader.class) {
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
            CardHeader cardHeader = new CardHeader();
            DEFAULT_INSTANCE = cardHeader;
            GeneratedMessageLite.registerDefaultInstance(CardHeader.class, cardHeader);
        }

        public static CardHeader getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CardHeader> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Card$1, reason: invalid class name */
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

    public static final class Section extends GeneratedMessageLite<Section, Builder> implements SectionOrBuilder {
        public static final int COLLAPSE_CONTROL_FIELD_NUMBER = 8;
        public static final int COLLAPSIBLE_FIELD_NUMBER = 5;
        private static final Section DEFAULT_INSTANCE;
        public static final int HEADER_FIELD_NUMBER = 1;
        private static volatile Parser<Section> PARSER = null;
        public static final int UNCOLLAPSIBLE_WIDGETS_COUNT_FIELD_NUMBER = 6;
        public static final int WIDGETS_FIELD_NUMBER = 2;
        private int bitField0_;
        private CollapseControl collapseControl_;
        private boolean collapsible_;
        private int uncollapsibleWidgetsCount_;
        private String header_ = "";
        private Internal.ProtobufList<Widget> widgets_ = emptyProtobufList();

        private Section() {
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public String getHeader() {
            return this.header_;
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public ByteString getHeaderBytes() {
            return ByteString.copyFromUtf8(this.header_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeader(String str) {
            Objects.requireNonNull(str);
            this.header_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeader() {
            this.header_ = getDefaultInstance().getHeader();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeaderBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.header_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public List<Widget> getWidgetsList() {
            return this.widgets_;
        }

        public List<? extends WidgetOrBuilder> getWidgetsOrBuilderList() {
            return this.widgets_;
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public int getWidgetsCount() {
            return this.widgets_.size();
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public Widget getWidgets(int i) {
            return this.widgets_.get(i);
        }

        public WidgetOrBuilder getWidgetsOrBuilder(int i) {
            return this.widgets_.get(i);
        }

        private void ensureWidgetsIsMutable() {
            Internal.ProtobufList<Widget> protobufList = this.widgets_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.widgets_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgets(int i, Widget widget) {
            Objects.requireNonNull(widget);
            ensureWidgetsIsMutable();
            this.widgets_.set(i, widget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgets(Widget widget) {
            Objects.requireNonNull(widget);
            ensureWidgetsIsMutable();
            this.widgets_.add(widget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgets(int i, Widget widget) {
            Objects.requireNonNull(widget);
            ensureWidgetsIsMutable();
            this.widgets_.add(i, widget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWidgets(Iterable<? extends Widget> iterable) {
            ensureWidgetsIsMutable();
            AbstractMessageLite.addAll(iterable, this.widgets_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidgets() {
            this.widgets_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeWidgets(int i) {
            ensureWidgetsIsMutable();
            this.widgets_.remove(i);
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public boolean getCollapsible() {
            return this.collapsible_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCollapsible(boolean z) {
            this.collapsible_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCollapsible() {
            this.collapsible_ = false;
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public int getUncollapsibleWidgetsCount() {
            return this.uncollapsibleWidgetsCount_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUncollapsibleWidgetsCount(int i) {
            this.uncollapsibleWidgetsCount_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUncollapsibleWidgetsCount() {
            this.uncollapsibleWidgetsCount_ = 0;
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public boolean hasCollapseControl() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.apps.card.v1.Card.SectionOrBuilder
        public CollapseControl getCollapseControl() {
            CollapseControl collapseControl = this.collapseControl_;
            return collapseControl == null ? CollapseControl.getDefaultInstance() : collapseControl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCollapseControl(CollapseControl collapseControl) {
            Objects.requireNonNull(collapseControl);
            this.collapseControl_ = collapseControl;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCollapseControl(CollapseControl collapseControl) {
            Objects.requireNonNull(collapseControl);
            CollapseControl collapseControl2 = this.collapseControl_;
            if (collapseControl2 != null && collapseControl2 != CollapseControl.getDefaultInstance()) {
                this.collapseControl_ = CollapseControl.newBuilder(this.collapseControl_).mergeFrom(collapseControl).buildPartial();
            } else {
                this.collapseControl_ = collapseControl;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCollapseControl() {
            this.collapseControl_ = null;
            this.bitField0_ &= -2;
        }

        public static Section parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Section parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Section parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Section parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Section parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Section parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Section parseFrom(InputStream inputStream) throws IOException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Section parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Section parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Section) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Section parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Section) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Section parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Section parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Section) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Section section) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(section);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Section, Builder> implements SectionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Section.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public String getHeader() {
                return ((Section) this.instance).getHeader();
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public ByteString getHeaderBytes() {
                return ((Section) this.instance).getHeaderBytes();
            }

            public Builder setHeader(String str) {
                copyOnWrite();
                ((Section) this.instance).setHeader(str);
                return this;
            }

            public Builder clearHeader() {
                copyOnWrite();
                ((Section) this.instance).clearHeader();
                return this;
            }

            public Builder setHeaderBytes(ByteString byteString) {
                copyOnWrite();
                ((Section) this.instance).setHeaderBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public List<Widget> getWidgetsList() {
                return Collections.unmodifiableList(((Section) this.instance).getWidgetsList());
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public int getWidgetsCount() {
                return ((Section) this.instance).getWidgetsCount();
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public Widget getWidgets(int i) {
                return ((Section) this.instance).getWidgets(i);
            }

            public Builder setWidgets(int i, Widget widget) {
                copyOnWrite();
                ((Section) this.instance).setWidgets(i, widget);
                return this;
            }

            public Builder setWidgets(int i, Widget.Builder builder) {
                copyOnWrite();
                ((Section) this.instance).setWidgets(i, builder.build());
                return this;
            }

            public Builder addWidgets(Widget widget) {
                copyOnWrite();
                ((Section) this.instance).addWidgets(widget);
                return this;
            }

            public Builder addWidgets(int i, Widget widget) {
                copyOnWrite();
                ((Section) this.instance).addWidgets(i, widget);
                return this;
            }

            public Builder addWidgets(Widget.Builder builder) {
                copyOnWrite();
                ((Section) this.instance).addWidgets(builder.build());
                return this;
            }

            public Builder addWidgets(int i, Widget.Builder builder) {
                copyOnWrite();
                ((Section) this.instance).addWidgets(i, builder.build());
                return this;
            }

            public Builder addAllWidgets(Iterable<? extends Widget> iterable) {
                copyOnWrite();
                ((Section) this.instance).addAllWidgets(iterable);
                return this;
            }

            public Builder clearWidgets() {
                copyOnWrite();
                ((Section) this.instance).clearWidgets();
                return this;
            }

            public Builder removeWidgets(int i) {
                copyOnWrite();
                ((Section) this.instance).removeWidgets(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public boolean getCollapsible() {
                return ((Section) this.instance).getCollapsible();
            }

            public Builder setCollapsible(boolean z) {
                copyOnWrite();
                ((Section) this.instance).setCollapsible(z);
                return this;
            }

            public Builder clearCollapsible() {
                copyOnWrite();
                ((Section) this.instance).clearCollapsible();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public int getUncollapsibleWidgetsCount() {
                return ((Section) this.instance).getUncollapsibleWidgetsCount();
            }

            public Builder setUncollapsibleWidgetsCount(int i) {
                copyOnWrite();
                ((Section) this.instance).setUncollapsibleWidgetsCount(i);
                return this;
            }

            public Builder clearUncollapsibleWidgetsCount() {
                copyOnWrite();
                ((Section) this.instance).clearUncollapsibleWidgetsCount();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public boolean hasCollapseControl() {
                return ((Section) this.instance).hasCollapseControl();
            }

            @Override // com.google.apps.card.v1.Card.SectionOrBuilder
            public CollapseControl getCollapseControl() {
                return ((Section) this.instance).getCollapseControl();
            }

            public Builder setCollapseControl(CollapseControl collapseControl) {
                copyOnWrite();
                ((Section) this.instance).setCollapseControl(collapseControl);
                return this;
            }

            public Builder setCollapseControl(CollapseControl.Builder builder) {
                copyOnWrite();
                ((Section) this.instance).setCollapseControl(builder.build());
                return this;
            }

            public Builder mergeCollapseControl(CollapseControl collapseControl) {
                copyOnWrite();
                ((Section) this.instance).mergeCollapseControl(collapseControl);
                return this;
            }

            public Builder clearCollapseControl() {
                copyOnWrite();
                ((Section) this.instance).clearCollapseControl();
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
                    return new Section();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\b\u0005\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0005\u0007\u0006\u0004\bဉ\u0000", new Object[]{"bitField0_", "header_", "widgets_", Widget.class, "collapsible_", "uncollapsibleWidgetsCount_", "collapseControl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Section> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Section.class) {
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
            Section section = new Section();
            DEFAULT_INSTANCE = section;
            GeneratedMessageLite.registerDefaultInstance(Section.class, section);
        }

        public static Section getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Section> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    public static final class CardAction extends GeneratedMessageLite<CardAction, Builder> implements CardActionOrBuilder {
        public static final int ACTION_LABEL_FIELD_NUMBER = 1;
        private static final CardAction DEFAULT_INSTANCE;
        public static final int ON_CLICK_FIELD_NUMBER = 2;
        private static volatile Parser<CardAction> PARSER;
        private String actionLabel_ = "";
        private int bitField0_;
        private OnClick onClick_;

        private CardAction() {
        }

        @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
        public String getActionLabel() {
            return this.actionLabel_;
        }

        @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
        public ByteString getActionLabelBytes() {
            return ByteString.copyFromUtf8(this.actionLabel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionLabel(String str) {
            Objects.requireNonNull(str);
            this.actionLabel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearActionLabel() {
            this.actionLabel_ = getDefaultInstance().getActionLabel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setActionLabelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.actionLabel_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
        public boolean hasOnClick() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
        public OnClick getOnClick() {
            OnClick onClick = this.onClick_;
            return onClick == null ? OnClick.getDefaultInstance() : onClick;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOnClick(OnClick onClick) {
            Objects.requireNonNull(onClick);
            this.onClick_ = onClick;
            this.bitField0_ |= 1;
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
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOnClick() {
            this.onClick_ = null;
            this.bitField0_ &= -2;
        }

        public static CardAction parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static CardAction parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CardAction parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CardAction parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CardAction parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CardAction parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CardAction parseFrom(InputStream inputStream) throws IOException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CardAction parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CardAction parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CardAction) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CardAction parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardAction) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CardAction parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CardAction parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardAction) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CardAction cardAction) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(cardAction);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<CardAction, Builder> implements CardActionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CardAction.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
            public String getActionLabel() {
                return ((CardAction) this.instance).getActionLabel();
            }

            @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
            public ByteString getActionLabelBytes() {
                return ((CardAction) this.instance).getActionLabelBytes();
            }

            public Builder setActionLabel(String str) {
                copyOnWrite();
                ((CardAction) this.instance).setActionLabel(str);
                return this;
            }

            public Builder clearActionLabel() {
                copyOnWrite();
                ((CardAction) this.instance).clearActionLabel();
                return this;
            }

            public Builder setActionLabelBytes(ByteString byteString) {
                copyOnWrite();
                ((CardAction) this.instance).setActionLabelBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
            public boolean hasOnClick() {
                return ((CardAction) this.instance).hasOnClick();
            }

            @Override // com.google.apps.card.v1.Card.CardActionOrBuilder
            public OnClick getOnClick() {
                return ((CardAction) this.instance).getOnClick();
            }

            public Builder setOnClick(OnClick onClick) {
                copyOnWrite();
                ((CardAction) this.instance).setOnClick(onClick);
                return this;
            }

            public Builder setOnClick(OnClick.Builder builder) {
                copyOnWrite();
                ((CardAction) this.instance).setOnClick(builder.build());
                return this;
            }

            public Builder mergeOnClick(OnClick onClick) {
                copyOnWrite();
                ((CardAction) this.instance).mergeOnClick(onClick);
                return this;
            }

            public Builder clearOnClick() {
                copyOnWrite();
                ((CardAction) this.instance).clearOnClick();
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
                    return new CardAction();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "actionLabel_", "onClick_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CardAction> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CardAction.class) {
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
            CardAction cardAction = new CardAction();
            DEFAULT_INSTANCE = cardAction;
            GeneratedMessageLite.registerDefaultInstance(CardAction.class, cardAction);
        }

        public static CardAction getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CardAction> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    public static final class NestedWidget extends GeneratedMessageLite<NestedWidget, Builder> implements NestedWidgetOrBuilder {
        public static final int BUTTON_LIST_FIELD_NUMBER = 3;
        private static final NestedWidget DEFAULT_INSTANCE;
        public static final int IMAGE_FIELD_NUMBER = 10;
        private static volatile Parser<NestedWidget> PARSER = null;
        public static final int TEXT_PARAGRAPH_FIELD_NUMBER = 1;
        private int dataCase_ = 0;
        private Object data_;

        private NestedWidget() {
        }

        public enum DataCase implements AbstractMessageLite.InternalOneOfEnum {
            TEXT_PARAGRAPH(1),
            BUTTON_LIST(3),
            IMAGE(10),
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
                    return TEXT_PARAGRAPH;
                }
                if (i == 3) {
                    return BUTTON_LIST;
                }
                if (i != 10) {
                    return null;
                }
                return IMAGE;
            }

            @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public DataCase getDataCase() {
            return DataCase.forNumber(this.dataCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.dataCase_ = 0;
            this.data_ = null;
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public boolean hasTextParagraph() {
            return this.dataCase_ == 1;
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public TextParagraph getTextParagraph() {
            if (this.dataCase_ == 1) {
                return (TextParagraph) this.data_;
            }
            return TextParagraph.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTextParagraph(TextParagraph textParagraph) {
            Objects.requireNonNull(textParagraph);
            this.data_ = textParagraph;
            this.dataCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTextParagraph(TextParagraph textParagraph) {
            Objects.requireNonNull(textParagraph);
            if (this.dataCase_ == 1 && this.data_ != TextParagraph.getDefaultInstance()) {
                this.data_ = TextParagraph.newBuilder((TextParagraph) this.data_).mergeFrom(textParagraph).buildPartial();
            } else {
                this.data_ = textParagraph;
            }
            this.dataCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTextParagraph() {
            if (this.dataCase_ == 1) {
                this.dataCase_ = 0;
                this.data_ = null;
            }
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public boolean hasButtonList() {
            return this.dataCase_ == 3;
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public ButtonList getButtonList() {
            if (this.dataCase_ == 3) {
                return (ButtonList) this.data_;
            }
            return ButtonList.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setButtonList(ButtonList buttonList) {
            Objects.requireNonNull(buttonList);
            this.data_ = buttonList;
            this.dataCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeButtonList(ButtonList buttonList) {
            Objects.requireNonNull(buttonList);
            if (this.dataCase_ == 3 && this.data_ != ButtonList.getDefaultInstance()) {
                this.data_ = ButtonList.newBuilder((ButtonList) this.data_).mergeFrom(buttonList).buildPartial();
            } else {
                this.data_ = buttonList;
            }
            this.dataCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearButtonList() {
            if (this.dataCase_ == 3) {
                this.dataCase_ = 0;
                this.data_ = null;
            }
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public boolean hasImage() {
            return this.dataCase_ == 10;
        }

        @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
        public Image getImage() {
            if (this.dataCase_ == 10) {
                return (Image) this.data_;
            }
            return Image.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImage(Image image) {
            Objects.requireNonNull(image);
            this.data_ = image;
            this.dataCase_ = 10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeImage(Image image) {
            Objects.requireNonNull(image);
            if (this.dataCase_ == 10 && this.data_ != Image.getDefaultInstance()) {
                this.data_ = Image.newBuilder((Image) this.data_).mergeFrom(image).buildPartial();
            } else {
                this.data_ = image;
            }
            this.dataCase_ = 10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImage() {
            if (this.dataCase_ == 10) {
                this.dataCase_ = 0;
                this.data_ = null;
            }
        }

        public static NestedWidget parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static NestedWidget parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static NestedWidget parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static NestedWidget parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static NestedWidget parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NestedWidget parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static NestedWidget parseFrom(InputStream inputStream) throws IOException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NestedWidget parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NestedWidget parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NestedWidget) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NestedWidget parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NestedWidget) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static NestedWidget parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static NestedWidget parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NestedWidget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(NestedWidget nestedWidget) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(nestedWidget);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<NestedWidget, Builder> implements NestedWidgetOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NestedWidget.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public DataCase getDataCase() {
                return ((NestedWidget) this.instance).getDataCase();
            }

            public Builder clearData() {
                copyOnWrite();
                ((NestedWidget) this.instance).clearData();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public boolean hasTextParagraph() {
                return ((NestedWidget) this.instance).hasTextParagraph();
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public TextParagraph getTextParagraph() {
                return ((NestedWidget) this.instance).getTextParagraph();
            }

            public Builder setTextParagraph(TextParagraph textParagraph) {
                copyOnWrite();
                ((NestedWidget) this.instance).setTextParagraph(textParagraph);
                return this;
            }

            public Builder setTextParagraph(TextParagraph.Builder builder) {
                copyOnWrite();
                ((NestedWidget) this.instance).setTextParagraph(builder.build());
                return this;
            }

            public Builder mergeTextParagraph(TextParagraph textParagraph) {
                copyOnWrite();
                ((NestedWidget) this.instance).mergeTextParagraph(textParagraph);
                return this;
            }

            public Builder clearTextParagraph() {
                copyOnWrite();
                ((NestedWidget) this.instance).clearTextParagraph();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public boolean hasButtonList() {
                return ((NestedWidget) this.instance).hasButtonList();
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public ButtonList getButtonList() {
                return ((NestedWidget) this.instance).getButtonList();
            }

            public Builder setButtonList(ButtonList buttonList) {
                copyOnWrite();
                ((NestedWidget) this.instance).setButtonList(buttonList);
                return this;
            }

            public Builder setButtonList(ButtonList.Builder builder) {
                copyOnWrite();
                ((NestedWidget) this.instance).setButtonList(builder.build());
                return this;
            }

            public Builder mergeButtonList(ButtonList buttonList) {
                copyOnWrite();
                ((NestedWidget) this.instance).mergeButtonList(buttonList);
                return this;
            }

            public Builder clearButtonList() {
                copyOnWrite();
                ((NestedWidget) this.instance).clearButtonList();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public boolean hasImage() {
                return ((NestedWidget) this.instance).hasImage();
            }

            @Override // com.google.apps.card.v1.Card.NestedWidgetOrBuilder
            public Image getImage() {
                return ((NestedWidget) this.instance).getImage();
            }

            public Builder setImage(Image image) {
                copyOnWrite();
                ((NestedWidget) this.instance).setImage(image);
                return this;
            }

            public Builder setImage(Image.Builder builder) {
                copyOnWrite();
                ((NestedWidget) this.instance).setImage(builder.build());
                return this;
            }

            public Builder mergeImage(Image image) {
                copyOnWrite();
                ((NestedWidget) this.instance).mergeImage(image);
                return this;
            }

            public Builder clearImage() {
                copyOnWrite();
                ((NestedWidget) this.instance).clearImage();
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
                    return new NestedWidget();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\n\u0003\u0000\u0000\u0000\u0001<\u0000\u0003<\u0000\n<\u0000", new Object[]{"data_", "dataCase_", TextParagraph.class, ButtonList.class, Image.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NestedWidget> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (NestedWidget.class) {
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
            NestedWidget nestedWidget = new NestedWidget();
            DEFAULT_INSTANCE = nestedWidget;
            GeneratedMessageLite.registerDefaultInstance(NestedWidget.class, nestedWidget);
        }

        public static NestedWidget getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NestedWidget> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    public static final class CardFixedFooter extends GeneratedMessageLite<CardFixedFooter, Builder> implements CardFixedFooterOrBuilder {
        private static final CardFixedFooter DEFAULT_INSTANCE;
        private static volatile Parser<CardFixedFooter> PARSER = null;
        public static final int PRIMARY_BUTTON_FIELD_NUMBER = 1;
        public static final int SECONDARY_BUTTON_FIELD_NUMBER = 2;
        private int bitField0_;
        private Button primaryButton_;
        private Button secondaryButton_;

        private CardFixedFooter() {
        }

        @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
        public boolean hasPrimaryButton() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
        public Button getPrimaryButton() {
            Button button = this.primaryButton_;
            return button == null ? Button.getDefaultInstance() : button;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimaryButton(Button button) {
            Objects.requireNonNull(button);
            this.primaryButton_ = button;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePrimaryButton(Button button) {
            Objects.requireNonNull(button);
            Button button2 = this.primaryButton_;
            if (button2 != null && button2 != Button.getDefaultInstance()) {
                this.primaryButton_ = Button.newBuilder(this.primaryButton_).mergeFrom(button).buildPartial();
            } else {
                this.primaryButton_ = button;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPrimaryButton() {
            this.primaryButton_ = null;
            this.bitField0_ &= -2;
        }

        @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
        public boolean hasSecondaryButton() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
        public Button getSecondaryButton() {
            Button button = this.secondaryButton_;
            return button == null ? Button.getDefaultInstance() : button;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSecondaryButton(Button button) {
            Objects.requireNonNull(button);
            this.secondaryButton_ = button;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSecondaryButton(Button button) {
            Objects.requireNonNull(button);
            Button button2 = this.secondaryButton_;
            if (button2 != null && button2 != Button.getDefaultInstance()) {
                this.secondaryButton_ = Button.newBuilder(this.secondaryButton_).mergeFrom(button).buildPartial();
            } else {
                this.secondaryButton_ = button;
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSecondaryButton() {
            this.secondaryButton_ = null;
            this.bitField0_ &= -3;
        }

        public static CardFixedFooter parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static CardFixedFooter parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CardFixedFooter parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CardFixedFooter parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CardFixedFooter parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CardFixedFooter parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CardFixedFooter parseFrom(InputStream inputStream) throws IOException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CardFixedFooter parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CardFixedFooter parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CardFixedFooter) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CardFixedFooter parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardFixedFooter) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CardFixedFooter parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CardFixedFooter parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CardFixedFooter) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CardFixedFooter cardFixedFooter) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(cardFixedFooter);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<CardFixedFooter, Builder> implements CardFixedFooterOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CardFixedFooter.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
            public boolean hasPrimaryButton() {
                return ((CardFixedFooter) this.instance).hasPrimaryButton();
            }

            @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
            public Button getPrimaryButton() {
                return ((CardFixedFooter) this.instance).getPrimaryButton();
            }

            public Builder setPrimaryButton(Button button) {
                copyOnWrite();
                ((CardFixedFooter) this.instance).setPrimaryButton(button);
                return this;
            }

            public Builder setPrimaryButton(Button.Builder builder) {
                copyOnWrite();
                ((CardFixedFooter) this.instance).setPrimaryButton(builder.build());
                return this;
            }

            public Builder mergePrimaryButton(Button button) {
                copyOnWrite();
                ((CardFixedFooter) this.instance).mergePrimaryButton(button);
                return this;
            }

            public Builder clearPrimaryButton() {
                copyOnWrite();
                ((CardFixedFooter) this.instance).clearPrimaryButton();
                return this;
            }

            @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
            public boolean hasSecondaryButton() {
                return ((CardFixedFooter) this.instance).hasSecondaryButton();
            }

            @Override // com.google.apps.card.v1.Card.CardFixedFooterOrBuilder
            public Button getSecondaryButton() {
                return ((CardFixedFooter) this.instance).getSecondaryButton();
            }

            public Builder setSecondaryButton(Button button) {
                copyOnWrite();
                ((CardFixedFooter) this.instance).setSecondaryButton(button);
                return this;
            }

            public Builder setSecondaryButton(Button.Builder builder) {
                copyOnWrite();
                ((CardFixedFooter) this.instance).setSecondaryButton(builder.build());
                return this;
            }

            public Builder mergeSecondaryButton(Button button) {
                copyOnWrite();
                ((CardFixedFooter) this.instance).mergeSecondaryButton(button);
                return this;
            }

            public Builder clearSecondaryButton() {
                copyOnWrite();
                ((CardFixedFooter) this.instance).clearSecondaryButton();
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
                    return new CardFixedFooter();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "primaryButton_", "secondaryButton_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CardFixedFooter> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CardFixedFooter.class) {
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
            CardFixedFooter cardFixedFooter = new CardFixedFooter();
            DEFAULT_INSTANCE = cardFixedFooter;
            GeneratedMessageLite.registerDefaultInstance(CardFixedFooter.class, cardFixedFooter);
        }

        public static CardFixedFooter getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CardFixedFooter> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public boolean hasHeader() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public CardHeader getHeader() {
        CardHeader cardHeader = this.header_;
        return cardHeader == null ? CardHeader.getDefaultInstance() : cardHeader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeader(CardHeader cardHeader) {
        Objects.requireNonNull(cardHeader);
        this.header_ = cardHeader;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHeader(CardHeader cardHeader) {
        Objects.requireNonNull(cardHeader);
        CardHeader cardHeader2 = this.header_;
        if (cardHeader2 != null && cardHeader2 != CardHeader.getDefaultInstance()) {
            this.header_ = CardHeader.newBuilder(this.header_).mergeFrom(cardHeader).buildPartial();
        } else {
            this.header_ = cardHeader;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeader() {
        this.header_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public List<Section> getSectionsList() {
        return this.sections_;
    }

    public List<? extends SectionOrBuilder> getSectionsOrBuilderList() {
        return this.sections_;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public int getSectionsCount() {
        return this.sections_.size();
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public Section getSections(int i) {
        return this.sections_.get(i);
    }

    public SectionOrBuilder getSectionsOrBuilder(int i) {
        return this.sections_.get(i);
    }

    private void ensureSectionsIsMutable() {
        Internal.ProtobufList<Section> protobufList = this.sections_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.sections_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSections(int i, Section section) {
        Objects.requireNonNull(section);
        ensureSectionsIsMutable();
        this.sections_.set(i, section);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSections(Section section) {
        Objects.requireNonNull(section);
        ensureSectionsIsMutable();
        this.sections_.add(section);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSections(int i, Section section) {
        Objects.requireNonNull(section);
        ensureSectionsIsMutable();
        this.sections_.add(i, section);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSections(Iterable<? extends Section> iterable) {
        ensureSectionsIsMutable();
        AbstractMessageLite.addAll(iterable, this.sections_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSections() {
        this.sections_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSections(int i) {
        ensureSectionsIsMutable();
        this.sections_.remove(i);
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public int getSectionDividerStyleValue() {
        return this.sectionDividerStyle_;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public DividerStyle getSectionDividerStyle() {
        DividerStyle dividerStyleForNumber = DividerStyle.forNumber(this.sectionDividerStyle_);
        return dividerStyleForNumber == null ? DividerStyle.UNRECOGNIZED : dividerStyleForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSectionDividerStyleValue(int i) {
        this.sectionDividerStyle_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSectionDividerStyle(DividerStyle dividerStyle) {
        this.sectionDividerStyle_ = dividerStyle.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSectionDividerStyle() {
        this.sectionDividerStyle_ = 0;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public List<CardAction> getCardActionsList() {
        return this.cardActions_;
    }

    public List<? extends CardActionOrBuilder> getCardActionsOrBuilderList() {
        return this.cardActions_;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public int getCardActionsCount() {
        return this.cardActions_.size();
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public CardAction getCardActions(int i) {
        return this.cardActions_.get(i);
    }

    public CardActionOrBuilder getCardActionsOrBuilder(int i) {
        return this.cardActions_.get(i);
    }

    private void ensureCardActionsIsMutable() {
        Internal.ProtobufList<CardAction> protobufList = this.cardActions_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.cardActions_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCardActions(int i, CardAction cardAction) {
        Objects.requireNonNull(cardAction);
        ensureCardActionsIsMutable();
        this.cardActions_.set(i, cardAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCardActions(CardAction cardAction) {
        Objects.requireNonNull(cardAction);
        ensureCardActionsIsMutable();
        this.cardActions_.add(cardAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCardActions(int i, CardAction cardAction) {
        Objects.requireNonNull(cardAction);
        ensureCardActionsIsMutable();
        this.cardActions_.add(i, cardAction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCardActions(Iterable<? extends CardAction> iterable) {
        ensureCardActionsIsMutable();
        AbstractMessageLite.addAll(iterable, this.cardActions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCardActions() {
        this.cardActions_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCardActions(int i) {
        ensureCardActionsIsMutable();
        this.cardActions_.remove(i);
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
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

    @Override // com.google.apps.card.v1.CardOrBuilder
    public boolean hasFixedFooter() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public CardFixedFooter getFixedFooter() {
        CardFixedFooter cardFixedFooter = this.fixedFooter_;
        return cardFixedFooter == null ? CardFixedFooter.getDefaultInstance() : cardFixedFooter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFixedFooter(CardFixedFooter cardFixedFooter) {
        Objects.requireNonNull(cardFixedFooter);
        this.fixedFooter_ = cardFixedFooter;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeFixedFooter(CardFixedFooter cardFixedFooter) {
        Objects.requireNonNull(cardFixedFooter);
        CardFixedFooter cardFixedFooter2 = this.fixedFooter_;
        if (cardFixedFooter2 != null && cardFixedFooter2 != CardFixedFooter.getDefaultInstance()) {
            this.fixedFooter_ = CardFixedFooter.newBuilder(this.fixedFooter_).mergeFrom(cardFixedFooter).buildPartial();
        } else {
            this.fixedFooter_ = cardFixedFooter;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFixedFooter() {
        this.fixedFooter_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public int getDisplayStyleValue() {
        return this.displayStyle_;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public DisplayStyle getDisplayStyle() {
        DisplayStyle displayStyleForNumber = DisplayStyle.forNumber(this.displayStyle_);
        return displayStyleForNumber == null ? DisplayStyle.UNRECOGNIZED : displayStyleForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayStyleValue(int i) {
        this.displayStyle_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayStyle(DisplayStyle displayStyle) {
        this.displayStyle_ = displayStyle.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDisplayStyle() {
        this.displayStyle_ = 0;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public boolean hasPeekCardHeader() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.apps.card.v1.CardOrBuilder
    public CardHeader getPeekCardHeader() {
        CardHeader cardHeader = this.peekCardHeader_;
        return cardHeader == null ? CardHeader.getDefaultInstance() : cardHeader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPeekCardHeader(CardHeader cardHeader) {
        Objects.requireNonNull(cardHeader);
        this.peekCardHeader_ = cardHeader;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePeekCardHeader(CardHeader cardHeader) {
        Objects.requireNonNull(cardHeader);
        CardHeader cardHeader2 = this.peekCardHeader_;
        if (cardHeader2 != null && cardHeader2 != CardHeader.getDefaultInstance()) {
            this.peekCardHeader_ = CardHeader.newBuilder(this.peekCardHeader_).mergeFrom(cardHeader).buildPartial();
        } else {
            this.peekCardHeader_ = cardHeader;
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPeekCardHeader() {
        this.peekCardHeader_ = null;
        this.bitField0_ &= -5;
    }

    public static Card parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Card parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Card parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Card parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Card parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Card parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Card parseFrom(InputStream inputStream) throws IOException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Card parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Card parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Card) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Card parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Card) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Card parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Card parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Card) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Card card) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(card);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Card, Builder> implements CardOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Card.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public boolean hasHeader() {
            return ((Card) this.instance).hasHeader();
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public CardHeader getHeader() {
            return ((Card) this.instance).getHeader();
        }

        public Builder setHeader(CardHeader cardHeader) {
            copyOnWrite();
            ((Card) this.instance).setHeader(cardHeader);
            return this;
        }

        public Builder setHeader(CardHeader.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).setHeader(builder.build());
            return this;
        }

        public Builder mergeHeader(CardHeader cardHeader) {
            copyOnWrite();
            ((Card) this.instance).mergeHeader(cardHeader);
            return this;
        }

        public Builder clearHeader() {
            copyOnWrite();
            ((Card) this.instance).clearHeader();
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public List<Section> getSectionsList() {
            return Collections.unmodifiableList(((Card) this.instance).getSectionsList());
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public int getSectionsCount() {
            return ((Card) this.instance).getSectionsCount();
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public Section getSections(int i) {
            return ((Card) this.instance).getSections(i);
        }

        public Builder setSections(int i, Section section) {
            copyOnWrite();
            ((Card) this.instance).setSections(i, section);
            return this;
        }

        public Builder setSections(int i, Section.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).setSections(i, builder.build());
            return this;
        }

        public Builder addSections(Section section) {
            copyOnWrite();
            ((Card) this.instance).addSections(section);
            return this;
        }

        public Builder addSections(int i, Section section) {
            copyOnWrite();
            ((Card) this.instance).addSections(i, section);
            return this;
        }

        public Builder addSections(Section.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).addSections(builder.build());
            return this;
        }

        public Builder addSections(int i, Section.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).addSections(i, builder.build());
            return this;
        }

        public Builder addAllSections(Iterable<? extends Section> iterable) {
            copyOnWrite();
            ((Card) this.instance).addAllSections(iterable);
            return this;
        }

        public Builder clearSections() {
            copyOnWrite();
            ((Card) this.instance).clearSections();
            return this;
        }

        public Builder removeSections(int i) {
            copyOnWrite();
            ((Card) this.instance).removeSections(i);
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public int getSectionDividerStyleValue() {
            return ((Card) this.instance).getSectionDividerStyleValue();
        }

        public Builder setSectionDividerStyleValue(int i) {
            copyOnWrite();
            ((Card) this.instance).setSectionDividerStyleValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public DividerStyle getSectionDividerStyle() {
            return ((Card) this.instance).getSectionDividerStyle();
        }

        public Builder setSectionDividerStyle(DividerStyle dividerStyle) {
            copyOnWrite();
            ((Card) this.instance).setSectionDividerStyle(dividerStyle);
            return this;
        }

        public Builder clearSectionDividerStyle() {
            copyOnWrite();
            ((Card) this.instance).clearSectionDividerStyle();
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public List<CardAction> getCardActionsList() {
            return Collections.unmodifiableList(((Card) this.instance).getCardActionsList());
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public int getCardActionsCount() {
            return ((Card) this.instance).getCardActionsCount();
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public CardAction getCardActions(int i) {
            return ((Card) this.instance).getCardActions(i);
        }

        public Builder setCardActions(int i, CardAction cardAction) {
            copyOnWrite();
            ((Card) this.instance).setCardActions(i, cardAction);
            return this;
        }

        public Builder setCardActions(int i, CardAction.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).setCardActions(i, builder.build());
            return this;
        }

        public Builder addCardActions(CardAction cardAction) {
            copyOnWrite();
            ((Card) this.instance).addCardActions(cardAction);
            return this;
        }

        public Builder addCardActions(int i, CardAction cardAction) {
            copyOnWrite();
            ((Card) this.instance).addCardActions(i, cardAction);
            return this;
        }

        public Builder addCardActions(CardAction.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).addCardActions(builder.build());
            return this;
        }

        public Builder addCardActions(int i, CardAction.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).addCardActions(i, builder.build());
            return this;
        }

        public Builder addAllCardActions(Iterable<? extends CardAction> iterable) {
            copyOnWrite();
            ((Card) this.instance).addAllCardActions(iterable);
            return this;
        }

        public Builder clearCardActions() {
            copyOnWrite();
            ((Card) this.instance).clearCardActions();
            return this;
        }

        public Builder removeCardActions(int i) {
            copyOnWrite();
            ((Card) this.instance).removeCardActions(i);
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public String getName() {
            return ((Card) this.instance).getName();
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public ByteString getNameBytes() {
            return ((Card) this.instance).getNameBytes();
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((Card) this.instance).setName(str);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((Card) this.instance).clearName();
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((Card) this.instance).setNameBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public boolean hasFixedFooter() {
            return ((Card) this.instance).hasFixedFooter();
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public CardFixedFooter getFixedFooter() {
            return ((Card) this.instance).getFixedFooter();
        }

        public Builder setFixedFooter(CardFixedFooter cardFixedFooter) {
            copyOnWrite();
            ((Card) this.instance).setFixedFooter(cardFixedFooter);
            return this;
        }

        public Builder setFixedFooter(CardFixedFooter.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).setFixedFooter(builder.build());
            return this;
        }

        public Builder mergeFixedFooter(CardFixedFooter cardFixedFooter) {
            copyOnWrite();
            ((Card) this.instance).mergeFixedFooter(cardFixedFooter);
            return this;
        }

        public Builder clearFixedFooter() {
            copyOnWrite();
            ((Card) this.instance).clearFixedFooter();
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public int getDisplayStyleValue() {
            return ((Card) this.instance).getDisplayStyleValue();
        }

        public Builder setDisplayStyleValue(int i) {
            copyOnWrite();
            ((Card) this.instance).setDisplayStyleValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public DisplayStyle getDisplayStyle() {
            return ((Card) this.instance).getDisplayStyle();
        }

        public Builder setDisplayStyle(DisplayStyle displayStyle) {
            copyOnWrite();
            ((Card) this.instance).setDisplayStyle(displayStyle);
            return this;
        }

        public Builder clearDisplayStyle() {
            copyOnWrite();
            ((Card) this.instance).clearDisplayStyle();
            return this;
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public boolean hasPeekCardHeader() {
            return ((Card) this.instance).hasPeekCardHeader();
        }

        @Override // com.google.apps.card.v1.CardOrBuilder
        public CardHeader getPeekCardHeader() {
            return ((Card) this.instance).getPeekCardHeader();
        }

        public Builder setPeekCardHeader(CardHeader cardHeader) {
            copyOnWrite();
            ((Card) this.instance).setPeekCardHeader(cardHeader);
            return this;
        }

        public Builder setPeekCardHeader(CardHeader.Builder builder) {
            copyOnWrite();
            ((Card) this.instance).setPeekCardHeader(builder.build());
            return this;
        }

        public Builder mergePeekCardHeader(CardHeader cardHeader) {
            copyOnWrite();
            ((Card) this.instance).mergePeekCardHeader(cardHeader);
            return this;
        }

        public Builder clearPeekCardHeader() {
            copyOnWrite();
            ((Card) this.instance).clearPeekCardHeader();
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
                return new Card();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\t\b\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b\u0004Ȉ\u0005ဉ\u0001\u0006\f\u0007ဉ\u0002\t\f", new Object[]{"bitField0_", "header_", "sections_", Section.class, "cardActions_", CardAction.class, "name_", "fixedFooter_", "displayStyle_", "peekCardHeader_", "sectionDividerStyle_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Card> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Card.class) {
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
        Card card = new Card();
        DEFAULT_INSTANCE = card;
        GeneratedMessageLite.registerDefaultInstance(Card.class, card);
    }

    public static Card getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Card> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
