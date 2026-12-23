package com.google.rpc;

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

/* JADX INFO: loaded from: classes6.dex */
public final class HttpResponse extends GeneratedMessageLite<HttpResponse, Builder> implements HttpResponseOrBuilder {
    public static final int BODY_FIELD_NUMBER = 4;
    private static final HttpResponse DEFAULT_INSTANCE;
    public static final int HEADERS_FIELD_NUMBER = 3;
    private static volatile Parser<HttpResponse> PARSER = null;
    public static final int REASON_FIELD_NUMBER = 2;
    public static final int STATUS_FIELD_NUMBER = 1;
    private int status_;
    private String reason_ = "";
    private Internal.ProtobufList<HttpHeader> headers_ = emptyProtobufList();
    private ByteString body_ = ByteString.EMPTY;

    private HttpResponse() {
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public int getStatus() {
        return this.status_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatus(int i) {
        this.status_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStatus() {
        this.status_ = 0;
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public String getReason() {
        return this.reason_;
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public ByteString getReasonBytes() {
        return ByteString.copyFromUtf8(this.reason_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReason(String str) {
        Objects.requireNonNull(str);
        this.reason_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReason() {
        this.reason_ = getDefaultInstance().getReason();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReasonBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.reason_ = byteString.toStringUtf8();
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public List<HttpHeader> getHeadersList() {
        return this.headers_;
    }

    public List<? extends HttpHeaderOrBuilder> getHeadersOrBuilderList() {
        return this.headers_;
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public int getHeadersCount() {
        return this.headers_.size();
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public HttpHeader getHeaders(int i) {
        return this.headers_.get(i);
    }

    public HttpHeaderOrBuilder getHeadersOrBuilder(int i) {
        return this.headers_.get(i);
    }

    private void ensureHeadersIsMutable() {
        Internal.ProtobufList<HttpHeader> protobufList = this.headers_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.headers_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaders(int i, HttpHeader httpHeader) {
        Objects.requireNonNull(httpHeader);
        ensureHeadersIsMutable();
        this.headers_.set(i, httpHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHeaders(HttpHeader httpHeader) {
        Objects.requireNonNull(httpHeader);
        ensureHeadersIsMutable();
        this.headers_.add(httpHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addHeaders(int i, HttpHeader httpHeader) {
        Objects.requireNonNull(httpHeader);
        ensureHeadersIsMutable();
        this.headers_.add(i, httpHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllHeaders(Iterable<? extends HttpHeader> iterable) {
        ensureHeadersIsMutable();
        AbstractMessageLite.addAll(iterable, this.headers_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeaders() {
        this.headers_ = emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeHeaders(int i) {
        ensureHeadersIsMutable();
        this.headers_.remove(i);
    }

    @Override // com.google.rpc.HttpResponseOrBuilder
    public ByteString getBody() {
        return this.body_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBody(ByteString byteString) {
        Objects.requireNonNull(byteString);
        this.body_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    public static HttpResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static HttpResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static HttpResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static HttpResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(InputStream inputStream) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (HttpResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpResponse) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static HttpResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(HttpResponse httpResponse) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(httpResponse);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<HttpResponse, Builder> implements HttpResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(HttpResponse.DEFAULT_INSTANCE);
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public int getStatus() {
            return ((HttpResponse) this.instance).getStatus();
        }

        public Builder setStatus(int i) {
            copyOnWrite();
            ((HttpResponse) this.instance).setStatus(i);
            return this;
        }

        public Builder clearStatus() {
            copyOnWrite();
            ((HttpResponse) this.instance).clearStatus();
            return this;
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public String getReason() {
            return ((HttpResponse) this.instance).getReason();
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public ByteString getReasonBytes() {
            return ((HttpResponse) this.instance).getReasonBytes();
        }

        public Builder setReason(String str) {
            copyOnWrite();
            ((HttpResponse) this.instance).setReason(str);
            return this;
        }

        public Builder clearReason() {
            copyOnWrite();
            ((HttpResponse) this.instance).clearReason();
            return this;
        }

        public Builder setReasonBytes(ByteString byteString) {
            copyOnWrite();
            ((HttpResponse) this.instance).setReasonBytes(byteString);
            return this;
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public List<HttpHeader> getHeadersList() {
            return Collections.unmodifiableList(((HttpResponse) this.instance).getHeadersList());
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public int getHeadersCount() {
            return ((HttpResponse) this.instance).getHeadersCount();
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public HttpHeader getHeaders(int i) {
            return ((HttpResponse) this.instance).getHeaders(i);
        }

        public Builder setHeaders(int i, HttpHeader httpHeader) {
            copyOnWrite();
            ((HttpResponse) this.instance).setHeaders(i, httpHeader);
            return this;
        }

        public Builder setHeaders(int i, HttpHeader.Builder builder) {
            copyOnWrite();
            ((HttpResponse) this.instance).setHeaders(i, builder.build());
            return this;
        }

        public Builder addHeaders(HttpHeader httpHeader) {
            copyOnWrite();
            ((HttpResponse) this.instance).addHeaders(httpHeader);
            return this;
        }

        public Builder addHeaders(int i, HttpHeader httpHeader) {
            copyOnWrite();
            ((HttpResponse) this.instance).addHeaders(i, httpHeader);
            return this;
        }

        public Builder addHeaders(HttpHeader.Builder builder) {
            copyOnWrite();
            ((HttpResponse) this.instance).addHeaders(builder.build());
            return this;
        }

        public Builder addHeaders(int i, HttpHeader.Builder builder) {
            copyOnWrite();
            ((HttpResponse) this.instance).addHeaders(i, builder.build());
            return this;
        }

        public Builder addAllHeaders(Iterable<? extends HttpHeader> iterable) {
            copyOnWrite();
            ((HttpResponse) this.instance).addAllHeaders(iterable);
            return this;
        }

        public Builder clearHeaders() {
            copyOnWrite();
            ((HttpResponse) this.instance).clearHeaders();
            return this;
        }

        public Builder removeHeaders(int i) {
            copyOnWrite();
            ((HttpResponse) this.instance).removeHeaders(i);
            return this;
        }

        @Override // com.google.rpc.HttpResponseOrBuilder
        public ByteString getBody() {
            return ((HttpResponse) this.instance).getBody();
        }

        public Builder setBody(ByteString byteString) {
            copyOnWrite();
            ((HttpResponse) this.instance).setBody(byteString);
            return this;
        }

        public Builder clearBody() {
            copyOnWrite();
            ((HttpResponse) this.instance).clearBody();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.rpc.HttpResponse$1, reason: invalid class name */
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
                return new HttpResponse();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b\u0004\n", new Object[]{"status_", "reason_", "headers_", HttpHeader.class, "body_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<HttpResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HttpResponse.class) {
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
        HttpResponse httpResponse = new HttpResponse();
        DEFAULT_INSTANCE = httpResponse;
        GeneratedMessageLite.registerDefaultInstance(HttpResponse.class, httpResponse);
    }

    public static HttpResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<HttpResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
