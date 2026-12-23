package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: loaded from: classes4.dex */
public interface PhpSettingsOrBuilder extends MessageLiteOrBuilder {
    CommonLanguageSettings getCommon();

    String getLibraryPackage();

    ByteString getLibraryPackageBytes();

    boolean hasCommon();
}
