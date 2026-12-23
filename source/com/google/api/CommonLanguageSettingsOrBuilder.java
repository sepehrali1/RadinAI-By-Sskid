package com.google.api;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface CommonLanguageSettingsOrBuilder extends MessageLiteOrBuilder {
    ClientLibraryDestination getDestinations(int i);

    int getDestinationsCount();

    List<ClientLibraryDestination> getDestinationsList();

    int getDestinationsValue(int i);

    List<Integer> getDestinationsValueList();

    @Deprecated
    String getReferenceDocsUri();

    @Deprecated
    ByteString getReferenceDocsUriBytes();

    SelectiveGapicGeneration getSelectiveGapicGeneration();

    boolean hasSelectiveGapicGeneration();
}
