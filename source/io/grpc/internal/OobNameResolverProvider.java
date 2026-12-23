package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.EquivalentAddressGroup;
import io.grpc.NameResolver;
import io.grpc.NameResolverProvider;
import io.grpc.StatusOr;
import io.grpc.SynchronizationContext;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class OobNameResolverProvider extends NameResolverProvider {
    private final String authority;
    private List<EquivalentAddressGroup> lastEags;
    private final SynchronizationContext parentSyncContext;
    private final Collection<OobNameResolver> resolvers = new LinkedList();

    @Override // io.grpc.NameResolverProvider
    protected boolean isAvailable() {
        return true;
    }

    @Override // io.grpc.NameResolverProvider
    protected int priority() {
        return 5;
    }

    public OobNameResolverProvider(String str, List<EquivalentAddressGroup> list, SynchronizationContext synchronizationContext) {
        this.authority = (String) Objects.requireNonNull(str, "authority");
        this.lastEags = (List) Objects.requireNonNull(list, "eags");
        this.parentSyncContext = (SynchronizationContext) Objects.requireNonNull(synchronizationContext, "syncContext");
    }

    @Override // io.grpc.NameResolver.Factory
    public String getDefaultScheme() {
        return "oob";
    }

    public void updateAddresses(final List<EquivalentAddressGroup> list) {
        Objects.requireNonNull(list, "eags");
        this.parentSyncContext.execute(new Runnable() { // from class: io.grpc.internal.OobNameResolverProvider$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m9213x6ef09138(list);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateAddresses$0$io-grpc-internal-OobNameResolverProvider, reason: not valid java name */
    /* synthetic */ void m9213x6ef09138(List list) {
        this.lastEags = list;
        Iterator<OobNameResolver> it = this.resolvers.iterator();
        while (it.hasNext()) {
            it.next().updateAddresses(list);
        }
    }

    @Override // io.grpc.NameResolver.Factory
    public NameResolver newNameResolver(URI uri, NameResolver.Args args) {
        return new OobNameResolver(args.getSynchronizationContext());
    }

    final class OobNameResolver extends NameResolver {
        private NameResolver.Listener2 listener;
        private final SynchronizationContext syncContext;

        public OobNameResolver(SynchronizationContext synchronizationContext) {
            this.syncContext = (SynchronizationContext) Objects.requireNonNull(synchronizationContext, "syncContext");
        }

        @Override // io.grpc.NameResolver
        public String getServiceAuthority() {
            return OobNameResolverProvider.this.authority;
        }

        @Override // io.grpc.NameResolver
        public void start(NameResolver.Listener2 listener2) {
            this.listener = (NameResolver.Listener2) Objects.requireNonNull(listener2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            OobNameResolverProvider.this.parentSyncContext.execute(new Runnable() { // from class: io.grpc.internal.OobNameResolverProvider$OobNameResolver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m9215x732ecade();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$start$0$io-grpc-internal-OobNameResolverProvider$OobNameResolver, reason: not valid java name */
        /* synthetic */ void m9215x732ecade() {
            OobNameResolverProvider.this.resolvers.add(this);
            updateAddresses(OobNameResolverProvider.this.lastEags);
        }

        void updateAddresses(List<EquivalentAddressGroup> list) {
            OobNameResolverProvider.this.parentSyncContext.throwIfNotInThisSynchronizationContext();
            this.syncContext.execute(new Runnable() { // from class: io.grpc.internal.OobNameResolverProvider$OobNameResolver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m9216xdcdf52e6();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$updateAddresses$1$io-grpc-internal-OobNameResolverProvider$OobNameResolver, reason: not valid java name */
        /* synthetic */ void m9216xdcdf52e6() {
            NameResolver.Listener2 listener2 = this.listener;
            if (listener2 == null) {
                return;
            }
            listener2.onResult2(NameResolver.ResolutionResult.newBuilder().setAddressesOrError(StatusOr.fromValue(OobNameResolverProvider.this.lastEags)).build());
        }

        @Override // io.grpc.NameResolver
        public void shutdown() {
            this.listener = null;
            OobNameResolverProvider.this.parentSyncContext.execute(new Runnable() { // from class: io.grpc.internal.OobNameResolverProvider$OobNameResolver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m9214x74ba0f0e();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$shutdown$2$io-grpc-internal-OobNameResolverProvider$OobNameResolver, reason: not valid java name */
        /* synthetic */ void m9214x74ba0f0e() {
            OobNameResolverProvider.this.resolvers.remove(this);
        }
    }
}
