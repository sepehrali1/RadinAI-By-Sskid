package com.google.cloud.location;

import com.google.protobuf.Any;
import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface LocationOrBuilder extends MessageLiteOrBuilder {
    boolean containsLabels(String str);

    String getDisplayName();

    ByteString getDisplayNameBytes();

    @Deprecated
    Map<String, String> getLabels();

    int getLabelsCount();

    Map<String, String> getLabelsMap();

    String getLabelsOrDefault(String str, String str2);

    String getLabelsOrThrow(String str);

    String getLocationId();

    ByteString getLocationIdBytes();

    Any getMetadata();

    String getName();

    ByteString getNameBytes();

    boolean hasMetadata();
}
