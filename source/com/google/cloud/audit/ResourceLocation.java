package com.google.cloud.audit;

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
public final class ResourceLocation extends GeneratedMessageLite<ResourceLocation, Builder> implements ResourceLocationOrBuilder {
    public static final int CURRENT_LOCATIONS_FIELD_NUMBER = 1;
    private static final ResourceLocation DEFAULT_INSTANCE;
    public static final int ORIGINAL_LOCATIONS_FIELD_NUMBER = 2;
    private static volatile Parser<ResourceLocation> PARSER;
    private Internal.ProtobufList<String> currentLocations_ = emptyProtobufList();
    private Internal.ProtobufList<String> originalLocations_ = emptyProtobufList();

    private ResourceLocation() {
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public List<String> getCurrentLocationsList() {
        return this.currentLocations_;
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public int getCurrentLocationsCount() {
        return this.currentLocations_.size();
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public String getCurrentLocations(int i) {
        return this.currentLocations_.get(i);
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public ByteString getCurrentLocationsBytes(int i) {
        return ByteString.copyFromUtf8(this.currentLocations_.get(i));
    }

    private void ensureCurrentLocationsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.currentLocations_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.currentLocations_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrentLocations(int i, String str) {
        Objects.requireNonNull(str);
        ensureCurrentLocationsIsMutable();
        this.currentLocations_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCurrentLocations(String str) {
        Objects.requireNonNull(str);
        ensureCurrentLocationsIsMutable();
        this.currentLocations_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCurrentLocations(Iterable<String> iterable) {
        ensureCurrentLocationsIsMutable();
        AbstractMessageLite.addAll(iterable, this.currentLocations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrentLocations() {
        this.currentLocations_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCurrentLocationsBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureCurrentLocationsIsMutable();
        this.currentLocations_.add(byteString.toStringUtf8());
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public List<String> getOriginalLocationsList() {
        return this.originalLocations_;
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public int getOriginalLocationsCount() {
        return this.originalLocations_.size();
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public String getOriginalLocations(int i) {
        return this.originalLocations_.get(i);
    }

    @Override // com.google.cloud.audit.ResourceLocationOrBuilder
    public ByteString getOriginalLocationsBytes(int i) {
        return ByteString.copyFromUtf8(this.originalLocations_.get(i));
    }

    private void ensureOriginalLocationsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.originalLocations_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.originalLocations_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOriginalLocations(int i, String str) {
        Objects.requireNonNull(str);
        ensureOriginalLocationsIsMutable();
        this.originalLocations_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOriginalLocations(String str) {
        Objects.requireNonNull(str);
        ensureOriginalLocationsIsMutable();
        this.originalLocations_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOriginalLocations(Iterable<String> iterable) {
        ensureOriginalLocationsIsMutable();
        AbstractMessageLite.addAll(iterable, this.originalLocations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOriginalLocations() {
        this.originalLocations_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOriginalLocationsBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureOriginalLocationsIsMutable();
        this.originalLocations_.add(byteString.toStringUtf8());
    }

    public static ResourceLocation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static ResourceLocation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ResourceLocation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ResourceLocation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ResourceLocation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ResourceLocation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ResourceLocation parseFrom(InputStream inputStream) throws IOException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ResourceLocation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ResourceLocation parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ResourceLocation) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ResourceLocation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ResourceLocation) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ResourceLocation parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ResourceLocation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ResourceLocation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(ResourceLocation resourceLocation) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(resourceLocation);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<ResourceLocation, Builder> implements ResourceLocationOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(ResourceLocation.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public List<String> getCurrentLocationsList() {
            return Collections.unmodifiableList(((ResourceLocation) this.instance).getCurrentLocationsList());
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public int getCurrentLocationsCount() {
            return ((ResourceLocation) this.instance).getCurrentLocationsCount();
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public String getCurrentLocations(int i) {
            return ((ResourceLocation) this.instance).getCurrentLocations(i);
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public ByteString getCurrentLocationsBytes(int i) {
            return ((ResourceLocation) this.instance).getCurrentLocationsBytes(i);
        }

        public Builder setCurrentLocations(int i, String str) {
            copyOnWrite();
            ((ResourceLocation) this.instance).setCurrentLocations(i, str);
            return this;
        }

        public Builder addCurrentLocations(String str) {
            copyOnWrite();
            ((ResourceLocation) this.instance).addCurrentLocations(str);
            return this;
        }

        public Builder addAllCurrentLocations(Iterable<String> iterable) {
            copyOnWrite();
            ((ResourceLocation) this.instance).addAllCurrentLocations(iterable);
            return this;
        }

        public Builder clearCurrentLocations() {
            copyOnWrite();
            ((ResourceLocation) this.instance).clearCurrentLocations();
            return this;
        }

        public Builder addCurrentLocationsBytes(ByteString byteString) {
            copyOnWrite();
            ((ResourceLocation) this.instance).addCurrentLocationsBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public List<String> getOriginalLocationsList() {
            return Collections.unmodifiableList(((ResourceLocation) this.instance).getOriginalLocationsList());
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public int getOriginalLocationsCount() {
            return ((ResourceLocation) this.instance).getOriginalLocationsCount();
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public String getOriginalLocations(int i) {
            return ((ResourceLocation) this.instance).getOriginalLocations(i);
        }

        @Override // com.google.cloud.audit.ResourceLocationOrBuilder
        public ByteString getOriginalLocationsBytes(int i) {
            return ((ResourceLocation) this.instance).getOriginalLocationsBytes(i);
        }

        public Builder setOriginalLocations(int i, String str) {
            copyOnWrite();
            ((ResourceLocation) this.instance).setOriginalLocations(i, str);
            return this;
        }

        public Builder addOriginalLocations(String str) {
            copyOnWrite();
            ((ResourceLocation) this.instance).addOriginalLocations(str);
            return this;
        }

        public Builder addAllOriginalLocations(Iterable<String> iterable) {
            copyOnWrite();
            ((ResourceLocation) this.instance).addAllOriginalLocations(iterable);
            return this;
        }

        public Builder clearOriginalLocations() {
            copyOnWrite();
            ((ResourceLocation) this.instance).clearOriginalLocations();
            return this;
        }

        public Builder addOriginalLocationsBytes(ByteString byteString) {
            copyOnWrite();
            ((ResourceLocation) this.instance).addOriginalLocationsBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.ResourceLocation$1, reason: invalid class name */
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
                return new ResourceLocation();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001Ț\u0002Ț", new Object[]{"currentLocations_", "originalLocations_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ResourceLocation> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (ResourceLocation.class) {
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
        ResourceLocation resourceLocation = new ResourceLocation();
        DEFAULT_INSTANCE = resourceLocation;
        GeneratedMessageLite.registerDefaultInstance(ResourceLocation.class, resourceLocation);
    }

    public static ResourceLocation getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<ResourceLocation> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
