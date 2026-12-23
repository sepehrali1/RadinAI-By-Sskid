package io.grpc.internal;

import io.grpc.NameResolver;
import io.grpc.Status;
import io.grpc.SynchronizationContext;

/* JADX INFO: loaded from: classes6.dex */
public final class RetryingNameResolver extends ForwardingNameResolver {
    private final NameResolver retriedNameResolver;
    private final RetryScheduler retryScheduler;
    private final SynchronizationContext syncContext;

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    public /* bridge */ /* synthetic */ String getServiceAuthority() {
        return super.getServiceAuthority();
    }

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    public /* bridge */ /* synthetic */ void refresh() {
        super.refresh();
    }

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    @Deprecated
    public /* bridge */ /* synthetic */ void start(NameResolver.Listener listener) {
        super.start(listener);
    }

    @Override // io.grpc.internal.ForwardingNameResolver
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public static NameResolver wrap(NameResolver nameResolver, NameResolver.Args args) {
        return new RetryingNameResolver(nameResolver, new BackoffPolicyRetryScheduler(new ExponentialBackoffPolicy.Provider(), args.getScheduledExecutorService(), args.getSynchronizationContext()), args.getSynchronizationContext());
    }

    RetryingNameResolver(NameResolver nameResolver, RetryScheduler retryScheduler, SynchronizationContext synchronizationContext) {
        super(nameResolver);
        this.retriedNameResolver = nameResolver;
        this.retryScheduler = retryScheduler;
        this.syncContext = synchronizationContext;
    }

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    public void start(NameResolver.Listener2 listener2) {
        super.start((NameResolver.Listener2) new RetryingListener(listener2));
    }

    @Override // io.grpc.internal.ForwardingNameResolver, io.grpc.NameResolver
    public void shutdown() {
        super.shutdown();
        this.retryScheduler.reset();
    }

    NameResolver getRetriedNameResolver() {
        return this.retriedNameResolver;
    }

    class DelayedNameResolverRefresh implements Runnable {
        DelayedNameResolverRefresh() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RetryingNameResolver.this.refresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class RetryingListener extends NameResolver.Listener2 {
        private NameResolver.Listener2 delegateListener;

        RetryingListener(NameResolver.Listener2 listener2) {
            this.delegateListener = listener2;
        }

        @Override // io.grpc.NameResolver.Listener2
        public void onResult(final NameResolver.ResolutionResult resolutionResult) {
            RetryingNameResolver.this.syncContext.execute(new Runnable() { // from class: io.grpc.internal.RetryingNameResolver$RetryingListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m9219xb2fc42fe(resolutionResult);
                }
            });
        }

        @Override // io.grpc.NameResolver.Listener2
        /* JADX INFO: renamed from: onResult2, reason: merged with bridge method [inline-methods] */
        public Status m9219xb2fc42fe(NameResolver.ResolutionResult resolutionResult) {
            Status statusM9219xb2fc42fe = this.delegateListener.m9219xb2fc42fe(resolutionResult);
            boolean zIsOk = statusM9219xb2fc42fe.isOk();
            RetryingNameResolver retryingNameResolver = RetryingNameResolver.this;
            if (zIsOk) {
                retryingNameResolver.retryScheduler.reset();
                return statusM9219xb2fc42fe;
            }
            retryingNameResolver.retryScheduler.schedule(RetryingNameResolver.this.new DelayedNameResolverRefresh());
            return statusM9219xb2fc42fe;
        }

        @Override // io.grpc.NameResolver.Listener2, io.grpc.NameResolver.Listener
        public void onError(Status status) {
            this.delegateListener.onError(status);
            RetryingNameResolver.this.syncContext.execute(new Runnable() { // from class: io.grpc.internal.RetryingNameResolver$RetryingListener$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m9218xfa3b1cca();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onError$1$io-grpc-internal-RetryingNameResolver$RetryingListener, reason: not valid java name */
        /* synthetic */ void m9218xfa3b1cca() {
            RetryingNameResolver.this.retryScheduler.schedule(RetryingNameResolver.this.new DelayedNameResolverRefresh());
        }
    }
}
