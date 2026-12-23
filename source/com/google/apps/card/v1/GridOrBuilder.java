package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface GridOrBuilder extends MessageLiteOrBuilder {
    BorderStyle getBorderStyle();

    int getColumnCount();

    Grid.GridItem getItems(int i);

    int getItemsCount();

    List<Grid.GridItem> getItemsList();

    OnClick getOnClick();

    String getTitle();

    ByteString getTitleBytes();

    boolean hasBorderStyle();

    boolean hasOnClick();
}
