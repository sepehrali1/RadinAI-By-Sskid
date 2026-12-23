package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.NameResolver;
import io.grpc.Uri;
import java.net.URI;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
interface UriWrapper {
    @Nullable
    String getAuthority();

    String getScheme();

    NameResolver newNameResolver(NameResolver.Factory factory, NameResolver.Args args);

    static UriWrapper wrap(URI uri) {
        return new JavaNetUriWrapper(uri);
    }

    static UriWrapper wrap(Uri uri) {
        return new IoGrpcUriWrapper(uri);
    }

    public static final class JavaNetUriWrapper implements UriWrapper {
        private final URI uri;

        private JavaNetUriWrapper(URI uri) {
            this.uri = (URI) Preconditions.checkNotNull(uri);
        }

        @Override // io.grpc.internal.UriWrapper
        public NameResolver newNameResolver(NameResolver.Factory factory, NameResolver.Args args) {
            return factory.newNameResolver(this.uri, args);
        }

        @Override // io.grpc.internal.UriWrapper
        public String getScheme() {
            return this.uri.getScheme();
        }

        @Override // io.grpc.internal.UriWrapper
        public String getAuthority() {
            return this.uri.getAuthority();
        }

        public String toString() {
            return this.uri.toString();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof JavaNetUriWrapper) {
                return this.uri.equals(((JavaNetUriWrapper) obj).uri);
            }
            return false;
        }

        public int hashCode() {
            return this.uri.hashCode();
        }
    }

    public static final class IoGrpcUriWrapper implements UriWrapper {
        private final Uri uri;

        private IoGrpcUriWrapper(Uri uri) {
            this.uri = (Uri) Preconditions.checkNotNull(uri);
        }

        @Override // io.grpc.internal.UriWrapper
        public NameResolver newNameResolver(NameResolver.Factory factory, NameResolver.Args args) {
            return factory.newNameResolver(this.uri, args);
        }

        @Override // io.grpc.internal.UriWrapper
        public String getScheme() {
            return this.uri.getScheme();
        }

        @Override // io.grpc.internal.UriWrapper
        public String getAuthority() {
            return this.uri.getAuthority();
        }

        public String toString() {
            return this.uri.toString();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof IoGrpcUriWrapper) {
                return this.uri.equals(((IoGrpcUriWrapper) obj).uri);
            }
            return false;
        }

        public int hashCode() {
            return this.uri.hashCode();
        }
    }
}
