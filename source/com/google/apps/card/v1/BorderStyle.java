package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.type.Color;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class BorderStyle extends GeneratedMessageLite<BorderStyle, Builder> implements BorderStyleOrBuilder {
    public static final int CORNER_RADIUS_FIELD_NUMBER = 3;
    private static final BorderStyle DEFAULT_INSTANCE;
    private static volatile Parser<BorderStyle> PARSER = null;
    public static final int STROKE_COLOR_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private int cornerRadius_;
    private Color strokeColor_;
    private int type_;

    private BorderStyle() {
    }

    public enum BorderType implements Internal.EnumLite {
        BORDER_TYPE_UNSPECIFIED(0),
        NO_BORDER(1),
        STROKE(2),
        UNRECOGNIZED(-1);

        public static final int BORDER_TYPE_UNSPECIFIED_VALUE = 0;
        public static final int NO_BORDER_VALUE = 1;
        public static final int STROKE_VALUE = 2;
        private static final Internal.EnumLiteMap<BorderType> internalValueMap = new Internal.EnumLiteMap<BorderType>() { // from class: com.google.apps.card.v1.BorderStyle.BorderType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BorderType findValueByNumber(int i) {
                return BorderType.forNumber(i);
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
        public static BorderType valueOf(int i) {
            return forNumber(i);
        }

        public static BorderType forNumber(int i) {
            if (i == 0) {
                return BORDER_TYPE_UNSPECIFIED;
            }
            if (i == 1) {
                return NO_BORDER;
            }
            if (i != 2) {
                return null;
            }
            return STROKE;
        }

        public static Internal.EnumLiteMap<BorderType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return BorderTypeVerifier.INSTANCE;
        }

        private static final class BorderTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new BorderTypeVerifier();

            private BorderTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return BorderType.forNumber(i) != null;
            }
        }

        BorderType(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.BorderStyleOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.apps.card.v1.BorderStyleOrBuilder
    public BorderType getType() {
        BorderType borderTypeForNumber = BorderType.forNumber(this.type_);
        return borderTypeForNumber == null ? BorderType.UNRECOGNIZED : borderTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(BorderType borderType) {
        this.type_ = borderType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    @Override // com.google.apps.card.v1.BorderStyleOrBuilder
    public boolean hasStrokeColor() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.apps.card.v1.BorderStyleOrBuilder
    public Color getStrokeColor() {
        Color color = this.strokeColor_;
        return color == null ? Color.getDefaultInstance() : color;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStrokeColor(Color color) {
        Objects.requireNonNull(color);
        this.strokeColor_ = color;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStrokeColor(Color color) {
        Objects.requireNonNull(color);
        Color color2 = this.strokeColor_;
        if (color2 != null && color2 != Color.getDefaultInstance()) {
            this.strokeColor_ = Color.newBuilder(this.strokeColor_).mergeFrom(color).buildPartial();
        } else {
            this.strokeColor_ = color;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStrokeColor() {
        this.strokeColor_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.apps.card.v1.BorderStyleOrBuilder
    public int getCornerRadius() {
        return this.cornerRadius_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCornerRadius(int i) {
        this.cornerRadius_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCornerRadius() {
        this.cornerRadius_ = 0;
    }

    public static BorderStyle parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static BorderStyle parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static BorderStyle parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static BorderStyle parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static BorderStyle parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BorderStyle parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static BorderStyle parseFrom(InputStream inputStream) throws IOException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BorderStyle parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BorderStyle parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BorderStyle) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BorderStyle parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BorderStyle) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static BorderStyle parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static BorderStyle parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BorderStyle) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(BorderStyle borderStyle) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(borderStyle);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<BorderStyle, Builder> implements BorderStyleOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(BorderStyle.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.BorderStyleOrBuilder
        public int getTypeValue() {
            return ((BorderStyle) this.instance).getTypeValue();
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((BorderStyle) this.instance).setTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.BorderStyleOrBuilder
        public BorderType getType() {
            return ((BorderStyle) this.instance).getType();
        }

        public Builder setType(BorderType borderType) {
            copyOnWrite();
            ((BorderStyle) this.instance).setType(borderType);
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((BorderStyle) this.instance).clearType();
            return this;
        }

        @Override // com.google.apps.card.v1.BorderStyleOrBuilder
        public boolean hasStrokeColor() {
            return ((BorderStyle) this.instance).hasStrokeColor();
        }

        @Override // com.google.apps.card.v1.BorderStyleOrBuilder
        public Color getStrokeColor() {
            return ((BorderStyle) this.instance).getStrokeColor();
        }

        public Builder setStrokeColor(Color color) {
            copyOnWrite();
            ((BorderStyle) this.instance).setStrokeColor(color);
            return this;
        }

        public Builder setStrokeColor(Color.Builder builder) {
            copyOnWrite();
            ((BorderStyle) this.instance).setStrokeColor(builder.build());
            return this;
        }

        public Builder mergeStrokeColor(Color color) {
            copyOnWrite();
            ((BorderStyle) this.instance).mergeStrokeColor(color);
            return this;
        }

        public Builder clearStrokeColor() {
            copyOnWrite();
            ((BorderStyle) this.instance).clearStrokeColor();
            return this;
        }

        @Override // com.google.apps.card.v1.BorderStyleOrBuilder
        public int getCornerRadius() {
            return ((BorderStyle) this.instance).getCornerRadius();
        }

        public Builder setCornerRadius(int i) {
            copyOnWrite();
            ((BorderStyle) this.instance).setCornerRadius(i);
            return this;
        }

        public Builder clearCornerRadius() {
            copyOnWrite();
            ((BorderStyle) this.instance).clearCornerRadius();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.BorderStyle$1, reason: invalid class name */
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
                return new BorderStyle();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003\u0004", new Object[]{"bitField0_", "type_", "strokeColor_", "cornerRadius_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BorderStyle> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (BorderStyle.class) {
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
        BorderStyle borderStyle = new BorderStyle();
        DEFAULT_INSTANCE = borderStyle;
        GeneratedMessageLite.registerDefaultInstance(BorderStyle.class, borderStyle);
    }

    public static BorderStyle getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<BorderStyle> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
