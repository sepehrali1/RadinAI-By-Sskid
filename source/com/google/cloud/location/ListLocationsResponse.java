package com.google.cloud.location;

import com.google.protobuf.AbstractMessageLite;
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
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class ListLocationsResponse extends GeneratedMessageLite<ListLocationsResponse, Builder> implements ListLocationsResponseOrBuilder {
    private static final ListLocationsResponse DEFAULT_INSTANCE;
    public static final int LOCATIONS_FIELD_NUMBER = 1;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile Parser<ListLocationsResponse> PARSER;
    private Internal.ProtobufList<Location> locations_ = emptyProtobufList();
    private String nextPageToken_ = "";

    private ListLocationsResponse() {
    }

    @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
    public List<Location> getLocationsList() {
        return this.locations_;
    }

    public List<? extends LocationOrBuilder> getLocationsOrBuilderList() {
        return this.locations_;
    }

    @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
    public int getLocationsCount() {
        return this.locations_.size();
    }

    @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
    public Location getLocations(int i) {
        return this.locations_.get(i);
    }

    public LocationOrBuilder getLocationsOrBuilder(int i) {
        return this.locations_.get(i);
    }

    private void ensureLocationsIsMutable() {
        Internal.ProtobufList<Location> protobufList = this.locations_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.locations_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocations(int i, Location location) {
        Objects.requireNonNull(location);
        ensureLocationsIsMutable();
        this.locations_.set(i, location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLocations(Location location) {
        Objects.requireNonNull(location);
        ensureLocationsIsMutable();
        this.locations_.add(location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLocations(int i, Location location) {
        Objects.requireNonNull(location);
        ensureLocationsIsMutable();
        this.locations_.add(i, location);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLocations(Iterable<? extends Location> iterable) {
        ensureLocationsIsMutable();
        AbstractMessageLite.addAll(iterable, this.locations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLocations() {
        this.locations_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLocations(int i) {
        ensureLocationsIsMutable();
        this.locations_.remove(i);
    }

    @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
    public ByteString getNextPageTokenBytes() {
        return ByteString.copyFromUtf8(this.nextPageToken_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPageToken(String str) {
        Objects.requireNonNull(str);
        this.nextPageToken_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPageTokenBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.nextPageToken_ = byteString.toStringUtf8();
    }

    public static ListLocationsResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ListLocationsResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ListLocationsResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ListLocationsResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ListLocationsResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ListLocationsResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ListLocationsResponse parseFrom(InputStream inputStream) throws IOException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLocationsResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListLocationsResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ListLocationsResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ListLocationsResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLocationsResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ListLocationsResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ListLocationsResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ListLocationsResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ListLocationsResponse listLocationsResponse) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(listLocationsResponse);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ListLocationsResponse, Builder> implements ListLocationsResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ListLocationsResponse.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
        public List<Location> getLocationsList() {
            return Collections.unmodifiableList(((ListLocationsResponse) this.instance).getLocationsList());
        }

        @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
        public int getLocationsCount() {
            return ((ListLocationsResponse) this.instance).getLocationsCount();
        }

        @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
        public Location getLocations(int i) {
            return ((ListLocationsResponse) this.instance).getLocations(i);
        }

        public Builder setLocations(int i, Location location) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).setLocations(i, location);
            return this;
        }

        public Builder setLocations(int i, Location.Builder builder) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).setLocations(i, builder.build());
            return this;
        }

        public Builder addLocations(Location location) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).addLocations(location);
            return this;
        }

        public Builder addLocations(int i, Location location) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).addLocations(i, location);
            return this;
        }

        public Builder addLocations(Location.Builder builder) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).addLocations(builder.build());
            return this;
        }

        public Builder addLocations(int i, Location.Builder builder) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).addLocations(i, builder.build());
            return this;
        }

        public Builder addAllLocations(Iterable<? extends Location> iterable) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).addAllLocations(iterable);
            return this;
        }

        public Builder clearLocations() {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).clearLocations();
            return this;
        }

        public Builder removeLocations(int i) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).removeLocations(i);
            return this;
        }

        @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
        public String getNextPageToken() {
            return ((ListLocationsResponse) this.instance).getNextPageToken();
        }

        @Override // com.google.cloud.location.ListLocationsResponseOrBuilder
        public ByteString getNextPageTokenBytes() {
            return ((ListLocationsResponse) this.instance).getNextPageTokenBytes();
        }

        public Builder setNextPageToken(String str) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).setNextPageToken(str);
            return this;
        }

        public Builder clearNextPageToken() {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).clearNextPageToken();
            return this;
        }

        public Builder setNextPageTokenBytes(ByteString byteString) {
            copyOnWrite();
            ((ListLocationsResponse) this.instance).setNextPageTokenBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.location.ListLocationsResponse$1, reason: invalid class name */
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
                return new ListLocationsResponse();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"locations_", Location.class, "nextPageToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ListLocationsResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ListLocationsResponse.class) {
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
        ListLocationsResponse listLocationsResponse = new ListLocationsResponse();
        DEFAULT_INSTANCE = listLocationsResponse;
        GeneratedMessageLite.registerDefaultInstance(ListLocationsResponse.class, listLocationsResponse);
    }

    public static ListLocationsResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ListLocationsResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
