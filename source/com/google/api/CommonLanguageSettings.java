package com.google.api;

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
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CommonLanguageSettings extends GeneratedMessageLite<CommonLanguageSettings, Builder> implements CommonLanguageSettingsOrBuilder {
    private static final CommonLanguageSettings DEFAULT_INSTANCE;
    public static final int DESTINATIONS_FIELD_NUMBER = 2;
    private static volatile Parser<CommonLanguageSettings> PARSER = null;
    public static final int REFERENCE_DOCS_URI_FIELD_NUMBER = 1;
    public static final int SELECTIVE_GAPIC_GENERATION_FIELD_NUMBER = 3;
    private static final Internal.IntListAdapter.IntConverter<ClientLibraryDestination> destinations_converter_ = new Internal.IntListAdapter.IntConverter<ClientLibraryDestination>() { // from class: com.google.api.CommonLanguageSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.protobuf.Internal.IntListAdapter.IntConverter
        public ClientLibraryDestination convert(int i) {
            ClientLibraryDestination clientLibraryDestinationForNumber = ClientLibraryDestination.forNumber(i);
            return clientLibraryDestinationForNumber == null ? ClientLibraryDestination.UNRECOGNIZED : clientLibraryDestinationForNumber;
        }
    };
    private int bitField0_;
    private int destinationsMemoizedSerializedSize;
    private SelectiveGapicGeneration selectiveGapicGeneration_;
    private String referenceDocsUri_ = "";
    private Internal.IntList destinations_ = emptyIntList();

    private CommonLanguageSettings() {
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    @Deprecated
    public String getReferenceDocsUri() {
        return this.referenceDocsUri_;
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    @Deprecated
    public ByteString getReferenceDocsUriBytes() {
        return ByteString.copyFromUtf8(this.referenceDocsUri_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReferenceDocsUri(String str) {
        Objects.requireNonNull(str);
        this.referenceDocsUri_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReferenceDocsUri() {
        this.referenceDocsUri_ = getDefaultInstance().getReferenceDocsUri();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReferenceDocsUriBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.referenceDocsUri_ = byteString.toStringUtf8();
    }

    static {
        CommonLanguageSettings commonLanguageSettings = new CommonLanguageSettings();
        DEFAULT_INSTANCE = commonLanguageSettings;
        GeneratedMessageLite.registerDefaultInstance(CommonLanguageSettings.class, commonLanguageSettings);
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public List<ClientLibraryDestination> getDestinationsList() {
        return new Internal.IntListAdapter(this.destinations_, destinations_converter_);
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public int getDestinationsCount() {
        return this.destinations_.size();
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public ClientLibraryDestination getDestinations(int i) {
        ClientLibraryDestination clientLibraryDestinationForNumber = ClientLibraryDestination.forNumber(this.destinations_.getInt(i));
        return clientLibraryDestinationForNumber == null ? ClientLibraryDestination.UNRECOGNIZED : clientLibraryDestinationForNumber;
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public List<Integer> getDestinationsValueList() {
        return this.destinations_;
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public int getDestinationsValue(int i) {
        return this.destinations_.getInt(i);
    }

    private void ensureDestinationsIsMutable() {
        Internal.IntList intList = this.destinations_;
        if (intList.isModifiable()) {
            return;
        }
        this.destinations_ = GeneratedMessageLite.mutableCopy(intList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDestinations(int i, ClientLibraryDestination clientLibraryDestination) {
        Objects.requireNonNull(clientLibraryDestination);
        ensureDestinationsIsMutable();
        this.destinations_.setInt(i, clientLibraryDestination.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDestinations(ClientLibraryDestination clientLibraryDestination) {
        Objects.requireNonNull(clientLibraryDestination);
        ensureDestinationsIsMutable();
        this.destinations_.addInt(clientLibraryDestination.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDestinations(Iterable<? extends ClientLibraryDestination> iterable) {
        ensureDestinationsIsMutable();
        Iterator<? extends ClientLibraryDestination> it = iterable.iterator();
        while (it.hasNext()) {
            this.destinations_.addInt(it.next().getNumber());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDestinations() {
        this.destinations_ = emptyIntList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDestinationsValue(int i, int i2) {
        ensureDestinationsIsMutable();
        this.destinations_.setInt(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDestinationsValue(int i) {
        ensureDestinationsIsMutable();
        this.destinations_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDestinationsValue(Iterable<Integer> iterable) {
        ensureDestinationsIsMutable();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            this.destinations_.addInt(it.next().intValue());
        }
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public boolean hasSelectiveGapicGeneration() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.CommonLanguageSettingsOrBuilder
    public SelectiveGapicGeneration getSelectiveGapicGeneration() {
        SelectiveGapicGeneration selectiveGapicGeneration = this.selectiveGapicGeneration_;
        return selectiveGapicGeneration == null ? SelectiveGapicGeneration.getDefaultInstance() : selectiveGapicGeneration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectiveGapicGeneration(SelectiveGapicGeneration selectiveGapicGeneration) {
        Objects.requireNonNull(selectiveGapicGeneration);
        this.selectiveGapicGeneration_ = selectiveGapicGeneration;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSelectiveGapicGeneration(SelectiveGapicGeneration selectiveGapicGeneration) {
        Objects.requireNonNull(selectiveGapicGeneration);
        SelectiveGapicGeneration selectiveGapicGeneration2 = this.selectiveGapicGeneration_;
        if (selectiveGapicGeneration2 != null && selectiveGapicGeneration2 != SelectiveGapicGeneration.getDefaultInstance()) {
            this.selectiveGapicGeneration_ = SelectiveGapicGeneration.newBuilder(this.selectiveGapicGeneration_).mergeFrom(selectiveGapicGeneration).buildPartial();
        } else {
            this.selectiveGapicGeneration_ = selectiveGapicGeneration;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelectiveGapicGeneration() {
        this.selectiveGapicGeneration_ = null;
        this.bitField0_ &= -2;
    }

    public static CommonLanguageSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static CommonLanguageSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static CommonLanguageSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static CommonLanguageSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static CommonLanguageSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static CommonLanguageSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static CommonLanguageSettings parseFrom(InputStream inputStream) throws IOException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CommonLanguageSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CommonLanguageSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CommonLanguageSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static CommonLanguageSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CommonLanguageSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static CommonLanguageSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static CommonLanguageSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CommonLanguageSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(CommonLanguageSettings commonLanguageSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(commonLanguageSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<CommonLanguageSettings, Builder> implements CommonLanguageSettingsOrBuilder {
        private Builder() {
            super(CommonLanguageSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        @Deprecated
        public String getReferenceDocsUri() {
            return ((CommonLanguageSettings) this.instance).getReferenceDocsUri();
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        @Deprecated
        public ByteString getReferenceDocsUriBytes() {
            return ((CommonLanguageSettings) this.instance).getReferenceDocsUriBytes();
        }

        @Deprecated
        public Builder setReferenceDocsUri(String str) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).setReferenceDocsUri(str);
            return this;
        }

        @Deprecated
        public Builder clearReferenceDocsUri() {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).clearReferenceDocsUri();
            return this;
        }

        @Deprecated
        public Builder setReferenceDocsUriBytes(ByteString byteString) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).setReferenceDocsUriBytes(byteString);
            return this;
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public List<ClientLibraryDestination> getDestinationsList() {
            return ((CommonLanguageSettings) this.instance).getDestinationsList();
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public int getDestinationsCount() {
            return ((CommonLanguageSettings) this.instance).getDestinationsCount();
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public ClientLibraryDestination getDestinations(int i) {
            return ((CommonLanguageSettings) this.instance).getDestinations(i);
        }

        public Builder setDestinations(int i, ClientLibraryDestination clientLibraryDestination) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).setDestinations(i, clientLibraryDestination);
            return this;
        }

        public Builder addDestinations(ClientLibraryDestination clientLibraryDestination) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).addDestinations(clientLibraryDestination);
            return this;
        }

        public Builder addAllDestinations(Iterable<? extends ClientLibraryDestination> iterable) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).addAllDestinations(iterable);
            return this;
        }

        public Builder clearDestinations() {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).clearDestinations();
            return this;
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public List<Integer> getDestinationsValueList() {
            return Collections.unmodifiableList(((CommonLanguageSettings) this.instance).getDestinationsValueList());
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public int getDestinationsValue(int i) {
            return ((CommonLanguageSettings) this.instance).getDestinationsValue(i);
        }

        public Builder setDestinationsValue(int i, int i2) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).setDestinationsValue(i, i2);
            return this;
        }

        public Builder addDestinationsValue(int i) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).addDestinationsValue(i);
            return this;
        }

        public Builder addAllDestinationsValue(Iterable<Integer> iterable) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).addAllDestinationsValue(iterable);
            return this;
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public boolean hasSelectiveGapicGeneration() {
            return ((CommonLanguageSettings) this.instance).hasSelectiveGapicGeneration();
        }

        @Override // com.google.api.CommonLanguageSettingsOrBuilder
        public SelectiveGapicGeneration getSelectiveGapicGeneration() {
            return ((CommonLanguageSettings) this.instance).getSelectiveGapicGeneration();
        }

        public Builder setSelectiveGapicGeneration(SelectiveGapicGeneration selectiveGapicGeneration) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).setSelectiveGapicGeneration(selectiveGapicGeneration);
            return this;
        }

        public Builder setSelectiveGapicGeneration(SelectiveGapicGeneration.Builder builder) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).setSelectiveGapicGeneration(builder.build());
            return this;
        }

        public Builder mergeSelectiveGapicGeneration(SelectiveGapicGeneration selectiveGapicGeneration) {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).mergeSelectiveGapicGeneration(selectiveGapicGeneration);
            return this;
        }

        public Builder clearSelectiveGapicGeneration() {
            copyOnWrite();
            ((CommonLanguageSettings) this.instance).clearSelectiveGapicGeneration();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.CommonLanguageSettings$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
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
        int i = AnonymousClass2.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new CommonLanguageSettings();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002,\u0003ဉ\u0000", new Object[]{"bitField0_", "referenceDocsUri_", "destinations_", "selectiveGapicGeneration_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<CommonLanguageSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (CommonLanguageSettings.class) {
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

    public static CommonLanguageSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<CommonLanguageSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
