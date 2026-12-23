package com.google.api;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface PythonSettingsOrBuilder extends MessageLiteOrBuilder {
    CommonLanguageSettings getCommon();

    PythonSettings.ExperimentalFeatures getExperimentalFeatures();

    boolean hasCommon();

    boolean hasExperimentalFeatures();
}
