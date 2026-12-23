package com.google.api;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface GoSettingsOrBuilder extends MessageLiteOrBuilder {
    boolean containsRenamedServices(String str);

    CommonLanguageSettings getCommon();

    @Deprecated
    Map<String, String> getRenamedServices();

    int getRenamedServicesCount();

    Map<String, String> getRenamedServicesMap();

    String getRenamedServicesOrDefault(String str, String str2);

    String getRenamedServicesOrThrow(String str);

    boolean hasCommon();
}
