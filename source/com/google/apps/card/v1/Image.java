package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class Image extends GeneratedMessageLite<Image, Builder> implements ImageOrBuilder {
    public static final int ALT_TEXT_FIELD_NUMBER = 3;
    private static final Image DEFAULT_INSTANCE;
    public static final int IMAGE_URL_FIELD_NUMBER = 1;
    public static final int ON_CLICK_FIELD_NUMBER = 2;
    private static volatile Parser<Image> PARSER;
    private int bitField0_;
    private OnClick onClick_;
    private String imageUrl_ = "";
    private String altText_ = "";

    private Image() {
    }

    @Override // com.google.apps.card.v1.ImageOrBuilder
    public String getImageUrl() {
        return this.imageUrl_;
    }

    @Override // com.google.apps.card.v1.ImageOrBuilder
    public ByteString getImageUrlBytes() {
        return ByteString.copyFromUtf8(this.imageUrl_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageUrl(String str) {
        Objects.requireNonNull(str);
        this.imageUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageUrl() {
        this.imageUrl_ = getDefaultInstance().getImageUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageUrlBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.imageUrl_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.ImageOrBuilder
    public boolean hasOnClick() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.ImageOrBuilder
    public OnClick getOnClick() {
        OnClick onClick = this.onClick_;
        return onClick == null ? OnClick.getDefaultInstance() : onClick;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnClick(OnClick onClick) {
        Objects.requireNonNull(onClick);
        this.onClick_ = onClick;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOnClick(OnClick onClick) {
        Objects.requireNonNull(onClick);
        OnClick onClick2 = this.onClick_;
        if (onClick2 != null && onClick2 != OnClick.getDefaultInstance()) {
            this.onClick_ = OnClick.newBuilder(this.onClick_).mergeFrom(onClick).buildPartial();
        } else {
            this.onClick_ = onClick;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnClick() {
        this.onClick_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.ImageOrBuilder
    public String getAltText() {
        return this.altText_;
    }

    @Override // com.google.apps.card.v1.ImageOrBuilder
    public ByteString getAltTextBytes() {
        return ByteString.copyFromUtf8(this.altText_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAltText(String str) {
        Objects.requireNonNull(str);
        this.altText_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAltText() {
        this.altText_ = getDefaultInstance().getAltText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAltTextBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.altText_ = byteString.toStringUtf8();
    }

    public static Image parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Image parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Image parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Image parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Image parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Image parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Image parseFrom(InputStream inputStream) throws IOException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Image parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Image parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Image) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Image parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Image) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Image parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Image parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Image) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Image image) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(image);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Image, Builder> implements ImageOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Image.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ImageOrBuilder
        public String getImageUrl() {
            return ((Image) this.instance).getImageUrl();
        }

        @Override // com.google.apps.card.v1.ImageOrBuilder
        public ByteString getImageUrlBytes() {
            return ((Image) this.instance).getImageUrlBytes();
        }

        public Builder setImageUrl(String str) {
            copyOnWrite();
            ((Image) this.instance).setImageUrl(str);
            return this;
        }

        public Builder clearImageUrl() {
            copyOnWrite();
            ((Image) this.instance).clearImageUrl();
            return this;
        }

        public Builder setImageUrlBytes(ByteString byteString) {
            copyOnWrite();
            ((Image) this.instance).setImageUrlBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ImageOrBuilder
        public boolean hasOnClick() {
            return ((Image) this.instance).hasOnClick();
        }

        @Override // com.google.apps.card.v1.ImageOrBuilder
        public OnClick getOnClick() {
            return ((Image) this.instance).getOnClick();
        }

        public Builder setOnClick(OnClick onClick) {
            copyOnWrite();
            ((Image) this.instance).setOnClick(onClick);
            return this;
        }

        public Builder setOnClick(OnClick.Builder builder) {
            copyOnWrite();
            ((Image) this.instance).setOnClick(builder.build());
            return this;
        }

        public Builder mergeOnClick(OnClick onClick) {
            copyOnWrite();
            ((Image) this.instance).mergeOnClick(onClick);
            return this;
        }

        public Builder clearOnClick() {
            copyOnWrite();
            ((Image) this.instance).clearOnClick();
            return this;
        }

        @Override // com.google.apps.card.v1.ImageOrBuilder
        public String getAltText() {
            return ((Image) this.instance).getAltText();
        }

        @Override // com.google.apps.card.v1.ImageOrBuilder
        public ByteString getAltTextBytes() {
            return ((Image) this.instance).getAltTextBytes();
        }

        public Builder setAltText(String str) {
            copyOnWrite();
            ((Image) this.instance).setAltText(str);
            return this;
        }

        public Builder clearAltText() {
            copyOnWrite();
            ((Image) this.instance).clearAltText();
            return this;
        }

        public Builder setAltTextBytes(ByteString byteString) {
            copyOnWrite();
            ((Image) this.instance).setAltTextBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Image$1, reason: invalid class name */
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
                return new Image();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003Ȉ", new Object[]{"bitField0_", "imageUrl_", "onClick_", "altText_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Image> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Image.class) {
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
        Image image = new Image();
        DEFAULT_INSTANCE = image;
        GeneratedMessageLite.registerDefaultInstance(Image.class, image);
    }

    public static Image getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Image> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
