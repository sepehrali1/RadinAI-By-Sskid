package com.google.apps.card.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ChipList extends GeneratedMessageLite<ChipList, Builder> implements ChipListOrBuilder {
    public static final int CHIPS_FIELD_NUMBER = 2;
    private static final ChipList DEFAULT_INSTANCE;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    private static volatile Parser<ChipList> PARSER;
    private Internal.ProtobufList<Chip> chips_ = emptyProtobufList();
    private int layout_;

    private ChipList() {
    }

    public enum Layout implements Internal.EnumLite {
        LAYOUT_UNSPECIFIED(0),
        WRAPPED(1),
        HORIZONTAL_SCROLLABLE(2),
        UNRECOGNIZED(-1);

        public static final int HORIZONTAL_SCROLLABLE_VALUE = 2;
        public static final int LAYOUT_UNSPECIFIED_VALUE = 0;
        public static final int WRAPPED_VALUE = 1;
        private static final Internal.EnumLiteMap<Layout> internalValueMap = new Internal.EnumLiteMap<Layout>() { // from class: com.google.apps.card.v1.ChipList.Layout.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Layout findValueByNumber(int i) {
                return Layout.forNumber(i);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                return Internal.throwCannotGetNumberOfUnrecognized();
            }
            return this.value;
        }

        @Deprecated
        public static Layout valueOf(int i) {
            return forNumber(i);
        }

        public static Layout forNumber(int i) {
            if (i == 0) {
                return LAYOUT_UNSPECIFIED;
            }
            if (i == 1) {
                return WRAPPED;
            }
            if (i != 2) {
                return null;
            }
            return HORIZONTAL_SCROLLABLE;
        }

        public static Internal.EnumLiteMap<Layout> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return LayoutVerifier.INSTANCE;
        }

        private static final class LayoutVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new LayoutVerifier();

            private LayoutVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return Layout.forNumber(i) != null;
            }
        }

        Layout(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.ChipListOrBuilder
    public int getLayoutValue() {
        return this.layout_;
    }

    @Override // com.google.apps.card.v1.ChipListOrBuilder
    public Layout getLayout() {
        Layout layoutForNumber = Layout.forNumber(this.layout_);
        return layoutForNumber == null ? Layout.UNRECOGNIZED : layoutForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLayoutValue(int i) {
        this.layout_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLayout(Layout layout) {
        this.layout_ = layout.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLayout() {
        this.layout_ = 0;
    }

    @Override // com.google.apps.card.v1.ChipListOrBuilder
    public List<Chip> getChipsList() {
        return this.chips_;
    }

    public List<? extends ChipOrBuilder> getChipsOrBuilderList() {
        return this.chips_;
    }

    @Override // com.google.apps.card.v1.ChipListOrBuilder
    public int getChipsCount() {
        return this.chips_.size();
    }

    @Override // com.google.apps.card.v1.ChipListOrBuilder
    public Chip getChips(int i) {
        return this.chips_.get(i);
    }

    public ChipOrBuilder getChipsOrBuilder(int i) {
        return this.chips_.get(i);
    }

    private void ensureChipsIsMutable() {
        Internal.ProtobufList<Chip> protobufList = this.chips_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.chips_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChips(int i, Chip chip) {
        Objects.requireNonNull(chip);
        ensureChipsIsMutable();
        this.chips_.set(i, chip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addChips(Chip chip) {
        Objects.requireNonNull(chip);
        ensureChipsIsMutable();
        this.chips_.add(chip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addChips(int i, Chip chip) {
        Objects.requireNonNull(chip);
        ensureChipsIsMutable();
        this.chips_.add(i, chip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllChips(Iterable<? extends Chip> iterable) {
        ensureChipsIsMutable();
        AbstractMessageLite.addAll(iterable, this.chips_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChips() {
        this.chips_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeChips(int i) {
        ensureChipsIsMutable();
        this.chips_.remove(i);
    }

    public static ChipList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ChipList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ChipList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ChipList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ChipList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ChipList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ChipList parseFrom(InputStream inputStream) throws IOException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ChipList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ChipList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ChipList) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ChipList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ChipList) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ChipList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ChipList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ChipList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ChipList chipList) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(chipList);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ChipList, Builder> implements ChipListOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ChipList.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ChipListOrBuilder
        public int getLayoutValue() {
            return ((ChipList) this.instance).getLayoutValue();
        }

        public Builder setLayoutValue(int i) {
            copyOnWrite();
            ((ChipList) this.instance).setLayoutValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ChipListOrBuilder
        public Layout getLayout() {
            return ((ChipList) this.instance).getLayout();
        }

        public Builder setLayout(Layout layout) {
            copyOnWrite();
            ((ChipList) this.instance).setLayout(layout);
            return this;
        }

        public Builder clearLayout() {
            copyOnWrite();
            ((ChipList) this.instance).clearLayout();
            return this;
        }

        @Override // com.google.apps.card.v1.ChipListOrBuilder
        public List<Chip> getChipsList() {
            return Collections.unmodifiableList(((ChipList) this.instance).getChipsList());
        }

        @Override // com.google.apps.card.v1.ChipListOrBuilder
        public int getChipsCount() {
            return ((ChipList) this.instance).getChipsCount();
        }

        @Override // com.google.apps.card.v1.ChipListOrBuilder
        public Chip getChips(int i) {
            return ((ChipList) this.instance).getChips(i);
        }

        public Builder setChips(int i, Chip chip) {
            copyOnWrite();
            ((ChipList) this.instance).setChips(i, chip);
            return this;
        }

        public Builder setChips(int i, Chip.Builder builder) {
            copyOnWrite();
            ((ChipList) this.instance).setChips(i, builder.build());
            return this;
        }

        public Builder addChips(Chip chip) {
            copyOnWrite();
            ((ChipList) this.instance).addChips(chip);
            return this;
        }

        public Builder addChips(int i, Chip chip) {
            copyOnWrite();
            ((ChipList) this.instance).addChips(i, chip);
            return this;
        }

        public Builder addChips(Chip.Builder builder) {
            copyOnWrite();
            ((ChipList) this.instance).addChips(builder.build());
            return this;
        }

        public Builder addChips(int i, Chip.Builder builder) {
            copyOnWrite();
            ((ChipList) this.instance).addChips(i, builder.build());
            return this;
        }

        public Builder addAllChips(Iterable<? extends Chip> iterable) {
            copyOnWrite();
            ((ChipList) this.instance).addAllChips(iterable);
            return this;
        }

        public Builder clearChips() {
            copyOnWrite();
            ((ChipList) this.instance).clearChips();
            return this;
        }

        public Builder removeChips(int i) {
            copyOnWrite();
            ((ChipList) this.instance).removeChips(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.ChipList$1, reason: invalid class name */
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new ChipList();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"layout_", "chips_", Chip.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ChipList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ChipList.class) {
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
        ChipList chipList = new ChipList();
        DEFAULT_INSTANCE = chipList;
        GeneratedMessageLite.registerDefaultInstance(ChipList.class, chipList);
    }

    public static ChipList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ChipList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
