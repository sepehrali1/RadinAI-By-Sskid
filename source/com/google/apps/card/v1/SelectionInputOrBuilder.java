package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface SelectionInputOrBuilder extends MessageLiteOrBuilder {
    Action getExternalDataSource();

    SelectionInput.SelectionItem getItems(int i);

    int getItemsCount();

    List<SelectionInput.SelectionItem> getItemsList();

    String getLabel();

    ByteString getLabelBytes();

    SelectionInput.MultiSelectDataSourceCase getMultiSelectDataSourceCase();

    int getMultiSelectMaxSelectedItems();

    int getMultiSelectMinQueryLength();

    String getName();

    ByteString getNameBytes();

    Action getOnChangeAction();

    SelectionInput.PlatformDataSource getPlatformDataSource();

    SelectionInput.SelectionType getType();

    int getTypeValue();

    boolean hasExternalDataSource();

    boolean hasMultiSelectMaxSelectedItems();

    boolean hasOnChangeAction();

    boolean hasPlatformDataSource();
}
