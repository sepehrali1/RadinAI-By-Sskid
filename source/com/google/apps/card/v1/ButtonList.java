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
public final class ButtonList extends GeneratedMessageLite<ButtonList, Builder> implements ButtonListOrBuilder {
    public static final int BUTTONS_FIELD_NUMBER = 1;
    private static final ButtonList DEFAULT_INSTANCE;
    private static volatile Parser<ButtonList> PARSER;
    private Internal.ProtobufList<Button> buttons_ = emptyProtobufList();

    private ButtonList() {
    }

    @Override // com.google.apps.card.v1.ButtonListOrBuilder
    public List<Button> getButtonsList() {
        return this.buttons_;
    }

    public List<? extends ButtonOrBuilder> getButtonsOrBuilderList() {
        return this.buttons_;
    }

    @Override // com.google.apps.card.v1.ButtonListOrBuilder
    public int getButtonsCount() {
        return this.buttons_.size();
    }

    @Override // com.google.apps.card.v1.ButtonListOrBuilder
    public Button getButtons(int i) {
        return this.buttons_.get(i);
    }

    public ButtonOrBuilder getButtonsOrBuilder(int i) {
        return this.buttons_.get(i);
    }

    private void ensureButtonsIsMutable() {
        Internal.ProtobufList<Button> protobufList = this.buttons_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.buttons_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtons(int i, Button button) {
        Objects.requireNonNull(button);
        ensureButtonsIsMutable();
        this.buttons_.set(i, button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addButtons(Button button) {
        Objects.requireNonNull(button);
        ensureButtonsIsMutable();
        this.buttons_.add(button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addButtons(int i, Button button) {
        Objects.requireNonNull(button);
        ensureButtonsIsMutable();
        this.buttons_.add(i, button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllButtons(Iterable<? extends Button> iterable) {
        ensureButtonsIsMutable();
        AbstractMessageLite.addAll(iterable, this.buttons_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearButtons() {
        this.buttons_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeButtons(int i) {
        ensureButtonsIsMutable();
        this.buttons_.remove(i);
    }

    public static ButtonList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ButtonList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ButtonList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ButtonList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ButtonList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ButtonList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ButtonList parseFrom(InputStream inputStream) throws IOException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ButtonList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ButtonList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ButtonList) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ButtonList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ButtonList) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ButtonList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ButtonList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ButtonList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ButtonList buttonList) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(buttonList);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ButtonList, Builder> implements ButtonListOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ButtonList.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ButtonListOrBuilder
        public List<Button> getButtonsList() {
            return Collections.unmodifiableList(((ButtonList) this.instance).getButtonsList());
        }

        @Override // com.google.apps.card.v1.ButtonListOrBuilder
        public int getButtonsCount() {
            return ((ButtonList) this.instance).getButtonsCount();
        }

        @Override // com.google.apps.card.v1.ButtonListOrBuilder
        public Button getButtons(int i) {
            return ((ButtonList) this.instance).getButtons(i);
        }

        public Builder setButtons(int i, Button button) {
            copyOnWrite();
            ((ButtonList) this.instance).setButtons(i, button);
            return this;
        }

        public Builder setButtons(int i, Button.Builder builder) {
            copyOnWrite();
            ((ButtonList) this.instance).setButtons(i, builder.build());
            return this;
        }

        public Builder addButtons(Button button) {
            copyOnWrite();
            ((ButtonList) this.instance).addButtons(button);
            return this;
        }

        public Builder addButtons(int i, Button button) {
            copyOnWrite();
            ((ButtonList) this.instance).addButtons(i, button);
            return this;
        }

        public Builder addButtons(Button.Builder builder) {
            copyOnWrite();
            ((ButtonList) this.instance).addButtons(builder.build());
            return this;
        }

        public Builder addButtons(int i, Button.Builder builder) {
            copyOnWrite();
            ((ButtonList) this.instance).addButtons(i, builder.build());
            return this;
        }

        public Builder addAllButtons(Iterable<? extends Button> iterable) {
            copyOnWrite();
            ((ButtonList) this.instance).addAllButtons(iterable);
            return this;
        }

        public Builder clearButtons() {
            copyOnWrite();
            ((ButtonList) this.instance).clearButtons();
            return this;
        }

        public Builder removeButtons(int i) {
            copyOnWrite();
            ((ButtonList) this.instance).removeButtons(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.ButtonList$1, reason: invalid class name */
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
                return new ButtonList();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"buttons_", Button.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ButtonList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ButtonList.class) {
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
        ButtonList buttonList = new ButtonList();
        DEFAULT_INSTANCE = buttonList;
        GeneratedMessageLite.registerDefaultInstance(ButtonList.class, buttonList);
    }

    public static ButtonList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ButtonList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
