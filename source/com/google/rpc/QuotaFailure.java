package com.google.rpc;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class QuotaFailure extends GeneratedMessageLite<QuotaFailure, Builder> implements QuotaFailureOrBuilder {
    private static final QuotaFailure DEFAULT_INSTANCE;
    private static volatile Parser<QuotaFailure> PARSER = null;
    public static final int VIOLATIONS_FIELD_NUMBER = 1;
    private Internal.ProtobufList<Violation> violations_ = emptyProtobufList();

    public interface ViolationOrBuilder extends MessageLiteOrBuilder {
        boolean containsQuotaDimensions(String str);

        String getApiService();

        ByteString getApiServiceBytes();

        String getDescription();

        ByteString getDescriptionBytes();

        long getFutureQuotaValue();

        @Deprecated
        Map<String, String> getQuotaDimensions();

        int getQuotaDimensionsCount();

        Map<String, String> getQuotaDimensionsMap();

        String getQuotaDimensionsOrDefault(String str, String str2);

        String getQuotaDimensionsOrThrow(String str);

        String getQuotaId();

        ByteString getQuotaIdBytes();

        String getQuotaMetric();

        ByteString getQuotaMetricBytes();

        long getQuotaValue();

        String getSubject();

        ByteString getSubjectBytes();

        boolean hasFutureQuotaValue();
    }

    private QuotaFailure() {
    }

    public static final class Violation extends GeneratedMessageLite<Violation, Builder> implements ViolationOrBuilder {
        public static final int API_SERVICE_FIELD_NUMBER = 3;
        private static final Violation DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 2;
        public static final int FUTURE_QUOTA_VALUE_FIELD_NUMBER = 8;
        private static volatile Parser<Violation> PARSER = null;
        public static final int QUOTA_DIMENSIONS_FIELD_NUMBER = 6;
        public static final int QUOTA_ID_FIELD_NUMBER = 5;
        public static final int QUOTA_METRIC_FIELD_NUMBER = 4;
        public static final int QUOTA_VALUE_FIELD_NUMBER = 7;
        public static final int SUBJECT_FIELD_NUMBER = 1;
        private int bitField0_;
        private long futureQuotaValue_;
        private long quotaValue_;
        private MapFieldLite<String, String> quotaDimensions_ = MapFieldLite.emptyMapField();
        private String subject_ = "";
        private String description_ = "";
        private String apiService_ = "";
        private String quotaMetric_ = "";
        private String quotaId_ = "";

        private Violation() {
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getSubject() {
            return this.subject_;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public ByteString getSubjectBytes() {
            return ByteString.copyFromUtf8(this.subject_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubject(String str) {
            Objects.requireNonNull(str);
            this.subject_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSubject() {
            this.subject_ = getDefaultInstance().getSubject();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubjectBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.subject_ = byteString.toStringUtf8();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getDescription() {
            return this.description_;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public ByteString getDescriptionBytes() {
            return ByteString.copyFromUtf8(this.description_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescription(String str) {
            Objects.requireNonNull(str);
            this.description_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDescription() {
            this.description_ = getDefaultInstance().getDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescriptionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.description_ = byteString.toStringUtf8();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getApiService() {
            return this.apiService_;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public ByteString getApiServiceBytes() {
            return ByteString.copyFromUtf8(this.apiService_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApiService(String str) {
            Objects.requireNonNull(str);
            this.apiService_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearApiService() {
            this.apiService_ = getDefaultInstance().getApiService();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApiServiceBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.apiService_ = byteString.toStringUtf8();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getQuotaMetric() {
            return this.quotaMetric_;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public ByteString getQuotaMetricBytes() {
            return ByteString.copyFromUtf8(this.quotaMetric_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuotaMetric(String str) {
            Objects.requireNonNull(str);
            this.quotaMetric_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuotaMetric() {
            this.quotaMetric_ = getDefaultInstance().getQuotaMetric();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuotaMetricBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.quotaMetric_ = byteString.toStringUtf8();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getQuotaId() {
            return this.quotaId_;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public ByteString getQuotaIdBytes() {
            return ByteString.copyFromUtf8(this.quotaId_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuotaId(String str) {
            Objects.requireNonNull(str);
            this.quotaId_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuotaId() {
            this.quotaId_ = getDefaultInstance().getQuotaId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuotaIdBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.quotaId_ = byteString.toStringUtf8();
        }

        private static final class QuotaDimensionsDefaultEntryHolder {
            static final MapEntryLite<String, String> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.STRING, "");

            private QuotaDimensionsDefaultEntryHolder() {
            }
        }

        private MapFieldLite<String, String> internalGetQuotaDimensions() {
            return this.quotaDimensions_;
        }

        private MapFieldLite<String, String> internalGetMutableQuotaDimensions() {
            if (!this.quotaDimensions_.isMutable()) {
                this.quotaDimensions_ = this.quotaDimensions_.mutableCopy();
            }
            return this.quotaDimensions_;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public int getQuotaDimensionsCount() {
            return internalGetQuotaDimensions().size();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public boolean containsQuotaDimensions(String str) {
            Objects.requireNonNull(str);
            return internalGetQuotaDimensions().containsKey(str);
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        @Deprecated
        public Map<String, String> getQuotaDimensions() {
            return getQuotaDimensionsMap();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public Map<String, String> getQuotaDimensionsMap() {
            return Collections.unmodifiableMap(internalGetQuotaDimensions());
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getQuotaDimensionsOrDefault(String str, String str2) {
            Objects.requireNonNull(str);
            String str3 = internalGetQuotaDimensions().get(str);
            return str3 != null ? str3 : str2;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public String getQuotaDimensionsOrThrow(String str) {
            Objects.requireNonNull(str);
            String str2 = internalGetQuotaDimensions().get(str);
            if (str2 != null) {
                return str2;
            }
            throw new IllegalArgumentException();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, String> getMutableQuotaDimensionsMap() {
            return internalGetMutableQuotaDimensions();
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public long getQuotaValue() {
            return this.quotaValue_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuotaValue(long j) {
            this.quotaValue_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuotaValue() {
            this.quotaValue_ = 0L;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public boolean hasFutureQuotaValue() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
        public long getFutureQuotaValue() {
            return this.futureQuotaValue_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFutureQuotaValue(long j) {
            this.bitField0_ |= 1;
            this.futureQuotaValue_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearFutureQuotaValue() {
            this.bitField0_ &= -2;
            this.futureQuotaValue_ = 0L;
        }

        public static Violation parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Violation parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Violation parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Violation parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Violation parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Violation parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Violation parseFrom(InputStream inputStream) throws IOException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Violation parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Violation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Violation) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Violation parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Violation) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Violation parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Violation parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Violation) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Violation violation) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(violation);
        }

        public static final class Builder extends GeneratedMessageLite.Builder<Violation, Builder> implements ViolationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Violation.DEFAULT_INSTANCE);
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getSubject() {
                return ((Violation) this.instance).getSubject();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public ByteString getSubjectBytes() {
                return ((Violation) this.instance).getSubjectBytes();
            }

            public Builder setSubject(String str) {
                copyOnWrite();
                ((Violation) this.instance).setSubject(str);
                return this;
            }

            public Builder clearSubject() {
                copyOnWrite();
                ((Violation) this.instance).clearSubject();
                return this;
            }

            public Builder setSubjectBytes(ByteString byteString) {
                copyOnWrite();
                ((Violation) this.instance).setSubjectBytes(byteString);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getDescription() {
                return ((Violation) this.instance).getDescription();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public ByteString getDescriptionBytes() {
                return ((Violation) this.instance).getDescriptionBytes();
            }

            public Builder setDescription(String str) {
                copyOnWrite();
                ((Violation) this.instance).setDescription(str);
                return this;
            }

            public Builder clearDescription() {
                copyOnWrite();
                ((Violation) this.instance).clearDescription();
                return this;
            }

            public Builder setDescriptionBytes(ByteString byteString) {
                copyOnWrite();
                ((Violation) this.instance).setDescriptionBytes(byteString);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getApiService() {
                return ((Violation) this.instance).getApiService();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public ByteString getApiServiceBytes() {
                return ((Violation) this.instance).getApiServiceBytes();
            }

            public Builder setApiService(String str) {
                copyOnWrite();
                ((Violation) this.instance).setApiService(str);
                return this;
            }

            public Builder clearApiService() {
                copyOnWrite();
                ((Violation) this.instance).clearApiService();
                return this;
            }

            public Builder setApiServiceBytes(ByteString byteString) {
                copyOnWrite();
                ((Violation) this.instance).setApiServiceBytes(byteString);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getQuotaMetric() {
                return ((Violation) this.instance).getQuotaMetric();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public ByteString getQuotaMetricBytes() {
                return ((Violation) this.instance).getQuotaMetricBytes();
            }

            public Builder setQuotaMetric(String str) {
                copyOnWrite();
                ((Violation) this.instance).setQuotaMetric(str);
                return this;
            }

            public Builder clearQuotaMetric() {
                copyOnWrite();
                ((Violation) this.instance).clearQuotaMetric();
                return this;
            }

            public Builder setQuotaMetricBytes(ByteString byteString) {
                copyOnWrite();
                ((Violation) this.instance).setQuotaMetricBytes(byteString);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getQuotaId() {
                return ((Violation) this.instance).getQuotaId();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public ByteString getQuotaIdBytes() {
                return ((Violation) this.instance).getQuotaIdBytes();
            }

            public Builder setQuotaId(String str) {
                copyOnWrite();
                ((Violation) this.instance).setQuotaId(str);
                return this;
            }

            public Builder clearQuotaId() {
                copyOnWrite();
                ((Violation) this.instance).clearQuotaId();
                return this;
            }

            public Builder setQuotaIdBytes(ByteString byteString) {
                copyOnWrite();
                ((Violation) this.instance).setQuotaIdBytes(byteString);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public int getQuotaDimensionsCount() {
                return ((Violation) this.instance).getQuotaDimensionsMap().size();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public boolean containsQuotaDimensions(String str) {
                Objects.requireNonNull(str);
                return ((Violation) this.instance).getQuotaDimensionsMap().containsKey(str);
            }

            public Builder clearQuotaDimensions() {
                copyOnWrite();
                ((Violation) this.instance).getMutableQuotaDimensionsMap().clear();
                return this;
            }

            public Builder removeQuotaDimensions(String str) {
                Objects.requireNonNull(str);
                copyOnWrite();
                ((Violation) this.instance).getMutableQuotaDimensionsMap().remove(str);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            @Deprecated
            public Map<String, String> getQuotaDimensions() {
                return getQuotaDimensionsMap();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public Map<String, String> getQuotaDimensionsMap() {
                return Collections.unmodifiableMap(((Violation) this.instance).getQuotaDimensionsMap());
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getQuotaDimensionsOrDefault(String str, String str2) {
                Objects.requireNonNull(str);
                Map<String, String> quotaDimensionsMap = ((Violation) this.instance).getQuotaDimensionsMap();
                return quotaDimensionsMap.containsKey(str) ? quotaDimensionsMap.get(str) : str2;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public String getQuotaDimensionsOrThrow(String str) {
                Objects.requireNonNull(str);
                Map<String, String> quotaDimensionsMap = ((Violation) this.instance).getQuotaDimensionsMap();
                if (!quotaDimensionsMap.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return quotaDimensionsMap.get(str);
            }

            public Builder putQuotaDimensions(String str, String str2) {
                Objects.requireNonNull(str);
                Objects.requireNonNull(str2);
                copyOnWrite();
                ((Violation) this.instance).getMutableQuotaDimensionsMap().put(str, str2);
                return this;
            }

            public Builder putAllQuotaDimensions(Map<String, String> map) {
                copyOnWrite();
                ((Violation) this.instance).getMutableQuotaDimensionsMap().putAll(map);
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public long getQuotaValue() {
                return ((Violation) this.instance).getQuotaValue();
            }

            public Builder setQuotaValue(long j) {
                copyOnWrite();
                ((Violation) this.instance).setQuotaValue(j);
                return this;
            }

            public Builder clearQuotaValue() {
                copyOnWrite();
                ((Violation) this.instance).clearQuotaValue();
                return this;
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public boolean hasFutureQuotaValue() {
                return ((Violation) this.instance).hasFutureQuotaValue();
            }

            @Override // com.google.rpc.QuotaFailure.ViolationOrBuilder
            public long getFutureQuotaValue() {
                return ((Violation) this.instance).getFutureQuotaValue();
            }

            public Builder setFutureQuotaValue(long j) {
                copyOnWrite();
                ((Violation) this.instance).setFutureQuotaValue(j);
                return this;
            }

            public Builder clearFutureQuotaValue() {
                copyOnWrite();
                ((Violation) this.instance).clearFutureQuotaValue();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
            AnonymousClass1 anonymousClass1 = null;
            switch (i) {
                case 1:
                    return new Violation();
                case 2:
                    return new Builder(anonymousClass1);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u00062\u0007\u0002\bဂ\u0000", new Object[]{"bitField0_", "subject_", "description_", "apiService_", "quotaMetric_", "quotaId_", "quotaDimensions_", QuotaDimensionsDefaultEntryHolder.defaultEntry, "quotaValue_", "futureQuotaValue_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Violation> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (Violation.class) {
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
            Violation violation = new Violation();
            DEFAULT_INSTANCE = violation;
            GeneratedMessageLite.registerDefaultInstance(Violation.class, violation);
        }

        public static Violation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Violation> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* JADX INFO: renamed from: com.google.rpc.QuotaFailure$1, reason: invalid class name */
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

    @Override // com.google.rpc.QuotaFailureOrBuilder
    public List<Violation> getViolationsList() {
        return this.violations_;
    }

    public List<? extends ViolationOrBuilder> getViolationsOrBuilderList() {
        return this.violations_;
    }

    @Override // com.google.rpc.QuotaFailureOrBuilder
    public int getViolationsCount() {
        return this.violations_.size();
    }

    @Override // com.google.rpc.QuotaFailureOrBuilder
    public Violation getViolations(int i) {
        return this.violations_.get(i);
    }

    public ViolationOrBuilder getViolationsOrBuilder(int i) {
        return this.violations_.get(i);
    }

    private void ensureViolationsIsMutable() {
        Internal.ProtobufList<Violation> protobufList = this.violations_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.violations_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setViolations(int i, Violation violation) {
        Objects.requireNonNull(violation);
        ensureViolationsIsMutable();
        this.violations_.set(i, violation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViolations(Violation violation) {
        Objects.requireNonNull(violation);
        ensureViolationsIsMutable();
        this.violations_.add(violation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViolations(int i, Violation violation) {
        Objects.requireNonNull(violation);
        ensureViolationsIsMutable();
        this.violations_.add(i, violation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllViolations(Iterable<? extends Violation> iterable) {
        ensureViolationsIsMutable();
        AbstractMessageLite.addAll(iterable, this.violations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearViolations() {
        this.violations_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeViolations(int i) {
        ensureViolationsIsMutable();
        this.violations_.remove(i);
    }

    public static QuotaFailure parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static QuotaFailure parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static QuotaFailure parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static QuotaFailure parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static QuotaFailure parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static QuotaFailure parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static QuotaFailure parseFrom(InputStream inputStream) throws IOException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static QuotaFailure parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static QuotaFailure parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (QuotaFailure) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static QuotaFailure parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuotaFailure) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static QuotaFailure parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static QuotaFailure parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (QuotaFailure) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(QuotaFailure quotaFailure) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(quotaFailure);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<QuotaFailure, Builder> implements QuotaFailureOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(QuotaFailure.DEFAULT_INSTANCE);
        }

        @Override // com.google.rpc.QuotaFailureOrBuilder
        public List<Violation> getViolationsList() {
            return Collections.unmodifiableList(((QuotaFailure) this.instance).getViolationsList());
        }

        @Override // com.google.rpc.QuotaFailureOrBuilder
        public int getViolationsCount() {
            return ((QuotaFailure) this.instance).getViolationsCount();
        }

        @Override // com.google.rpc.QuotaFailureOrBuilder
        public Violation getViolations(int i) {
            return ((QuotaFailure) this.instance).getViolations(i);
        }

        public Builder setViolations(int i, Violation violation) {
            copyOnWrite();
            ((QuotaFailure) this.instance).setViolations(i, violation);
            return this;
        }

        public Builder setViolations(int i, Violation.Builder builder) {
            copyOnWrite();
            ((QuotaFailure) this.instance).setViolations(i, builder.build());
            return this;
        }

        public Builder addViolations(Violation violation) {
            copyOnWrite();
            ((QuotaFailure) this.instance).addViolations(violation);
            return this;
        }

        public Builder addViolations(int i, Violation violation) {
            copyOnWrite();
            ((QuotaFailure) this.instance).addViolations(i, violation);
            return this;
        }

        public Builder addViolations(Violation.Builder builder) {
            copyOnWrite();
            ((QuotaFailure) this.instance).addViolations(builder.build());
            return this;
        }

        public Builder addViolations(int i, Violation.Builder builder) {
            copyOnWrite();
            ((QuotaFailure) this.instance).addViolations(i, builder.build());
            return this;
        }

        public Builder addAllViolations(Iterable<? extends Violation> iterable) {
            copyOnWrite();
            ((QuotaFailure) this.instance).addAllViolations(iterable);
            return this;
        }

        public Builder clearViolations() {
            copyOnWrite();
            ((QuotaFailure) this.instance).clearViolations();
            return this;
        }

        public Builder removeViolations(int i) {
            copyOnWrite();
            ((QuotaFailure) this.instance).removeViolations(i);
            return this;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()];
        AnonymousClass1 anonymousClass1 = null;
        switch (i) {
            case 1:
                return new QuotaFailure();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"violations_", Violation.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<QuotaFailure> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (QuotaFailure.class) {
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
        QuotaFailure quotaFailure = new QuotaFailure();
        DEFAULT_INSTANCE = quotaFailure;
        GeneratedMessageLite.registerDefaultInstance(QuotaFailure.class, quotaFailure);
    }

    public static QuotaFailure getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<QuotaFailure> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
