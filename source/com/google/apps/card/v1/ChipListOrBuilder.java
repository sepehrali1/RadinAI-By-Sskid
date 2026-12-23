package com.google.apps.card.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ChipListOrBuilder extends MessageLiteOrBuilder {
    Chip getChips(int i);

    int getChipsCount();

    List<Chip> getChipsList();

    ChipList.Layout getLayout();

    int getLayoutValue();
}
