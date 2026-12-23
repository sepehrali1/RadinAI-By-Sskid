package com.google.apps.card.v1;

import com.google.protobuf.AbstractMessageLite;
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
public final class Icon extends GeneratedMessageLite<Icon, Builder> implements IconOrBuilder {
    public static final int ALT_TEXT_FIELD_NUMBER = 3;
    private static final Icon DEFAULT_INSTANCE;
    public static final int ICON_URL_FIELD_NUMBER = 2;
    public static final int IMAGE_TYPE_FIELD_NUMBER = 4;
    public static final int KNOWN_ICON_FIELD_NUMBER = 1;
    public static final int MATERIAL_ICON_FIELD_NUMBER = 5;
    private static volatile Parser<Icon> PARSER;
    private Object icons_;
    private int imageType_;
    private int iconsCase_ = 0;
    private String altText_ = "";

    private Icon() {
    }

    public enum IconsCase implements AbstractMessageLite.InternalOneOfEnum {
        KNOWN_ICON(1),
        ICON_URL(2),
        MATERIAL_ICON(5),
        ICONS_NOT_SET(0);

        private final int value;

        IconsCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static IconsCase valueOf(int i) {
            return forNumber(i);
        }

        public static IconsCase forNumber(int i) {
            if (i == 0) {
                return ICONS_NOT_SET;
            }
            if (i == 1) {
                return KNOWN_ICON;
            }
            if (i == 2) {
                return ICON_URL;
            }
            if (i != 5) {
                return null;
            }
            return MATERIAL_ICON;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public IconsCase getIconsCase() {
        return IconsCase.forNumber(this.iconsCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIcons() {
        this.iconsCase_ = 0;
        this.icons_ = null;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public boolean hasKnownIcon() {
        return this.iconsCase_ == 1;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public String getKnownIcon() {
        if (this.iconsCase_ == 1) {
            return (String) this.icons_;
        }
        return "";
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public ByteString getKnownIconBytes() {
        String str;
        if (this.iconsCase_ != 1) {
            str = "";
        } else {
            str = (String) this.icons_;
        }
        return ByteString.copyFromUtf8(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKnownIcon(String str) {
        Objects.requireNonNull(str);
        this.iconsCase_ = 1;
        this.icons_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKnownIcon() {
        if (this.iconsCase_ == 1) {
            this.iconsCase_ = 0;
            this.icons_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setKnownIconBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.icons_ = byteString.toStringUtf8();
        this.iconsCase_ = 1;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public boolean hasIconUrl() {
        return this.iconsCase_ == 2;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public String getIconUrl() {
        if (this.iconsCase_ == 2) {
            return (String) this.icons_;
        }
        return "";
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public ByteString getIconUrlBytes() {
        String str;
        if (this.iconsCase_ != 2) {
            str = "";
        } else {
            str = (String) this.icons_;
        }
        return ByteString.copyFromUtf8(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIconUrl(String str) {
        Objects.requireNonNull(str);
        this.iconsCase_ = 2;
        this.icons_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIconUrl() {
        if (this.iconsCase_ == 2) {
            this.iconsCase_ = 0;
            this.icons_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIconUrlBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.icons_ = byteString.toStringUtf8();
        this.iconsCase_ = 2;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public boolean hasMaterialIcon() {
        return this.iconsCase_ == 5;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public MaterialIcon getMaterialIcon() {
        if (this.iconsCase_ == 5) {
            return (MaterialIcon) this.icons_;
        }
        return MaterialIcon.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaterialIcon(MaterialIcon materialIcon) {
        Objects.requireNonNull(materialIcon);
        this.icons_ = materialIcon;
        this.iconsCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMaterialIcon(MaterialIcon materialIcon) {
        Objects.requireNonNull(materialIcon);
        if (this.iconsCase_ == 5 && this.icons_ != MaterialIcon.getDefaultInstance()) {
            this.icons_ = MaterialIcon.newBuilder((MaterialIcon) this.icons_).mergeFrom(materialIcon).buildPartial();
        } else {
            this.icons_ = materialIcon;
        }
        this.iconsCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMaterialIcon() {
        if (this.iconsCase_ == 5) {
            this.iconsCase_ = 0;
            this.icons_ = null;
        }
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public String getAltText() {
        return this.altText_;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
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

    @Override // com.google.apps.card.v1.IconOrBuilder
    public int getImageTypeValue() {
        return this.imageType_;
    }

    @Override // com.google.apps.card.v1.IconOrBuilder
    public Widget.ImageType getImageType() {
        Widget.ImageType imageTypeForNumber = Widget.ImageType.forNumber(this.imageType_);
        return imageTypeForNumber == null ? Widget.ImageType.UNRECOGNIZED : imageTypeForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageTypeValue(int i) {
        this.imageType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageType(Widget.ImageType imageType) {
        this.imageType_ = imageType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageType() {
        this.imageType_ = 0;
    }

    public static Icon parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Icon parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Icon parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Icon parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Icon parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Icon parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Icon parseFrom(InputStream inputStream) throws IOException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Icon parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Icon parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Icon) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Icon parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Icon) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Icon parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Icon parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Icon) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Icon icon) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(icon);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Icon, Builder> implements IconOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Icon.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public IconsCase getIconsCase() {
            return ((Icon) this.instance).getIconsCase();
        }

        public Builder clearIcons() {
            copyOnWrite();
            ((Icon) this.instance).clearIcons();
            return this;
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public boolean hasKnownIcon() {
            return ((Icon) this.instance).hasKnownIcon();
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public String getKnownIcon() {
            return ((Icon) this.instance).getKnownIcon();
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public ByteString getKnownIconBytes() {
            return ((Icon) this.instance).getKnownIconBytes();
        }

        public Builder setKnownIcon(String str) {
            copyOnWrite();
            ((Icon) this.instance).setKnownIcon(str);
            return this;
        }

        public Builder clearKnownIcon() {
            copyOnWrite();
            ((Icon) this.instance).clearKnownIcon();
            return this;
        }

        public Builder setKnownIconBytes(ByteString byteString) {
            copyOnWrite();
            ((Icon) this.instance).setKnownIconBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public boolean hasIconUrl() {
            return ((Icon) this.instance).hasIconUrl();
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public String getIconUrl() {
            return ((Icon) this.instance).getIconUrl();
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public ByteString getIconUrlBytes() {
            return ((Icon) this.instance).getIconUrlBytes();
        }

        public Builder setIconUrl(String str) {
            copyOnWrite();
            ((Icon) this.instance).setIconUrl(str);
            return this;
        }

        public Builder clearIconUrl() {
            copyOnWrite();
            ((Icon) this.instance).clearIconUrl();
            return this;
        }

        public Builder setIconUrlBytes(ByteString byteString) {
            copyOnWrite();
            ((Icon) this.instance).setIconUrlBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public boolean hasMaterialIcon() {
            return ((Icon) this.instance).hasMaterialIcon();
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public MaterialIcon getMaterialIcon() {
            return ((Icon) this.instance).getMaterialIcon();
        }

        public Builder setMaterialIcon(MaterialIcon materialIcon) {
            copyOnWrite();
            ((Icon) this.instance).setMaterialIcon(materialIcon);
            return this;
        }

        public Builder setMaterialIcon(MaterialIcon.Builder builder) {
            copyOnWrite();
            ((Icon) this.instance).setMaterialIcon(builder.build());
            return this;
        }

        public Builder mergeMaterialIcon(MaterialIcon materialIcon) {
            copyOnWrite();
            ((Icon) this.instance).mergeMaterialIcon(materialIcon);
            return this;
        }

        public Builder clearMaterialIcon() {
            copyOnWrite();
            ((Icon) this.instance).clearMaterialIcon();
            return this;
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public String getAltText() {
            return ((Icon) this.instance).getAltText();
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public ByteString getAltTextBytes() {
            return ((Icon) this.instance).getAltTextBytes();
        }

        public Builder setAltText(String str) {
            copyOnWrite();
            ((Icon) this.instance).setAltText(str);
            return this;
        }

        public Builder clearAltText() {
            copyOnWrite();
            ((Icon) this.instance).clearAltText();
            return this;
        }

        public Builder setAltTextBytes(ByteString byteString) {
            copyOnWrite();
            ((Icon) this.instance).setAltTextBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public int getImageTypeValue() {
            return ((Icon) this.instance).getImageTypeValue();
        }

        public Builder setImageTypeValue(int i) {
            copyOnWrite();
            ((Icon) this.instance).setImageTypeValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.IconOrBuilder
        public Widget.ImageType getImageType() {
            return ((Icon) this.instance).getImageType();
        }

        public Builder setImageType(Widget.ImageType imageType) {
            copyOnWrite();
            ((Icon) this.instance).setImageType(imageType);
            return this;
        }

        public Builder clearImageType() {
            copyOnWrite();
            ((Icon) this.instance).clearImageType();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.Icon$1, reason: invalid class name */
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
                return new Icon();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȼ\u0000\u0002Ȼ\u0000\u0003Ȉ\u0004\f\u0005<\u0000", new Object[]{"icons_", "iconsCase_", "altText_", "imageType_", MaterialIcon.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Icon> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Icon.class) {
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
        Icon icon = new Icon();
        DEFAULT_INSTANCE = icon;
        GeneratedMessageLite.registerDefaultInstance(Icon.class, icon);
    }

    public static Icon getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Icon> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
