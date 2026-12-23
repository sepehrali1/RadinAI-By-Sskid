package com.google.apps.card.v1;

import com.google.protobuf.AbstractMessageLite;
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
public final class Widget extends GeneratedMessageLite<Widget, Builder> implements WidgetOrBuilder {
    public static final int BUTTON_LIST_FIELD_NUMBER = 4;
    public static final int CAROUSEL_FIELD_NUMBER = 13;
    public static final int CHIP_LIST_FIELD_NUMBER = 14;
    public static final int COLUMNS_FIELD_NUMBER = 11;
    public static final int DATE_TIME_PICKER_FIELD_NUMBER = 7;
    public static final int DECORATED_TEXT_FIELD_NUMBER = 3;
    private static final Widget DEFAULT_INSTANCE;
    public static final int DIVIDER_FIELD_NUMBER = 9;
    public static final int GRID_FIELD_NUMBER = 10;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 8;
    public static final int IMAGE_FIELD_NUMBER = 2;
    private static volatile Parser<Widget> PARSER = null;
    public static final int SELECTION_INPUT_FIELD_NUMBER = 6;
    public static final int TEXT_INPUT_FIELD_NUMBER = 5;
    public static final int TEXT_PARAGRAPH_FIELD_NUMBER = 1;
    private int dataCase_ = 0;
    private Object data_;
    private int horizontalAlignment_;

    private Widget() {
    }

    public enum ImageType implements Internal.EnumLite {
        SQUARE(0),
        CIRCLE(1),
        UNRECOGNIZED(-1);

        public static final int CIRCLE_VALUE = 1;
        public static final int SQUARE_VALUE = 0;
        private static final Internal.EnumLiteMap<ImageType> internalValueMap = new Internal.EnumLiteMap<ImageType>() { // from class: com.google.apps.card.v1.Widget.ImageType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ImageType findValueByNumber(int i) {
                return ImageType.forNumber(i);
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
        public static ImageType valueOf(int i) {
            return forNumber(i);
        }

        public static ImageType forNumber(int i) {
            if (i == 0) {
                return SQUARE;
            }
            if (i != 1) {
                return null;
            }
            return CIRCLE;
        }

        public static Internal.EnumLiteMap<ImageType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ImageTypeVerifier.INSTANCE;
        }

        private static final class ImageTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ImageTypeVerifier();

            private ImageTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ImageType.forNumber(i) != null;
            }
        }

        ImageType(int i) {
            this.value = i;
        }
    }

    public enum HorizontalAlignment implements Internal.EnumLite {
        HORIZONTAL_ALIGNMENT_UNSPECIFIED(0),
        START(1),
        CENTER(2),
        END(3),
        UNRECOGNIZED(-1);

        public static final int CENTER_VALUE = 2;
        public static final int END_VALUE = 3;
        public static final int HORIZONTAL_ALIGNMENT_UNSPECIFIED_VALUE = 0;
        public static final int START_VALUE = 1;
        private static final Internal.EnumLiteMap<HorizontalAlignment> internalValueMap = new Internal.EnumLiteMap<HorizontalAlignment>() { // from class: com.google.apps.card.v1.Widget.HorizontalAlignment.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public HorizontalAlignment findValueByNumber(int i) {
                return HorizontalAlignment.forNumber(i);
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
        public static HorizontalAlignment valueOf(int i) {
            return forNumber(i);
        }

        public static HorizontalAlignment forNumber(int i) {
            if (i == 0) {
                return HORIZONTAL_ALIGNMENT_UNSPECIFIED;
            }
            if (i == 1) {
                return START;
            }
            if (i == 2) {
                return CENTER;
            }
            if (i != 3) {
                return null;
            }
            return END;
        }

        public static Internal.EnumLiteMap<HorizontalAlignment> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return HorizontalAlignmentVerifier.INSTANCE;
        }

        private static final class HorizontalAlignmentVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new HorizontalAlignmentVerifier();

            private HorizontalAlignmentVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return HorizontalAlignment.forNumber(i) != null;
            }
        }

        HorizontalAlignment(int i) {
            this.value = i;
        }
    }

    public enum VerticalAlignment implements Internal.EnumLite {
        VERTICAL_ALIGNMENT_UNSPECIFIED(0),
        TOP(1),
        MIDDLE(2),
        BOTTOM(3),
        UNRECOGNIZED(-1);

        public static final int BOTTOM_VALUE = 3;
        public static final int MIDDLE_VALUE = 2;
        public static final int TOP_VALUE = 1;
        public static final int VERTICAL_ALIGNMENT_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<VerticalAlignment> internalValueMap = new Internal.EnumLiteMap<VerticalAlignment>() { // from class: com.google.apps.card.v1.Widget.VerticalAlignment.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public VerticalAlignment findValueByNumber(int i) {
                return VerticalAlignment.forNumber(i);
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
        public static VerticalAlignment valueOf(int i) {
            return forNumber(i);
        }

        public static VerticalAlignment forNumber(int i) {
            if (i == 0) {
                return VERTICAL_ALIGNMENT_UNSPECIFIED;
            }
            if (i == 1) {
                return TOP;
            }
            if (i == 2) {
                return MIDDLE;
            }
            if (i != 3) {
                return null;
            }
            return BOTTOM;
        }

        public static Internal.EnumLiteMap<VerticalAlignment> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return VerticalAlignmentVerifier.INSTANCE;
        }

        private static final class VerticalAlignmentVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new VerticalAlignmentVerifier();

            private VerticalAlignmentVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return VerticalAlignment.forNumber(i) != null;
            }
        }

        VerticalAlignment(int i) {
            this.value = i;
        }
    }

    public enum DataCase implements AbstractMessageLite.InternalOneOfEnum {
        TEXT_PARAGRAPH(1),
        IMAGE(2),
        DECORATED_TEXT(3),
        BUTTON_LIST(4),
        TEXT_INPUT(5),
        SELECTION_INPUT(6),
        DATE_TIME_PICKER(7),
        DIVIDER(9),
        GRID(10),
        COLUMNS(11),
        CAROUSEL(13),
        CHIP_LIST(14),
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
            switch (i) {
                case 0:
                    return DATA_NOT_SET;
                case 1:
                    return TEXT_PARAGRAPH;
                case 2:
                    return IMAGE;
                case 3:
                    return DECORATED_TEXT;
                case 4:
                    return BUTTON_LIST;
                case 5:
                    return TEXT_INPUT;
                case 6:
                    return SELECTION_INPUT;
                case 7:
                    return DATE_TIME_PICKER;
                case 8:
                case 12:
                default:
                    return null;
                case 9:
                    return DIVIDER;
                case 10:
                    return GRID;
                case 11:
                    return COLUMNS;
                case 13:
                    return CAROUSEL;
                case 14:
                    return CHIP_LIST;
            }
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public DataCase getDataCase() {
        return DataCase.forNumber(this.dataCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearData() {
        this.dataCase_ = 0;
        this.data_ = null;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasTextParagraph() {
        return this.dataCase_ == 1;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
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

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasImage() {
        return this.dataCase_ == 2;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public Image getImage() {
        if (this.dataCase_ == 2) {
            return (Image) this.data_;
        }
        return Image.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImage(Image image) {
        Objects.requireNonNull(image);
        this.data_ = image;
        this.dataCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeImage(Image image) {
        Objects.requireNonNull(image);
        if (this.dataCase_ == 2 && this.data_ != Image.getDefaultInstance()) {
            this.data_ = Image.newBuilder((Image) this.data_).mergeFrom(image).buildPartial();
        } else {
            this.data_ = image;
        }
        this.dataCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImage() {
        if (this.dataCase_ == 2) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasDecoratedText() {
        return this.dataCase_ == 3;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public DecoratedText getDecoratedText() {
        if (this.dataCase_ == 3) {
            return (DecoratedText) this.data_;
        }
        return DecoratedText.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDecoratedText(DecoratedText decoratedText) {
        Objects.requireNonNull(decoratedText);
        this.data_ = decoratedText;
        this.dataCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDecoratedText(DecoratedText decoratedText) {
        Objects.requireNonNull(decoratedText);
        if (this.dataCase_ == 3 && this.data_ != DecoratedText.getDefaultInstance()) {
            this.data_ = DecoratedText.newBuilder((DecoratedText) this.data_).mergeFrom(decoratedText).buildPartial();
        } else {
            this.data_ = decoratedText;
        }
        this.dataCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDecoratedText() {
        if (this.dataCase_ == 3) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasButtonList() {
        return this.dataCase_ == 4;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public ButtonList getButtonList() {
        if (this.dataCase_ == 4) {
            return (ButtonList) this.data_;
        }
        return ButtonList.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonList(ButtonList buttonList) {
        Objects.requireNonNull(buttonList);
        this.data_ = buttonList;
        this.dataCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeButtonList(ButtonList buttonList) {
        Objects.requireNonNull(buttonList);
        if (this.dataCase_ == 4 && this.data_ != ButtonList.getDefaultInstance()) {
            this.data_ = ButtonList.newBuilder((ButtonList) this.data_).mergeFrom(buttonList).buildPartial();
        } else {
            this.data_ = buttonList;
        }
        this.dataCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearButtonList() {
        if (this.dataCase_ == 4) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasTextInput() {
        return this.dataCase_ == 5;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public TextInput getTextInput() {
        if (this.dataCase_ == 5) {
            return (TextInput) this.data_;
        }
        return TextInput.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextInput(TextInput textInput) {
        Objects.requireNonNull(textInput);
        this.data_ = textInput;
        this.dataCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTextInput(TextInput textInput) {
        Objects.requireNonNull(textInput);
        if (this.dataCase_ == 5 && this.data_ != TextInput.getDefaultInstance()) {
            this.data_ = TextInput.newBuilder((TextInput) this.data_).mergeFrom(textInput).buildPartial();
        } else {
            this.data_ = textInput;
        }
        this.dataCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTextInput() {
        if (this.dataCase_ == 5) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasSelectionInput() {
        return this.dataCase_ == 6;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public SelectionInput getSelectionInput() {
        if (this.dataCase_ == 6) {
            return (SelectionInput) this.data_;
        }
        return SelectionInput.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectionInput(SelectionInput selectionInput) {
        Objects.requireNonNull(selectionInput);
        this.data_ = selectionInput;
        this.dataCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSelectionInput(SelectionInput selectionInput) {
        Objects.requireNonNull(selectionInput);
        if (this.dataCase_ == 6 && this.data_ != SelectionInput.getDefaultInstance()) {
            this.data_ = SelectionInput.newBuilder((SelectionInput) this.data_).mergeFrom(selectionInput).buildPartial();
        } else {
            this.data_ = selectionInput;
        }
        this.dataCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelectionInput() {
        if (this.dataCase_ == 6) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasDateTimePicker() {
        return this.dataCase_ == 7;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public DateTimePicker getDateTimePicker() {
        if (this.dataCase_ == 7) {
            return (DateTimePicker) this.data_;
        }
        return DateTimePicker.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDateTimePicker(DateTimePicker dateTimePicker) {
        Objects.requireNonNull(dateTimePicker);
        this.data_ = dateTimePicker;
        this.dataCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDateTimePicker(DateTimePicker dateTimePicker) {
        Objects.requireNonNull(dateTimePicker);
        if (this.dataCase_ == 7 && this.data_ != DateTimePicker.getDefaultInstance()) {
            this.data_ = DateTimePicker.newBuilder((DateTimePicker) this.data_).mergeFrom(dateTimePicker).buildPartial();
        } else {
            this.data_ = dateTimePicker;
        }
        this.dataCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDateTimePicker() {
        if (this.dataCase_ == 7) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasDivider() {
        return this.dataCase_ == 9;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public Divider getDivider() {
        if (this.dataCase_ == 9) {
            return (Divider) this.data_;
        }
        return Divider.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDivider(Divider divider) {
        Objects.requireNonNull(divider);
        this.data_ = divider;
        this.dataCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDivider(Divider divider) {
        Objects.requireNonNull(divider);
        if (this.dataCase_ == 9 && this.data_ != Divider.getDefaultInstance()) {
            this.data_ = Divider.newBuilder((Divider) this.data_).mergeFrom(divider).buildPartial();
        } else {
            this.data_ = divider;
        }
        this.dataCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDivider() {
        if (this.dataCase_ == 9) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasGrid() {
        return this.dataCase_ == 10;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public Grid getGrid() {
        if (this.dataCase_ == 10) {
            return (Grid) this.data_;
        }
        return Grid.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGrid(Grid grid) {
        Objects.requireNonNull(grid);
        this.data_ = grid;
        this.dataCase_ = 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeGrid(Grid grid) {
        Objects.requireNonNull(grid);
        if (this.dataCase_ == 10 && this.data_ != Grid.getDefaultInstance()) {
            this.data_ = Grid.newBuilder((Grid) this.data_).mergeFrom(grid).buildPartial();
        } else {
            this.data_ = grid;
        }
        this.dataCase_ = 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGrid() {
        if (this.dataCase_ == 10) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasColumns() {
        return this.dataCase_ == 11;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public Columns getColumns() {
        if (this.dataCase_ == 11) {
            return (Columns) this.data_;
        }
        return Columns.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColumns(Columns columns) {
        Objects.requireNonNull(columns);
        this.data_ = columns;
        this.dataCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeColumns(Columns columns) {
        Objects.requireNonNull(columns);
        if (this.dataCase_ == 11 && this.data_ != Columns.getDefaultInstance()) {
            this.data_ = Columns.newBuilder((Columns) this.data_).mergeFrom(columns).buildPartial();
        } else {
            this.data_ = columns;
        }
        this.dataCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColumns() {
        if (this.dataCase_ == 11) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasCarousel() {
        return this.dataCase_ == 13;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public Carousel getCarousel() {
        if (this.dataCase_ == 13) {
            return (Carousel) this.data_;
        }
        return Carousel.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCarousel(Carousel carousel) {
        Objects.requireNonNull(carousel);
        this.data_ = carousel;
        this.dataCase_ = 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCarousel(Carousel carousel) {
        Objects.requireNonNull(carousel);
        if (this.dataCase_ == 13 && this.data_ != Carousel.getDefaultInstance()) {
            this.data_ = Carousel.newBuilder((Carousel) this.data_).mergeFrom(carousel).buildPartial();
        } else {
            this.data_ = carousel;
        }
        this.dataCase_ = 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCarousel() {
        if (this.dataCase_ == 13) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public boolean hasChipList() {
        return this.dataCase_ == 14;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public ChipList getChipList() {
        if (this.dataCase_ == 14) {
            return (ChipList) this.data_;
        }
        return ChipList.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChipList(ChipList chipList) {
        Objects.requireNonNull(chipList);
        this.data_ = chipList;
        this.dataCase_ = 14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeChipList(ChipList chipList) {
        Objects.requireNonNull(chipList);
        if (this.dataCase_ == 14 && this.data_ != ChipList.getDefaultInstance()) {
            this.data_ = ChipList.newBuilder((ChipList) this.data_).mergeFrom(chipList).buildPartial();
        } else {
            this.data_ = chipList;
        }
        this.dataCase_ = 14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChipList() {
        if (this.dataCase_ == 14) {
            this.dataCase_ = 0;
            this.data_ = null;
        }
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public int getHorizontalAlignmentValue() {
        return this.horizontalAlignment_;
    }

    @Override // com.google.apps.card.v1.WidgetOrBuilder
    public HorizontalAlignment getHorizontalAlignment() {
        HorizontalAlignment horizontalAlignmentForNumber = HorizontalAlignment.forNumber(this.horizontalAlignment_);
        return horizontalAlignmentForNumber == null ? HorizontalAlignment.UNRECOGNIZED : horizontalAlignmentForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorizontalAlignmentValue(int i) {
        this.horizontalAlignment_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorizontalAlignment(HorizontalAlignment horizontalAlignment) {
        this.horizontalAlignment_ = horizontalAlignment.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHorizontalAlignment() {
        this.horizontalAlignment_ = 0;
    }

    public static Widget parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Widget parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Widget parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Widget parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Widget parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Widget parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Widget parseFrom(InputStream inputStream) throws IOException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Widget parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Widget parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Widget) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Widget parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Widget) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Widget parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Widget parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Widget) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Widget widget) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(widget);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Widget, Builder> implements WidgetOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Widget.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public DataCase getDataCase() {
            return ((Widget) this.instance).getDataCase();
        }

        public Builder clearData() {
            copyOnWrite();
            ((Widget) this.instance).clearData();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasTextParagraph() {
            return ((Widget) this.instance).hasTextParagraph();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public TextParagraph getTextParagraph() {
            return ((Widget) this.instance).getTextParagraph();
        }

        public Builder setTextParagraph(TextParagraph textParagraph) {
            copyOnWrite();
            ((Widget) this.instance).setTextParagraph(textParagraph);
            return this;
        }

        public Builder setTextParagraph(TextParagraph.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setTextParagraph(builder.build());
            return this;
        }

        public Builder mergeTextParagraph(TextParagraph textParagraph) {
            copyOnWrite();
            ((Widget) this.instance).mergeTextParagraph(textParagraph);
            return this;
        }

        public Builder clearTextParagraph() {
            copyOnWrite();
            ((Widget) this.instance).clearTextParagraph();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasImage() {
            return ((Widget) this.instance).hasImage();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public Image getImage() {
            return ((Widget) this.instance).getImage();
        }

        public Builder setImage(Image image) {
            copyOnWrite();
            ((Widget) this.instance).setImage(image);
            return this;
        }

        public Builder setImage(Image.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setImage(builder.build());
            return this;
        }

        public Builder mergeImage(Image image) {
            copyOnWrite();
            ((Widget) this.instance).mergeImage(image);
            return this;
        }

        public Builder clearImage() {
            copyOnWrite();
            ((Widget) this.instance).clearImage();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasDecoratedText() {
            return ((Widget) this.instance).hasDecoratedText();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public DecoratedText getDecoratedText() {
            return ((Widget) this.instance).getDecoratedText();
        }

        public Builder setDecoratedText(DecoratedText decoratedText) {
            copyOnWrite();
            ((Widget) this.instance).setDecoratedText(decoratedText);
            return this;
        }

        public Builder setDecoratedText(DecoratedText.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setDecoratedText(builder.build());
            return this;
        }

        public Builder mergeDecoratedText(DecoratedText decoratedText) {
            copyOnWrite();
            ((Widget) this.instance).mergeDecoratedText(decoratedText);
            return this;
        }

        public Builder clearDecoratedText() {
            copyOnWrite();
            ((Widget) this.instance).clearDecoratedText();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasButtonList() {
            return ((Widget) this.instance).hasButtonList();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public ButtonList getButtonList() {
            return ((Widget) this.instance).getButtonList();
        }

        public Builder setButtonList(ButtonList buttonList) {
            copyOnWrite();
            ((Widget) this.instance).setButtonList(buttonList);
            return this;
        }

        public Builder setButtonList(ButtonList.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setButtonList(builder.build());
            return this;
        }

        public Builder mergeButtonList(ButtonList buttonList) {
            copyOnWrite();
            ((Widget) this.instance).mergeButtonList(buttonList);
            return this;
        }

        public Builder clearButtonList() {
            copyOnWrite();
            ((Widget) this.instance).clearButtonList();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasTextInput() {
            return ((Widget) this.instance).hasTextInput();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public TextInput getTextInput() {
            return ((Widget) this.instance).getTextInput();
        }

        public Builder setTextInput(TextInput textInput) {
            copyOnWrite();
            ((Widget) this.instance).setTextInput(textInput);
            return this;
        }

        public Builder setTextInput(TextInput.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setTextInput(builder.build());
            return this;
        }

        public Builder mergeTextInput(TextInput textInput) {
            copyOnWrite();
            ((Widget) this.instance).mergeTextInput(textInput);
            return this;
        }

        public Builder clearTextInput() {
            copyOnWrite();
            ((Widget) this.instance).clearTextInput();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasSelectionInput() {
            return ((Widget) this.instance).hasSelectionInput();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public SelectionInput getSelectionInput() {
            return ((Widget) this.instance).getSelectionInput();
        }

        public Builder setSelectionInput(SelectionInput selectionInput) {
            copyOnWrite();
            ((Widget) this.instance).setSelectionInput(selectionInput);
            return this;
        }

        public Builder setSelectionInput(SelectionInput.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setSelectionInput(builder.build());
            return this;
        }

        public Builder mergeSelectionInput(SelectionInput selectionInput) {
            copyOnWrite();
            ((Widget) this.instance).mergeSelectionInput(selectionInput);
            return this;
        }

        public Builder clearSelectionInput() {
            copyOnWrite();
            ((Widget) this.instance).clearSelectionInput();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasDateTimePicker() {
            return ((Widget) this.instance).hasDateTimePicker();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public DateTimePicker getDateTimePicker() {
            return ((Widget) this.instance).getDateTimePicker();
        }

        public Builder setDateTimePicker(DateTimePicker dateTimePicker) {
            copyOnWrite();
            ((Widget) this.instance).setDateTimePicker(dateTimePicker);
            return this;
        }

        public Builder setDateTimePicker(DateTimePicker.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setDateTimePicker(builder.build());
            return this;
        }

        public Builder mergeDateTimePicker(DateTimePicker dateTimePicker) {
            copyOnWrite();
            ((Widget) this.instance).mergeDateTimePicker(dateTimePicker);
            return this;
        }

        public Builder clearDateTimePicker() {
            copyOnWrite();
            ((Widget) this.instance).clearDateTimePicker();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasDivider() {
            return ((Widget) this.instance).hasDivider();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public Divider getDivider() {
            return ((Widget) this.instance).getDivider();
        }

        public Builder setDivider(Divider divider) {
            copyOnWrite();
            ((Widget) this.instance).setDivider(divider);
            return this;
        }

        public Builder setDivider(Divider.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setDivider(builder.build());
            return this;
        }

        public Builder mergeDivider(Divider divider) {
            copyOnWrite();
            ((Widget) this.instance).mergeDivider(divider);
            return this;
        }

        public Builder clearDivider() {
            copyOnWrite();
            ((Widget) this.instance).clearDivider();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasGrid() {
            return ((Widget) this.instance).hasGrid();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public Grid getGrid() {
            return ((Widget) this.instance).getGrid();
        }

        public Builder setGrid(Grid grid) {
            copyOnWrite();
            ((Widget) this.instance).setGrid(grid);
            return this;
        }

        public Builder setGrid(Grid.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setGrid(builder.build());
            return this;
        }

        public Builder mergeGrid(Grid grid) {
            copyOnWrite();
            ((Widget) this.instance).mergeGrid(grid);
            return this;
        }

        public Builder clearGrid() {
            copyOnWrite();
            ((Widget) this.instance).clearGrid();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasColumns() {
            return ((Widget) this.instance).hasColumns();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public Columns getColumns() {
            return ((Widget) this.instance).getColumns();
        }

        public Builder setColumns(Columns columns) {
            copyOnWrite();
            ((Widget) this.instance).setColumns(columns);
            return this;
        }

        public Builder setColumns(Columns.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setColumns(builder.build());
            return this;
        }

        public Builder mergeColumns(Columns columns) {
            copyOnWrite();
            ((Widget) this.instance).mergeColumns(columns);
            return this;
        }

        public Builder clearColumns() {
            copyOnWrite();
            ((Widget) this.instance).clearColumns();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasCarousel() {
            return ((Widget) this.instance).hasCarousel();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public Carousel getCarousel() {
            return ((Widget) this.instance).getCarousel();
        }

        public Builder setCarousel(Carousel carousel) {
            copyOnWrite();
            ((Widget) this.instance).setCarousel(carousel);
            return this;
        }

        public Builder setCarousel(Carousel.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setCarousel(builder.build());
            return this;
        }

        public Builder mergeCarousel(Carousel carousel) {
            copyOnWrite();
            ((Widget) this.instance).mergeCarousel(carousel);
            return this;
        }

        public Builder clearCarousel() {
            copyOnWrite();
            ((Widget) this.instance).clearCarousel();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public boolean hasChipList() {
            return ((Widget) this.instance).hasChipList();
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public ChipList getChipList() {
            return ((Widget) this.instance).getChipList();
        }

        public Builder setChipList(ChipList chipList) {
            copyOnWrite();
            ((Widget) this.instance).setChipList(chipList);
            return this;
        }

        public Builder setChipList(ChipList.Builder builder) {
            copyOnWrite();
            ((Widget) this.instance).setChipList(builder.build());
            return this;
        }

        public Builder mergeChipList(ChipList chipList) {
            copyOnWrite();
            ((Widget) this.instance).mergeChipList(chipList);
            return this;
        }

        public Builder clearChipList() {
            copyOnWrite();
            ((Widget) this.instance).clearChipList();
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public int getHorizontalAlignmentValue() {
            return ((Widget) this.instance).getHorizontalAlignmentValue();
        }

        public Builder setHorizontalAlignmentValue(int i) {
            copyOnWrite();
            ((Widget) this.instance).setHorizontalAlignmentValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.WidgetOrBuilder
        public HorizontalAlignment getHorizontalAlignment() {
            return ((Widget) this.instance).getHorizontalAlignment();
        }

        public Builder setHorizontalAlignment(HorizontalAlignment horizontalAlignment) {
            copyOnWrite();
            ((Widget) this.instance).setHorizontalAlignment(horizontalAlignment);
            return this;
        }

        public Builder clearHorizontalAlignment() {
            copyOnWrite();
            ((Widget) this.instance).clearHorizontalAlignment();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Widget$1, reason: invalid class name */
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
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Widget();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0001\u0000\u0001\u000e\r\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b\f\t<\u0000\n<\u0000\u000b<\u0000\r<\u0000\u000e<\u0000", new Object[]{"data_", "dataCase_", TextParagraph.class, Image.class, DecoratedText.class, ButtonList.class, TextInput.class, SelectionInput.class, DateTimePicker.class, "horizontalAlignment_", Divider.class, Grid.class, Columns.class, Carousel.class, ChipList.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Widget> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Widget.class) {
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
        Widget widget = new Widget();
        DEFAULT_INSTANCE = widget;
        GeneratedMessageLite.registerDefaultInstance(Widget.class, widget);
    }

    public static Widget getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Widget> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
