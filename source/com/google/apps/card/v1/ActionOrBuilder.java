package com.google.apps.card.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ActionOrBuilder extends MessageLiteOrBuilder {
    boolean getAllWidgetsAreRequired();

    String getFunction();

    ByteString getFunctionBytes();

    Action.Interaction getInteraction();

    int getInteractionValue();

    Action.LoadIndicator getLoadIndicator();

    int getLoadIndicatorValue();

    Action.ActionParameter getParameters(int i);

    int getParametersCount();

    List<Action.ActionParameter> getParametersList();

    boolean getPersistValues();

    String getRequiredWidgets(int i);

    ByteString getRequiredWidgetsBytes(int i);

    int getRequiredWidgetsCount();

    List<String> getRequiredWidgetsList();
}
