package com.google.rpc.context;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.Struct;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class AuditContext extends GeneratedMessageLite<AuditContext, Builder> implements AuditContextOrBuilder {
    public static final int AUDIT_LOG_FIELD_NUMBER = 1;
    private static final AuditContext DEFAULT_INSTANCE;
    private static volatile Parser<AuditContext> PARSER = null;
    public static final int SCRUBBED_REQUEST_FIELD_NUMBER = 2;
    public static final int SCRUBBED_RESPONSE_FIELD_NUMBER = 3;
    public static final int SCRUBBED_RESPONSE_ITEM_COUNT_FIELD_NUMBER = 4;
    public static final int TARGET_RESOURCE_FIELD_NUMBER = 5;
    private int bitField0_;
    private Struct scrubbedRequest_;
    private int scrubbedResponseItemCount_;
    private Struct scrubbedResponse_;
    private ByteString auditLog_ = ByteString.EMPTY;
    private String targetResource_ = "";

    private AuditContext() {
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public ByteString getAuditLog() {
        return this.auditLog_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAuditLog(ByteString byteString) {
        Objects.requireNonNull(byteString);
        this.auditLog_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAuditLog() {
        this.auditLog_ = getDefaultInstance().getAuditLog();
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public boolean hasScrubbedRequest() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public Struct getScrubbedRequest() {
        Struct struct = this.scrubbedRequest_;
        return struct == null ? Struct.getDefaultInstance() : struct;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrubbedRequest(Struct struct) {
        Objects.requireNonNull(struct);
        this.scrubbedRequest_ = struct;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeScrubbedRequest(Struct struct) {
        Objects.requireNonNull(struct);
        Struct struct2 = this.scrubbedRequest_;
        if (struct2 != null && struct2 != Struct.getDefaultInstance()) {
            this.scrubbedRequest_ = Struct.newBuilder(this.scrubbedRequest_).mergeFrom(struct).buildPartial();
        } else {
            this.scrubbedRequest_ = struct;
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScrubbedRequest() {
        this.scrubbedRequest_ = null;
        this.bitField0_ &= -2;
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public boolean hasScrubbedResponse() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public Struct getScrubbedResponse() {
        Struct struct = this.scrubbedResponse_;
        return struct == null ? Struct.getDefaultInstance() : struct;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrubbedResponse(Struct struct) {
        Objects.requireNonNull(struct);
        this.scrubbedResponse_ = struct;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeScrubbedResponse(Struct struct) {
        Objects.requireNonNull(struct);
        Struct struct2 = this.scrubbedResponse_;
        if (struct2 != null && struct2 != Struct.getDefaultInstance()) {
            this.scrubbedResponse_ = Struct.newBuilder(this.scrubbedResponse_).mergeFrom(struct).buildPartial();
        } else {
            this.scrubbedResponse_ = struct;
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScrubbedResponse() {
        this.scrubbedResponse_ = null;
        this.bitField0_ &= -3;
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public int getScrubbedResponseItemCount() {
        return this.scrubbedResponseItemCount_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrubbedResponseItemCount(int i) {
        this.scrubbedResponseItemCount_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearScrubbedResponseItemCount() {
        this.scrubbedResponseItemCount_ = 0;
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public String getTargetResource() {
        return this.targetResource_;
    }

    @Override // com.google.rpc.context.AuditContextOrBuilder
    public ByteString getTargetResourceBytes() {
        return ByteString.copyFromUtf8(this.targetResource_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetResource(String str) {
        Objects.requireNonNull(str);
        this.targetResource_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetResource() {
        this.targetResource_ = getDefaultInstance().getTargetResource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetResourceBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.targetResource_ = byteString.toStringUtf8();
    }

    public static AuditContext parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static AuditContext parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static AuditContext parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static AuditContext parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static AuditContext parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static AuditContext parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static AuditContext parseFrom(InputStream inputStream) throws IOException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuditContext parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuditContext parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AuditContext) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static AuditContext parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuditContext) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static AuditContext parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static AuditContext parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AuditContext) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(AuditContext auditContext) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(auditContext);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<AuditContext, Builder> implements AuditContextOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(AuditContext.DEFAULT_INSTANCE);
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public ByteString getAuditLog() {
            return ((AuditContext) this.instance).getAuditLog();
        }

        public Builder setAuditLog(ByteString byteString) {
            copyOnWrite();
            ((AuditContext) this.instance).setAuditLog(byteString);
            return this;
        }

        public Builder clearAuditLog() {
            copyOnWrite();
            ((AuditContext) this.instance).clearAuditLog();
            return this;
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public boolean hasScrubbedRequest() {
            return ((AuditContext) this.instance).hasScrubbedRequest();
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public Struct getScrubbedRequest() {
            return ((AuditContext) this.instance).getScrubbedRequest();
        }

        public Builder setScrubbedRequest(Struct struct) {
            copyOnWrite();
            ((AuditContext) this.instance).setScrubbedRequest(struct);
            return this;
        }

        public Builder setScrubbedRequest(Struct.Builder builder) {
            copyOnWrite();
            ((AuditContext) this.instance).setScrubbedRequest(builder.build());
            return this;
        }

        public Builder mergeScrubbedRequest(Struct struct) {
            copyOnWrite();
            ((AuditContext) this.instance).mergeScrubbedRequest(struct);
            return this;
        }

        public Builder clearScrubbedRequest() {
            copyOnWrite();
            ((AuditContext) this.instance).clearScrubbedRequest();
            return this;
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public boolean hasScrubbedResponse() {
            return ((AuditContext) this.instance).hasScrubbedResponse();
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public Struct getScrubbedResponse() {
            return ((AuditContext) this.instance).getScrubbedResponse();
        }

        public Builder setScrubbedResponse(Struct struct) {
            copyOnWrite();
            ((AuditContext) this.instance).setScrubbedResponse(struct);
            return this;
        }

        public Builder setScrubbedResponse(Struct.Builder builder) {
            copyOnWrite();
            ((AuditContext) this.instance).setScrubbedResponse(builder.build());
            return this;
        }

        public Builder mergeScrubbedResponse(Struct struct) {
            copyOnWrite();
            ((AuditContext) this.instance).mergeScrubbedResponse(struct);
            return this;
        }

        public Builder clearScrubbedResponse() {
            copyOnWrite();
            ((AuditContext) this.instance).clearScrubbedResponse();
            return this;
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public int getScrubbedResponseItemCount() {
            return ((AuditContext) this.instance).getScrubbedResponseItemCount();
        }

        public Builder setScrubbedResponseItemCount(int i) {
            copyOnWrite();
            ((AuditContext) this.instance).setScrubbedResponseItemCount(i);
            return this;
        }

        public Builder clearScrubbedResponseItemCount() {
            copyOnWrite();
            ((AuditContext) this.instance).clearScrubbedResponseItemCount();
            return this;
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public String getTargetResource() {
            return ((AuditContext) this.instance).getTargetResource();
        }

        @Override // com.google.rpc.context.AuditContextOrBuilder
        public ByteString getTargetResourceBytes() {
            return ((AuditContext) this.instance).getTargetResourceBytes();
        }

        public Builder setTargetResource(String str) {
            copyOnWrite();
            ((AuditContext) this.instance).setTargetResource(str);
            return this;
        }

        public Builder clearTargetResource() {
            copyOnWrite();
            ((AuditContext) this.instance).clearTargetResource();
            return this;
        }

        public Builder setTargetResourceBytes(ByteString byteString) {
            copyOnWrite();
            ((AuditContext) this.instance).setTargetResourceBytes(byteString);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.rpc.context.AuditContext$1, reason: invalid class name */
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
                return new AuditContext();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\n\u0002ဉ\u0000\u0003ဉ\u0001\u0004\u0004\u0005Ȉ", new Object[]{"bitField0_", "auditLog_", "scrubbedRequest_", "scrubbedResponse_", "scrubbedResponseItemCount_", "targetResource_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<AuditContext> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (AuditContext.class) {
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
        AuditContext auditContext = new AuditContext();
        DEFAULT_INSTANCE = auditContext;
        GeneratedMessageLite.registerDefaultInstance(AuditContext.class, auditContext);
    }

    public static AuditContext getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<AuditContext> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
