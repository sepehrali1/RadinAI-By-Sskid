package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface TextInputOrBuilder extends MessageLiteOrBuilder {
    Action getAutoCompleteAction();

    String getHintText();

    ByteString getHintTextBytes();

    Suggestions getInitialSuggestions();

    String getLabel();

    ByteString getLabelBytes();

    String getName();

    ByteString getNameBytes();

    Action getOnChangeAction();

    String getPlaceholderText();

    ByteString getPlaceholderTextBytes();

    TextInput.Type getType();

    int getTypeValue();

    Validation getValidation();

    String getValue();

    ByteString getValueBytes();

    boolean hasAutoCompleteAction();

    boolean hasInitialSuggestions();

    boolean hasOnChangeAction();

    boolean hasValidation();
}
