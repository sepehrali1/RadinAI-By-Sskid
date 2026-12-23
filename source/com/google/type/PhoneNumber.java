package com.google.type;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class PhoneNumber extends GeneratedMessageLite<PhoneNumber, Builder> implements PhoneNumberOrBuilder {
    private static final PhoneNumber DEFAULT_INSTANCE;
    public static final int E164_NUMBER_FIELD_NUMBER = 1;
    public static final int EXTENSION_FIELD_NUMBER = 3;
    private static volatile Parser<PhoneNumber> PARSER = null;
    public static final int SHORT_CODE_FIELD_NUMBER = 2;
    private Object kind_;
    private int kindCase_ = 0;
    private String extension_ = "";

    public interface ShortCodeOrBuilder extends MessageLiteOrBuilder {
        String getNumber();

        ByteString getNumberBytes();

        String getRegionCode();

        ByteString getRegionCodeBytes();
    }

    private PhoneNumber() {
    }

    public static final class ShortCode extends GeneratedMessageLite<ShortCode, Builder> implements ShortCodeOrBuilder {
        private static final ShortCode DEFAULT_INSTANCE;
        public static final int NUMBER_FIELD_NUMBER = 2;
        private static volatile Parser<ShortCode> PARSER = null;
        public static final int REGION_CODE_FIELD_NUMBER = 1;
        private String regionCode_ = "";
        private String number_ = "";

        private ShortCode() {
        }

        @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
        public String getRegionCode() {
            return this.regionCode_;
        }

        @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
        public ByteString getRegionCodeBytes() {
            return ByteString.copyFromUtf8(this.regionCode_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRegionCode(String str) {
            Objects.requireNonNull(str);
            this.regionCode_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRegionCode() {
            this.regionCode_ = getDefaultInstance().getRegionCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRegionCodeBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.regionCode_ = byteString.toStringUtf8();
        }

        @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
        public String getNumber() {
            return this.number_;
        }

        @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
        public ByteString getNumberBytes() {
            return ByteString.copyFromUtf8(this.number_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumber(String str) {
            Objects.requireNonNull(str);
            this.number_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumber() {
            this.number_ = getDefaultInstance().getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumberBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.number_ = byteString.toStringUtf8();
        }

        public static ShortCode parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ShortCode parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ShortCode parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ShortCode parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ShortCode parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ShortCode parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ShortCode parseFrom(InputStream inputStream) throws IOException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ShortCode parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ShortCode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ShortCode) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ShortCode parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ShortCode) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ShortCode parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ShortCode parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ShortCode) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ShortCode shortCode) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(shortCode);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<ShortCode, Builder> implements ShortCodeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ShortCode.DEFAULT_INSTANCE);
            }

            @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
            public String getRegionCode() {
                return ((ShortCode) this.instance).getRegionCode();
            }

            @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
            public ByteString getRegionCodeBytes() {
                return ((ShortCode) this.instance).getRegionCodeBytes();
            }

            public Builder setRegionCode(String str) {
                copyOnWrite();
                ((ShortCode) this.instance).setRegionCode(str);
                return this;
            }

            public Builder clearRegionCode() {
                copyOnWrite();
                ((ShortCode) this.instance).clearRegionCode();
                return this;
            }

            public Builder setRegionCodeBytes(ByteString byteString) {
                copyOnWrite();
                ((ShortCode) this.instance).setRegionCodeBytes(byteString);
                return this;
            }

            @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
            public String getNumber() {
                return ((ShortCode) this.instance).getNumber();
            }

            @Override // com.google.type.PhoneNumber.ShortCodeOrBuilder
            public ByteString getNumberBytes() {
                return ((ShortCode) this.instance).getNumberBytes();
            }

            public Builder setNumber(String str) {
                copyOnWrite();
                ((ShortCode) this.instance).setNumber(str);
                return this;
            }

            public Builder clearNumber() {
                copyOnWrite();
                ((ShortCode) this.instance).clearNumber();
                return this;
            }

            public Builder setNumberBytes(ByteString byteString) {
                copyOnWrite();
                ((ShortCode) this.instance).setNumberBytes(byteString);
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
                    return new ShortCode();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"regionCode_", "number_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ShortCode> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (ShortCode.class) {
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
            ShortCode shortCode = new ShortCode();
            DEFAULT_INSTANCE = shortCode;
            GeneratedMessageLite.registerDefaultInstance(ShortCode.class, shortCode);
        }

        public static ShortCode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ShortCode> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.type.PhoneNumber$1, reason: invalid class name */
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

    public enum KindCase implements AbstractMessageLite.InternalOneOfEnum {
        E164_NUMBER(1),
        SHORT_CODE(2),
        KIND_NOT_SET(0);

        private final int value;

        KindCase(int i) {
            this.value = i;
        }

        @Deprecated
        public static KindCase valueOf(int i) {
            return forNumber(i);
        }

        public static KindCase forNumber(int i) {
            if (i == 0) {
                return KIND_NOT_SET;
            }
            if (i == 1) {
                return E164_NUMBER;
            }
            if (i != 2) {
                return null;
            }
            return SHORT_CODE;
        }

        @Override // com.google.protobuf.AbstractMessageLite.InternalOneOfEnum
        public int getNumber() {
            return this.value;
        }
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public KindCase getKindCase() {
        return KindCase.forNumber(this.kindCase_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearKind() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public boolean hasE164Number() {
        return this.kindCase_ == 1;
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public String getE164Number() {
        if (this.kindCase_ == 1) {
            return (String) this.kind_;
        }
        return "";
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public ByteString getE164NumberBytes() {
        String str;
        if (this.kindCase_ != 1) {
            str = "";
        } else {
            str = (String) this.kind_;
        }
        return ByteString.copyFromUtf8(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setE164Number(String str) {
        Objects.requireNonNull(str);
        this.kindCase_ = 1;
        this.kind_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearE164Number() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setE164NumberBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.kind_ = byteString.toStringUtf8();
        this.kindCase_ = 1;
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public boolean hasShortCode() {
        return this.kindCase_ == 2;
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public ShortCode getShortCode() {
        if (this.kindCase_ == 2) {
            return (ShortCode) this.kind_;
        }
        return ShortCode.getDefaultInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShortCode(ShortCode shortCode) {
        Objects.requireNonNull(shortCode);
        this.kind_ = shortCode;
        this.kindCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeShortCode(ShortCode shortCode) {
        Objects.requireNonNull(shortCode);
        if (this.kindCase_ == 2 && this.kind_ != ShortCode.getDefaultInstance()) {
            this.kind_ = ShortCode.newBuilder((ShortCode) this.kind_).mergeFrom(shortCode).buildPartial();
        } else {
            this.kind_ = shortCode;
        }
        this.kindCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearShortCode() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public String getExtension() {
        return this.extension_;
    }

    @Override // com.google.type.PhoneNumberOrBuilder
    public ByteString getExtensionBytes() {
        return ByteString.copyFromUtf8(this.extension_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtension(String str) {
        Objects.requireNonNull(str);
        this.extension_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExtension() {
        this.extension_ = getDefaultInstance().getExtension();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExtensionBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.extension_ = byteString.toStringUtf8();
    }

    public static PhoneNumber parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static PhoneNumber parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static PhoneNumber parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static PhoneNumber parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static PhoneNumber parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static PhoneNumber parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static PhoneNumber parseFrom(InputStream inputStream) throws IOException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PhoneNumber parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PhoneNumber parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PhoneNumber) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static PhoneNumber parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhoneNumber) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static PhoneNumber parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static PhoneNumber parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PhoneNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(PhoneNumber phoneNumber) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(phoneNumber);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<PhoneNumber, Builder> implements PhoneNumberOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(PhoneNumber.DEFAULT_INSTANCE);
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public KindCase getKindCase() {
            return ((PhoneNumber) this.instance).getKindCase();
        }

        public Builder clearKind() {
            copyOnWrite();
            ((PhoneNumber) this.instance).clearKind();
            return this;
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public boolean hasE164Number() {
            return ((PhoneNumber) this.instance).hasE164Number();
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public String getE164Number() {
            return ((PhoneNumber) this.instance).getE164Number();
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public ByteString getE164NumberBytes() {
            return ((PhoneNumber) this.instance).getE164NumberBytes();
        }

        public Builder setE164Number(String str) {
            copyOnWrite();
            ((PhoneNumber) this.instance).setE164Number(str);
            return this;
        }

        public Builder clearE164Number() {
            copyOnWrite();
            ((PhoneNumber) this.instance).clearE164Number();
            return this;
        }

        public Builder setE164NumberBytes(ByteString byteString) {
            copyOnWrite();
            ((PhoneNumber) this.instance).setE164NumberBytes(byteString);
            return this;
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public boolean hasShortCode() {
            return ((PhoneNumber) this.instance).hasShortCode();
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public ShortCode getShortCode() {
            return ((PhoneNumber) this.instance).getShortCode();
        }

        public Builder setShortCode(ShortCode shortCode) {
            copyOnWrite();
            ((PhoneNumber) this.instance).setShortCode(shortCode);
            return this;
        }

        public Builder setShortCode(ShortCode.Builder builder) {
            copyOnWrite();
            ((PhoneNumber) this.instance).setShortCode(builder.build());
            return this;
        }

        public Builder mergeShortCode(ShortCode shortCode) {
            copyOnWrite();
            ((PhoneNumber) this.instance).mergeShortCode(shortCode);
            return this;
        }

        public Builder clearShortCode() {
            copyOnWrite();
            ((PhoneNumber) this.instance).clearShortCode();
            return this;
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public String getExtension() {
            return ((PhoneNumber) this.instance).getExtension();
        }

        @Override // com.google.type.PhoneNumberOrBuilder
        public ByteString getExtensionBytes() {
            return ((PhoneNumber) this.instance).getExtensionBytes();
        }

        public Builder setExtension(String str) {
            copyOnWrite();
            ((PhoneNumber) this.instance).setExtension(str);
            return this;
        }

        public Builder clearExtension() {
            copyOnWrite();
            ((PhoneNumber) this.instance).clearExtension();
            return this;
        }

        public Builder setExtensionBytes(ByteString byteString) {
            copyOnWrite();
            ((PhoneNumber) this.instance).setExtensionBytes(byteString);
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
                return new PhoneNumber();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȼ\u0000\u0002<\u0000\u0003Ȉ", new Object[]{"kind_", "kindCase_", ShortCode.class, "extension_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PhoneNumber> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PhoneNumber.class) {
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
        PhoneNumber phoneNumber = new PhoneNumber();
        DEFAULT_INSTANCE = phoneNumber;
        GeneratedMessageLite.registerDefaultInstance(PhoneNumber.class, phoneNumber);
    }

    public static PhoneNumber getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<PhoneNumber> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
