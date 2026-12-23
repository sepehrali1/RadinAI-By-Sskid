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
public final class ReportingContext extends GeneratedMessageLite<ReportingContext, Builder> implements ReportingContextOrBuilder {
    private static final ReportingContext DEFAULT_INSTANCE;
    private static volatile Parser<ReportingContext> PARSER;

    private ReportingContext() {
    }

    public enum ReportingContextEnum implements Internal.EnumLite {
        REPORTING_CONTEXT_ENUM_UNSPECIFIED(0),
        SHOPPING_ADS(1),
        DISCOVERY_ADS(2),
        DEMAND_GEN_ADS(13),
        DEMAND_GEN_ADS_DISCOVER_SURFACE(14),
        VIDEO_ADS(3),
        DISPLAY_ADS(4),
        LOCAL_INVENTORY_ADS(5),
        VEHICLE_INVENTORY_ADS(6),
        FREE_LISTINGS(7),
        FREE_LISTINGS_UCP_CHECKOUT(19),
        FREE_LOCAL_LISTINGS(8),
        FREE_LOCAL_VEHICLE_LISTINGS(9),
        YOUTUBE_AFFILIATE(18),
        YOUTUBE_SHOPPING(10),
        CLOUD_RETAIL(11),
        LOCAL_CLOUD_RETAIL(12),
        PRODUCT_REVIEWS(15),
        MERCHANT_REVIEWS(16),
        YOUTUBE_CHECKOUT(17),
        UNRECOGNIZED(-1);

        public static final int CLOUD_RETAIL_VALUE = 11;
        public static final int DEMAND_GEN_ADS_DISCOVER_SURFACE_VALUE = 14;
        public static final int DEMAND_GEN_ADS_VALUE = 13;

        @Deprecated
        public static final int DISCOVERY_ADS_VALUE = 2;
        public static final int DISPLAY_ADS_VALUE = 4;
        public static final int FREE_LISTINGS_UCP_CHECKOUT_VALUE = 19;
        public static final int FREE_LISTINGS_VALUE = 7;
        public static final int FREE_LOCAL_LISTINGS_VALUE = 8;
        public static final int FREE_LOCAL_VEHICLE_LISTINGS_VALUE = 9;
        public static final int LOCAL_CLOUD_RETAIL_VALUE = 12;
        public static final int LOCAL_INVENTORY_ADS_VALUE = 5;
        public static final int MERCHANT_REVIEWS_VALUE = 16;
        public static final int PRODUCT_REVIEWS_VALUE = 15;
        public static final int REPORTING_CONTEXT_ENUM_UNSPECIFIED_VALUE = 0;
        public static final int SHOPPING_ADS_VALUE = 1;
        public static final int VEHICLE_INVENTORY_ADS_VALUE = 6;
        public static final int VIDEO_ADS_VALUE = 3;
        public static final int YOUTUBE_AFFILIATE_VALUE = 18;
        public static final int YOUTUBE_CHECKOUT_VALUE = 17;
        public static final int YOUTUBE_SHOPPING_VALUE = 10;
        private static final Internal.EnumLiteMap<ReportingContextEnum> internalValueMap = new Internal.EnumLiteMap<ReportingContextEnum>() { // from class: com.google.shopping.type.ReportingContext.ReportingContextEnum.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ReportingContextEnum findValueByNumber(int i) {
                return ReportingContextEnum.forNumber(i);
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
        public static ReportingContextEnum valueOf(int i) {
            return forNumber(i);
        }

        public static ReportingContextEnum forNumber(int i) {
            switch (i) {
                case 0:
                    return REPORTING_CONTEXT_ENUM_UNSPECIFIED;
                case 1:
                    return SHOPPING_ADS;
                case 2:
                    return DISCOVERY_ADS;
                case 3:
                    return VIDEO_ADS;
                case 4:
                    return DISPLAY_ADS;
                case 5:
                    return LOCAL_INVENTORY_ADS;
                case 6:
                    return VEHICLE_INVENTORY_ADS;
                case 7:
                    return FREE_LISTINGS;
                case 8:
                    return FREE_LOCAL_LISTINGS;
                case 9:
                    return FREE_LOCAL_VEHICLE_LISTINGS;
                case 10:
                    return YOUTUBE_SHOPPING;
                case 11:
                    return CLOUD_RETAIL;
                case 12:
                    return LOCAL_CLOUD_RETAIL;
                case 13:
                    return DEMAND_GEN_ADS;
                case 14:
                    return DEMAND_GEN_ADS_DISCOVER_SURFACE;
                case 15:
                    return PRODUCT_REVIEWS;
                case 16:
                    return MERCHANT_REVIEWS;
                case 17:
                    return YOUTUBE_CHECKOUT;
                case 18:
                    return YOUTUBE_AFFILIATE;
                case 19:
                    return FREE_LISTINGS_UCP_CHECKOUT;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<ReportingContextEnum> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ReportingContextEnumVerifier.INSTANCE;
        }

        private static final class ReportingContextEnumVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new ReportingContextEnumVerifier();

            private ReportingContextEnumVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return ReportingContextEnum.forNumber(i) != null;
            }
        }

        ReportingContextEnum(int i) {
            this.value = i;
        }
    }

    public static ReportingContext parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ReportingContext parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ReportingContext parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ReportingContext parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ReportingContext parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ReportingContext parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ReportingContext parseFrom(InputStream inputStream) throws IOException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ReportingContext parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ReportingContext parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ReportingContext) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ReportingContext parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ReportingContext) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ReportingContext parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ReportingContext parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ReportingContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ReportingContext reportingContext) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(reportingContext);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ReportingContext, Builder> implements ReportingContextOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ReportingContext.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.google.shopping.type.ReportingContext$1, reason: invalid class name */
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
                return new ReportingContext();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ReportingContext> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ReportingContext.class) {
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
        ReportingContext reportingContext = new ReportingContext();
        DEFAULT_INSTANCE = reportingContext;
        GeneratedMessageLite.registerDefaultInstance(ReportingContext.class, reportingContext);
    }

    public static ReportingContext getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ReportingContext> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
