package io.grpc;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes6.dex */
public final class InternalServiceProviders {

    public interface PriorityAccessor<T> extends ServiceProviders.PriorityAccessor<T> {
    }

    public interface Supplier<T> {
        T get();
    }

    static /* synthetic */ Iterable lambda$loadAll$0(Iterable iterable) {
        return iterable;
    }

    private InternalServiceProviders() {
    }

    @Deprecated
    public static <T> List<T> loadAll(Class<T> cls, final Iterable<Class<?>> iterable, ClassLoader classLoader, PriorityAccessor<T> priorityAccessor) {
        return loadAll(cls, ServiceLoader.load(cls, classLoader).iterator(), (Supplier<Iterable<Class<?>>>) new Supplier() { // from class: io.grpc.InternalServiceProviders$$ExternalSyntheticLambda1
            @Override // io.grpc.InternalServiceProviders.Supplier
            public final Object get() {
                return InternalServiceProviders.lambda$loadAll$0(iterable);
            }
        }, priorityAccessor);
    }

    public static <T> List<T> loadAll(Class<T> cls, Iterator<T> it, final Supplier<Iterable<Class<?>>> supplier, PriorityAccessor<T> priorityAccessor) {
        Objects.requireNonNull(supplier);
        return ServiceProviders.loadAll(cls, it, new com.google.common.base.Supplier() { // from class: io.grpc.InternalServiceProviders$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return (Iterable) supplier.get();
            }
        }, priorityAccessor);
    }

    public static <T> Iterable<T> getCandidatesViaServiceLoader(Class<T> cls, ClassLoader classLoader) {
        return ServiceProviders.getCandidatesViaServiceLoader(cls, classLoader);
    }

    public static <T> Iterable<T> getCandidatesViaHardCoded(Class<T> cls, Iterable<Class<?>> iterable) {
        return ServiceProviders.getCandidatesViaHardCoded(cls, iterable);
    }

    public static boolean isAndroid(ClassLoader classLoader) {
        return ServiceProviders.isAndroid(classLoader);
    }
}
