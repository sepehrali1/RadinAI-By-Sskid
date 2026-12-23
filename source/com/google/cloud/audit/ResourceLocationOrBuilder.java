package com.google.cloud.audit;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ResourceLocationOrBuilder extends MessageLiteOrBuilder {
    String getCurrentLocations(int i);

    ByteString getCurrentLocationsBytes(int i);

    int getCurrentLocationsCount();

    List<String> getCurrentLocationsList();

    String getOriginalLocations(int i);

    ByteString getOriginalLocationsBytes(int i);

    int getOriginalLocationsCount();

    List<String> getOriginalLocationsList();
}
