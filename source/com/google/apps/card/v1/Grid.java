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
public final class Grid extends GeneratedMessageLite<Grid, Builder> implements GridOrBuilder {
    public static final int BORDER_STYLE_FIELD_NUMBER = 3;
    public static final int COLUMN_COUNT_FIELD_NUMBER = 4;
    private static final Grid DEFAULT_INSTANCE;
    public static final int ITEMS_FIELD_NUMBER = 2;
    public static final int ON_CLICK_FIELD_NUMBER = 5;
    private static volatile Parser<Grid> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 1;
    private int bitField0_;
    private BorderStyle borderStyle_;
    private int columnCount_;
    private OnClick onClick_;
    private String title_ = "";
    private Internal.ProtobufList<GridItem> items_ = emptyProtobufList();

    public interface GridItemOrBuilder extends MessageLiteOrBuilder {
        String getId();

        ByteString getIdBytes();

        ImageComponent getImage();

        GridItem.GridItemLayout getLayout();

        int getLayoutValue();

        String getSubtitle();

        ByteString getSubtitleBytes();

        String getTitle();

        ByteString getTitleBytes();

        boolean hasImage();
    }

    private Grid() {
    }

    public static final class GridItem extends GeneratedMessageLite<GridItem, Builder> implements GridItemOrBuilder {
        private static final GridItem DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int IMAGE_FIELD_NUMBER = 2;
        public static final int LAYOUT_FIELD_NUMBER = 9;
        private static volatile Parser<GridItem> PARSER = null;
        public static final int SUBTITLE_FIELD_NUMBER = 4;
        public static final int TITLE_FIELD_NUMBER = 3;
        private int bitField0_;
        private ImageComponent image_;
        private int layout_;
        private String id_ = "";
        private String title_ = "";
        private String subtitle_ = "";

        private GridItem() {
        }

        public enum GridItemLayout implements Internal.EnumLite {
            GRID_ITEM_LAYOUT_UNSPECIFIED(0),
            TEXT_BELOW(1),
            TEXT_ABOVE(2),
            UNRECOGNIZED(-1);

            public static final int GRID_ITEM_LAYOUT_UNSPECIFIED_VALUE = 0;
            public static final int TEXT_ABOVE_VALUE = 2;
            public static final int TEXT_BELOW_VALUE = 1;
            private static final Internal.EnumLiteMap<GridItemLayout> internalValueMap = new Internal.EnumLiteMap<GridItemLayout>() { // from class: com.google.apps.card.v1.Grid.GridItem.GridItemLayout.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public GridItemLayout findValueByNumber(int i) {
                    return GridItemLayout.forNumber(i);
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
            public static GridItemLayout valueOf(int i) {
                return forNumber(i);
            }

            public static GridItemLayout forNumber(int i) {
                if (i == 0) {
                    return GRID_ITEM_LAYOUT_UNSPECIFIED;
                }
                if (i == 1) {
                    return TEXT_BELOW;
                }
                if (i != 2) {
                    return null;
                }
                return TEXT_ABOVE;
            }

            public static Internal.EnumLiteMap<GridItemLayout> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return GridItemLayoutVerifier.INSTANCE;
            }

            private static final class GridItemLayoutVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new GridItemLayoutVerifier();

                private GridItemLayoutVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i) {
                    return GridItemLayout.forNumber(i) != null;
                }
            }

            GridItemLayout(int i) {
                this.value = i;
            }
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public String getId() {
            return this.id_;
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public ByteString getIdBytes() {
            return ByteString.copyFromUtf8(this.id_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(String str) {
            Objects.requireNonNull(str);
            this.id_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = getDefaultInstance().getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.id_ = byteString.toStringUtf8();
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public boolean hasImage() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public ImageComponent getImage() {
            ImageComponent imageComponent = this.image_;
            return imageComponent == null ? ImageComponent.getDefaultInstance() : imageComponent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setImage(ImageComponent imageComponent) {
            Objects.requireNonNull(imageComponent);
            this.image_ = imageComponent;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeImage(ImageComponent imageComponent) {
            Objects.requireNonNull(imageComponent);
            ImageComponent imageComponent2 = this.image_;
            if (imageComponent2 != null && imageComponent2 != ImageComponent.getDefaultInstance()) {
                this.image_ = ImageComponent.newBuilder(this.image_).mergeFrom(imageComponent).buildPartial();
            } else {
                this.image_ = imageComponent;
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearImage() {
            this.image_ = null;
            this.bitField0_ &= -2;
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public String getTitle() {
            return this.title_;
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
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

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public String getSubtitle() {
            return this.subtitle_;
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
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

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public int getLayoutValue() {
            return this.layout_;
        }

        @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
        public GridItemLayout getLayout() {
            GridItemLayout gridItemLayoutForNumber = GridItemLayout.forNumber(this.layout_);
            return gridItemLayoutForNumber == null ? GridItemLayout.UNRECOGNIZED : gridItemLayoutForNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLayoutValue(int i) {
            this.layout_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLayout(GridItemLayout gridItemLayout) {
            this.layout_ = gridItemLayout.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLayout() {
            this.layout_ = 0;
        }

        public static GridItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static GridItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GridItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static GridItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GridItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GridItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GridItem parseFrom(InputStream inputStream) throws IOException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GridItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GridItem parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GridItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GridItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GridItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GridItem parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GridItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GridItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(GridItem gridItem) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(gridItem);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<GridItem, Builder> implements GridItemOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GridItem.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public String getId() {
                return ((GridItem) this.instance).getId();
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public ByteString getIdBytes() {
                return ((GridItem) this.instance).getIdBytes();
            }

            public Builder setId(String str) {
                copyOnWrite();
                ((GridItem) this.instance).setId(str);
                return this;
            }

            public Builder clearId() {
                copyOnWrite();
                ((GridItem) this.instance).clearId();
                return this;
            }

            public Builder setIdBytes(ByteString byteString) {
                copyOnWrite();
                ((GridItem) this.instance).setIdBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public boolean hasImage() {
                return ((GridItem) this.instance).hasImage();
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public ImageComponent getImage() {
                return ((GridItem) this.instance).getImage();
            }

            public Builder setImage(ImageComponent imageComponent) {
                copyOnWrite();
                ((GridItem) this.instance).setImage(imageComponent);
                return this;
            }

            public Builder setImage(ImageComponent.Builder builder) {
                copyOnWrite();
                ((GridItem) this.instance).setImage(builder.build());
                return this;
            }

            public Builder mergeImage(ImageComponent imageComponent) {
                copyOnWrite();
                ((GridItem) this.instance).mergeImage(imageComponent);
                return this;
            }

            public Builder clearImage() {
                copyOnWrite();
                ((GridItem) this.instance).clearImage();
                return this;
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public String getTitle() {
                return ((GridItem) this.instance).getTitle();
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public ByteString getTitleBytes() {
                return ((GridItem) this.instance).getTitleBytes();
            }

            public Builder setTitle(String str) {
                copyOnWrite();
                ((GridItem) this.instance).setTitle(str);
                return this;
            }

            public Builder clearTitle() {
                copyOnWrite();
                ((GridItem) this.instance).clearTitle();
                return this;
            }

            public Builder setTitleBytes(ByteString byteString) {
                copyOnWrite();
                ((GridItem) this.instance).setTitleBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public String getSubtitle() {
                return ((GridItem) this.instance).getSubtitle();
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public ByteString getSubtitleBytes() {
                return ((GridItem) this.instance).getSubtitleBytes();
            }

            public Builder setSubtitle(String str) {
                copyOnWrite();
                ((GridItem) this.instance).setSubtitle(str);
                return this;
            }

            public Builder clearSubtitle() {
                copyOnWrite();
                ((GridItem) this.instance).clearSubtitle();
                return this;
            }

            public Builder setSubtitleBytes(ByteString byteString) {
                copyOnWrite();
                ((GridItem) this.instance).setSubtitleBytes(byteString);
                return this;
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public int getLayoutValue() {
                return ((GridItem) this.instance).getLayoutValue();
            }

            public Builder setLayoutValue(int i) {
                copyOnWrite();
                ((GridItem) this.instance).setLayoutValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Grid.GridItemOrBuilder
            public GridItemLayout getLayout() {
                return ((GridItem) this.instance).getLayout();
            }

            public Builder setLayout(GridItemLayout gridItemLayout) {
                copyOnWrite();
                ((GridItem) this.instance).setLayout(gridItemLayout);
                return this;
            }

            public Builder clearLayout() {
                copyOnWrite();
                ((GridItem) this.instance).clearLayout();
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
                    return new GridItem();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\t\u0005\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003Ȉ\u0004Ȉ\t\f", new Object[]{"bitField0_", "id_", "image_", "title_", "subtitle_", "layout_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GridItem> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GridItem.class) {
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
            GridItem gridItem = new GridItem();
            DEFAULT_INSTANCE = gridItem;
            GeneratedMessageLite.registerDefaultInstance(GridItem.class, gridItem);
        }

        public static GridItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<GridItem> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Grid$1, reason: invalid class name */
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

    @Override // com.google.apps.card.v1.GridOrBuilder
    public String getTitle() {
        return this.title_;
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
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

    @Override // com.google.apps.card.v1.GridOrBuilder
    public List<GridItem> getItemsList() {
        return this.items_;
    }

    public List<? extends GridItemOrBuilder> getItemsOrBuilderList() {
        return this.items_;
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
    public int getItemsCount() {
        return this.items_.size();
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
    public GridItem getItems(int i) {
        return this.items_.get(i);
    }

    public GridItemOrBuilder getItemsOrBuilder(int i) {
        return this.items_.get(i);
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<GridItem> protobufList = this.items_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItems(int i, GridItem gridItem) {
        Objects.requireNonNull(gridItem);
        ensureItemsIsMutable();
        this.items_.set(i, gridItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(GridItem gridItem) {
        Objects.requireNonNull(gridItem);
        ensureItemsIsMutable();
        this.items_.add(gridItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(int i, GridItem gridItem) {
        Objects.requireNonNull(gridItem);
        ensureItemsIsMutable();
        this.items_.add(i, gridItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItems(Iterable<? extends GridItem> iterable) {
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

    @Override // com.google.apps.card.v1.GridOrBuilder
    public boolean hasBorderStyle() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
    public BorderStyle getBorderStyle() {
        BorderStyle borderStyle = this.borderStyle_;
        return borderStyle == null ? BorderStyle.getDefaultInstance() : borderStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBorderStyle(BorderStyle borderStyle) {
        Objects.requireNonNull(borderStyle);
        this.borderStyle_ = borderStyle;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBorderStyle(BorderStyle borderStyle) {
        Objects.requireNonNull(borderStyle);
        BorderStyle borderStyle2 = this.borderStyle_;
        if (borderStyle2 != null && borderStyle2 != BorderStyle.getDefaultInstance()) {
            this.borderStyle_ = BorderStyle.newBuilder(this.borderStyle_).mergeFrom(borderStyle).buildPartial();
        } else {
            this.borderStyle_ = borderStyle;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBorderStyle() {
        this.borderStyle_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
    public int getColumnCount() {
        return this.columnCount_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColumnCount(int i) {
        this.columnCount_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColumnCount() {
        this.columnCount_ = 0;
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
    public boolean hasOnClick() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.GridOrBuilder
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

    public static Grid parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Grid parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Grid parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Grid parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Grid parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Grid parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Grid parseFrom(InputStream inputStream) throws IOException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Grid parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Grid parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Grid) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Grid parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Grid) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Grid parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Grid parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Grid) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Grid grid) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(grid);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Grid, Builder> implements GridOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Grid.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public String getTitle() {
            return ((Grid) this.instance).getTitle();
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public ByteString getTitleBytes() {
            return ((Grid) this.instance).getTitleBytes();
        }

        public Builder setTitle(String str) {
            copyOnWrite();
            ((Grid) this.instance).setTitle(str);
            return this;
        }

        public Builder clearTitle() {
            copyOnWrite();
            ((Grid) this.instance).clearTitle();
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) {
            copyOnWrite();
            ((Grid) this.instance).setTitleBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public List<GridItem> getItemsList() {
            return Collections.unmodifiableList(((Grid) this.instance).getItemsList());
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public int getItemsCount() {
            return ((Grid) this.instance).getItemsCount();
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public GridItem getItems(int i) {
            return ((Grid) this.instance).getItems(i);
        }

        public Builder setItems(int i, GridItem gridItem) {
            copyOnWrite();
            ((Grid) this.instance).setItems(i, gridItem);
            return this;
        }

        public Builder setItems(int i, GridItem.Builder builder) {
            copyOnWrite();
            ((Grid) this.instance).setItems(i, builder.build());
            return this;
        }

        public Builder addItems(GridItem gridItem) {
            copyOnWrite();
            ((Grid) this.instance).addItems(gridItem);
            return this;
        }

        public Builder addItems(int i, GridItem gridItem) {
            copyOnWrite();
            ((Grid) this.instance).addItems(i, gridItem);
            return this;
        }

        public Builder addItems(GridItem.Builder builder) {
            copyOnWrite();
            ((Grid) this.instance).addItems(builder.build());
            return this;
        }

        public Builder addItems(int i, GridItem.Builder builder) {
            copyOnWrite();
            ((Grid) this.instance).addItems(i, builder.build());
            return this;
        }

        public Builder addAllItems(Iterable<? extends GridItem> iterable) {
            copyOnWrite();
            ((Grid) this.instance).addAllItems(iterable);
            return this;
        }

        public Builder clearItems() {
            copyOnWrite();
            ((Grid) this.instance).clearItems();
            return this;
        }

        public Builder removeItems(int i) {
            copyOnWrite();
            ((Grid) this.instance).removeItems(i);
            return this;
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public boolean hasBorderStyle() {
            return ((Grid) this.instance).hasBorderStyle();
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public BorderStyle getBorderStyle() {
            return ((Grid) this.instance).getBorderStyle();
        }

        public Builder setBorderStyle(BorderStyle borderStyle) {
            copyOnWrite();
            ((Grid) this.instance).setBorderStyle(borderStyle);
            return this;
        }

        public Builder setBorderStyle(BorderStyle.Builder builder) {
            copyOnWrite();
            ((Grid) this.instance).setBorderStyle(builder.build());
            return this;
        }

        public Builder mergeBorderStyle(BorderStyle borderStyle) {
            copyOnWrite();
            ((Grid) this.instance).mergeBorderStyle(borderStyle);
            return this;
        }

        public Builder clearBorderStyle() {
            copyOnWrite();
            ((Grid) this.instance).clearBorderStyle();
            return this;
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public int getColumnCount() {
            return ((Grid) this.instance).getColumnCount();
        }

        public Builder setColumnCount(int i) {
            copyOnWrite();
            ((Grid) this.instance).setColumnCount(i);
            return this;
        }

        public Builder clearColumnCount() {
            copyOnWrite();
            ((Grid) this.instance).clearColumnCount();
            return this;
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public boolean hasOnClick() {
            return ((Grid) this.instance).hasOnClick();
        }

        @Override // com.google.apps.card.v1.GridOrBuilder
        public OnClick getOnClick() {
            return ((Grid) this.instance).getOnClick();
        }

        public Builder setOnClick(OnClick onClick) {
            copyOnWrite();
            ((Grid) this.instance).setOnClick(onClick);
            return this;
        }

        public Builder setOnClick(OnClick.Builder builder) {
            copyOnWrite();
            ((Grid) this.instance).setOnClick(builder.build());
            return this;
        }

        public Builder mergeOnClick(OnClick onClick) {
            copyOnWrite();
            ((Grid) this.instance).mergeOnClick(onClick);
            return this;
        }

        public Builder clearOnClick() {
            copyOnWrite();
            ((Grid) this.instance).clearOnClick();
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
                return new Grid();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003ဉ\u0000\u0004\u0004\u0005ဉ\u0001", new Object[]{"bitField0_", "title_", "items_", GridItem.class, "borderStyle_", "columnCount_", "onClick_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Grid> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Grid.class) {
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
        Grid grid = new Grid();
        DEFAULT_INSTANCE = grid;
        GeneratedMessageLite.registerDefaultInstance(Grid.class, grid);
    }

    public static Grid getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Grid> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
