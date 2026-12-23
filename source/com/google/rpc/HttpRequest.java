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
public final class HttpRequest extends GeneratedMessageLite<HttpRequest, Builder> implements HttpRequestOrBuilder {
    public static final int BODY_FIELD_NUMBER = 4;
    private static final HttpRequest DEFAULT_INSTANCE;
    public static final int HEADERS_FIELD_NUMBER = 3;
    public static final int METHOD_FIELD_NUMBER = 1;
    private static volatile Parser<HttpRequest> PARSER = null;
    public static final int URI_FIELD_NUMBER = 2;
    private String method_ = "";
    private String uri_ = "";
    private Internal.ProtobufList<HttpHeader> headers_ = emptyProtobufList();
    private ByteString body_ = ByteString.EMPTY;

    private HttpRequest() {
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
    public String getMethod() {
        return this.method_;
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
    public ByteString getMethodBytes() {
        return ByteString.copyFromUtf8(this.method_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethod(String str) {
        Objects.requireNonNull(str);
        this.method_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethod() {
        this.method_ = getDefaultInstance().getMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethodBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.method_ = byteString.toStringUtf8();
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
    public String getUri() {
        return this.uri_;
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
    public ByteString getUriBytes() {
        return ByteString.copyFromUtf8(this.uri_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUri(String str) {
        Objects.requireNonNull(str);
        this.uri_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUri() {
        this.uri_ = getDefaultInstance().getUri();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUriBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.uri_ = byteString.toStringUtf8();
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
    public List<HttpHeader> getHeadersList() {
        return this.headers_;
    }

    public List<? extends HttpHeaderOrBuilder> getHeadersOrBuilderList() {
        return this.headers_;
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
    public int getHeadersCount() {
        return this.headers_.size();
    }

    @Override // com.google.rpc.HttpRequestOrBuilder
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

    @Override // com.google.rpc.HttpRequestOrBuilder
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

    public static HttpRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static HttpRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static HttpRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static HttpRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(InputStream inputStream) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (HttpRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static HttpRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static HttpRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static HttpRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (HttpRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(HttpRequest httpRequest) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(httpRequest);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<HttpRequest, Builder> implements HttpRequestOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(HttpRequest.DEFAULT_INSTANCE);
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public String getMethod() {
            return ((HttpRequest) this.instance).getMethod();
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public ByteString getMethodBytes() {
            return ((HttpRequest) this.instance).getMethodBytes();
        }

        public Builder setMethod(String str) {
            copyOnWrite();
            ((HttpRequest) this.instance).setMethod(str);
            return this;
        }

        public Builder clearMethod() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearMethod();
            return this;
        }

        public Builder setMethodBytes(ByteString byteString) {
            copyOnWrite();
            ((HttpRequest) this.instance).setMethodBytes(byteString);
            return this;
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public String getUri() {
            return ((HttpRequest) this.instance).getUri();
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public ByteString getUriBytes() {
            return ((HttpRequest) this.instance).getUriBytes();
        }

        public Builder setUri(String str) {
            copyOnWrite();
            ((HttpRequest) this.instance).setUri(str);
            return this;
        }

        public Builder clearUri() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearUri();
            return this;
        }

        public Builder setUriBytes(ByteString byteString) {
            copyOnWrite();
            ((HttpRequest) this.instance).setUriBytes(byteString);
            return this;
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public List<HttpHeader> getHeadersList() {
            return Collections.unmodifiableList(((HttpRequest) this.instance).getHeadersList());
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public int getHeadersCount() {
            return ((HttpRequest) this.instance).getHeadersCount();
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public HttpHeader getHeaders(int i) {
            return ((HttpRequest) this.instance).getHeaders(i);
        }

        public Builder setHeaders(int i, HttpHeader httpHeader) {
            copyOnWrite();
            ((HttpRequest) this.instance).setHeaders(i, httpHeader);
            return this;
        }

        public Builder setHeaders(int i, HttpHeader.Builder builder) {
            copyOnWrite();
            ((HttpRequest) this.instance).setHeaders(i, builder.build());
            return this;
        }

        public Builder addHeaders(HttpHeader httpHeader) {
            copyOnWrite();
            ((HttpRequest) this.instance).addHeaders(httpHeader);
            return this;
        }

        public Builder addHeaders(int i, HttpHeader httpHeader) {
            copyOnWrite();
            ((HttpRequest) this.instance).addHeaders(i, httpHeader);
            return this;
        }

        public Builder addHeaders(HttpHeader.Builder builder) {
            copyOnWrite();
            ((HttpRequest) this.instance).addHeaders(builder.build());
            return this;
        }

        public Builder addHeaders(int i, HttpHeader.Builder builder) {
            copyOnWrite();
            ((HttpRequest) this.instance).addHeaders(i, builder.build());
            return this;
        }

        public Builder addAllHeaders(Iterable<? extends HttpHeader> iterable) {
            copyOnWrite();
            ((HttpRequest) this.instance).addAllHeaders(iterable);
            return this;
        }

        public Builder clearHeaders() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearHeaders();
            return this;
        }

        public Builder removeHeaders(int i) {
            copyOnWrite();
            ((HttpRequest) this.instance).removeHeaders(i);
            return this;
        }

        @Override // com.google.rpc.HttpRequestOrBuilder
        public ByteString getBody() {
            return ((HttpRequest) this.instance).getBody();
        }

        public Builder setBody(ByteString byteString) {
            copyOnWrite();
            ((HttpRequest) this.instance).setBody(byteString);
            return this;
        }

        public Builder clearBody() {
            copyOnWrite();
            ((HttpRequest) this.instance).clearBody();
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.rpc.HttpRequest$1, reason: invalid class name */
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
                return new HttpRequest();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\n", new Object[]{"method_", "uri_", "headers_", HttpHeader.class, "body_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<HttpRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HttpRequest.class) {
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
        HttpRequest httpRequest = new HttpRequest();
        DEFAULT_INSTANCE = httpRequest;
        GeneratedMessageLite.registerDefaultInstance(HttpRequest.class, httpRequest);
    }

    public static HttpRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Parser<HttpRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }
}
