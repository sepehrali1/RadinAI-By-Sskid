package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.SecurityLevel;

/* JADX INFO: loaded from: classes6.dex */
public final class GrpcAttributes {
    public static final Attributes.Key<SecurityLevel> ATTR_SECURITY_LEVEL = Attributes.Key.create("io.grpc.internal.GrpcAttributes.securityLevel");
    public static final Attributes.Key<Attributes> ATTR_CLIENT_EAG_ATTRS = Attributes.Key.create("io.grpc.internal.GrpcAttributes.clientEagAttrs");
    public static final Attributes.Key<AuthorityVerifier> ATTR_AUTHORITY_VERIFIER = Attributes.Key.create("io.grpc.internal.GrpcAttributes.authorityVerifier");

    private GrpcAttributes() {
    }
}
