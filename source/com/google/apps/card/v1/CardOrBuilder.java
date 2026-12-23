package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface CardOrBuilder extends MessageLiteOrBuilder {
    Card.CardAction getCardActions(int i);

    int getCardActionsCount();

    List<Card.CardAction> getCardActionsList();

    Card.DisplayStyle getDisplayStyle();

    int getDisplayStyleValue();

    Card.CardFixedFooter getFixedFooter();

    Card.CardHeader getHeader();

    String getName();

    ByteString getNameBytes();

    Card.CardHeader getPeekCardHeader();

    Card.DividerStyle getSectionDividerStyle();

    int getSectionDividerStyleValue();

    Card.Section getSections(int i);

    int getSectionsCount();

    List<Card.Section> getSectionsList();

    boolean hasFixedFooter();

    boolean hasHeader();

    boolean hasPeekCardHeader();
}
