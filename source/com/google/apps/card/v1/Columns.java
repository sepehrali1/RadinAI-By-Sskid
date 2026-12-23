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
public final class Columns extends GeneratedMessageLite<Columns, Builder> implements ColumnsOrBuilder {
    public static final int COLUMN_ITEMS_FIELD_NUMBER = 2;
    private static final Columns DEFAULT_INSTANCE;
    private static volatile Parser<Columns> PARSER;
    private Internal.ProtobufList<Column> columnItems_ = emptyProtobufList();

    public interface ColumnOrBuilder extends MessageLiteOrBuilder {
        Widget.HorizontalAlignment getHorizontalAlignment();

        int getHorizontalAlignmentValue();

        Column.HorizontalSizeStyle getHorizontalSizeStyle();

        int getHorizontalSizeStyleValue();

        Column.VerticalAlignment getVerticalAlignment();

        int getVerticalAlignmentValue();

        Column.Widgets getWidgets(int i);

        int getWidgetsCount();

        List<Column.Widgets> getWidgetsList();
    }

    private Columns() {
    }

    public static final class Column extends GeneratedMessageLite<Column, Builder> implements ColumnOrBuilder {
        private static final Column DEFAULT_INSTANCE;
        public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 2;
        public static final int HORIZONTAL_SIZE_STYLE_FIELD_NUMBER = 1;
        private static volatile Parser<Column> PARSER = null;
        public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 3;
        public static final int WIDGETS_FIELD_NUMBER = 4;
        private int horizontalAlignment_;
        private int horizontalSizeStyle_;
        private int verticalAlignment_;
        private Internal.ProtobufList<Widgets> widgets_ = emptyProtobufList();

        public interface WidgetsOrBuilder extends MessageLiteOrBuilder {
            ButtonList getButtonList();

            ChipList getChipList();

            Widgets.DataCase getDataCase();

            DateTimePicker getDateTimePicker();

            DecoratedText getDecoratedText();

            Image getImage();

            SelectionInput getSelectionInput();

            TextInput getTextInput();

            TextParagraph getTextParagraph();

            boolean hasButtonList();

            boolean hasChipList();

            boolean hasDateTimePicker();

            boolean hasDecoratedText();

            boolean hasImage();

            boolean hasSelectionInput();

            boolean hasTextInput();

            boolean hasTextParagraph();
        }

        private Column() {
        }

        public enum HorizontalSizeStyle implements Internal.EnumLite {
            HORIZONTAL_SIZE_STYLE_UNSPECIFIED(0),
            FILL_AVAILABLE_SPACE(1),
            FILL_MINIMUM_SPACE(2),
            UNRECOGNIZED(-1);

            public static final int FILL_AVAILABLE_SPACE_VALUE = 1;
            public static final int FILL_MINIMUM_SPACE_VALUE = 2;
            public static final int HORIZONTAL_SIZE_STYLE_UNSPECIFIED_VALUE = 0;
            private static final Internal.EnumLiteMap<HorizontalSizeStyle> internalValueMap = new Internal.EnumLiteMap<HorizontalSizeStyle>() { // from class: com.google.apps.card.v1.Columns.Column.HorizontalSizeStyle.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public HorizontalSizeStyle findValueByNumber(int i) {
                    return HorizontalSizeStyle.forNumber(i);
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
            public static HorizontalSizeStyle valueOf(int i) {
                return forNumber(i);
            }

            public static HorizontalSizeStyle forNumber(int i) {
                if (i == 0) {
                    return HORIZONTAL_SIZE_STYLE_UNSPECIFIED;
                }
                if (i == 1) {
                    return FILL_AVAILABLE_SPACE;
                }
                if (i != 2) {
                    return null;
                }
                return FILL_MINIMUM_SPACE;
            }

            public static Internal.EnumLiteMap<HorizontalSizeStyle> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return HorizontalSizeStyleVerifier.INSTANCE;
            }

            private static final class HorizontalSizeStyleVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new HorizontalSizeStyleVerifier();

                private HorizontalSizeStyleVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i) {
                    return HorizontalSizeStyle.forNumber(i) != null;
                }
            }

            HorizontalSizeStyle(int i) {
                this.value = i;
            }
        }

        public enum VerticalAlignment implements Internal.EnumLite {
            VERTICAL_ALIGNMENT_UNSPECIFIED(0),
            CENTER(1),
            TOP(2),
            BOTTOM(3),
            UNRECOGNIZED(-1);

            public static final int BOTTOM_VALUE = 3;
            public static final int CENTER_VALUE = 1;
            public static final int TOP_VALUE = 2;
            public static final int VERTICAL_ALIGNMENT_UNSPECIFIED_VALUE = 0;
            private static final Internal.EnumLiteMap<VerticalAlignment> internalValueMap = new Internal.EnumLiteMap<VerticalAlignment>() { // from class: com.google.apps.card.v1.Columns.Column.VerticalAlignment.1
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
                    return CENTER;
                }
                if (i == 2) {
                    return TOP;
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

        public static final class Widgets extends GeneratedMessageLite<Widgets, Builder> implements WidgetsOrBuilder {
            public static final int BUTTON_LIST_FIELD_NUMBER = 4;
            public static final int CHIP_LIST_FIELD_NUMBER = 8;
            public static final int DATE_TIME_PICKER_FIELD_NUMBER = 7;
            public static final int DECORATED_TEXT_FIELD_NUMBER = 3;
            private static final Widgets DEFAULT_INSTANCE;
            public static final int IMAGE_FIELD_NUMBER = 2;
            private static volatile Parser<Widgets> PARSER = null;
            public static final int SELECTION_INPUT_FIELD_NUMBER = 6;
            public static final int TEXT_INPUT_FIELD_NUMBER = 5;
            public static final int TEXT_PARAGRAPH_FIELD_NUMBER = 1;
            private int dataCase_ = 0;
            private Object data_;

            private Widgets() {
            }

            public enum DataCase implements AbstractMessageLite.InternalOneOfEnum {
                TEXT_PARAGRAPH(1),
                IMAGE(2),
                DECORATED_TEXT(3),
                BUTTON_LIST(4),
                TEXT_INPUT(5),
                SELECTION_INPUT(6),
                DATE_TIME_PICKER(7),
                CHIP_LIST(8),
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
                            return CHIP_LIST;
                        default:
                            return null;
                    }
                }

                @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
                public int getNumber() {
                    return this.value;
                }
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public DataCase getDataCase() {
                return DataCase.forNumber(this.dataCase_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearData() {
                this.dataCase_ = 0;
                this.data_ = null;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasTextParagraph() {
                return this.dataCase_ == 1;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasImage() {
                return this.dataCase_ == 2;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasDecoratedText() {
                return this.dataCase_ == 3;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasButtonList() {
                return this.dataCase_ == 4;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasTextInput() {
                return this.dataCase_ == 5;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasSelectionInput() {
                return this.dataCase_ == 6;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasDateTimePicker() {
                return this.dataCase_ == 7;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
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

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public boolean hasChipList() {
                return this.dataCase_ == 8;
            }

            @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
            public ChipList getChipList() {
                if (this.dataCase_ == 8) {
                    return (ChipList) this.data_;
                }
                return ChipList.getDefaultInstance();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setChipList(ChipList chipList) {
                Objects.requireNonNull(chipList);
                this.data_ = chipList;
                this.dataCase_ = 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeChipList(ChipList chipList) {
                Objects.requireNonNull(chipList);
                if (this.dataCase_ == 8 && this.data_ != ChipList.getDefaultInstance()) {
                    this.data_ = ChipList.newBuilder((ChipList) this.data_).mergeFrom(chipList).buildPartial();
                } else {
                    this.data_ = chipList;
                }
                this.dataCase_ = 8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearChipList() {
                if (this.dataCase_ == 8) {
                    this.dataCase_ = 0;
                    this.data_ = null;
                }
            }

            public static Widgets parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
            }

            public static Widgets parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
            }

            public static Widgets parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
            }

            public static Widgets parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
            }

            public static Widgets parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
            }

            public static Widgets parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
            }

            public static Widgets parseFrom(InputStream inputStream) throws IOException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Widgets parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Widgets parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (Widgets) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
            }

            public static Widgets parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Widgets) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
            }

            public static Widgets parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
            }

            public static Widgets parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (Widgets) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
            }

            public static Builder newBuilder() {
                return (Builder) DEFAULT_INSTANCE.createBuilder();
            }

            public static Builder newBuilder(Widgets widgets) {
                return (Builder) DEFAULT_INSTANCE.createBuilder(widgets);
            }

            public static final class Builder extends GeneratedMessageLite.Builder<Widgets, Builder> implements WidgetsOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(Widgets.DEFAULT_INSTANCE);
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public DataCase getDataCase() {
                    return ((Widgets) this.instance).getDataCase();
                }

                public Builder clearData() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearData();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasTextParagraph() {
                    return ((Widgets) this.instance).hasTextParagraph();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public TextParagraph getTextParagraph() {
                    return ((Widgets) this.instance).getTextParagraph();
                }

                public Builder setTextParagraph(TextParagraph textParagraph) {
                    copyOnWrite();
                    ((Widgets) this.instance).setTextParagraph(textParagraph);
                    return this;
                }

                public Builder setTextParagraph(TextParagraph.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setTextParagraph(builder.build());
                    return this;
                }

                public Builder mergeTextParagraph(TextParagraph textParagraph) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeTextParagraph(textParagraph);
                    return this;
                }

                public Builder clearTextParagraph() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearTextParagraph();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasImage() {
                    return ((Widgets) this.instance).hasImage();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public Image getImage() {
                    return ((Widgets) this.instance).getImage();
                }

                public Builder setImage(Image image) {
                    copyOnWrite();
                    ((Widgets) this.instance).setImage(image);
                    return this;
                }

                public Builder setImage(Image.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setImage(builder.build());
                    return this;
                }

                public Builder mergeImage(Image image) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeImage(image);
                    return this;
                }

                public Builder clearImage() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearImage();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasDecoratedText() {
                    return ((Widgets) this.instance).hasDecoratedText();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public DecoratedText getDecoratedText() {
                    return ((Widgets) this.instance).getDecoratedText();
                }

                public Builder setDecoratedText(DecoratedText decoratedText) {
                    copyOnWrite();
                    ((Widgets) this.instance).setDecoratedText(decoratedText);
                    return this;
                }

                public Builder setDecoratedText(DecoratedText.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setDecoratedText(builder.build());
                    return this;
                }

                public Builder mergeDecoratedText(DecoratedText decoratedText) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeDecoratedText(decoratedText);
                    return this;
                }

                public Builder clearDecoratedText() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearDecoratedText();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasButtonList() {
                    return ((Widgets) this.instance).hasButtonList();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public ButtonList getButtonList() {
                    return ((Widgets) this.instance).getButtonList();
                }

                public Builder setButtonList(ButtonList buttonList) {
                    copyOnWrite();
                    ((Widgets) this.instance).setButtonList(buttonList);
                    return this;
                }

                public Builder setButtonList(ButtonList.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setButtonList(builder.build());
                    return this;
                }

                public Builder mergeButtonList(ButtonList buttonList) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeButtonList(buttonList);
                    return this;
                }

                public Builder clearButtonList() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearButtonList();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasTextInput() {
                    return ((Widgets) this.instance).hasTextInput();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public TextInput getTextInput() {
                    return ((Widgets) this.instance).getTextInput();
                }

                public Builder setTextInput(TextInput textInput) {
                    copyOnWrite();
                    ((Widgets) this.instance).setTextInput(textInput);
                    return this;
                }

                public Builder setTextInput(TextInput.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setTextInput(builder.build());
                    return this;
                }

                public Builder mergeTextInput(TextInput textInput) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeTextInput(textInput);
                    return this;
                }

                public Builder clearTextInput() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearTextInput();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasSelectionInput() {
                    return ((Widgets) this.instance).hasSelectionInput();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public SelectionInput getSelectionInput() {
                    return ((Widgets) this.instance).getSelectionInput();
                }

                public Builder setSelectionInput(SelectionInput selectionInput) {
                    copyOnWrite();
                    ((Widgets) this.instance).setSelectionInput(selectionInput);
                    return this;
                }

                public Builder setSelectionInput(SelectionInput.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setSelectionInput(builder.build());
                    return this;
                }

                public Builder mergeSelectionInput(SelectionInput selectionInput) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeSelectionInput(selectionInput);
                    return this;
                }

                public Builder clearSelectionInput() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearSelectionInput();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasDateTimePicker() {
                    return ((Widgets) this.instance).hasDateTimePicker();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public DateTimePicker getDateTimePicker() {
                    return ((Widgets) this.instance).getDateTimePicker();
                }

                public Builder setDateTimePicker(DateTimePicker dateTimePicker) {
                    copyOnWrite();
                    ((Widgets) this.instance).setDateTimePicker(dateTimePicker);
                    return this;
                }

                public Builder setDateTimePicker(DateTimePicker.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setDateTimePicker(builder.build());
                    return this;
                }

                public Builder mergeDateTimePicker(DateTimePicker dateTimePicker) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeDateTimePicker(dateTimePicker);
                    return this;
                }

                public Builder clearDateTimePicker() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearDateTimePicker();
                    return this;
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public boolean hasChipList() {
                    return ((Widgets) this.instance).hasChipList();
                }

                @Override // com.google.apps.card.v1.Columns.Column.WidgetsOrBuilder
                public ChipList getChipList() {
                    return ((Widgets) this.instance).getChipList();
                }

                public Builder setChipList(ChipList chipList) {
                    copyOnWrite();
                    ((Widgets) this.instance).setChipList(chipList);
                    return this;
                }

                public Builder setChipList(ChipList.Builder builder) {
                    copyOnWrite();
                    ((Widgets) this.instance).setChipList(builder.build());
                    return this;
                }

                public Builder mergeChipList(ChipList chipList) {
                    copyOnWrite();
                    ((Widgets) this.instance).mergeChipList(chipList);
                    return this;
                }

                public Builder clearChipList() {
                    copyOnWrite();
                    ((Widgets) this.instance).clearChipList();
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
                        return new Widgets();
                    case 2:
                        return new Builder(anonymousClass1);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"data_", "dataCase_", TextParagraph.class, Image.class, DecoratedText.class, ButtonList.class, TextInput.class, SelectionInput.class, DateTimePicker.class, ChipList.class});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Widgets> parser = PARSER;
                        if (parser != null) {
                            return parser;
                        }
                        synchronized (Widgets.class) {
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
                Widgets widgets = new Widgets();
                DEFAULT_INSTANCE = widgets;
                GeneratedMessageLite.registerDefaultInstance(Widgets.class, widgets);
            }

            public static Widgets getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<Widgets> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public int getHorizontalSizeStyleValue() {
            return this.horizontalSizeStyle_;
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public HorizontalSizeStyle getHorizontalSizeStyle() {
            HorizontalSizeStyle horizontalSizeStyleForNumber = HorizontalSizeStyle.forNumber(this.horizontalSizeStyle_);
            return horizontalSizeStyleForNumber == null ? HorizontalSizeStyle.UNRECOGNIZED : horizontalSizeStyleForNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHorizontalSizeStyleValue(int i) {
            this.horizontalSizeStyle_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHorizontalSizeStyle(HorizontalSizeStyle horizontalSizeStyle) {
            this.horizontalSizeStyle_ = horizontalSizeStyle.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHorizontalSizeStyle() {
            this.horizontalSizeStyle_ = 0;
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public int getHorizontalAlignmentValue() {
            return this.horizontalAlignment_;
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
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

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public int getVerticalAlignmentValue() {
            return this.verticalAlignment_;
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public VerticalAlignment getVerticalAlignment() {
            VerticalAlignment verticalAlignmentForNumber = VerticalAlignment.forNumber(this.verticalAlignment_);
            return verticalAlignmentForNumber == null ? VerticalAlignment.UNRECOGNIZED : verticalAlignmentForNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerticalAlignmentValue(int i) {
            this.verticalAlignment_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVerticalAlignment(VerticalAlignment verticalAlignment) {
            this.verticalAlignment_ = verticalAlignment.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVerticalAlignment() {
            this.verticalAlignment_ = 0;
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public List<Widgets> getWidgetsList() {
            return this.widgets_;
        }

        public List<? extends WidgetsOrBuilder> getWidgetsOrBuilderList() {
            return this.widgets_;
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public int getWidgetsCount() {
            return this.widgets_.size();
        }

        @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
        public Widgets getWidgets(int i) {
            return this.widgets_.get(i);
        }

        public WidgetsOrBuilder getWidgetsOrBuilder(int i) {
            return this.widgets_.get(i);
        }

        private void ensureWidgetsIsMutable() {
            Internal.ProtobufList<Widgets> protobufList = this.widgets_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.widgets_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgets(int i, Widgets widgets) {
            Objects.requireNonNull(widgets);
            ensureWidgetsIsMutable();
            this.widgets_.set(i, widgets);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgets(Widgets widgets) {
            Objects.requireNonNull(widgets);
            ensureWidgetsIsMutable();
            this.widgets_.add(widgets);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgets(int i, Widgets widgets) {
            Objects.requireNonNull(widgets);
            ensureWidgetsIsMutable();
            this.widgets_.add(i, widgets);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWidgets(Iterable<? extends Widgets> iterable) {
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

        public static Column parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Column parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Column parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Column parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Column parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Column parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Column parseFrom(InputStream inputStream) throws IOException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Column parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Column parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Column) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Column parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Column) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Column parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Column parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Column) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Column column) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(column);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Column, Builder> implements ColumnOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Column.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public int getHorizontalSizeStyleValue() {
                return ((Column) this.instance).getHorizontalSizeStyleValue();
            }

            public Builder setHorizontalSizeStyleValue(int i) {
                copyOnWrite();
                ((Column) this.instance).setHorizontalSizeStyleValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public HorizontalSizeStyle getHorizontalSizeStyle() {
                return ((Column) this.instance).getHorizontalSizeStyle();
            }

            public Builder setHorizontalSizeStyle(HorizontalSizeStyle horizontalSizeStyle) {
                copyOnWrite();
                ((Column) this.instance).setHorizontalSizeStyle(horizontalSizeStyle);
                return this;
            }

            public Builder clearHorizontalSizeStyle() {
                copyOnWrite();
                ((Column) this.instance).clearHorizontalSizeStyle();
                return this;
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public int getHorizontalAlignmentValue() {
                return ((Column) this.instance).getHorizontalAlignmentValue();
            }

            public Builder setHorizontalAlignmentValue(int i) {
                copyOnWrite();
                ((Column) this.instance).setHorizontalAlignmentValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public Widget.HorizontalAlignment getHorizontalAlignment() {
                return ((Column) this.instance).getHorizontalAlignment();
            }

            public Builder setHorizontalAlignment(Widget.HorizontalAlignment horizontalAlignment) {
                copyOnWrite();
                ((Column) this.instance).setHorizontalAlignment(horizontalAlignment);
                return this;
            }

            public Builder clearHorizontalAlignment() {
                copyOnWrite();
                ((Column) this.instance).clearHorizontalAlignment();
                return this;
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public int getVerticalAlignmentValue() {
                return ((Column) this.instance).getVerticalAlignmentValue();
            }

            public Builder setVerticalAlignmentValue(int i) {
                copyOnWrite();
                ((Column) this.instance).setVerticalAlignmentValue(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public VerticalAlignment getVerticalAlignment() {
                return ((Column) this.instance).getVerticalAlignment();
            }

            public Builder setVerticalAlignment(VerticalAlignment verticalAlignment) {
                copyOnWrite();
                ((Column) this.instance).setVerticalAlignment(verticalAlignment);
                return this;
            }

            public Builder clearVerticalAlignment() {
                copyOnWrite();
                ((Column) this.instance).clearVerticalAlignment();
                return this;
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public List<Widgets> getWidgetsList() {
                return Collections.unmodifiableList(((Column) this.instance).getWidgetsList());
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public int getWidgetsCount() {
                return ((Column) this.instance).getWidgetsCount();
            }

            @Override // com.google.apps.card.v1.Columns.ColumnOrBuilder
            public Widgets getWidgets(int i) {
                return ((Column) this.instance).getWidgets(i);
            }

            public Builder setWidgets(int i, Widgets widgets) {
                copyOnWrite();
                ((Column) this.instance).setWidgets(i, widgets);
                return this;
            }

            public Builder setWidgets(int i, Widgets.Builder builder) {
                copyOnWrite();
                ((Column) this.instance).setWidgets(i, builder.build());
                return this;
            }

            public Builder addWidgets(Widgets widgets) {
                copyOnWrite();
                ((Column) this.instance).addWidgets(widgets);
                return this;
            }

            public Builder addWidgets(int i, Widgets widgets) {
                copyOnWrite();
                ((Column) this.instance).addWidgets(i, widgets);
                return this;
            }

            public Builder addWidgets(Widgets.Builder builder) {
                copyOnWrite();
                ((Column) this.instance).addWidgets(builder.build());
                return this;
            }

            public Builder addWidgets(int i, Widgets.Builder builder) {
                copyOnWrite();
                ((Column) this.instance).addWidgets(i, builder.build());
                return this;
            }

            public Builder addAllWidgets(Iterable<? extends Widgets> iterable) {
                copyOnWrite();
                ((Column) this.instance).addAllWidgets(iterable);
                return this;
            }

            public Builder clearWidgets() {
                copyOnWrite();
                ((Column) this.instance).clearWidgets();
                return this;
            }

            public Builder removeWidgets(int i) {
                copyOnWrite();
                ((Column) this.instance).removeWidgets(i);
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
                    return new Column();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\u001b", new Object[]{"horizontalSizeStyle_", "horizontalAlignment_", "verticalAlignment_", "widgets_", Widgets.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Column> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Column.class) {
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
            Column column = new Column();
            DEFAULT_INSTANCE = column;
            GeneratedMessageLite.registerDefaultInstance(Column.class, column);
        }

        public static Column getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Column> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Columns$1, reason: invalid class name */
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

    @Override // com.google.apps.card.v1.ColumnsOrBuilder
    public List<Column> getColumnItemsList() {
        return this.columnItems_;
    }

    public List<? extends ColumnOrBuilder> getColumnItemsOrBuilderList() {
        return this.columnItems_;
    }

    @Override // com.google.apps.card.v1.ColumnsOrBuilder
    public int getColumnItemsCount() {
        return this.columnItems_.size();
    }

    @Override // com.google.apps.card.v1.ColumnsOrBuilder
    public Column getColumnItems(int i) {
        return this.columnItems_.get(i);
    }

    public ColumnOrBuilder getColumnItemsOrBuilder(int i) {
        return this.columnItems_.get(i);
    }

    private void ensureColumnItemsIsMutable() {
        Internal.ProtobufList<Column> protobufList = this.columnItems_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.columnItems_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColumnItems(int i, Column column) {
        Objects.requireNonNull(column);
        ensureColumnItemsIsMutable();
        this.columnItems_.set(i, column);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addColumnItems(Column column) {
        Objects.requireNonNull(column);
        ensureColumnItemsIsMutable();
        this.columnItems_.add(column);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addColumnItems(int i, Column column) {
        Objects.requireNonNull(column);
        ensureColumnItemsIsMutable();
        this.columnItems_.add(i, column);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllColumnItems(Iterable<? extends Column> iterable) {
        ensureColumnItemsIsMutable();
        AbstractMessageLite.addAll(iterable, this.columnItems_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColumnItems() {
        this.columnItems_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeColumnItems(int i) {
        ensureColumnItemsIsMutable();
        this.columnItems_.remove(i);
    }

    public static Columns parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Columns parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Columns parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Columns parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Columns parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Columns parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Columns parseFrom(InputStream inputStream) throws IOException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Columns parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Columns parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Columns) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Columns parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Columns) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Columns parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Columns parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Columns) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Columns columns) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(columns);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Columns, Builder> implements ColumnsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Columns.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ColumnsOrBuilder
        public List<Column> getColumnItemsList() {
            return Collections.unmodifiableList(((Columns) this.instance).getColumnItemsList());
        }

        @Override // com.google.apps.card.v1.ColumnsOrBuilder
        public int getColumnItemsCount() {
            return ((Columns) this.instance).getColumnItemsCount();
        }

        @Override // com.google.apps.card.v1.ColumnsOrBuilder
        public Column getColumnItems(int i) {
            return ((Columns) this.instance).getColumnItems(i);
        }

        public Builder setColumnItems(int i, Column column) {
            copyOnWrite();
            ((Columns) this.instance).setColumnItems(i, column);
            return this;
        }

        public Builder setColumnItems(int i, Column.Builder builder) {
            copyOnWrite();
            ((Columns) this.instance).setColumnItems(i, builder.build());
            return this;
        }

        public Builder addColumnItems(Column column) {
            copyOnWrite();
            ((Columns) this.instance).addColumnItems(column);
            return this;
        }

        public Builder addColumnItems(int i, Column column) {
            copyOnWrite();
            ((Columns) this.instance).addColumnItems(i, column);
            return this;
        }

        public Builder addColumnItems(Column.Builder builder) {
            copyOnWrite();
            ((Columns) this.instance).addColumnItems(builder.build());
            return this;
        }

        public Builder addColumnItems(int i, Column.Builder builder) {
            copyOnWrite();
            ((Columns) this.instance).addColumnItems(i, builder.build());
            return this;
        }

        public Builder addAllColumnItems(Iterable<? extends Column> iterable) {
            copyOnWrite();
            ((Columns) this.instance).addAllColumnItems(iterable);
            return this;
        }

        public Builder clearColumnItems() {
            copyOnWrite();
            ((Columns) this.instance).clearColumnItems();
            return this;
        }

        public Builder removeColumnItems(int i) {
            copyOnWrite();
            ((Columns) this.instance).removeColumnItems(i);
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
                return new Columns();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"columnItems_", Column.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Columns> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Columns.class) {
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
        Columns columns = new Columns();
        DEFAULT_INSTANCE = columns;
        GeneratedMessageLite.registerDefaultInstance(Columns.class, columns);
    }

    public static Columns getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Columns> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
