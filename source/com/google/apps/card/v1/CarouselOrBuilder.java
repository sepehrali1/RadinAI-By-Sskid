package com.google.apps.card.v1;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface CarouselOrBuilder extends MessageLiteOrBuilder {
    Carousel.CarouselCard getCarouselCards(int i);

    int getCarouselCardsCount();

    List<Carousel.CarouselCard> getCarouselCardsList();
}
