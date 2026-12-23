package com.google.cloud.location;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ListLocationsResponseOrBuilder extends MessageLiteOrBuilder {
    Location getLocations(int i);

    int getLocationsCount();

    List<Location> getLocationsList();

    String getNextPageToken();

    ByteString getNextPageTokenBytes();
}
