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
public final class Carousel extends GeneratedMessageLite<Carousel, Builder> implements CarouselOrBuilder {
    public static final int CAROUSEL_CARDS_FIELD_NUMBER = 4;
    private static final Carousel DEFAULT_INSTANCE;
    private static volatile Parser<Carousel> PARSER;
    private Internal.ProtobufList<CarouselCard> carouselCards_ = emptyProtobufList();

    public interface CarouselCardOrBuilder extends MessageLiteOrBuilder {
        Card.NestedWidget getFooterWidgets(int i);

        int getFooterWidgetsCount();

        List<Card.NestedWidget> getFooterWidgetsList();

        Card.NestedWidget getWidgets(int i);

        int getWidgetsCount();

        List<Card.NestedWidget> getWidgetsList();
    }

    private Carousel() {
    }

    public static final class CarouselCard extends GeneratedMessageLite<CarouselCard, Builder> implements CarouselCardOrBuilder {
        private static final CarouselCard DEFAULT_INSTANCE;
        public static final int FOOTER_WIDGETS_FIELD_NUMBER = 2;
        private static volatile Parser<CarouselCard> PARSER = null;
        public static final int WIDGETS_FIELD_NUMBER = 1;
        private Internal.ProtobufList<Card.NestedWidget> widgets_ = emptyProtobufList();
        private Internal.ProtobufList<Card.NestedWidget> footerWidgets_ = emptyProtobufList();

        private CarouselCard() {
        }

        @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
        public List<Card.NestedWidget> getWidgetsList() {
            return this.widgets_;
        }

        public List<? extends Card.NestedWidgetOrBuilder> getWidgetsOrBuilderList() {
            return this.widgets_;
        }

        @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
        public int getWidgetsCount() {
            return this.widgets_.size();
        }

        @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
        public Card.NestedWidget getWidgets(int i) {
            return this.widgets_.get(i);
        }

        public Card.NestedWidgetOrBuilder getWidgetsOrBuilder(int i) {
            return this.widgets_.get(i);
        }

        private void ensureWidgetsIsMutable() {
            Internal.ProtobufList<Card.NestedWidget> protobufList = this.widgets_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.widgets_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidgets(int i, Card.NestedWidget nestedWidget) {
            Objects.requireNonNull(nestedWidget);
            ensureWidgetsIsMutable();
            this.widgets_.set(i, nestedWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgets(Card.NestedWidget nestedWidget) {
            Objects.requireNonNull(nestedWidget);
            ensureWidgetsIsMutable();
            this.widgets_.add(nestedWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addWidgets(int i, Card.NestedWidget nestedWidget) {
            Objects.requireNonNull(nestedWidget);
            ensureWidgetsIsMutable();
            this.widgets_.add(i, nestedWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllWidgets(Iterable<? extends Card.NestedWidget> iterable) {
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

        @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
        public List<Card.NestedWidget> getFooterWidgetsList() {
            return this.footerWidgets_;
        }

        public List<? extends Card.NestedWidgetOrBuilder> getFooterWidgetsOrBuilderList() {
            return this.footerWidgets_;
        }

        @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
        public int getFooterWidgetsCount() {
            return this.footerWidgets_.size();
        }

        @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
        public Card.NestedWidget getFooterWidgets(int i) {
            return this.footerWidgets_.get(i);
        }

        public Card.NestedWidgetOrBuilder getFooterWidgetsOrBuilder(int i) {
            return this.footerWidgets_.get(i);
        }

        private void ensureFooterWidgetsIsMutable() {
            Internal.ProtobufList<Card.NestedWidget> protobufList = this.footerWidgets_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.footerWidgets_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFooterWidgets(int i, Card.NestedWidget nestedWidget) {
            Objects.requireNonNull(nestedWidget);
            ensureFooterWidgetsIsMutable();
            this.footerWidgets_.set(i, nestedWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFooterWidgets(Card.NestedWidget nestedWidget) {
            Objects.requireNonNull(nestedWidget);
            ensureFooterWidgetsIsMutable();
            this.footerWidgets_.add(nestedWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addFooterWidgets(int i, Card.NestedWidget nestedWidget) {
            Objects.requireNonNull(nestedWidget);
            ensureFooterWidgetsIsMutable();
            this.footerWidgets_.add(i, nestedWidget);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllFooterWidgets(Iterable<? extends Card.NestedWidget> iterable) {
            ensureFooterWidgetsIsMutable();
            AbstractMessageLite.addAll(iterable, this.footerWidgets_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFooterWidgets() {
            this.footerWidgets_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeFooterWidgets(int i) {
            ensureFooterWidgetsIsMutable();
            this.footerWidgets_.remove(i);
        }

        public static CarouselCard parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static CarouselCard parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CarouselCard parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CarouselCard parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CarouselCard parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CarouselCard parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CarouselCard parseFrom(InputStream inputStream) throws IOException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CarouselCard parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CarouselCard parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CarouselCard) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CarouselCard parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CarouselCard) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CarouselCard parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CarouselCard parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CarouselCard) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CarouselCard carouselCard) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(carouselCard);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<CarouselCard, Builder> implements CarouselCardOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CarouselCard.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
            public List<Card.NestedWidget> getWidgetsList() {
                return Collections.unmodifiableList(((CarouselCard) this.instance).getWidgetsList());
            }

            @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
            public int getWidgetsCount() {
                return ((CarouselCard) this.instance).getWidgetsCount();
            }

            @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
            public Card.NestedWidget getWidgets(int i) {
                return ((CarouselCard) this.instance).getWidgets(i);
            }

            public Builder setWidgets(int i, Card.NestedWidget nestedWidget) {
                copyOnWrite();
                ((CarouselCard) this.instance).setWidgets(i, nestedWidget);
                return this;
            }

            public Builder setWidgets(int i, Card.NestedWidget.Builder builder) {
                copyOnWrite();
                ((CarouselCard) this.instance).setWidgets(i, builder.build());
                return this;
            }

            public Builder addWidgets(Card.NestedWidget nestedWidget) {
                copyOnWrite();
                ((CarouselCard) this.instance).addWidgets(nestedWidget);
                return this;
            }

            public Builder addWidgets(int i, Card.NestedWidget nestedWidget) {
                copyOnWrite();
                ((CarouselCard) this.instance).addWidgets(i, nestedWidget);
                return this;
            }

            public Builder addWidgets(Card.NestedWidget.Builder builder) {
                copyOnWrite();
                ((CarouselCard) this.instance).addWidgets(builder.build());
                return this;
            }

            public Builder addWidgets(int i, Card.NestedWidget.Builder builder) {
                copyOnWrite();
                ((CarouselCard) this.instance).addWidgets(i, builder.build());
                return this;
            }

            public Builder addAllWidgets(Iterable<? extends Card.NestedWidget> iterable) {
                copyOnWrite();
                ((CarouselCard) this.instance).addAllWidgets(iterable);
                return this;
            }

            public Builder clearWidgets() {
                copyOnWrite();
                ((CarouselCard) this.instance).clearWidgets();
                return this;
            }

            public Builder removeWidgets(int i) {
                copyOnWrite();
                ((CarouselCard) this.instance).removeWidgets(i);
                return this;
            }

            @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
            public List<Card.NestedWidget> getFooterWidgetsList() {
                return Collections.unmodifiableList(((CarouselCard) this.instance).getFooterWidgetsList());
            }

            @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
            public int getFooterWidgetsCount() {
                return ((CarouselCard) this.instance).getFooterWidgetsCount();
            }

            @Override // com.google.apps.card.v1.Carousel.CarouselCardOrBuilder
            public Card.NestedWidget getFooterWidgets(int i) {
                return ((CarouselCard) this.instance).getFooterWidgets(i);
            }

            public Builder setFooterWidgets(int i, Card.NestedWidget nestedWidget) {
                copyOnWrite();
                ((CarouselCard) this.instance).setFooterWidgets(i, nestedWidget);
                return this;
            }

            public Builder setFooterWidgets(int i, Card.NestedWidget.Builder builder) {
                copyOnWrite();
                ((CarouselCard) this.instance).setFooterWidgets(i, builder.build());
                return this;
            }

            public Builder addFooterWidgets(Card.NestedWidget nestedWidget) {
                copyOnWrite();
                ((CarouselCard) this.instance).addFooterWidgets(nestedWidget);
                return this;
            }

            public Builder addFooterWidgets(int i, Card.NestedWidget nestedWidget) {
                copyOnWrite();
                ((CarouselCard) this.instance).addFooterWidgets(i, nestedWidget);
                return this;
            }

            public Builder addFooterWidgets(Card.NestedWidget.Builder builder) {
                copyOnWrite();
                ((CarouselCard) this.instance).addFooterWidgets(builder.build());
                return this;
            }

            public Builder addFooterWidgets(int i, Card.NestedWidget.Builder builder) {
                copyOnWrite();
                ((CarouselCard) this.instance).addFooterWidgets(i, builder.build());
                return this;
            }

            public Builder addAllFooterWidgets(Iterable<? extends Card.NestedWidget> iterable) {
                copyOnWrite();
                ((CarouselCard) this.instance).addAllFooterWidgets(iterable);
                return this;
            }

            public Builder clearFooterWidgets() {
                copyOnWrite();
                ((CarouselCard) this.instance).clearFooterWidgets();
                return this;
            }

            public Builder removeFooterWidgets(int i) {
                copyOnWrite();
                ((CarouselCard) this.instance).removeFooterWidgets(i);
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
                    return new CarouselCard();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"widgets_", Card.NestedWidget.class, "footerWidgets_", Card.NestedWidget.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CarouselCard> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CarouselCard.class) {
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
            CarouselCard carouselCard = new CarouselCard();
            DEFAULT_INSTANCE = carouselCard;
            GeneratedMessageLite.registerDefaultInstance(CarouselCard.class, carouselCard);
        }

        public static CarouselCard getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CarouselCard> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Carousel$1, reason: invalid class name */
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

    @Override // com.google.apps.card.v1.CarouselOrBuilder
    public List<CarouselCard> getCarouselCardsList() {
        return this.carouselCards_;
    }

    public List<? extends CarouselCardOrBuilder> getCarouselCardsOrBuilderList() {
        return this.carouselCards_;
    }

    @Override // com.google.apps.card.v1.CarouselOrBuilder
    public int getCarouselCardsCount() {
        return this.carouselCards_.size();
    }

    @Override // com.google.apps.card.v1.CarouselOrBuilder
    public CarouselCard getCarouselCards(int i) {
        return this.carouselCards_.get(i);
    }

    public CarouselCardOrBuilder getCarouselCardsOrBuilder(int i) {
        return this.carouselCards_.get(i);
    }

    private void ensureCarouselCardsIsMutable() {
        Internal.ProtobufList<CarouselCard> protobufList = this.carouselCards_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.carouselCards_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCarouselCards(int i, CarouselCard carouselCard) {
        Objects.requireNonNull(carouselCard);
        ensureCarouselCardsIsMutable();
        this.carouselCards_.set(i, carouselCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCarouselCards(CarouselCard carouselCard) {
        Objects.requireNonNull(carouselCard);
        ensureCarouselCardsIsMutable();
        this.carouselCards_.add(carouselCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCarouselCards(int i, CarouselCard carouselCard) {
        Objects.requireNonNull(carouselCard);
        ensureCarouselCardsIsMutable();
        this.carouselCards_.add(i, carouselCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCarouselCards(Iterable<? extends CarouselCard> iterable) {
        ensureCarouselCardsIsMutable();
        AbstractMessageLite.addAll(iterable, this.carouselCards_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCarouselCards() {
        this.carouselCards_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCarouselCards(int i) {
        ensureCarouselCardsIsMutable();
        this.carouselCards_.remove(i);
    }

    public static Carousel parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Carousel parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Carousel parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Carousel parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Carousel parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Carousel parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Carousel parseFrom(InputStream inputStream) throws IOException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Carousel parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Carousel parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Carousel) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Carousel parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Carousel) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Carousel parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Carousel parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Carousel) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Carousel carousel) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(carousel);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Carousel, Builder> implements CarouselOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Carousel.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.CarouselOrBuilder
        public List<CarouselCard> getCarouselCardsList() {
            return Collections.unmodifiableList(((Carousel) this.instance).getCarouselCardsList());
        }

        @Override // com.google.apps.card.v1.CarouselOrBuilder
        public int getCarouselCardsCount() {
            return ((Carousel) this.instance).getCarouselCardsCount();
        }

        @Override // com.google.apps.card.v1.CarouselOrBuilder
        public CarouselCard getCarouselCards(int i) {
            return ((Carousel) this.instance).getCarouselCards(i);
        }

        public Builder setCarouselCards(int i, CarouselCard carouselCard) {
            copyOnWrite();
            ((Carousel) this.instance).setCarouselCards(i, carouselCard);
            return this;
        }

        public Builder setCarouselCards(int i, CarouselCard.Builder builder) {
            copyOnWrite();
            ((Carousel) this.instance).setCarouselCards(i, builder.build());
            return this;
        }

        public Builder addCarouselCards(CarouselCard carouselCard) {
            copyOnWrite();
            ((Carousel) this.instance).addCarouselCards(carouselCard);
            return this;
        }

        public Builder addCarouselCards(int i, CarouselCard carouselCard) {
            copyOnWrite();
            ((Carousel) this.instance).addCarouselCards(i, carouselCard);
            return this;
        }

        public Builder addCarouselCards(CarouselCard.Builder builder) {
            copyOnWrite();
            ((Carousel) this.instance).addCarouselCards(builder.build());
            return this;
        }

        public Builder addCarouselCards(int i, CarouselCard.Builder builder) {
            copyOnWrite();
            ((Carousel) this.instance).addCarouselCards(i, builder.build());
            return this;
        }

        public Builder addAllCarouselCards(Iterable<? extends CarouselCard> iterable) {
            copyOnWrite();
            ((Carousel) this.instance).addAllCarouselCards(iterable);
            return this;
        }

        public Builder clearCarouselCards() {
            copyOnWrite();
            ((Carousel) this.instance).clearCarouselCards();
            return this;
        }

        public Builder removeCarouselCards(int i) {
            copyOnWrite();
            ((Carousel) this.instance).removeCarouselCards(i);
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
                return new Carousel();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0004\u0004\u0001\u0000\u0001\u0000\u0004\u001b", new Object[]{"carouselCards_", CarouselCard.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Carousel> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Carousel.class) {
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
        Carousel carousel = new Carousel();
        DEFAULT_INSTANCE = carousel;
        GeneratedMessageLite.registerDefaultInstance(Carousel.class, carousel);
    }

    public static Carousel getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Carousel> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
