package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface DecoratedTextOrBuilder extends MessageLiteOrBuilder {
    String getBottomLabel();

    ByteString getBottomLabelBytes();

    TextParagraph getBottomLabelText();

    Button getButton();

    TextParagraph getContentText();

    DecoratedText.ControlCase getControlCase();

    Icon getEndIcon();

    @Deprecated
    Icon getIcon();

    OnClick getOnClick();

    Icon getStartIcon();

    Widget.VerticalAlignment getStartIconVerticalAlignment();

    int getStartIconVerticalAlignmentValue();

    DecoratedText.SwitchControl getSwitchControl();

    String getText();

    ByteString getTextBytes();

    String getTopLabel();

    ByteString getTopLabelBytes();

    TextParagraph getTopLabelText();

    boolean getWrapText();

    boolean hasBottomLabelText();

    boolean hasButton();

    boolean hasContentText();

    boolean hasEndIcon();

    @Deprecated
    boolean hasIcon();

    boolean hasOnClick();

    boolean hasStartIcon();

    boolean hasSwitchControl();

    boolean hasTopLabelText();
}
