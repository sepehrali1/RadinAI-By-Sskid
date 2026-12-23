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
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class OpenLink extends GeneratedMessageLite<OpenLink, Builder> implements OpenLinkOrBuilder {
    private static final OpenLink DEFAULT_INSTANCE;
    public static final int ON_CLOSE_FIELD_NUMBER = 3;
    public static final int OPEN_AS_FIELD_NUMBER = 2;
    private static volatile Parser<OpenLink> PARSER = null;
    public static final int URL_FIELD_NUMBER = 1;
    private int onClose_;
    private int openAs_;
    private String url_ = "";

    private OpenLink() {
    }

    public enum OpenAs implements Internal.EnumLite {
        FULL_SIZE(0),
        OVERLAY(1),
        UNRECOGNIZED(-1);

        public static final int FULL_SIZE_VALUE = 0;
        public static final int OVERLAY_VALUE = 1;
        private static final Internal.EnumLiteMap<OpenAs> internalValueMap = new Internal.EnumLiteMap<OpenAs>() { // from class: com.google.apps.card.v1.OpenLink.OpenAs.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public OpenAs findValueByNumber(int i) {
                return OpenAs.forNumber(i);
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
        public static OpenAs valueOf(int i) {
            return forNumber(i);
        }

        public static OpenAs forNumber(int i) {
            if (i == 0) {
                return FULL_SIZE;
            }
            if (i != 1) {
                return null;
            }
            return OVERLAY;
        }

        public static Internal.EnumLiteMap<OpenAs> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return OpenAsVerifier.INSTANCE;
        }

        private static final class OpenAsVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new OpenAsVerifier();

            private OpenAsVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return OpenAs.forNumber(i) != null;
            }
        }

        OpenAs(int i) {
            this.value = i;
        }
    }

    public enum OnClose implements Internal.EnumLite {
        NOTHING(0),
        RELOAD(1),
        UNRECOGNIZED(-1);

        public static final int NOTHING_VALUE = 0;
        public static final int RELOAD_VALUE = 1;
        private static final Internal.EnumLiteMap<OnClose> internalValueMap = new Internal.EnumLiteMap<OnClose>() { // from class: com.google.apps.card.v1.OpenLink.OnClose.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public OnClose findValueByNumber(int i) {
                return OnClose.forNumber(i);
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
        public static OnClose valueOf(int i) {
            return forNumber(i);
        }

        public static OnClose forNumber(int i) {
            if (i == 0) {
                return NOTHING;
            }
            if (i != 1) {
                return null;
            }
            return RELOAD;
        }

        public static Internal.EnumLiteMap<OnClose> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return OnCloseVerifier.INSTANCE;
        }

        private static final class OnCloseVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new OnCloseVerifier();

            private OnCloseVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                return OnClose.forNumber(i) != null;
            }
        }

        OnClose(int i) {
            this.value = i;
        }
    }

    @Override // com.google.apps.card.v1.OpenLinkOrBuilder
    public String getUrl() {
        return this.url_;
    }

    @Override // com.google.apps.card.v1.OpenLinkOrBuilder
    public ByteString getUrlBytes() {
        return ByteString.copyFromUtf8(this.url_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrl(String str) {
        Objects.requireNonNull(str);
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUrl() {
        this.url_ = getDefaultInstance().getUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrlBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.url_ = byteString.toStringUtf8();
    }

    @Override // com.google.apps.card.v1.OpenLinkOrBuilder
    public int getOpenAsValue() {
        return this.openAs_;
    }

    @Override // com.google.apps.card.v1.OpenLinkOrBuilder
    public OpenAs getOpenAs() {
        OpenAs openAsForNumber = OpenAs.forNumber(this.openAs_);
        return openAsForNumber == null ? OpenAs.UNRECOGNIZED : openAsForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenAsValue(int i) {
        this.openAs_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOpenAs(OpenAs openAs) {
        this.openAs_ = openAs.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOpenAs() {
        this.openAs_ = 0;
    }

    @Override // com.google.apps.card.v1.OpenLinkOrBuilder
    public int getOnCloseValue() {
        return this.onClose_;
    }

    @Override // com.google.apps.card.v1.OpenLinkOrBuilder
    public OnClose getOnClose() {
        OnClose onCloseForNumber = OnClose.forNumber(this.onClose_);
        return onCloseForNumber == null ? OnClose.UNRECOGNIZED : onCloseForNumber;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnCloseValue(int i) {
        this.onClose_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnClose(OnClose onClose) {
        this.onClose_ = onClose.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnClose() {
        this.onClose_ = 0;
    }

    public static OpenLink parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static OpenLink parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OpenLink parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OpenLink parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OpenLink parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OpenLink parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OpenLink parseFrom(InputStream inputStream) throws IOException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OpenLink parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OpenLink parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OpenLink) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OpenLink parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OpenLink) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OpenLink parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OpenLink parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OpenLink) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(OpenLink openLink) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(openLink);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<OpenLink, Builder> implements OpenLinkOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(OpenLink.DEFAULT_INSTANCE);
        }

        @Override // com.google.apps.card.v1.OpenLinkOrBuilder
        public String getUrl() {
            return ((OpenLink) this.instance).getUrl();
        }

        @Override // com.google.apps.card.v1.OpenLinkOrBuilder
        public ByteString getUrlBytes() {
            return ((OpenLink) this.instance).getUrlBytes();
        }

        public Builder setUrl(String str) {
            copyOnWrite();
            ((OpenLink) this.instance).setUrl(str);
            return this;
        }

        public Builder clearUrl() {
            copyOnWrite();
            ((OpenLink) this.instance).clearUrl();
            return this;
        }

        public Builder setUrlBytes(ByteString byteString) {
            copyOnWrite();
            ((OpenLink) this.instance).setUrlBytes(byteString);
            return this;
        }

        @Override // com.google.apps.card.v1.OpenLinkOrBuilder
        public int getOpenAsValue() {
            return ((OpenLink) this.instance).getOpenAsValue();
        }

        public Builder setOpenAsValue(int i) {
            copyOnWrite();
            ((OpenLink) this.instance).setOpenAsValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.OpenLinkOrBuilder
        public OpenAs getOpenAs() {
            return ((OpenLink) this.instance).getOpenAs();
        }

        public Builder setOpenAs(OpenAs openAs) {
            copyOnWrite();
            ((OpenLink) this.instance).setOpenAs(openAs);
            return this;
        }

        public Builder clearOpenAs() {
            copyOnWrite();
            ((OpenLink) this.instance).clearOpenAs();
            return this;
        }

        @Override // com.google.apps.card.v1.OpenLinkOrBuilder
        public int getOnCloseValue() {
            return ((OpenLink) this.instance).getOnCloseValue();
        }

        public Builder setOnCloseValue(int i) {
            copyOnWrite();
            ((OpenLink) this.instance).setOnCloseValue(i);
            return this;
        }

        @Override // com.google.apps.card.v1.OpenLinkOrBuilder
        public OnClose getOnClose() {
            return ((OpenLink) this.instance).getOnClose();
        }

        public Builder setOnClose(OnClose onClose) {
            copyOnWrite();
            ((OpenLink) this.instance).setOnClose(onClose);
            return this;
        }

        public Builder clearOnClose() {
            copyOnWrite();
            ((OpenLink) this.instance).clearOnClose();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.apps.card.v1.OpenLink$1, reason: invalid class name */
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
                return new OpenLink();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\f", new Object[]{"url_", "openAs_", "onClose_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OpenLink> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OpenLink.class) {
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
        OpenLink openLink = new OpenLink();
        DEFAULT_INSTANCE = openLink;
        GeneratedMessageLite.registerDefaultInstance(OpenLink.class, openLink);
    }

    public static OpenLink getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OpenLink> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
