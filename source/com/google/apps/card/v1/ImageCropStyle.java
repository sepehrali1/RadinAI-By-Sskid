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

/* JADX INFO: loaded from: classes5.dex */
public final class ImageCropStyle extends GeneratedMessageLite<ImageCropStyle, Builder> implements ImageCropStyleOrBuilder {
    public static final int ASPECT_RATIO_FIELD_NUMBER = 2;
    private static final ImageCropStyle DEFAULT_INSTANCE;
    private static volatile Parser<ImageCropStyle> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private double aspectRatio_;
    private int type_;

    private ImageCropStyle() {
    }

    public enum ImageCropType implements Internal.EnumLite {
        IMAGE_CROP_TYPE_UNSPECIFIED(0),
        SQUARE(1),
        CIRCLE(2),
        RECTANGLE_CUSTOM(3),
        RECTANGLE_4_3(4),
        UNRECOGNIZED(-1);

        public static final int CIRCLE_VALUE = 2;
        public static final int IMAGE_CROP_TYPE_UNSPECIFIED_VALUE = 0;
        public static final int RECTANGLE_4_3_VALUE = 4;
        public static final int RECTANGLE_CUSTOM_VALUE = 3;
        public static final int SQUARE_VALUE = 1;
        private static final Internal.EnumLiteMap<ImageCropType> internalValueMap = new Internal.EnumLiteMap<ImageCropType>() { // from class: com.google.apps.card.v1.ImageCropStyle.ImageCropType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ImageCropType findValueByNumber(int i) {
                return ImageCropType.forNumber(i);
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
        public static ImageCropType valueOf(int i) {
            return forNumber(i);
        }

        public static ImageCropType forNumber(int i) {
            if (i == 0) {
                return IMAGE_CROP_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return SQUARE;
            }
            if (i == 2) {
                return CIRCLE;
            }
            if (i == 3) {
                return RECTANGLE_CUSTOM;
            }
            if (i != 4) {
                return null;
            }
            return RECTANGLE_4_3;
        }

        public static Internal.EnumLiteMap<ImageCropType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ImageCropTypeVerifier.INSTANCE;
        }

        private static final class ImageCropTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ImageCropTypeVerifier();

            private ImageCropTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ImageCropType.forNumber(i) != null;
            }
        }

        ImageCropType(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.ImageCropStyleOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.apps.card.v1.ImageCropStyleOrBuilder
    public ImageCropType getType() {
        ImageCropType imageCropTypeForNumber = ImageCropType.forNumber(this.type_);
        return imageCropTypeForNumber == null ? ImageCropType.UNRECOGNIZED : imageCropTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(ImageCropType imageCropType) {
        this.type_ = imageCropType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    @Override // com.google.apps.card.v1.ImageCropStyleOrBuilder
    public double getAspectRatio() {
        return this.aspectRatio_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAspectRatio(double d) {
        this.aspectRatio_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAspectRatio() {
        this.aspectRatio_ = 0.0d;
    }

    public static ImageCropStyle parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ImageCropStyle parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ImageCropStyle parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ImageCropStyle parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ImageCropStyle parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ImageCropStyle parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ImageCropStyle parseFrom(InputStream inputStream) throws IOException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ImageCropStyle parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ImageCropStyle parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ImageCropStyle) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ImageCropStyle parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ImageCropStyle) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ImageCropStyle parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ImageCropStyle parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ImageCropStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ImageCropStyle imageCropStyle) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(imageCropStyle);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ImageCropStyle, Builder> implements ImageCropStyleOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ImageCropStyle.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.ImageCropStyleOrBuilder
        public int getTypeValue() {
            return ((ImageCropStyle) this.instance).getTypeValue();
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((ImageCropStyle) this.instance).setTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.ImageCropStyleOrBuilder
        public ImageCropType getType() {
            return ((ImageCropStyle) this.instance).getType();
        }

        public Builder setType(ImageCropType imageCropType) {
            copyOnWrite();
            ((ImageCropStyle) this.instance).setType(imageCropType);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((ImageCropStyle) this.instance).clearType();
            return this;
        }

        @Override // com.google.apps.card.v1.ImageCropStyleOrBuilder
        public double getAspectRatio() {
            return ((ImageCropStyle) this.instance).getAspectRatio();
        }

        public Builder setAspectRatio(double d) {
            copyOnWrite();
            ((ImageCropStyle) this.instance).setAspectRatio(d);
            return this;
        }

        public Builder clearAspectRatio() {
            copyOnWrite();
            ((ImageCropStyle) this.instance).clearAspectRatio();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.ImageCropStyle$1, reason: invalid class name */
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
                return new ImageCropStyle();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u0000", new Object[]{"type_", "aspectRatio_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ImageCropStyle> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ImageCropStyle.class) {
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
        ImageCropStyle imageCropStyle = new ImageCropStyle();
        DEFAULT_INSTANCE = imageCropStyle;
        GeneratedMessageLite.registerDefaultInstance(ImageCropStyle.class, imageCropStyle);
    }

    public static ImageCropStyle getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ImageCropStyle> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
