package io.grpc.internal;

import io.grpc.ConnectivityState;
import io.grpc.LoadBalancer;
import io.grpc.LoadBalancerProvider;
import io.grpc.Status;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class FixedPickerLoadBalancerProvider extends LoadBalancerProvider {
    private final Status acceptAddressesStatus;
    private final LoadBalancer.SubchannelPicker picker;
    private final ConnectivityState state;

    @Override // io.grpc.LoadBalancerProvider
    public int getPriority() {
        return 5;
    }

    @Override // io.grpc.LoadBalancerProvider
    public boolean isAvailable() {
        return true;
    }

    public FixedPickerLoadBalancerProvider(ConnectivityState connectivityState, LoadBalancer.SubchannelPicker subchannelPicker, Status status) {
        this.state = (ConnectivityState) Objects.requireNonNull(connectivityState, "state");
        this.picker = (LoadBalancer.SubchannelPicker) Objects.requireNonNull(subchannelPicker, "picker");
        this.acceptAddressesStatus = (Status) Objects.requireNonNull(status, "acceptAddressesStatus");
    }

    @Override // io.grpc.LoadBalancerProvider
    public String getPolicyName() {
        return "fixed_picker_lb_internal";
    }

    @Override // io.grpc.LoadBalancer.Factory
    public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
        return new FixedPickerLoadBalancer(helper);
    }

    private final class FixedPickerLoadBalancer extends LoadBalancer {
        private final LoadBalancer.Helper helper;

        @Override // io.grpc.LoadBalancer
        public void shutdown() {
        }

        public FixedPickerLoadBalancer(LoadBalancer.Helper helper) {
            this.helper = (LoadBalancer.Helper) Objects.requireNonNull(helper, "helper");
        }

        @Override // io.grpc.LoadBalancer
        public Status acceptResolvedAddresses(LoadBalancer.ResolvedAddresses resolvedAddresses) {
            this.helper.updateBalancingState(FixedPickerLoadBalancerProvider.this.state, FixedPickerLoadBalancerProvider.this.picker);
            return FixedPickerLoadBalancerProvider.this.acceptAddressesStatus;
        }

        @Override // io.grpc.LoadBalancer
        public void handleNameResolutionError(Status status) {
            this.helper.updateBalancingState(FixedPickerLoadBalancerProvider.this.state, FixedPickerLoadBalancerProvider.this.picker);
        }
    }
}
