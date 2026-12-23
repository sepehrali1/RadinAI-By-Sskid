package io.grpc.internal;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.firebase.firestore.model.Values;
import io.grpc.Attributes;
import io.grpc.BinaryLog;
import io.grpc.CallCredentials;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ChannelConfigurator;
import io.grpc.ChannelCredentials;
import io.grpc.ClientCall;
import io.grpc.ClientInterceptor;
import io.grpc.ClientTransportFilter;
import io.grpc.CompressorRegistry;
import io.grpc.DecompressorRegistry;
import io.grpc.EquivalentAddressGroup;
import io.grpc.InternalChannelz;
import io.grpc.InternalConfiguratorRegistry;
import io.grpc.InternalFeatureFlags;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.MethodDescriptor;
import io.grpc.MetricSink;
import io.grpc.NameResolver;
import io.grpc.NameResolverProvider;
import io.grpc.NameResolverRegistry;
import io.grpc.ProxyDetector;
import io.grpc.StatusOr;
import io.grpc.Uri;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ManagedChannelImplBuilder extends ManagedChannelBuilder<ManagedChannelImplBuilder> {
    private static final long DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES = 1048576;
    private static final long DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES = 16777216;
    private static final String DIRECT_ADDRESS_SCHEME = "directaddress";
    private static final Method GET_CLIENT_INTERCEPTOR_METHOD;
    private boolean authorityCheckerDisabled;

    @Nullable
    String authorityOverride;

    @Nullable
    BinaryLog binlog;

    @Nullable
    final CallCredentials callCredentials;
    private final ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider;
    ChannelConfigurator channelConfigurator;

    @Nullable
    final ChannelCredentials channelCredentials;
    InternalChannelz channelz;
    private final ClientTransportFactoryBuilder clientTransportFactoryBuilder;
    CompressorRegistry compressorRegistry;
    DecompressorRegistry decompressorRegistry;
    String defaultLbPolicy;

    @Nullable
    Map<String, ?> defaultServiceConfig;

    @Nullable
    private final SocketAddress directServerAddress;
    ObjectPool<? extends Executor> executorPool;
    boolean fullStreamDecompression;
    long idleTimeoutMillis;
    private final List<ClientInterceptor> interceptors;
    boolean lookUpServiceConfig;
    int maxHedgedAttempts;
    int maxRetryAttempts;
    int maxTraceEvents;
    List<MetricSink> metricSinks;

    @Nullable
    IdentityHashMap<NameResolver.Args.Key<?>, Object> nameResolverCustomArgs;

    @Nullable
    NameResolverProvider nameResolverProvider;
    NameResolverRegistry nameResolverRegistry;
    ObjectPool<? extends Executor> offloadExecutorPool;
    long perRpcBufferLimit;

    @Nullable
    ProxyDetector proxyDetector;
    private boolean recordFinishedRpcs;
    private boolean recordRealTimeMetrics;
    private boolean recordRetryMetrics;
    private boolean recordStartedRpcs;
    long retryBufferSize;
    boolean retryEnabled;
    private boolean statsEnabled;
    final String target;
    private boolean tracingEnabled;
    final List<ClientTransportFilter> transportFilters;

    @Nullable
    String userAgent;
    private static final Logger log = Logger.getLogger(ManagedChannelImplBuilder.class.getName());
    static final long IDLE_MODE_MAX_TIMEOUT_DAYS = 30;
    static final long IDLE_MODE_DEFAULT_TIMEOUT_MILLIS = TimeUnit.MINUTES.toMillis(IDLE_MODE_MAX_TIMEOUT_DAYS);
    static final long IDLE_MODE_MIN_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(1);
    private static final ObjectPool<? extends Executor> DEFAULT_EXECUTOR_POOL = SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR);
    private static final DecompressorRegistry DEFAULT_DECOMPRESSOR_REGISTRY = DecompressorRegistry.getDefaultInstance();
    private static final CompressorRegistry DEFAULT_COMPRESSOR_REGISTRY = CompressorRegistry.getDefaultInstance();
    static final Pattern URI_PATTERN = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    public interface ChannelBuilderDefaultPortProvider {
        int getDefaultPort();
    }

    public interface ClientTransportFactoryBuilder {
        ClientTransportFactory buildClientTransportFactory();
    }

    static /* synthetic */ void lambda$new$0(ManagedChannelBuilder managedChannelBuilder) {
    }

    @Override // io.grpc.ManagedChannelBuilder
    public /* bridge */ /* synthetic */ ManagedChannelBuilder defaultServiceConfig(@Nullable Map map) {
        return defaultServiceConfig((Map<String, ?>) map);
    }

    @Override // io.grpc.ManagedChannelBuilder
    public /* bridge */ /* synthetic */ ManagedChannelBuilder intercept(List list) {
        return intercept((List<ClientInterceptor>) list);
    }

    @Override // io.grpc.ManagedChannelBuilder
    public /* bridge */ /* synthetic */ ManagedChannelBuilder setNameResolverArg(NameResolver.Args.Key key, Object obj) {
        return setNameResolverArg((NameResolver.Args.Key<Object>) key, obj);
    }

    static {
        Method declaredMethod;
        try {
            declaredMethod = Class.forName("io.grpc.census.InternalCensusStatsAccessor").getDeclaredMethod("getClientInterceptor", Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        } catch (ClassNotFoundException e) {
            log.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            declaredMethod = null;
        } catch (NoSuchMethodException e2) {
            log.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
        }
        GET_CLIENT_INTERCEPTOR_METHOD = declaredMethod;
    }

    public static ManagedChannelBuilder<?> forAddress(String str, int i) {
        throw new UnsupportedOperationException("ClientTransportFactoryBuilder is required, use a constructor");
    }

    public static ManagedChannelBuilder<?> forTarget(String str) {
        throw new UnsupportedOperationException("ClientTransportFactoryBuilder is required, use a constructor");
    }

    public static class UnsupportedClientTransportFactoryBuilder implements ClientTransportFactoryBuilder {
        @Override // io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder
        public ClientTransportFactory buildClientTransportFactory() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class FixedPortProvider implements ChannelBuilderDefaultPortProvider {
        private final int port;

        public FixedPortProvider(int i) {
            this.port = i;
        }

        @Override // io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider
        public int getDefaultPort() {
            return this.port;
        }
    }

    private static final class ManagedChannelDefaultPortProvider implements ChannelBuilderDefaultPortProvider {
        @Override // io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider
        public int getDefaultPort() {
            return GrpcUtil.DEFAULT_PORT_SSL;
        }

        private ManagedChannelDefaultPortProvider() {
        }
    }

    public ManagedChannelImplBuilder(String str, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
        this(str, null, null, clientTransportFactoryBuilder, channelBuilderDefaultPortProvider);
    }

    public ManagedChannelImplBuilder(String str, @Nullable ChannelCredentials channelCredentials, @Nullable CallCredentials callCredentials, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
        this(str, channelCredentials, callCredentials, clientTransportFactoryBuilder, channelBuilderDefaultPortProvider, null, null);
    }

    public ManagedChannelImplBuilder(String str, @Nullable ChannelCredentials channelCredentials, @Nullable CallCredentials callCredentials, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider, @Nullable NameResolverRegistry nameResolverRegistry, @Nullable NameResolverProvider nameResolverProvider) {
        this.channelConfigurator = new ChannelConfigurator() { // from class: io.grpc.internal.ManagedChannelImplBuilder$$ExternalSyntheticLambda0
            @Override // io.grpc.ChannelConfigurator
            public final void configureChannelBuilder(ManagedChannelBuilder managedChannelBuilder) {
                ManagedChannelImplBuilder.lambda$new$0(managedChannelBuilder);
            }
        };
        ObjectPool<? extends Executor> objectPool = DEFAULT_EXECUTOR_POOL;
        this.executorPool = objectPool;
        this.offloadExecutorPool = objectPool;
        this.interceptors = new ArrayList();
        this.nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
        this.transportFilters = new ArrayList();
        this.defaultLbPolicy = GrpcUtil.DEFAULT_LB_POLICY;
        this.decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
        this.compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
        this.idleTimeoutMillis = IDLE_MODE_DEFAULT_TIMEOUT_MILLIS;
        this.maxRetryAttempts = 5;
        this.maxHedgedAttempts = 5;
        this.retryBufferSize = DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES;
        this.perRpcBufferLimit = DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES;
        this.retryEnabled = true;
        this.channelz = InternalChannelz.instance();
        this.lookUpServiceConfig = true;
        this.statsEnabled = true;
        this.recordStartedRpcs = true;
        this.recordFinishedRpcs = true;
        this.recordRealTimeMetrics = false;
        this.recordRetryMetrics = true;
        this.tracingEnabled = true;
        this.metricSinks = new ArrayList();
        this.target = (String) Preconditions.checkNotNull(str, "target");
        this.channelCredentials = channelCredentials;
        this.callCredentials = callCredentials;
        this.clientTransportFactoryBuilder = (ClientTransportFactoryBuilder) Preconditions.checkNotNull(clientTransportFactoryBuilder, "clientTransportFactoryBuilder");
        this.directServerAddress = null;
        this.channelBuilderDefaultPortProvider = channelBuilderDefaultPortProvider == null ? new ManagedChannelDefaultPortProvider() : channelBuilderDefaultPortProvider;
        this.nameResolverRegistry = nameResolverRegistry == null ? NameResolverRegistry.getDefaultRegistry() : nameResolverRegistry;
        this.nameResolverProvider = nameResolverProvider;
        InternalConfiguratorRegistry.configureChannelBuilder(this);
    }

    static String makeTargetStringForDirectAddress(SocketAddress socketAddress) {
        try {
            return new URI(DIRECT_ADDRESS_SCHEME, "", DomExceptionUtils.SEPARATOR + socketAddress, null).toString();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public ManagedChannelImplBuilder(SocketAddress socketAddress, String str, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
        this(socketAddress, str, null, null, clientTransportFactoryBuilder, channelBuilderDefaultPortProvider);
    }

    public ManagedChannelImplBuilder(SocketAddress socketAddress, String str, @Nullable ChannelCredentials channelCredentials, @Nullable CallCredentials callCredentials, ClientTransportFactoryBuilder clientTransportFactoryBuilder, @Nullable ChannelBuilderDefaultPortProvider channelBuilderDefaultPortProvider) {
        this.channelConfigurator = new ChannelConfigurator() { // from class: io.grpc.internal.ManagedChannelImplBuilder$$ExternalSyntheticLambda0
            @Override // io.grpc.ChannelConfigurator
            public final void configureChannelBuilder(ManagedChannelBuilder managedChannelBuilder) {
                ManagedChannelImplBuilder.lambda$new$0(managedChannelBuilder);
            }
        };
        ObjectPool<? extends Executor> objectPool = DEFAULT_EXECUTOR_POOL;
        this.executorPool = objectPool;
        this.offloadExecutorPool = objectPool;
        this.interceptors = new ArrayList();
        this.nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
        this.transportFilters = new ArrayList();
        this.defaultLbPolicy = GrpcUtil.DEFAULT_LB_POLICY;
        this.decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
        this.compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
        this.idleTimeoutMillis = IDLE_MODE_DEFAULT_TIMEOUT_MILLIS;
        this.maxRetryAttempts = 5;
        this.maxHedgedAttempts = 5;
        this.retryBufferSize = DEFAULT_RETRY_BUFFER_SIZE_IN_BYTES;
        this.perRpcBufferLimit = DEFAULT_PER_RPC_BUFFER_LIMIT_IN_BYTES;
        this.retryEnabled = true;
        this.channelz = InternalChannelz.instance();
        this.lookUpServiceConfig = true;
        this.statsEnabled = true;
        this.recordStartedRpcs = true;
        this.recordFinishedRpcs = true;
        this.recordRealTimeMetrics = false;
        this.recordRetryMetrics = true;
        this.tracingEnabled = true;
        this.metricSinks = new ArrayList();
        this.target = makeTargetStringForDirectAddress(socketAddress);
        this.channelCredentials = channelCredentials;
        this.callCredentials = callCredentials;
        this.clientTransportFactoryBuilder = (ClientTransportFactoryBuilder) Preconditions.checkNotNull(clientTransportFactoryBuilder, "clientTransportFactoryBuilder");
        this.directServerAddress = socketAddress;
        NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
        nameResolverRegistry.register(new DirectAddressNameResolverProvider(socketAddress, str));
        this.nameResolverRegistry = nameResolverRegistry;
        if (channelBuilderDefaultPortProvider != null) {
            this.channelBuilderDefaultPortProvider = channelBuilderDefaultPortProvider;
        } else {
            this.channelBuilderDefaultPortProvider = new ManagedChannelDefaultPortProvider();
        }
        InternalConfiguratorRegistry.configureChannelBuilder(this);
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder directExecutor() {
        return executor(MoreExecutors.directExecutor());
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder executor(Executor executor) {
        if (executor != null) {
            this.executorPool = new FixedObjectPool(executor);
            return this;
        }
        this.executorPool = DEFAULT_EXECUTOR_POOL;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder offloadExecutor(Executor executor) {
        if (executor != null) {
            this.offloadExecutorPool = new FixedObjectPool(executor);
            return this;
        }
        this.offloadExecutorPool = DEFAULT_EXECUTOR_POOL;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder intercept(List<ClientInterceptor> list) {
        this.interceptors.addAll(list);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder intercept(ClientInterceptor... clientInterceptorArr) {
        return intercept(Arrays.asList(clientInterceptorArr));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder interceptWithTarget(ManagedChannelBuilder.InterceptorFactory interceptorFactory) {
        this.interceptors.add(new InterceptorFactoryWrapper(interceptorFactory));
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder addTransportFilter(ClientTransportFilter clientTransportFilter) {
        this.transportFilters.add((ClientTransportFilter) Preconditions.checkNotNull(clientTransportFilter, "transport filter"));
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    @Deprecated
    public ManagedChannelImplBuilder nameResolverFactory(NameResolver.Factory factory) {
        SocketAddress socketAddress = this.directServerAddress;
        Preconditions.checkState(socketAddress == null, "directServerAddress is set (%s), which forbids the use of NameResolverFactory", socketAddress);
        if (factory != null) {
            NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
            if (factory instanceof NameResolverProvider) {
                nameResolverRegistry.register((NameResolverProvider) factory);
            } else {
                nameResolverRegistry.register(new NameResolverFactoryToProviderFacade(factory));
            }
            this.nameResolverRegistry = nameResolverRegistry;
            return this;
        }
        this.nameResolverRegistry = NameResolverRegistry.getDefaultRegistry();
        return this;
    }

    ManagedChannelImplBuilder nameResolverRegistry(NameResolverRegistry nameResolverRegistry) {
        this.nameResolverRegistry = nameResolverRegistry;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder defaultLoadBalancingPolicy(String str) {
        SocketAddress socketAddress = this.directServerAddress;
        Preconditions.checkState(socketAddress == null, "directServerAddress is set (%s), which forbids the use of load-balancing policy", socketAddress);
        Preconditions.checkArgument(str != null, "policy cannot be null");
        this.defaultLbPolicy = str;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder decompressorRegistry(DecompressorRegistry decompressorRegistry) {
        if (decompressorRegistry != null) {
            this.decompressorRegistry = decompressorRegistry;
            return this;
        }
        this.decompressorRegistry = DEFAULT_DECOMPRESSOR_REGISTRY;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder compressorRegistry(CompressorRegistry compressorRegistry) {
        if (compressorRegistry != null) {
            this.compressorRegistry = compressorRegistry;
            return this;
        }
        this.compressorRegistry = DEFAULT_COMPRESSOR_REGISTRY;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder userAgent(@Nullable String str) {
        this.userAgent = str;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder overrideAuthority(String str) {
        this.authorityOverride = checkAuthority(str);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder idleTimeout(long j, TimeUnit timeUnit) {
        Preconditions.checkArgument(j > 0, "idle timeout is %s, but must be positive", j);
        if (timeUnit.toDays(j) >= IDLE_MODE_MAX_TIMEOUT_DAYS) {
            this.idleTimeoutMillis = -1L;
            return this;
        }
        this.idleTimeoutMillis = Math.max(timeUnit.toMillis(j), IDLE_MODE_MIN_TIMEOUT_MILLIS);
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder maxRetryAttempts(int i) {
        this.maxRetryAttempts = i;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder maxHedgedAttempts(int i) {
        this.maxHedgedAttempts = i;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder retryBufferSize(long j) {
        Preconditions.checkArgument(j > 0, "retry buffer size must be positive");
        this.retryBufferSize = j;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder perRpcBufferLimit(long j) {
        Preconditions.checkArgument(j > 0, "per RPC buffer limit must be positive");
        this.perRpcBufferLimit = j;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder disableRetry() {
        this.retryEnabled = false;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder enableRetry() {
        this.retryEnabled = true;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder setBinaryLog(BinaryLog binaryLog) {
        this.binlog = binaryLog;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder maxTraceEvents(int i) {
        Preconditions.checkArgument(i >= 0, "maxTraceEvents must be non-negative");
        this.maxTraceEvents = i;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder proxyDetector(@Nullable ProxyDetector proxyDetector) {
        this.proxyDetector = proxyDetector;
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder defaultServiceConfig(@Nullable Map<String, ?> map) {
        this.defaultServiceConfig = checkMapEntryTypes(map);
        return this;
    }

    @Nullable
    private static Map<String, ?> checkMapEntryTypes(@Nullable Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Preconditions.checkArgument(entry.getKey() instanceof String, "The key of the entry '%s' is not of String type", entry);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                linkedHashMap.put(str, null);
            } else if (value instanceof Map) {
                linkedHashMap.put(str, checkMapEntryTypes((Map) value));
            } else if (value instanceof List) {
                linkedHashMap.put(str, checkListEntryTypes((List) value));
            } else if (value instanceof String) {
                linkedHashMap.put(str, value);
            } else if (value instanceof Number) {
                linkedHashMap.put(str, Double.valueOf(((Number) value).doubleValue()));
            } else if (value instanceof Boolean) {
                linkedHashMap.put(str, value);
            } else {
                throw new IllegalArgumentException("The value of the map entry '" + entry + "' is of type '" + value.getClass() + "', which is not supported");
            }
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    private static List<?> checkListEntryTypes(List<?> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            if (obj == null) {
                arrayList.add(null);
            } else if (obj instanceof Map) {
                arrayList.add(checkMapEntryTypes((Map) obj));
            } else if (obj instanceof List) {
                arrayList.add(checkListEntryTypes((List) obj));
            } else if (obj instanceof String) {
                arrayList.add(obj);
            } else if (obj instanceof Number) {
                arrayList.add(Double.valueOf(((Number) obj).doubleValue()));
            } else if (obj instanceof Boolean) {
                arrayList.add(obj);
            } else {
                throw new IllegalArgumentException("The entry '" + obj + "' is of type '" + obj.getClass() + "', which is not supported");
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // io.grpc.ManagedChannelBuilder
    public <X> ManagedChannelImplBuilder setNameResolverArg(NameResolver.Args.Key<X> key, X x) {
        if (this.nameResolverCustomArgs == null) {
            this.nameResolverCustomArgs = new IdentityHashMap<>();
        }
        this.nameResolverCustomArgs.put((NameResolver.Args.Key) Preconditions.checkNotNull(key, "key"), Preconditions.checkNotNull(x, Values.VECTOR_MAP_VECTORS_KEY));
        return this;
    }

    void copyAllNameResolverCustomArgsTo(NameResolver.Args.Builder builder) {
        IdentityHashMap<NameResolver.Args.Key<?>, Object> identityHashMap = this.nameResolverCustomArgs;
        if (identityHashMap != null) {
            for (Map.Entry<NameResolver.Args.Key<?>, Object> entry : identityHashMap.entrySet()) {
                builder.setArg(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder disableServiceConfigLookUp() {
        this.lookUpServiceConfig = false;
        return this;
    }

    public void setStatsEnabled(boolean z) {
        this.statsEnabled = z;
    }

    public void setStatsRecordStartedRpcs(boolean z) {
        this.recordStartedRpcs = z;
    }

    public void setStatsRecordFinishedRpcs(boolean z) {
        this.recordFinishedRpcs = z;
    }

    public void setStatsRecordRealTimeMetrics(boolean z) {
        this.recordRealTimeMetrics = z;
    }

    public void setStatsRecordRetryMetrics(boolean z) {
        this.recordRetryMetrics = z;
    }

    public void setTracingEnabled(boolean z) {
        this.tracingEnabled = z;
    }

    String checkAuthority(String str) {
        return this.authorityCheckerDisabled ? str : GrpcUtil.checkAuthority(str);
    }

    public ManagedChannelImplBuilder disableCheckAuthority() {
        this.authorityCheckerDisabled = true;
        return this;
    }

    public ManagedChannelImplBuilder enableCheckAuthority() {
        this.authorityCheckerDisabled = false;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder addMetricSink(MetricSink metricSink) {
        this.metricSinks.add((MetricSink) Preconditions.checkNotNull(metricSink, "metric sink"));
        return this;
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannelImplBuilder childChannelConfigurator(final ChannelConfigurator channelConfigurator) {
        Preconditions.checkNotNull(channelConfigurator, "childChannelConfigurator");
        final ChannelConfigurator channelConfigurator2 = this.channelConfigurator;
        this.channelConfigurator = new ChannelConfigurator() { // from class: io.grpc.internal.ManagedChannelImplBuilder$$ExternalSyntheticLambda1
            @Override // io.grpc.ChannelConfigurator
            public final void configureChannelBuilder(ManagedChannelBuilder managedChannelBuilder) {
                ManagedChannelImplBuilder.lambda$childChannelConfigurator$1(channelConfigurator2, channelConfigurator, managedChannelBuilder);
            }
        };
        return this;
    }

    static /* synthetic */ void lambda$childChannelConfigurator$1(ChannelConfigurator channelConfigurator, ChannelConfigurator channelConfigurator2, ManagedChannelBuilder managedChannelBuilder) {
        channelConfigurator.configureChannelBuilder(managedChannelBuilder);
        channelConfigurator2.configureChannelBuilder(managedChannelBuilder);
    }

    @Override // io.grpc.ManagedChannelBuilder
    public ManagedChannel build() {
        ResolvedNameResolver nameResolverProvider;
        ClientTransportFactory clientTransportFactoryBuildClientTransportFactory = this.clientTransportFactoryBuilder.buildClientTransportFactory();
        boolean rfc3986UrisEnabled = InternalFeatureFlags.getRfc3986UrisEnabled();
        String str = this.target;
        if (rfc3986UrisEnabled) {
            nameResolverProvider = getNameResolverProviderRfc3986(str, this.nameResolverRegistry, this.nameResolverProvider);
        } else {
            nameResolverProvider = getNameResolverProvider(str, this.nameResolverRegistry, this.nameResolverProvider);
        }
        nameResolverProvider.checkAddressTypes(clientTransportFactoryBuildClientTransportFactory.getSupportedSocketAddressTypes());
        return new ManagedChannelOrphanWrapper(new ManagedChannelImpl(this, clientTransportFactoryBuildClientTransportFactory, nameResolverProvider.targetUri, nameResolverProvider.provider, new ExponentialBackoffPolicy.Provider(), SharedResourcePool.forResource(GrpcUtil.SHARED_CHANNEL_EXECUTOR), GrpcUtil.STOPWATCH_SUPPLIER, getEffectiveInterceptors(nameResolverProvider.targetUri.toString()), TimeProvider.SYSTEM_TIME_PROVIDER));
    }

    List<ClientInterceptor> getEffectiveInterceptors(String str) {
        ClientInterceptor clientInterceptor;
        ArrayList arrayList = new ArrayList(this.interceptors.size());
        for (ClientInterceptor clientInterceptor2 : this.interceptors) {
            if (clientInterceptor2 instanceof InterceptorFactoryWrapper) {
                ManagedChannelBuilder.InterceptorFactory interceptorFactory = ((InterceptorFactoryWrapper) clientInterceptor2).factory;
                ClientInterceptor clientInterceptorNewInterceptor = interceptorFactory.newInterceptor(str);
                if (clientInterceptorNewInterceptor == null) {
                    throw new NullPointerException("Factory returned null interceptor: " + interceptorFactory);
                }
                clientInterceptor2 = clientInterceptorNewInterceptor;
            }
            arrayList.add(clientInterceptor2);
        }
        if (!InternalConfiguratorRegistry.wasSetConfiguratorsCalled()) {
            ClientInterceptor clientInterceptor3 = null;
            if (this.statsEnabled) {
                Method method = GET_CLIENT_INTERCEPTOR_METHOD;
                if (method != null) {
                    try {
                        clientInterceptor = (ClientInterceptor) method.invoke(null, Boolean.valueOf(this.recordStartedRpcs), Boolean.valueOf(this.recordFinishedRpcs), Boolean.valueOf(this.recordRealTimeMetrics), Boolean.valueOf(this.recordRetryMetrics));
                    } catch (IllegalAccessException e) {
                        log.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
                        clientInterceptor = null;
                    } catch (InvocationTargetException e2) {
                        log.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
                        clientInterceptor = null;
                    }
                } else {
                    clientInterceptor = null;
                }
                if (clientInterceptor != null) {
                    arrayList.add(0, clientInterceptor);
                }
            }
            if (this.tracingEnabled) {
                try {
                    clientInterceptor3 = (ClientInterceptor) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", new Class[0]).invoke(null, new Object[0]);
                } catch (ClassNotFoundException e3) {
                    log.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
                } catch (IllegalAccessException e4) {
                    log.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
                } catch (NoSuchMethodException e5) {
                    log.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
                } catch (InvocationTargetException e6) {
                    log.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
                }
                if (clientInterceptor3 != null) {
                    arrayList.add(0, clientInterceptor3);
                }
            }
        }
        return arrayList;
    }

    int getDefaultPort() {
        return this.channelBuilderDefaultPortProvider.getDefaultPort();
    }

    static class ResolvedNameResolver {
        public final NameResolverProvider provider;
        public final UriWrapper targetUri;

        public ResolvedNameResolver(UriWrapper uriWrapper, NameResolverProvider nameResolverProvider) {
            this.targetUri = (UriWrapper) Preconditions.checkNotNull(uriWrapper, "targetUri");
            this.provider = (NameResolverProvider) Preconditions.checkNotNull(nameResolverProvider, "provider");
        }

        void checkAddressTypes(Collection<Class<? extends SocketAddress>> collection) {
            if (collection != null && !collection.containsAll(this.provider.getProducedSocketAddressTypes())) {
                throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", this.provider.getDefaultScheme(), this.targetUri));
            }
        }
    }

    static ResolvedNameResolver getNameResolverProvider(String str, NameResolverRegistry nameResolverRegistry, NameResolverProvider nameResolverProvider) {
        URI uri;
        NameResolverProvider providerForScheme;
        String defaultScheme;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e) {
            sb.append(e.getMessage());
            uri = null;
        }
        if (uri != null) {
            providerForScheme = (nameResolverProvider == null || !uri.getScheme().equals(nameResolverProvider.getScheme())) ? nameResolverRegistry.getProviderForScheme(uri.getScheme()) : nameResolverProvider;
        } else {
            providerForScheme = null;
        }
        if (providerForScheme != null || URI_PATTERN.matcher(str).matches()) {
            nameResolverProvider = providerForScheme;
        } else {
            if (nameResolverProvider != null) {
                defaultScheme = nameResolverProvider.getScheme();
            } else {
                defaultScheme = nameResolverRegistry.getDefaultScheme();
            }
            try {
                URI uri2 = new URI(defaultScheme, "", DomExceptionUtils.SEPARATOR + str, null);
                if (nameResolverProvider == null) {
                    nameResolverProvider = nameResolverRegistry.getProviderForScheme(uri2.getScheme());
                }
                uri = uri2;
            } catch (URISyntaxException e2) {
                throw new IllegalArgumentException(e2);
            }
        }
        if (nameResolverProvider == null) {
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, sb.length() > 0 ? " (" + ((Object) sb) + ")" : ""));
        }
        return new ResolvedNameResolver(UriWrapper.wrap(uri), nameResolverProvider);
    }

    static ResolvedNameResolver getNameResolverProviderRfc3986(String str, NameResolverRegistry nameResolverRegistry, NameResolverProvider nameResolverProvider) {
        Uri uriBuild;
        String defaultScheme;
        StringBuilder sb = new StringBuilder();
        NameResolverProvider providerForScheme = null;
        try {
            uriBuild = Uri.parse(str);
        } catch (URISyntaxException e) {
            sb.append(e.getMessage());
            uriBuild = null;
        }
        if (uriBuild != null) {
            providerForScheme = (nameResolverProvider == null || !uriBuild.getScheme().equals(nameResolverProvider.getScheme())) ? nameResolverRegistry.getProviderForScheme(uriBuild.getScheme()) : nameResolverProvider;
        }
        if (providerForScheme == null && !URI_PATTERN.matcher(str).matches()) {
            if (nameResolverProvider != null) {
                defaultScheme = nameResolverProvider.getScheme();
            } else {
                defaultScheme = nameResolverRegistry.getDefaultScheme();
            }
            uriBuild = Uri.newBuilder().setScheme(defaultScheme).setHost("").setPath(DomExceptionUtils.SEPARATOR + str).build();
            providerForScheme = nameResolverRegistry.getProviderForScheme(uriBuild.getScheme());
        }
        if (providerForScheme == null) {
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, sb.length() > 0 ? " (" + ((Object) sb) + ")" : ""));
        }
        return new ResolvedNameResolver(UriWrapper.wrap(uriBuild), providerForScheme);
    }

    private static class DirectAddressNameResolverProvider extends NameResolverProvider {
        final SocketAddress address;
        final String authority;
        final Collection<Class<? extends SocketAddress>> producedSocketAddressTypes;

        @Override // io.grpc.NameResolverProvider
        protected boolean isAvailable() {
            return true;
        }

        @Override // io.grpc.NameResolverProvider
        protected int priority() {
            return 5;
        }

        DirectAddressNameResolverProvider(SocketAddress socketAddress, String str) {
            this.address = socketAddress;
            this.authority = str;
            this.producedSocketAddressTypes = Collections.singleton(socketAddress.getClass());
        }

        @Override // io.grpc.NameResolver.Factory
        public NameResolver newNameResolver(URI uri, NameResolver.Args args) {
            return new NameResolver() { // from class: io.grpc.internal.ManagedChannelImplBuilder.DirectAddressNameResolverProvider.1
                @Override // io.grpc.NameResolver
                public void shutdown() {
                }

                @Override // io.grpc.NameResolver
                public String getServiceAuthority() {
                    return DirectAddressNameResolverProvider.this.authority;
                }

                @Override // io.grpc.NameResolver
                public void start(NameResolver.Listener2 listener2) {
                    listener2.m9212xc9d05b3c(NameResolver.ResolutionResult.newBuilder().setAddressesOrError(StatusOr.fromValue(Collections.singletonList(new EquivalentAddressGroup(DirectAddressNameResolverProvider.this.address)))).setAttributes(Attributes.EMPTY).build());
                }
            };
        }

        @Override // io.grpc.NameResolver.Factory
        public String getDefaultScheme() {
            return ManagedChannelImplBuilder.DIRECT_ADDRESS_SCHEME;
        }

        @Override // io.grpc.NameResolverProvider
        public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
            return this.producedSocketAddressTypes;
        }
    }

    private static final class InterceptorFactoryWrapper implements ClientInterceptor {
        final ManagedChannelBuilder.InterceptorFactory factory;

        public InterceptorFactoryWrapper(ManagedChannelBuilder.InterceptorFactory interceptorFactory) {
            this.factory = (ManagedChannelBuilder.InterceptorFactory) Preconditions.checkNotNull(interceptorFactory, "factory");
        }

        @Override // io.grpc.ClientInterceptor
        public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, Channel channel) {
            throw new AssertionError("Should have been replaced with real instance");
        }
    }

    public ObjectPool<? extends Executor> getOffloadExecutorPool() {
        return this.offloadExecutorPool;
    }
}
