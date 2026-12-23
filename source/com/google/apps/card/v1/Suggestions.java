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
public final class Suggestions extends GeneratedMessageLite<Suggestions, Builder> implements SuggestionsOrBuilder {
    private static final Suggestions DEFAULT_INSTANCE;
    public static final int ITEMS_FIELD_NUMBER = 1;
    private static volatile Parser<Suggestions> PARSER;
    private Internal.ProtobufList<SuggestionItem> items_ = emptyProtobufList();

    public interface SuggestionItemOrBuilder extends MessageLiteOrBuilder {
        SuggestionItem.ContentCase getContentCase();

        String getText();

        ByteString getTextBytes();

        boolean hasText();
    }

    private Suggestions() {
    }

    public static final class SuggestionItem extends GeneratedMessageLite<SuggestionItem, Builder> implements SuggestionItemOrBuilder {
        private static final SuggestionItem DEFAULT_INSTANCE;
        private static volatile Parser<SuggestionItem> PARSER = null;
        public static final int TEXT_FIELD_NUMBER = 1;
        private int contentCase_ = 0;
        private Object content_;

        private SuggestionItem() {
        }

        public enum ContentCase implements AbstractMessageLite.InternalOneOfEnum {
            TEXT(1),
            CONTENT_NOT_SET(0);

            private final int value;

            ContentCase(int i) {
                this.value = i;
            }

            @Deprecated
            public static ContentCase valueOf(int i) {
                return forNumber(i);
            }

            public static ContentCase forNumber(int i) {
                if (i == 0) {
                    return CONTENT_NOT_SET;
                }
                if (i != 1) {
                    return null;
                }
                return TEXT;
            }

            @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
            public int getNumber() {
                return this.value;
            }
        }

        @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
        public ContentCase getContentCase() {
            return ContentCase.forNumber(this.contentCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearContent() {
            this.contentCase_ = 0;
            this.content_ = null;
        }

        @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
        public boolean hasText() {
            return this.contentCase_ == 1;
        }

        @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
        public String getText() {
            if (this.contentCase_ == 1) {
                return (String) this.content_;
            }
            return "";
        }

        @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
        public ByteString getTextBytes() {
            String str;
            if (this.contentCase_ != 1) {
                str = "";
            } else {
                str = (String) this.content_;
            }
            return ByteString.copyFromUtf8(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setText(String str) {
            Objects.requireNonNull(str);
            this.contentCase_ = 1;
            this.content_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearText() {
            if (this.contentCase_ == 1) {
                this.contentCase_ = 0;
                this.content_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTextBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.content_ = byteString.toStringUtf8();
            this.contentCase_ = 1;
        }

        public static SuggestionItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SuggestionItem parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SuggestionItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SuggestionItem parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SuggestionItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SuggestionItem parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SuggestionItem parseFrom(InputStream inputStream) throws IOException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SuggestionItem parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SuggestionItem parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SuggestionItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SuggestionItem parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SuggestionItem) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SuggestionItem parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SuggestionItem parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SuggestionItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SuggestionItem suggestionItem) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(suggestionItem);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<SuggestionItem, Builder> implements SuggestionItemOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SuggestionItem.DEFAULT_INSTANCE);
            }

            @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
            public ContentCase getContentCase() {
                return ((SuggestionItem) this.instance).getContentCase();
            }

            public Builder clearContent() {
                copyOnWrite();
                ((SuggestionItem) this.instance).clearContent();
                return this;
            }

            @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
            public boolean hasText() {
                return ((SuggestionItem) this.instance).hasText();
            }

            @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
            public String getText() {
                return ((SuggestionItem) this.instance).getText();
            }

            @Override // com.google.apps.card.v1.Suggestions.SuggestionItemOrBuilder
            public ByteString getTextBytes() {
                return ((SuggestionItem) this.instance).getTextBytes();
            }

            public Builder setText(String str) {
                copyOnWrite();
                ((SuggestionItem) this.instance).setText(str);
                return this;
            }

            public Builder clearText() {
                copyOnWrite();
                ((SuggestionItem) this.instance).clearText();
                return this;
            }

            public Builder setTextBytes(ByteString byteString) {
                copyOnWrite();
                ((SuggestionItem) this.instance).setTextBytes(byteString);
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
                    return new SuggestionItem();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȼ\u0000", new Object[]{"content_", "contentCase_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SuggestionItem> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (SuggestionItem.class) {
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
            SuggestionItem suggestionItem = new SuggestionItem();
            DEFAULT_INSTANCE = suggestionItem;
            GeneratedMessageLite.registerDefaultInstance(SuggestionItem.class, suggestionItem);
        }

        public static SuggestionItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SuggestionItem> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Suggestions$1, reason: invalid class name */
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

    @Override // com.google.apps.card.v1.SuggestionsOrBuilder
    public List<SuggestionItem> getItemsList() {
        return this.items_;
    }

    public List<? extends SuggestionItemOrBuilder> getItemsOrBuilderList() {
        return this.items_;
    }

    @Override // com.google.apps.card.v1.SuggestionsOrBuilder
    public int getItemsCount() {
        return this.items_.size();
    }

    @Override // com.google.apps.card.v1.SuggestionsOrBuilder
    public SuggestionItem getItems(int i) {
        return this.items_.get(i);
    }

    public SuggestionItemOrBuilder getItemsOrBuilder(int i) {
        return this.items_.get(i);
    }

    private void ensureItemsIsMutable() {
        Internal.ProtobufList<SuggestionItem> protobufList = this.items_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.items_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItems(int i, SuggestionItem suggestionItem) {
        Objects.requireNonNull(suggestionItem);
        ensureItemsIsMutable();
        this.items_.set(i, suggestionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(SuggestionItem suggestionItem) {
        Objects.requireNonNull(suggestionItem);
        ensureItemsIsMutable();
        this.items_.add(suggestionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addItems(int i, SuggestionItem suggestionItem) {
        Objects.requireNonNull(suggestionItem);
        ensureItemsIsMutable();
        this.items_.add(i, suggestionItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllItems(Iterable<? extends SuggestionItem> iterable) {
        ensureItemsIsMutable();
        AbstractMessageLite.addAll(iterable, this.items_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearItems() {
        this.items_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeItems(int i) {
        ensureItemsIsMutable();
        this.items_.remove(i);
    }

    public static Suggestions parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Suggestions parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Suggestions parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Suggestions parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Suggestions parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Suggestions parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Suggestions parseFrom(InputStream inputStream) throws IOException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Suggestions parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Suggestions parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Suggestions) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Suggestions parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Suggestions) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Suggestions parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Suggestions parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Suggestions) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Suggestions suggestions) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(suggestions);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Suggestions, Builder> implements SuggestionsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Suggestions.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.SuggestionsOrBuilder
        public List<SuggestionItem> getItemsList() {
            return Collections.unmodifiableList(((Suggestions) this.instance).getItemsList());
        }

        @Override // com.google.apps.card.v1.SuggestionsOrBuilder
        public int getItemsCount() {
            return ((Suggestions) this.instance).getItemsCount();
        }

        @Override // com.google.apps.card.v1.SuggestionsOrBuilder
        public SuggestionItem getItems(int i) {
            return ((Suggestions) this.instance).getItems(i);
        }

        public Builder setItems(int i, SuggestionItem suggestionItem) {
            copyOnWrite();
            ((Suggestions) this.instance).setItems(i, suggestionItem);
            return this;
        }

        public Builder setItems(int i, SuggestionItem.Builder builder) {
            copyOnWrite();
            ((Suggestions) this.instance).setItems(i, builder.build());
            return this;
        }

        public Builder addItems(SuggestionItem suggestionItem) {
            copyOnWrite();
            ((Suggestions) this.instance).addItems(suggestionItem);
            return this;
        }

        public Builder addItems(int i, SuggestionItem suggestionItem) {
            copyOnWrite();
            ((Suggestions) this.instance).addItems(i, suggestionItem);
            return this;
        }

        public Builder addItems(SuggestionItem.Builder builder) {
            copyOnWrite();
            ((Suggestions) this.instance).addItems(builder.build());
            return this;
        }

        public Builder addItems(int i, SuggestionItem.Builder builder) {
            copyOnWrite();
            ((Suggestions) this.instance).addItems(i, builder.build());
            return this;
        }

        public Builder addAllItems(Iterable<? extends SuggestionItem> iterable) {
            copyOnWrite();
            ((Suggestions) this.instance).addAllItems(iterable);
            return this;
        }

        public Builder clearItems() {
            copyOnWrite();
            ((Suggestions) this.instance).clearItems();
            return this;
        }

        public Builder removeItems(int i) {
            copyOnWrite();
            ((Suggestions) this.instance).removeItems(i);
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
                return new Suggestions();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"items_", SuggestionItem.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Suggestions> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Suggestions.class) {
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
        Suggestions suggestions = new Suggestions();
        DEFAULT_INSTANCE = suggestions;
        GeneratedMessageLite.registerDefaultInstance(Suggestions.class, suggestions);
    }

    public static Suggestions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Suggestions> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
