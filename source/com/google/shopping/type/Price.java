package com.google.shopping.type;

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

/* JADX INFO: loaded from: classes6.dex */
public final class Price extends GeneratedMessageLite<Price, Builder> implements PriceOrBuilder {
    public static final int AMOUNT_MICROS_FIELD_NUMBER = 1;
    public static final int CURRENCY_CODE_FIELD_NUMBER = 2;
    private static final Price DEFAULT_INSTANCE;
    private static volatile Parser<Price> PARSER;
    private long amountMicros_;
    private int bitField0_;
    private String currencyCode_ = "";

    private Price() {
    }

    @Override // com.google.shopping.type.PriceOrBuilder
    public boolean hasAmountMicros() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.shopping.type.PriceOrBuilder
    public long getAmountMicros() {
        return this.amountMicros_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAmountMicros(long j) {
        this.bitField0_ |= 1;
        this.amountMicros_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAmountMicros() {
        this.bitField0_ &= -2;
        this.amountMicros_ = 0L;
    }

    @Override // com.google.shopping.type.PriceOrBuilder
    public boolean hasCurrencyCode() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.shopping.type.PriceOrBuilder
    public String getCurrencyCode() {
        return this.currencyCode_;
    }

    @Override // com.google.shopping.type.PriceOrBuilder
    public ByteString getCurrencyCodeBytes() {
        return ByteString.copyFromUtf8(this.currencyCode_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrencyCode(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.currencyCode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrencyCode() {
        this.bitField0_ &= -3;
        this.currencyCode_ = getDefaultInstance().getCurrencyCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrencyCodeBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.currencyCode_ = byteString.toStringUtf8();
        this.bitField0_ |= 2;
    }

    public static Price parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Price parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Price parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Price parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Price parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Price parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Price parseFrom(InputStream inputStream) throws IOException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Price parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Price parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Price) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Price parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Price) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Price parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Price parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Price) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Price price) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(price);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Price, Builder> implements PriceOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Price.DEFAULT_INSTANCE);
        }

        @Override // com.google.shopping.type.PriceOrBuilder
        public boolean hasAmountMicros() {
            return ((Price) this.instance).hasAmountMicros();
        }

        @Override // com.google.shopping.type.PriceOrBuilder
        public long getAmountMicros() {
            return ((Price) this.instance).getAmountMicros();
        }

        public Builder setAmountMicros(long j) {
            copyOnWrite();
            ((Price) this.instance).setAmountMicros(j);
            return this;
        }

        public Builder clearAmountMicros() {
            copyOnWrite();
            ((Price) this.instance).clearAmountMicros();
            return this;
        }

        @Override // com.google.shopping.type.PriceOrBuilder
        public boolean hasCurrencyCode() {
            return ((Price) this.instance).hasCurrencyCode();
        }

        @Override // com.google.shopping.type.PriceOrBuilder
        public String getCurrencyCode() {
            return ((Price) this.instance).getCurrencyCode();
        }

        @Override // com.google.shopping.type.PriceOrBuilder
        public ByteString getCurrencyCodeBytes() {
            return ((Price) this.instance).getCurrencyCodeBytes();
        }

        public Builder setCurrencyCode(String str) {
            copyOnWrite();
            ((Price) this.instance).setCurrencyCode(str);
            return this;
        }

        public Builder clearCurrencyCode() {
            copyOnWrite();
            ((Price) this.instance).clearCurrencyCode();
            return this;
        }

        public Builder setCurrencyCodeBytes(ByteString byteString) {
            copyOnWrite();
            ((Price) this.instance).setCurrencyCodeBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.shopping.type.Price$1, reason: invalid class name */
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
                return new Price();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ለ\u0001", new Object[]{"bitField0_", "amountMicros_", "currencyCode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Price> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Price.class) {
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
        Price price = new Price();
        DEFAULT_INSTANCE = price;
        GeneratedMessageLite.registerDefaultInstance(Price.class, price);
    }

    public static Price getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Price> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
