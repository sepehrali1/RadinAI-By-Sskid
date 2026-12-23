package com.google.api;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface VisibilityOrBuilder extends MessageLiteOrBuilder {
    VisibilityRule getRules(int i);

    int getRulesCount();

    List<VisibilityRule> getRulesList();
}
