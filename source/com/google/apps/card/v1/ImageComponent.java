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
public final class ImageComponent extends GeneratedMessageLite<ImageComponent, Builder> implements ImageComponentOrBuilder {
    public static final int ALT_TEXT_FIELD_NUMBER = 2;
    public static final int BORDER_STYLE_FIELD_NUMBER = 4;
    public static final int CROP_STYLE_FIELD_NUMBER = 3;
    private static final ImageComponent DEFAULT_INSTANCE;
    public static final int IMAGE_URI_FIELD_NUMBER = 1;
    private static volatile Parser<ImageComponent> PARSER;
    private int bitField0_;
    private BorderStyle borderStyle_;
    private ImageCropStyle cropStyle_;
    private String imageUri_ = "";
    private String altText_ = "";

    private ImageComponent() {
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public String getImageUri() {
        return this.imageUri_;
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public ByteString getImageUriBytes() {
        return ByteString.copyFromUtf8(this.imageUri_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageUri(String str) {
        Objects.requireNonNull(str);
        this.imageUri_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageUri() {
        this.imageUri_ = getDefaultInstance().getImageUri();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageUriBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.imageUri_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public String getAltText() {
        return this.altText_;
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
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

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public boolean hasCropStyle() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public ImageCropStyle getCropStyle() {
        ImageCropStyle imageCropStyle = this.cropStyle_;
        return imageCropStyle == null ? ImageCropStyle.getDefaultInstance() : imageCropStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCropStyle(ImageCropStyle imageCropStyle) {
        Objects.requireNonNull(imageCropStyle);
        this.cropStyle_ = imageCropStyle;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCropStyle(ImageCropStyle imageCropStyle) {
        Objects.requireNonNull(imageCropStyle);
        ImageCropStyle imageCropStyle2 = this.cropStyle_;
        if (imageCropStyle2 != null && imageCropStyle2 != ImageCropStyle.getDefaultInstance()) {
            this.cropStyle_ = ImageCropStyle.newBuilder(this.cropStyle_).mergeFrom(imageCropStyle).buildPartial();
        } else {
            this.cropStyle_ = imageCropStyle;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCropStyle() {
        this.cropStyle_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public boolean hasBorderStyle() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.apps.card.v1.ImageComponentOrBuilder
    public BorderStyle getBorderStyle() {
        BorderStyle borderStyle = this.borderStyle_;
        return borderStyle == null ? BorderStyle.getDefaultInstance() : borderStyle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBorderStyle(BorderStyle borderStyle) {
        Objects.requireNonNull(borderStyle);
        this.borderStyle_ = borderStyle;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBorderStyle(BorderStyle borderStyle) {
        Objects.requireNonNull(borderStyle);
        BorderStyle borderStyle2 = this.borderStyle_;
        if (borderStyle2 != null && borderStyle2 != BorderStyle.getDefaultInstance()) {
            this.borderStyle_ = BorderStyle.newBuilder(this.borderStyle_).mergeFrom(borderStyle).buildPartial();
        } else {
            this.borderStyle_ = borderStyle;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBorderStyle() {
        this.borderStyle_ = null;
        this.bitField0_ &= -3;
    }

    public static ImageComponent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ImageComponent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ImageComponent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ImageComponent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ImageComponent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ImageComponent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ImageComponent parseFrom(InputStream inputStream) throws IOException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ImageComponent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ImageComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ImageComponent) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ImageComponent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ImageComponent) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ImageComponent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ImageComponent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ImageComponent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ImageComponent imageComponent) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(imageComponent);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ImageComponent, Builder> implements ImageComponentOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ImageComponent.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public String getImageUri() {
            return ((ImageComponent) this.instance).getImageUri();
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public ByteString getImageUriBytes() {
            return ((ImageComponent) this.instance).getImageUriBytes();
        }

        public Builder setImageUri(String str) {
            copyOnWrite();
            ((ImageComponent) this.instance).setImageUri(str);
            return this;
        }

        public Builder clearImageUri() {
            copyOnWrite();
            ((ImageComponent) this.instance).clearImageUri();
            return this;
        }

        public Builder setImageUriBytes(ByteString byteString) {
            copyOnWrite();
            ((ImageComponent) this.instance).setImageUriBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public String getAltText() {
            return ((ImageComponent) this.instance).getAltText();
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public ByteString getAltTextBytes() {
            return ((ImageComponent) this.instance).getAltTextBytes();
        }

        public Builder setAltText(String str) {
            copyOnWrite();
            ((ImageComponent) this.instance).setAltText(str);
            return this;
        }

        public Builder clearAltText() {
            copyOnWrite();
            ((ImageComponent) this.instance).clearAltText();
            return this;
        }

        public Builder setAltTextBytes(ByteString byteString) {
            copyOnWrite();
            ((ImageComponent) this.instance).setAltTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public boolean hasCropStyle() {
            return ((ImageComponent) this.instance).hasCropStyle();
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public ImageCropStyle getCropStyle() {
            return ((ImageComponent) this.instance).getCropStyle();
        }

        public Builder setCropStyle(ImageCropStyle imageCropStyle) {
            copyOnWrite();
            ((ImageComponent) this.instance).setCropStyle(imageCropStyle);
            return this;
        }

        public Builder setCropStyle(ImageCropStyle.Builder builder) {
            copyOnWrite();
            ((ImageComponent) this.instance).setCropStyle(builder.build());
            return this;
        }

        public Builder mergeCropStyle(ImageCropStyle imageCropStyle) {
            copyOnWrite();
            ((ImageComponent) this.instance).mergeCropStyle(imageCropStyle);
            return this;
        }

        public Builder clearCropStyle() {
            copyOnWrite();
            ((ImageComponent) this.instance).clearCropStyle();
            return this;
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public boolean hasBorderStyle() {
            return ((ImageComponent) this.instance).hasBorderStyle();
        }

        @Override // com.google.apps.card.v1.ImageComponentOrBuilder
        public BorderStyle getBorderStyle() {
            return ((ImageComponent) this.instance).getBorderStyle();
        }

        public Builder setBorderStyle(BorderStyle borderStyle) {
            copyOnWrite();
            ((ImageComponent) this.instance).setBorderStyle(borderStyle);
            return this;
        }

        public Builder setBorderStyle(BorderStyle.Builder builder) {
            copyOnWrite();
            ((ImageComponent) this.instance).setBorderStyle(builder.build());
            return this;
        }

        public Builder mergeBorderStyle(BorderStyle borderStyle) {
            copyOnWrite();
            ((ImageComponent) this.instance).mergeBorderStyle(borderStyle);
            return this;
        }

        public Builder clearBorderStyle() {
            copyOnWrite();
            ((ImageComponent) this.instance).clearBorderStyle();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.ImageComponent$1, reason: invalid class name */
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
                return new ImageComponent();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "imageUri_", "altText_", "cropStyle_", "borderStyle_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ImageComponent> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ImageComponent.class) {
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
        ImageComponent imageComponent = new ImageComponent();
        DEFAULT_INSTANCE = imageComponent;
        GeneratedMessageLite.registerDefaultInstance(ImageComponent.class, imageComponent);
    }

    public static ImageComponent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ImageComponent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
