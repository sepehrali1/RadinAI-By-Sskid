package com.google.firebase.firestore.index;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.v1.ArrayValue;
import com.google.firestore.v1.MapValue;
import com.google.firestore.v1.Value;
import com.google.protobuf.ByteString;
import com.google.protobuf.Timestamp;
import com.google.type.LatLng;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class FirestoreIndexValueWriter {
    public static final int DOCUMENT_NAME_OFFSET = 5;
    public static final int INDEX_TYPE_ARRAY = 50;
    public static final int INDEX_TYPE_BLOB = 30;
    public static final int INDEX_TYPE_BOOLEAN = 10;
    public static final int INDEX_TYPE_BSON_BINARY = 31;
    public static final int INDEX_TYPE_BSON_OBJECT_ID = 43;
    public static final int INDEX_TYPE_BSON_TIMESTAMP = 22;
    public static final int INDEX_TYPE_GEOPOINT = 45;
    public static final int INDEX_TYPE_MAP = 55;
    public static final int INDEX_TYPE_MAX_KEY = 999;
    public static final int INDEX_TYPE_MIN_KEY = 7;
    public static final int INDEX_TYPE_NAN = 13;
    public static final int INDEX_TYPE_NULL = 5;
    public static final int INDEX_TYPE_NUMBER = 15;
    public static final int INDEX_TYPE_REFERENCE = 37;
    public static final int INDEX_TYPE_REFERENCE_SEGMENT = 60;
    public static final int INDEX_TYPE_REGEX = 47;
    public static final int INDEX_TYPE_STRING = 25;
    public static final int INDEX_TYPE_TIMESTAMP = 20;
    public static final int INDEX_TYPE_VECTOR = 53;
    public static final FirestoreIndexValueWriter INSTANCE = new FirestoreIndexValueWriter();
    public static final int NOT_TRUNCATED = 2;

    private FirestoreIndexValueWriter() {
    }

    public void writeIndexValue(Value value, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeIndexValueAux(value, directionalIndexByteEncoder);
        directionalIndexByteEncoder.writeInfinity();
    }

    /* JADX INFO: renamed from: com.google.firebase.firestore.index.FirestoreIndexValueWriter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation;
        static final /* synthetic */ int[] $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase;

        static {
            int[] iArr = new int[Value.ValueTypeCase.values().length];
            $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase = iArr;
            try {
                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.DOUBLE_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.INTEGER_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.MAP_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr2 = new int[Values.MapRepresentation.values().length];
            $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation = iArr2;
            try {
                iArr2[Values.MapRepresentation.INTERNAL_MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.REGEX.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.BSON_TIMESTAMP.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.BSON_OBJECT_ID.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.BSON_BINARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.INT32.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.DECIMAL128.ordinal()] = 8;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.MIN_KEY.ordinal()] = 9;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.MapRepresentation.MAX_KEY.ordinal()] = 10;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    private void writeIndexValueAux(Value value, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        switch (AnonymousClass1.$SwitchMap$com$google$firestore$v1$Value$ValueTypeCase[value.getValueTypeCase().ordinal()]) {
            case 1:
                writeValueTypeLabel(directionalIndexByteEncoder, 5);
                return;
            case 2:
                writeValueTypeLabel(directionalIndexByteEncoder, 10);
                directionalIndexByteEncoder.writeLong(value.getBooleanValue() ? 1L : 0L);
                return;
            case 3:
                writeIndexDouble(value.getDoubleValue(), directionalIndexByteEncoder);
                return;
            case 4:
                writeValueTypeLabel(directionalIndexByteEncoder, 15);
                directionalIndexByteEncoder.writeDouble(value.getIntegerValue());
                return;
            case 5:
                writeIndexTimestamp(value.getTimestampValue(), directionalIndexByteEncoder);
                return;
            case 6:
                writeIndexString(value.getStringValue(), directionalIndexByteEncoder);
                writeTruncationMarker(directionalIndexByteEncoder);
                return;
            case 7:
                writeValueTypeLabel(directionalIndexByteEncoder, 30);
                directionalIndexByteEncoder.writeBytes(value.getBytesValue());
                writeTruncationMarker(directionalIndexByteEncoder);
                return;
            case 8:
                writeIndexEntityRef(value.getReferenceValue(), directionalIndexByteEncoder);
                return;
            case 9:
                writeIndexGeoPoint(value.getGeoPointValue(), directionalIndexByteEncoder);
                return;
            case 10:
                switch (AnonymousClass1.$SwitchMap$com$google$firebase$firestore$model$Values$MapRepresentation[Values.detectMapRepresentation(value).ordinal()]) {
                    case 1:
                        writeValueTypeLabel(directionalIndexByteEncoder, Integer.MAX_VALUE);
                        return;
                    case 2:
                        writeIndexVector(value.getMapValue(), directionalIndexByteEncoder);
                        return;
                    case 3:
                        writeIndexRegex(value.getMapValue(), directionalIndexByteEncoder);
                        return;
                    case 4:
                        writeIndexBsonTimestamp(value.getMapValue(), directionalIndexByteEncoder);
                        return;
                    case 5:
                        writeIndexBsonObjectId(value.getMapValue(), directionalIndexByteEncoder);
                        return;
                    case 6:
                        writeIndexBlob(value.getMapValue(), directionalIndexByteEncoder);
                        return;
                    case 7:
                        writeIndexInt32(value.getMapValue(), directionalIndexByteEncoder);
                        return;
                    case 8:
                        writeIndexDouble(Double.parseDouble(value.getMapValue().getFieldsMap().get(Values.RESERVED_DECIMAL128_KEY).getStringValue()), directionalIndexByteEncoder);
                        return;
                    case 9:
                        writeValueTypeLabel(directionalIndexByteEncoder, 7);
                        return;
                    case 10:
                        writeValueTypeLabel(directionalIndexByteEncoder, 999);
                        return;
                    default:
                        writeIndexMap(value.getMapValue(), directionalIndexByteEncoder);
                        writeTruncationMarker(directionalIndexByteEncoder);
                        return;
                }
            case 11:
                writeIndexArray(value.getArrayValue(), directionalIndexByteEncoder);
                writeTruncationMarker(directionalIndexByteEncoder);
                return;
            default:
                throw new IllegalArgumentException("unknown index value type " + value.getValueTypeCase());
        }
    }

    private void writeIndexString(String str, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 25);
        writeUnlabeledIndexString(str, directionalIndexByteEncoder);
    }

    private void writeUnlabeledIndexString(String str, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        directionalIndexByteEncoder.writeString(str);
    }

    private void writeIndexDouble(double d, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        if (Double.isNaN(d)) {
            writeValueTypeLabel(directionalIndexByteEncoder, 13);
            return;
        }
        writeValueTypeLabel(directionalIndexByteEncoder, 15);
        if (d == -0.0d) {
            directionalIndexByteEncoder.writeDouble(0.0d);
        } else {
            directionalIndexByteEncoder.writeDouble(d);
        }
    }

    private void writeIndexInt32(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 15);
        directionalIndexByteEncoder.writeDouble(mapValue.getFieldsMap().get(Values.RESERVED_INT32_KEY).getIntegerValue());
    }

    private void writeIndexTimestamp(Timestamp timestamp, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 20);
        directionalIndexByteEncoder.writeLong(timestamp.getSeconds());
        directionalIndexByteEncoder.writeLong(timestamp.getNanos());
    }

    private void writeIndexGeoPoint(LatLng latLng, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 45);
        directionalIndexByteEncoder.writeDouble(latLng.getLatitude());
        directionalIndexByteEncoder.writeDouble(latLng.getLongitude());
    }

    private void writeIndexVector(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        Map<String, Value> fieldsMap = mapValue.getFieldsMap();
        writeValueTypeLabel(directionalIndexByteEncoder, 53);
        int valuesCount = fieldsMap.get(Values.VECTOR_MAP_VECTORS_KEY).getArrayValue().getValuesCount();
        writeValueTypeLabel(directionalIndexByteEncoder, 15);
        directionalIndexByteEncoder.writeLong(valuesCount);
        writeIndexString(Values.VECTOR_MAP_VECTORS_KEY, directionalIndexByteEncoder);
        writeIndexValueAux(fieldsMap.get(Values.VECTOR_MAP_VECTORS_KEY), directionalIndexByteEncoder);
    }

    private void writeIndexRegex(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 47);
        Map<String, Value> fieldsMap = mapValue.getFieldsMap().get(Values.RESERVED_REGEX_KEY).getMapValue().getFieldsMap();
        directionalIndexByteEncoder.writeString(fieldsMap.get(Values.RESERVED_REGEX_PATTERN_KEY).getStringValue());
        directionalIndexByteEncoder.writeString(fieldsMap.get(Values.RESERVED_REGEX_OPTIONS_KEY).getStringValue());
        writeTruncationMarker(directionalIndexByteEncoder);
    }

    private void writeIndexBsonTimestamp(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 22);
        Map<String, Value> fieldsMap = mapValue.getFieldsMap().get(Values.RESERVED_BSON_TIMESTAMP_KEY).getMapValue().getFieldsMap();
        long integerValue = fieldsMap.get(Values.RESERVED_BSON_TIMESTAMP_SECONDS_KEY).getIntegerValue();
        directionalIndexByteEncoder.writeLong((fieldsMap.get(Values.RESERVED_BSON_TIMESTAMP_INCREMENT_KEY).getIntegerValue() & 4294967295L) | (integerValue << 32));
    }

    private void writeIndexBsonObjectId(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 43);
        directionalIndexByteEncoder.writeBytes(ByteString.copyFrom(mapValue.getFieldsMap().get(Values.RESERVED_OBJECT_ID_KEY).getStringValue().getBytes()));
    }

    private void writeIndexBlob(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        ByteString bytesValue = mapValue.getFieldsMap().get(Values.RESERVED_BSON_BINARY_KEY).getBytesValue();
        if ((bytesValue.byteAt(0) & 255) == 0) {
            writeValueTypeLabel(directionalIndexByteEncoder, 30);
            directionalIndexByteEncoder.writeBytes(bytesValue.substring(1));
        } else {
            writeValueTypeLabel(directionalIndexByteEncoder, 31);
            directionalIndexByteEncoder.writeBytes(bytesValue);
        }
        writeTruncationMarker(directionalIndexByteEncoder);
    }

    private void writeIndexMap(MapValue mapValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 55);
        for (Map.Entry<String, Value> entry : mapValue.getFieldsMap().entrySet()) {
            String key = entry.getKey();
            Value value = entry.getValue();
            writeIndexString(key, directionalIndexByteEncoder);
            writeIndexValueAux(value, directionalIndexByteEncoder);
        }
    }

    private void writeIndexArray(ArrayValue arrayValue, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 50);
        Iterator<Value> it = arrayValue.getValuesList().iterator();
        while (it.hasNext()) {
            writeIndexValueAux(it.next(), directionalIndexByteEncoder);
        }
    }

    private void writeIndexEntityRef(String str, DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        writeValueTypeLabel(directionalIndexByteEncoder, 37);
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(DomExceptionUtils.SEPARATOR)) {
            if (!str2.isEmpty()) {
                arrayList.add(str2);
            }
        }
        ResourcePath resourcePathFromSegments = ResourcePath.fromSegments(arrayList);
        int length = resourcePathFromSegments.length();
        for (int i = 5; i < length; i++) {
            String segment = resourcePathFromSegments.getSegment(i);
            writeValueTypeLabel(directionalIndexByteEncoder, 60);
            writeUnlabeledIndexString(segment, directionalIndexByteEncoder);
        }
    }

    private void writeValueTypeLabel(DirectionalIndexByteEncoder directionalIndexByteEncoder, int i) {
        directionalIndexByteEncoder.writeLong(i);
    }

    private void writeTruncationMarker(DirectionalIndexByteEncoder directionalIndexByteEncoder) {
        directionalIndexByteEncoder.writeLong(2L);
    }
}
