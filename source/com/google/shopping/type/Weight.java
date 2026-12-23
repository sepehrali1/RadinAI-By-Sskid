package com.google.shopping.type;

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

/* JADX INFO: loaded from: classes6.dex */
public final class Weight extends GeneratedMessageLite<Weight, Builder> implements WeightOrBuilder {
    public static final int AMOUNT_MICROS_FIELD_NUMBER = 1;
    private static final Weight DEFAULT_INSTANCE;
    private static volatile Parser<Weight> PARSER = null;
    public static final int UNIT_FIELD_NUMBER = 2;
    private long amountMicros_;
    private int bitField0_;
    private int unit_;

    private Weight() {
    }

    public enum WeightUnit implements Internal.EnumLite {
        WEIGHT_UNIT_UNSPECIFIED(0),
        POUND(1),
        KILOGRAM(2),
        UNRECOGNIZED(-1);

        public static final int KILOGRAM_VALUE = 2;
        public static final int POUND_VALUE = 1;
        public static final int WEIGHT_UNIT_UNSPECIFIED_VALUE = 0;
        private static final Internal.EnumLiteMap<WeightUnit> internalValueMap = new Internal.EnumLiteMap<WeightUnit>() { // from class: com.google.shopping.type.Weight.WeightUnit.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WeightUnit findValueByNumber(int i) {
                return WeightUnit.forNumber(i);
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
        public static WeightUnit valueOf(int i) {
            return forNumber(i);
        }

        public static WeightUnit forNumber(int i) {
            if (i == 0) {
                return WEIGHT_UNIT_UNSPECIFIED;
            }
            if (i == 1) {
                return POUND;
            }
            if (i != 2) {
                return null;
            }
            return KILOGRAM;
        }

        public static Internal.EnumLiteMap<WeightUnit> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return WeightUnitVerifier.INSTANCE;
        }

        private static final class WeightUnitVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new WeightUnitVerifier();

            private WeightUnitVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return WeightUnit.forNumber(i) != null;
            }
        }

        WeightUnit(int i) {
            this.value = i;
        }
    }

    @Override // com.google.shopping.type.WeightOrBuilder
    public boolean hasAmountMicros() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.shopping.type.WeightOrBuilder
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

    @Override // com.google.shopping.type.WeightOrBuilder
    public int getUnitValue() {
        return this.unit_;
    }

    @Override // com.google.shopping.type.WeightOrBuilder
    public WeightUnit getUnit() {
        WeightUnit weightUnitForNumber = WeightUnit.forNumber(this.unit_);
        return weightUnitForNumber == null ? WeightUnit.UNRECOGNIZED : weightUnitForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnitValue(int i) {
        this.unit_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnit(WeightUnit weightUnit) {
        this.unit_ = weightUnit.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUnit() {
        this.unit_ = 0;
    }

    public static Weight parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Weight parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Weight parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Weight parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Weight parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Weight parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Weight parseFrom(InputStream inputStream) throws IOException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Weight parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Weight parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Weight) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Weight parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Weight) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Weight parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Weight parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Weight) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Weight weight) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(weight);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Weight, Builder> implements WeightOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Weight.DEFAULT_INSTANCE);
        }

        @Override // com.google.shopping.type.WeightOrBuilder
        public boolean hasAmountMicros() {
            return ((Weight) this.instance).hasAmountMicros();
        }

        @Override // com.google.shopping.type.WeightOrBuilder
        public long getAmountMicros() {
            return ((Weight) this.instance).getAmountMicros();
        }

        public Builder setAmountMicros(long j) {
            copyOnWrite();
            ((Weight) this.instance).setAmountMicros(j);
            return this;
        }

        public Builder clearAmountMicros() {
            copyOnWrite();
            ((Weight) this.instance).clearAmountMicros();
            return this;
        }

        @Override // com.google.shopping.type.WeightOrBuilder
        public int getUnitValue() {
            return ((Weight) this.instance).getUnitValue();
        }

        public Builder setUnitValue(int i) {
            copyOnWrite();
            ((Weight) this.instance).setUnitValue(i);
            return this;
        }

        @Override // com.google.shopping.type.WeightOrBuilder
        public WeightUnit getUnit() {
            return ((Weight) this.instance).getUnit();
        }

        public Builder setUnit(WeightUnit weightUnit) {
            copyOnWrite();
            ((Weight) this.instance).setUnit(weightUnit);
            return this;
        }

        public Builder clearUnit() {
            copyOnWrite();
            ((Weight) this.instance).clearUnit();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.shopping.type.Weight$1, reason: invalid class name */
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
                return new Weight();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002\f", new Object[]{"bitField0_", "amountMicros_", "unit_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Weight> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Weight.class) {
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
        Weight weight = new Weight();
        DEFAULT_INSTANCE = weight;
        GeneratedMessageLite.registerDefaultInstance(Weight.class, weight);
    }

    public static Weight getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Weight> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
