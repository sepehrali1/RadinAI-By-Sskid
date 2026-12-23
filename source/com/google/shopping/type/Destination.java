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
public final class Destination extends GeneratedMessageLite<Destination, Builder> implements DestinationOrBuilder {
    private static final Destination DEFAULT_INSTANCE;
    private static volatile Parser<Destination> PARSER;

    private Destination() {
    }

    public enum DestinationEnum implements Internal.EnumLite {
        DESTINATION_ENUM_UNSPECIFIED(0),
        SHOPPING_ADS(1),
        DISPLAY_ADS(2),
        LOCAL_INVENTORY_ADS(3),
        FREE_LISTINGS(4),
        FREE_LOCAL_LISTINGS(5),
        YOUTUBE_SHOPPING(6),
        YOUTUBE_SHOPPING_CHECKOUT(7),
        YOUTUBE_AFFILIATE(8),
        FREE_VEHICLE_LISTINGS(9),
        VEHICLE_ADS(10),
        CLOUD_RETAIL(11),
        LOCAL_CLOUD_RETAIL(12),
        UNRECOGNIZED(-1);

        public static final int CLOUD_RETAIL_VALUE = 11;
        public static final int DESTINATION_ENUM_UNSPECIFIED_VALUE = 0;
        public static final int DISPLAY_ADS_VALUE = 2;
        public static final int FREE_LISTINGS_VALUE = 4;
        public static final int FREE_LOCAL_LISTINGS_VALUE = 5;
        public static final int FREE_VEHICLE_LISTINGS_VALUE = 9;
        public static final int LOCAL_CLOUD_RETAIL_VALUE = 12;
        public static final int LOCAL_INVENTORY_ADS_VALUE = 3;
        public static final int SHOPPING_ADS_VALUE = 1;
        public static final int VEHICLE_ADS_VALUE = 10;
        public static final int YOUTUBE_AFFILIATE_VALUE = 8;
        public static final int YOUTUBE_SHOPPING_CHECKOUT_VALUE = 7;
        public static final int YOUTUBE_SHOPPING_VALUE = 6;
        private static final Internal.EnumLiteMap<DestinationEnum> internalValueMap = new Internal.EnumLiteMap<DestinationEnum>() { // from class: com.google.shopping.type.Destination.DestinationEnum.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DestinationEnum findValueByNumber(int i) {
                return DestinationEnum.forNumber(i);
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
        public static DestinationEnum valueOf(int i) {
            return forNumber(i);
        }

        public static DestinationEnum forNumber(int i) {
            switch (i) {
                case 0:
                    return DESTINATION_ENUM_UNSPECIFIED;
                case 1:
                    return SHOPPING_ADS;
                case 2:
                    return DISPLAY_ADS;
                case 3:
                    return LOCAL_INVENTORY_ADS;
                case 4:
                    return FREE_LISTINGS;
                case 5:
                    return FREE_LOCAL_LISTINGS;
                case 6:
                    return YOUTUBE_SHOPPING;
                case 7:
                    return YOUTUBE_SHOPPING_CHECKOUT;
                case 8:
                    return YOUTUBE_AFFILIATE;
                case 9:
                    return FREE_VEHICLE_LISTINGS;
                case 10:
                    return VEHICLE_ADS;
                case 11:
                    return CLOUD_RETAIL;
                case 12:
                    return LOCAL_CLOUD_RETAIL;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DestinationEnum> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DestinationEnumVerifier.INSTANCE;
        }

        private static final class DestinationEnumVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new DestinationEnumVerifier();

            private DestinationEnumVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return DestinationEnum.forNumber(i) != null;
            }
        }

        DestinationEnum(int i) {
            this.value = i;
        }
    }

    public static Destination parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Destination parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Destination parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static Destination parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Destination parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Destination parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Destination parseFrom(InputStream inputStream) throws IOException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Destination parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Destination parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Destination) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Destination parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Destination) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Destination parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Destination parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Destination) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(Destination destination) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(destination);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Destination, Builder> implements DestinationOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Destination.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.google.shopping.type.Destination$1, reason: invalid class name */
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
                return new Destination();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Destination> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Destination.class) {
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
        Destination destination = new Destination();
        DEFAULT_INSTANCE = destination;
        GeneratedMessageLite.registerDefaultInstance(Destination.class, destination);
    }

    public static Destination getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<Destination> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
