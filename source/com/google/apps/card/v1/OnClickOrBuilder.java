package com.google.apps.card.v1;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface OnClickOrBuilder extends MessageLiteOrBuilder {
    Action getAction();

    Card getCard();

    OnClick.DataCase getDataCase();

    Action getOpenDynamicLinkAction();

    OpenLink getOpenLink();

    OverflowMenu getOverflowMenu();

    boolean hasAction();

    boolean hasCard();

    boolean hasOpenDynamicLinkAction();

    boolean hasOpenLink();

    boolean hasOverflowMenu();
}
