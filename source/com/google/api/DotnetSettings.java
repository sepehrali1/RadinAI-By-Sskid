package com.google.api;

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
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class DotnetSettings extends GeneratedMessageLite<DotnetSettings, Builder> implements DotnetSettingsOrBuilder {
    public static final int COMMON_FIELD_NUMBER = 1;
    private static final DotnetSettings DEFAULT_INSTANCE;
    public static final int FORCED_NAMESPACE_ALIASES_FIELD_NUMBER = 5;
    public static final int HANDWRITTEN_SIGNATURES_FIELD_NUMBER = 6;
    public static final int IGNORED_RESOURCES_FIELD_NUMBER = 4;
    private static volatile Parser<DotnetSettings> PARSER = null;
    public static final int RENAMED_RESOURCES_FIELD_NUMBER = 3;
    public static final int RENAMED_SERVICES_FIELD_NUMBER = 2;
    private int bitField0_;
    private CommonLanguageSettings common_;
    private MapFieldLite<String, String> renamedServices_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, String> renamedResources_ = MapFieldLite.emptyMapField();
    private Internal.ProtobufList<String> ignoredResources_ = emptyProtobufList();
    private Internal.ProtobufList<String> forcedNamespaceAliases_ = emptyProtobufList();
    private Internal.ProtobufList<String> handwrittenSignatures_ = emptyProtobufList();

    private DotnetSettings() {
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public boolean hasCommon() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public CommonLanguageSettings getCommon() {
        CommonLanguageSettings commonLanguageSettings = this.common_;
        return commonLanguageSettings == null ? CommonLanguageSettings.getDefaultInstance() : commonLanguageSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCommon(CommonLanguageSettings commonLanguageSettings) {
        Objects.requireNonNull(commonLanguageSettings);
        this.common_ = commonLanguageSettings;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCommon(CommonLanguageSettings commonLanguageSettings) {
        Objects.requireNonNull(commonLanguageSettings);
        CommonLanguageSettings commonLanguageSettings2 = this.common_;
        if (commonLanguageSettings2 != null && commonLanguageSettings2 != CommonLanguageSettings.getDefaultInstance()) {
            this.common_ = CommonLanguageSettings.newBuilder(this.common_).mergeFrom(commonLanguageSettings).buildPartial();
        } else {
            this.common_ = commonLanguageSettings;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCommon() {
        this.common_ = null;
        this.bitField0_ &= -2;
    }

    private static final class RenamedServicesDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");

        private RenamedServicesDefaultEntryHolder() {
        }
    }

    private MapFieldLite<String, String> internalGetRenamedServices() {
        return this.renamedServices_;
    }

    private MapFieldLite<String, String> internalGetMutableRenamedServices() {
        if (!this.renamedServices_.isMutable()) {
            this.renamedServices_ = this.renamedServices_.mutableCopy();
        }
        return this.renamedServices_;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public int getRenamedServicesCount() {
        return internalGetRenamedServices().size();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public boolean containsRenamedServices(String str) {
        Objects.requireNonNull(str);
        return internalGetRenamedServices().containsKey(str);
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    @Deprecated
    public Map<String, String> getRenamedServices() {
        return getRenamedServicesMap();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public Map<String, String> getRenamedServicesMap() {
        return Collections.unmodifiableMap(internalGetRenamedServices());
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getRenamedServicesOrDefault(String str, String str2) {
        Objects.requireNonNull(str);
        String str3 = internalGetRenamedServices().get(str);
        return str3 != null ? str3 : str2;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getRenamedServicesOrThrow(String str) {
        Objects.requireNonNull(str);
        String str2 = internalGetRenamedServices().get(str);
        if (str2 != null) {
            return str2;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableRenamedServicesMap() {
        return internalGetMutableRenamedServices();
    }

    private static final class RenamedResourcesDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");

        private RenamedResourcesDefaultEntryHolder() {
        }
    }

    private MapFieldLite<String, String> internalGetRenamedResources() {
        return this.renamedResources_;
    }

    private MapFieldLite<String, String> internalGetMutableRenamedResources() {
        if (!this.renamedResources_.isMutable()) {
            this.renamedResources_ = this.renamedResources_.mutableCopy();
        }
        return this.renamedResources_;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public int getRenamedResourcesCount() {
        return internalGetRenamedResources().size();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public boolean containsRenamedResources(String str) {
        Objects.requireNonNull(str);
        return internalGetRenamedResources().containsKey(str);
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    @Deprecated
    public Map<String, String> getRenamedResources() {
        return getRenamedResourcesMap();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public Map<String, String> getRenamedResourcesMap() {
        return Collections.unmodifiableMap(internalGetRenamedResources());
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getRenamedResourcesOrDefault(String str, String str2) {
        Objects.requireNonNull(str);
        String str3 = internalGetRenamedResources().get(str);
        return str3 != null ? str3 : str2;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getRenamedResourcesOrThrow(String str) {
        Objects.requireNonNull(str);
        String str2 = internalGetRenamedResources().get(str);
        if (str2 != null) {
            return str2;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableRenamedResourcesMap() {
        return internalGetMutableRenamedResources();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public List<String> getIgnoredResourcesList() {
        return this.ignoredResources_;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public int getIgnoredResourcesCount() {
        return this.ignoredResources_.size();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getIgnoredResources(int i) {
        return this.ignoredResources_.get(i);
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public ByteString getIgnoredResourcesBytes(int i) {
        return ByteString.copyFromUtf8(this.ignoredResources_.get(i));
    }

    private void ensureIgnoredResourcesIsMutable() {
        Internal.ProtobufList<String> protobufList = this.ignoredResources_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.ignoredResources_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIgnoredResources(int i, String str) {
        Objects.requireNonNull(str);
        ensureIgnoredResourcesIsMutable();
        this.ignoredResources_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addIgnoredResources(String str) {
        Objects.requireNonNull(str);
        ensureIgnoredResourcesIsMutable();
        this.ignoredResources_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllIgnoredResources(Iterable<String> iterable) {
        ensureIgnoredResourcesIsMutable();
        AbstractMessageLite.addAll(iterable, this.ignoredResources_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIgnoredResources() {
        this.ignoredResources_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addIgnoredResourcesBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureIgnoredResourcesIsMutable();
        this.ignoredResources_.add(byteString.toStringUtf8());
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public List<String> getForcedNamespaceAliasesList() {
        return this.forcedNamespaceAliases_;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public int getForcedNamespaceAliasesCount() {
        return this.forcedNamespaceAliases_.size();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getForcedNamespaceAliases(int i) {
        return this.forcedNamespaceAliases_.get(i);
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public ByteString getForcedNamespaceAliasesBytes(int i) {
        return ByteString.copyFromUtf8(this.forcedNamespaceAliases_.get(i));
    }

    private void ensureForcedNamespaceAliasesIsMutable() {
        Internal.ProtobufList<String> protobufList = this.forcedNamespaceAliases_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.forcedNamespaceAliases_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setForcedNamespaceAliases(int i, String str) {
        Objects.requireNonNull(str);
        ensureForcedNamespaceAliasesIsMutable();
        this.forcedNamespaceAliases_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addForcedNamespaceAliases(String str) {
        Objects.requireNonNull(str);
        ensureForcedNamespaceAliasesIsMutable();
        this.forcedNamespaceAliases_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllForcedNamespaceAliases(Iterable<String> iterable) {
        ensureForcedNamespaceAliasesIsMutable();
        AbstractMessageLite.addAll(iterable, this.forcedNamespaceAliases_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearForcedNamespaceAliases() {
        this.forcedNamespaceAliases_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addForcedNamespaceAliasesBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureForcedNamespaceAliasesIsMutable();
        this.forcedNamespaceAliases_.add(byteString.toStringUtf8());
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public List<String> getHandwrittenSignaturesList() {
        return this.handwrittenSignatures_;
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public int getHandwrittenSignaturesCount() {
        return this.handwrittenSignatures_.size();
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public String getHandwrittenSignatures(int i) {
        return this.handwrittenSignatures_.get(i);
    }

    @Override // com.google.api.DotnetSettingsOrBuilder
    public ByteString getHandwrittenSignaturesBytes(int i) {
        return ByteString.copyFromUtf8(this.handwrittenSignatures_.get(i));
    }

    private void ensureHandwrittenSignaturesIsMutable() {
        Internal.ProtobufList<String> protobufList = this.handwrittenSignatures_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.handwrittenSignatures_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHandwrittenSignatures(int i, String str) {
        Objects.requireNonNull(str);
        ensureHandwrittenSignaturesIsMutable();
        this.handwrittenSignatures_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHandwrittenSignatures(String str) {
        Objects.requireNonNull(str);
        ensureHandwrittenSignaturesIsMutable();
        this.handwrittenSignatures_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllHandwrittenSignatures(Iterable<String> iterable) {
        ensureHandwrittenSignaturesIsMutable();
        AbstractMessageLite.addAll(iterable, this.handwrittenSignatures_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHandwrittenSignatures() {
        this.handwrittenSignatures_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHandwrittenSignaturesBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        ensureHandwrittenSignaturesIsMutable();
        this.handwrittenSignatures_.add(byteString.toStringUtf8());
    }

    public static DotnetSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static DotnetSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DotnetSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DotnetSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DotnetSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DotnetSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DotnetSettings parseFrom(InputStream inputStream) throws IOException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DotnetSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DotnetSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DotnetSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DotnetSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DotnetSettings) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DotnetSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DotnetSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DotnetSettings) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(DotnetSettings dotnetSettings) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(dotnetSettings);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<DotnetSettings, Builder> implements DotnetSettingsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DotnetSettings.DEFAULT_INSTANCE);
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public boolean hasCommon() {
            return ((DotnetSettings) this.instance).hasCommon();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public CommonLanguageSettings getCommon() {
            return ((DotnetSettings) this.instance).getCommon();
        }

        public Builder setCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((DotnetSettings) this.instance).setCommon(commonLanguageSettings);
            return this;
        }

        public Builder setCommon(CommonLanguageSettings.Builder builder) {
            copyOnWrite();
            ((DotnetSettings) this.instance).setCommon(builder.build());
            return this;
        }

        public Builder mergeCommon(CommonLanguageSettings commonLanguageSettings) {
            copyOnWrite();
            ((DotnetSettings) this.instance).mergeCommon(commonLanguageSettings);
            return this;
        }

        public Builder clearCommon() {
            copyOnWrite();
            ((DotnetSettings) this.instance).clearCommon();
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public int getRenamedServicesCount() {
            return ((DotnetSettings) this.instance).getRenamedServicesMap().size();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public boolean containsRenamedServices(String str) {
            Objects.requireNonNull(str);
            return ((DotnetSettings) this.instance).getRenamedServicesMap().containsKey(str);
        }

        public Builder clearRenamedServices() {
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedServicesMap().clear();
            return this;
        }

        public Builder removeRenamedServices(String str) {
            Objects.requireNonNull(str);
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedServicesMap().remove(str);
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        @Deprecated
        public Map<String, String> getRenamedServices() {
            return getRenamedServicesMap();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public Map<String, String> getRenamedServicesMap() {
            return Collections.unmodifiableMap(((DotnetSettings) this.instance).getRenamedServicesMap());
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getRenamedServicesOrDefault(String str, String str2) {
            Objects.requireNonNull(str);
            Map<String, String> renamedServicesMap = ((DotnetSettings) this.instance).getRenamedServicesMap();
            return renamedServicesMap.containsKey(str) ? renamedServicesMap.get(str) : str2;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getRenamedServicesOrThrow(String str) {
            Objects.requireNonNull(str);
            Map<String, String> renamedServicesMap = ((DotnetSettings) this.instance).getRenamedServicesMap();
            if (!renamedServicesMap.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return renamedServicesMap.get(str);
        }

        public Builder putRenamedServices(String str, String str2) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(str2);
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedServicesMap().put(str, str2);
            return this;
        }

        public Builder putAllRenamedServices(Map<String, String> map) {
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedServicesMap().putAll(map);
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public int getRenamedResourcesCount() {
            return ((DotnetSettings) this.instance).getRenamedResourcesMap().size();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public boolean containsRenamedResources(String str) {
            Objects.requireNonNull(str);
            return ((DotnetSettings) this.instance).getRenamedResourcesMap().containsKey(str);
        }

        public Builder clearRenamedResources() {
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedResourcesMap().clear();
            return this;
        }

        public Builder removeRenamedResources(String str) {
            Objects.requireNonNull(str);
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedResourcesMap().remove(str);
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        @Deprecated
        public Map<String, String> getRenamedResources() {
            return getRenamedResourcesMap();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public Map<String, String> getRenamedResourcesMap() {
            return Collections.unmodifiableMap(((DotnetSettings) this.instance).getRenamedResourcesMap());
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getRenamedResourcesOrDefault(String str, String str2) {
            Objects.requireNonNull(str);
            Map<String, String> renamedResourcesMap = ((DotnetSettings) this.instance).getRenamedResourcesMap();
            return renamedResourcesMap.containsKey(str) ? renamedResourcesMap.get(str) : str2;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getRenamedResourcesOrThrow(String str) {
            Objects.requireNonNull(str);
            Map<String, String> renamedResourcesMap = ((DotnetSettings) this.instance).getRenamedResourcesMap();
            if (!renamedResourcesMap.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return renamedResourcesMap.get(str);
        }

        public Builder putRenamedResources(String str, String str2) {
            Objects.requireNonNull(str);
            Objects.requireNonNull(str2);
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedResourcesMap().put(str, str2);
            return this;
        }

        public Builder putAllRenamedResources(Map<String, String> map) {
            copyOnWrite();
            ((DotnetSettings) this.instance).getMutableRenamedResourcesMap().putAll(map);
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public List<String> getIgnoredResourcesList() {
            return Collections.unmodifiableList(((DotnetSettings) this.instance).getIgnoredResourcesList());
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public int getIgnoredResourcesCount() {
            return ((DotnetSettings) this.instance).getIgnoredResourcesCount();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getIgnoredResources(int i) {
            return ((DotnetSettings) this.instance).getIgnoredResources(i);
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public ByteString getIgnoredResourcesBytes(int i) {
            return ((DotnetSettings) this.instance).getIgnoredResourcesBytes(i);
        }

        public Builder setIgnoredResources(int i, String str) {
            copyOnWrite();
            ((DotnetSettings) this.instance).setIgnoredResources(i, str);
            return this;
        }

        public Builder addIgnoredResources(String str) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addIgnoredResources(str);
            return this;
        }

        public Builder addAllIgnoredResources(Iterable<String> iterable) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addAllIgnoredResources(iterable);
            return this;
        }

        public Builder clearIgnoredResources() {
            copyOnWrite();
            ((DotnetSettings) this.instance).clearIgnoredResources();
            return this;
        }

        public Builder addIgnoredResourcesBytes(ByteString byteString) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addIgnoredResourcesBytes(byteString);
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public List<String> getForcedNamespaceAliasesList() {
            return Collections.unmodifiableList(((DotnetSettings) this.instance).getForcedNamespaceAliasesList());
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public int getForcedNamespaceAliasesCount() {
            return ((DotnetSettings) this.instance).getForcedNamespaceAliasesCount();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getForcedNamespaceAliases(int i) {
            return ((DotnetSettings) this.instance).getForcedNamespaceAliases(i);
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public ByteString getForcedNamespaceAliasesBytes(int i) {
            return ((DotnetSettings) this.instance).getForcedNamespaceAliasesBytes(i);
        }

        public Builder setForcedNamespaceAliases(int i, String str) {
            copyOnWrite();
            ((DotnetSettings) this.instance).setForcedNamespaceAliases(i, str);
            return this;
        }

        public Builder addForcedNamespaceAliases(String str) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addForcedNamespaceAliases(str);
            return this;
        }

        public Builder addAllForcedNamespaceAliases(Iterable<String> iterable) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addAllForcedNamespaceAliases(iterable);
            return this;
        }

        public Builder clearForcedNamespaceAliases() {
            copyOnWrite();
            ((DotnetSettings) this.instance).clearForcedNamespaceAliases();
            return this;
        }

        public Builder addForcedNamespaceAliasesBytes(ByteString byteString) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addForcedNamespaceAliasesBytes(byteString);
            return this;
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public List<String> getHandwrittenSignaturesList() {
            return Collections.unmodifiableList(((DotnetSettings) this.instance).getHandwrittenSignaturesList());
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public int getHandwrittenSignaturesCount() {
            return ((DotnetSettings) this.instance).getHandwrittenSignaturesCount();
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public String getHandwrittenSignatures(int i) {
            return ((DotnetSettings) this.instance).getHandwrittenSignatures(i);
        }

        @Override // com.google.api.DotnetSettingsOrBuilder
        public ByteString getHandwrittenSignaturesBytes(int i) {
            return ((DotnetSettings) this.instance).getHandwrittenSignaturesBytes(i);
        }

        public Builder setHandwrittenSignatures(int i, String str) {
            copyOnWrite();
            ((DotnetSettings) this.instance).setHandwrittenSignatures(i, str);
            return this;
        }

        public Builder addHandwrittenSignatures(String str) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addHandwrittenSignatures(str);
            return this;
        }

        public Builder addAllHandwrittenSignatures(Iterable<String> iterable) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addAllHandwrittenSignatures(iterable);
            return this;
        }

        public Builder clearHandwrittenSignatures() {
            copyOnWrite();
            ((DotnetSettings) this.instance).clearHandwrittenSignatures();
            return this;
        }

        public Builder addHandwrittenSignaturesBytes(ByteString byteString) {
            copyOnWrite();
            ((DotnetSettings) this.instance).addHandwrittenSignaturesBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.api.DotnetSettings$1, reason: invalid class name */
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
                return new DotnetSettings();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0002\u0003\u0000\u0001ဉ\u0000\u00022\u00032\u0004Ț\u0005Ț\u0006Ț", new Object[]{"bitField0_", "common_", "renamedServices_", RenamedServicesDefaultEntryHolder.defaultEntry, "renamedResources_", RenamedResourcesDefaultEntryHolder.defaultEntry, "ignoredResources_", "forcedNamespaceAliases_", "handwrittenSignatures_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DotnetSettings> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DotnetSettings.class) {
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
        DotnetSettings dotnetSettings = new DotnetSettings();
        DEFAULT_INSTANCE = dotnetSettings;
        GeneratedMessageLite.registerDefaultInstance(DotnetSettings.class, dotnetSettings);
    }

    public static DotnetSettings getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<DotnetSettings> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
