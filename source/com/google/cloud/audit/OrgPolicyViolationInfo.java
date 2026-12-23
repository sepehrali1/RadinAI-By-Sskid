package com.google.cloud.audit;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.Struct;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class OrgPolicyViolationInfo extends GeneratedMessageLite<OrgPolicyViolationInfo, Builder> implements OrgPolicyViolationInfoOrBuilder {
    private static final OrgPolicyViolationInfo DEFAULT_INSTANCE;
    private static volatile Parser<OrgPolicyViolationInfo> PARSER = null;
    public static final int PAYLOAD_FIELD_NUMBER = 1;
    public static final int RESOURCE_TAGS_FIELD_NUMBER = 3;
    public static final int RESOURCE_TYPE_FIELD_NUMBER = 2;
    public static final int VIOLATION_INFO_FIELD_NUMBER = 4;
    private int bitField0_;
    private Struct payload_;
    private MapFieldLite<String, String> resourceTags_ = MapFieldLite.emptyMapField();
    private String resourceType_ = "";
    private Internal.ProtobufList<ViolationInfo> violationInfo_ = emptyProtobufList();

    private OrgPolicyViolationInfo() {
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public boolean hasPayload() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public Struct getPayload() {
        Struct struct = this.payload_;
        return struct == null ? Struct.getDefaultInstance() : struct;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPayload(Struct struct) {
        Objects.requireNonNull(struct);
        this.payload_ = struct;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePayload(Struct struct) {
        Objects.requireNonNull(struct);
        Struct struct2 = this.payload_;
        if (struct2 != null && struct2 != Struct.getDefaultInstance()) {
            this.payload_ = Struct.newBuilder(this.payload_).mergeFrom(struct).buildPartial();
        } else {
            this.payload_ = struct;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPayload() {
        this.payload_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public String getResourceType() {
        return this.resourceType_;
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public ByteString getResourceTypeBytes() {
        return ByteString.copyFromUtf8(this.resourceType_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceType(String str) {
        Objects.requireNonNull(str);
        this.resourceType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResourceType() {
        this.resourceType_ = getDefaultInstance().getResourceType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResourceTypeBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.resourceType_ = byteString.toStringUtf8();
    }

    private static final class ResourceTagsDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");

        private ResourceTagsDefaultEntryHolder() {
        }
    }

    private MapFieldLite<String, String> internalGetResourceTags() {
        return this.resourceTags_;
    }

    private MapFieldLite<String, String> internalGetMutableResourceTags() {
        if (!this.resourceTags_.isMutable()) {
            this.resourceTags_ = this.resourceTags_.mutableCopy();
        }
        return this.resourceTags_;
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public int getResourceTagsCount() {
        return internalGetResourceTags().size();
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public boolean containsResourceTags(String str) {
        Objects.requireNonNull(str);
        return internalGetResourceTags().containsKey(str);
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    @Deprecated
    public Map<String, String> getResourceTags() {
        return getResourceTagsMap();
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public Map<String, String> getResourceTagsMap() {
        return Collections.unmodifiableMap(internalGetResourceTags());
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public String getResourceTagsOrDefault(String str, String str2) {
        Objects.requireNonNull(str);
        String str3 = internalGetResourceTags().get(str);
        return str3 != null ? str3 : str2;
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public String getResourceTagsOrThrow(String str) {
        Objects.requireNonNull(str);
        String str2 = internalGetResourceTags().get(str);
        if (str2 != null) {
            return str2;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableResourceTagsMap() {
        return internalGetMutableResourceTags();
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public List<ViolationInfo> getViolationInfoList() {
        return this.violationInfo_;
    }

    public List<? extends ViolationInfoOrBuilder> getViolationInfoOrBuilderList() {
        return this.violationInfo_;
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public int getViolationInfoCount() {
        return this.violationInfo_.size();
    }

    @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
    public ViolationInfo getViolationInfo(int i) {
        return this.violationInfo_.get(i);
    }

    public ViolationInfoOrBuilder getViolationInfoOrBuilder(int i) {
        return this.violationInfo_.get(i);
    }

    private void ensureViolationInfoIsMutable() {
        Internal.ProtobufList<ViolationInfo> protobufList = this.violationInfo_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.violationInfo_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setViolationInfo(int i, ViolationInfo violationInfo) {
        Objects.requireNonNull(violationInfo);
        ensureViolationInfoIsMutable();
        this.violationInfo_.set(i, violationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViolationInfo(ViolationInfo violationInfo) {
        Objects.requireNonNull(violationInfo);
        ensureViolationInfoIsMutable();
        this.violationInfo_.add(violationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViolationInfo(int i, ViolationInfo violationInfo) {
        Objects.requireNonNull(violationInfo);
        ensureViolationInfoIsMutable();
        this.violationInfo_.add(i, violationInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllViolationInfo(Iterable<? extends ViolationInfo> iterable) {
        ensureViolationInfoIsMutable();
        AbstractMessageLite.addAll(iterable, this.violationInfo_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearViolationInfo() {
        this.violationInfo_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeViolationInfo(int i) {
        ensureViolationInfoIsMutable();
        this.violationInfo_.remove(i);
    }

    public static OrgPolicyViolationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static OrgPolicyViolationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static OrgPolicyViolationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static OrgPolicyViolationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static OrgPolicyViolationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static OrgPolicyViolationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static OrgPolicyViolationInfo parseFrom(InputStream inputStream) throws IOException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OrgPolicyViolationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OrgPolicyViolationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (OrgPolicyViolationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static OrgPolicyViolationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OrgPolicyViolationInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static OrgPolicyViolationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static OrgPolicyViolationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (OrgPolicyViolationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(OrgPolicyViolationInfo orgPolicyViolationInfo) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(orgPolicyViolationInfo);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<OrgPolicyViolationInfo, Builder> implements OrgPolicyViolationInfoOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(OrgPolicyViolationInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public boolean hasPayload() {
            return ((OrgPolicyViolationInfo) this.instance).hasPayload();
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public Struct getPayload() {
            return ((OrgPolicyViolationInfo) this.instance).getPayload();
        }

        public Builder setPayload(Struct struct) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).setPayload(struct);
            return this;
        }

        public Builder setPayload(Struct.Builder builder) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).setPayload(builder.build());
            return this;
        }

        public Builder mergePayload(Struct struct) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).mergePayload(struct);
            return this;
        }

        public Builder clearPayload() {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).clearPayload();
            return this;
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public String getResourceType() {
            return ((OrgPolicyViolationInfo) this.instance).getResourceType();
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public ByteString getResourceTypeBytes() {
            return ((OrgPolicyViolationInfo) this.instance).getResourceTypeBytes();
        }

        public Builder setResourceType(String str) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).setResourceType(str);
            return this;
        }

        public Builder clearResourceType() {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).clearResourceType();
            return this;
        }

        public Builder setResourceTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).setResourceTypeBytes(byteString);
            return this;
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public int getResourceTagsCount() {
            return ((OrgPolicyViolationInfo) this.instance).getResourceTagsMap().size();
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public boolean containsResourceTags(String str) {
            Objects.requireNonNull(str);
            return ((OrgPolicyViolationInfo) this.instance).getResourceTagsMap().containsKey(str);
        }

        public Builder clearResourceTags() {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).getMutableResourceTagsMap().clear();
            return this;
        }

        public Builder removeResourceTags(String str) {
            Objects.requireNonNull(str);
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).getMutableResourceTagsMap().remove(str);
            return this;
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        @Deprecated
        public Map<String, String> getResourceTags() {
            return getResourceTagsMap();
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public Map<String, String> getResourceTagsMap() {
            return Collections.unmodifiableMap(((OrgPolicyViolationInfo) this.instance).getResourceTagsMap());
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public String getResourceTagsOrDefault(String str, String str2) {
            Objects.requireNonNull(str);
            Map<String, String> resourceTagsMap = ((OrgPolicyViolationInfo) this.instance).getResourceTagsMap();
            return resourceTagsMap.containsKey(str) ? resourceTagsMap.get(str) : str2;
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public String getResourceTagsOrThrow(String str) {
            Objects.requireNonNull(str);
            Map<String, String> resourceTagsMap = ((OrgPolicyViolationInfo) this.instance).getResourceTagsMap();
            if (!resourceTagsMap.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return resourceTagsMap.get(str);
        }

        public Builder putResourceTags(String str, String str2) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(str2);
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).getMutableResourceTagsMap().put(str, str2);
            return this;
        }

        public Builder putAllResourceTags(Map<String, String> map) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).getMutableResourceTagsMap().putAll(map);
            return this;
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public List<ViolationInfo> getViolationInfoList() {
            return Collections.unmodifiableList(((OrgPolicyViolationInfo) this.instance).getViolationInfoList());
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public int getViolationInfoCount() {
            return ((OrgPolicyViolationInfo) this.instance).getViolationInfoCount();
        }

        @Override // com.google.cloud.audit.OrgPolicyViolationInfoOrBuilder
        public ViolationInfo getViolationInfo(int i) {
            return ((OrgPolicyViolationInfo) this.instance).getViolationInfo(i);
        }

        public Builder setViolationInfo(int i, ViolationInfo violationInfo) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).setViolationInfo(i, violationInfo);
            return this;
        }

        public Builder setViolationInfo(int i, ViolationInfo.Builder builder) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).setViolationInfo(i, builder.build());
            return this;
        }

        public Builder addViolationInfo(ViolationInfo violationInfo) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).addViolationInfo(violationInfo);
            return this;
        }

        public Builder addViolationInfo(int i, ViolationInfo violationInfo) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).addViolationInfo(i, violationInfo);
            return this;
        }

        public Builder addViolationInfo(ViolationInfo.Builder builder) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).addViolationInfo(builder.build());
            return this;
        }

        public Builder addViolationInfo(int i, ViolationInfo.Builder builder) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).addViolationInfo(i, builder.build());
            return this;
        }

        public Builder addAllViolationInfo(Iterable<? extends ViolationInfo> iterable) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).addAllViolationInfo(iterable);
            return this;
        }

        public Builder clearViolationInfo() {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).clearViolationInfo();
            return this;
        }

        public Builder removeViolationInfo(int i) {
            copyOnWrite();
            ((OrgPolicyViolationInfo) this.instance).removeViolationInfo(i);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.cloud.audit.OrgPolicyViolationInfo$1, reason: invalid class name */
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
                return new OrgPolicyViolationInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0001\u0000\u0001ဉ\u0000\u0002Ȉ\u00032\u0004\u001b", new Object[]{"bitField0_", "payload_", "resourceType_", "resourceTags_", ResourceTagsDefaultEntryHolder.defaultEntry, "violationInfo_", ViolationInfo.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<OrgPolicyViolationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (OrgPolicyViolationInfo.class) {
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
        OrgPolicyViolationInfo orgPolicyViolationInfo = new OrgPolicyViolationInfo();
        DEFAULT_INSTANCE = orgPolicyViolationInfo;
        GeneratedMessageLite.registerDefaultInstance(OrgPolicyViolationInfo.class, orgPolicyViolationInfo);
    }

    public static OrgPolicyViolationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<OrgPolicyViolationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
