package com.google.apps.card.v1;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface WidgetOrBuilder extends MessageLiteOrBuilder {
    ButtonList getButtonList();

    Carousel getCarousel();

    ChipList getChipList();

    Columns getColumns();

    Widget.DataCase getDataCase();

    DateTimePicker getDateTimePicker();

    DecoratedText getDecoratedText();

    Divider getDivider();

    Grid getGrid();

    Widget.HorizontalAlignment getHorizontalAlignment();

    int getHorizontalAlignmentValue();

    Image getImage();

    SelectionInput getSelectionInput();

    TextInput getTextInput();

    TextParagraph getTextParagraph();

    boolean hasButtonList();

    boolean hasCarousel();

    boolean hasChipList();

    boolean hasColumns();

    boolean hasDateTimePicker();

    boolean hasDecoratedText();

    boolean hasDivider();

    boolean hasGrid();

    boolean hasImage();

    boolean hasSelectionInput();

    boolean hasTextInput();

    boolean hasTextParagraph();
}
