package com.google.apps.card.v1;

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
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class TextParagraph extends GeneratedMessageLite<TextParagraph, Builder> implements TextParagraphOrBuilder {
    private static final TextParagraph DEFAULT_INSTANCE;
    public static final int MAX_LINES_FIELD_NUMBER = 2;
    private static volatile Parser<TextParagraph> PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 1;
    public static final int TEXT_SYNTAX_FIELD_NUMBER = 4;
    private int maxLines_;
    private int textSyntax_;
    private String text_ = "";

    private TextParagraph() {
    }

    public enum TextSyntax implements Internal.EnumLite {
        TEXT_SYNTAX_UNSPECIFIED(0),
        HTML(1),
        MARKDOWN(2),
        UNRECOGNIZED(-1);

        public static final int HTML_VALUE = 1;
        public static final int MARKDOWN_VALUE = 2;
        public static final int TEXT_SYNTAX_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<TextSyntax> internalValueMap = new Internal.EnumLiteMap<TextSyntax>() { // from class: com.google.apps.card.v1.TextParagraph.TextSyntax.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public TextSyntax findValueByNumber(int i) {
                return TextSyntax.forNumber(i);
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
        public static TextSyntax valueOf(int i) {
            return forNumber(i);
        }

        public static TextSyntax forNumber(int i) {
            if (i == 0) {
                return TEXT_SYNTAX_UNSPECIFIED;
            }
            if (i == 1) {
                return HTML;
            }
            if (i != 2) {
                return null;
            }
            return MARKDOWN;
        }

        public static Internal.EnumLiteMap<TextSyntax> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return TextSyntaxVerifier.INSTANCE;
        }

        private static final class TextSyntaxVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new TextSyntaxVerifier();

            private TextSyntaxVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return TextSyntax.forNumber(i) != null;
            }
        }

        TextSyntax(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.TextParagraphOrBuilder
    public String getText() {
        return this.text_;
    }

    @Override // com.google.apps.card.v1.TextParagraphOrBuilder
    public ByteString getTextBytes() {
        return ByteString.copyFromUtf8(this.text_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setText(String str) {
        Objects.requireNonNull(str);
        this.text_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearText() {
        this.text_ = getDefaultInstance().getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.text_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.TextParagraphOrBuilder
    public int getMaxLines() {
        return this.maxLines_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaxLines(int i) {
        this.maxLines_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMaxLines() {
        this.maxLines_ = 0;
    }

    @Override // com.google.apps.card.v1.TextParagraphOrBuilder
    public int getTextSyntaxValue() {
        return this.textSyntax_;
    }

    @Override // com.google.apps.card.v1.TextParagraphOrBuilder
    public TextSyntax getTextSyntax() {
        TextSyntax textSyntaxForNumber = TextSyntax.forNumber(this.textSyntax_);
        return textSyntaxForNumber == null ? TextSyntax.UNRECOGNIZED : textSyntaxForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextSyntaxValue(int i) {
        this.textSyntax_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextSyntax(TextSyntax textSyntax) {
        this.textSyntax_ = textSyntax.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTextSyntax() {
        this.textSyntax_ = 0;
    }

    public static TextParagraph parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static TextParagraph parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static TextParagraph parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static TextParagraph parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static TextParagraph parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static TextParagraph parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static TextParagraph parseFrom(InputStream inputStream) throws IOException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TextParagraph parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TextParagraph parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (TextParagraph) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static TextParagraph parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TextParagraph) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static TextParagraph parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static TextParagraph parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (TextParagraph) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(TextParagraph textParagraph) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(textParagraph);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<TextParagraph, Builder> implements TextParagraphOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(TextParagraph.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.TextParagraphOrBuilder
        public String getText() {
            return ((TextParagraph) this.instance).getText();
        }

        @Override // com.google.apps.card.v1.TextParagraphOrBuilder
        public ByteString getTextBytes() {
            return ((TextParagraph) this.instance).getTextBytes();
        }

        public Builder setText(String str) {
            copyOnWrite();
            ((TextParagraph) this.instance).setText(str);
            return this;
        }

        public Builder clearText() {
            copyOnWrite();
            ((TextParagraph) this.instance).clearText();
            return this;
        }

        public Builder setTextBytes(ByteString byteString) {
            copyOnWrite();
            ((TextParagraph) this.instance).setTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.TextParagraphOrBuilder
        public int getMaxLines() {
            return ((TextParagraph) this.instance).getMaxLines();
        }

        public Builder setMaxLines(int i) {
            copyOnWrite();
            ((TextParagraph) this.instance).setMaxLines(i);
            return this;
        }

        public Builder clearMaxLines() {
            copyOnWrite();
            ((TextParagraph) this.instance).clearMaxLines();
            return this;
        }

        @Override // com.google.apps.card.v1.TextParagraphOrBuilder
        public int getTextSyntaxValue() {
            return ((TextParagraph) this.instance).getTextSyntaxValue();
        }

        public Builder setTextSyntaxValue(int i) {
            copyOnWrite();
            ((TextParagraph) this.instance).setTextSyntaxValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.TextParagraphOrBuilder
        public TextSyntax getTextSyntax() {
            return ((TextParagraph) this.instance).getTextSyntax();
        }

        public Builder setTextSyntax(TextSyntax textSyntax) {
            copyOnWrite();
            ((TextParagraph) this.instance).setTextSyntax(textSyntax);
            return this;
        }

        public Builder clearTextSyntax() {
            copyOnWrite();
            ((TextParagraph) this.instance).clearTextSyntax();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.TextParagraph$1, reason: invalid class name */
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
                return new TextParagraph();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0004\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0004\f", new Object[]{"text_", "maxLines_", "textSyntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TextParagraph> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (TextParagraph.class) {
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
        TextParagraph textParagraph = new TextParagraph();
        DEFAULT_INSTANCE = textParagraph;
        GeneratedMessageLite.registerDefaultInstance(TextParagraph.class, textParagraph);
    }

    public static TextParagraph getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<TextParagraph> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
