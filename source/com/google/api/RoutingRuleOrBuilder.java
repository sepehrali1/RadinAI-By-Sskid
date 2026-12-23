package com.google.api;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface RoutingRuleOrBuilder extends MessageLiteOrBuilder {
    RoutingParameter getRoutingParameters(int i);

    int getRoutingParametersCount();

    List<RoutingParameter> getRoutingParametersList();
}
