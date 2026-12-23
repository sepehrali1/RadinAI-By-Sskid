package com.google.firebase.firestore;

import com.google.firebase.firestore.model.DatabaseId;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.ServerTimestamps;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Logger;
import com.google.firestore.v1.ArrayValue;
import com.google.firestore.v1.Value;
import com.google.protobuf.ByteString;
import com.google.protobuf.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class UserDataWriter {
    private final FirebaseFirestore firestore;
    private final DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior;

    public UserDataWriter(FirebaseFirestore firebaseFirestore, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        this.firestore = firebaseFirestore;
        this.serverTimestampBehavior = serverTimestampBehavior;
    }

    public Object convertValue(Value value) {
        switch (Values.typeOrder(value)) {
            case 0:
                return null;
            case 1:
                return MinKey.instance();
            case 2:
                return Boolean.valueOf(value.getBooleanValue());
            case 3:
            case 4:
                if (value.getValueTypeCase() == Value.ValueTypeCase.MAP_VALUE) {
                    if (Values.isInt32Value(value)) {
                        return convertInt32(value.getMapValue().getFieldsMap());
                    }
                    if (Values.isDecimal128Value(value)) {
                        return convertDecimal128(value.getMapValue().getFieldsMap());
                    }
                }
                if (value.hasIntegerValue()) {
                    return Long.valueOf(value.getIntegerValue());
                }
                return Double.valueOf(value.getDoubleValue());
            case 5:
                return convertTimestamp(value.getTimestampValue());
            case 6:
                return convertBsonTimestamp(value.getMapValue().getFieldsMap());
            case 7:
                return convertServerTimestamp(value);
            case 8:
                return value.getStringValue();
            case 9:
                if (value.getValueTypeCase() == Value.ValueTypeCase.BYTES_VALUE) {
                    return Blob.fromByteString(value.getBytesValue());
                }
                return convertBsonBinary(value.getMapValue().getFieldsMap());
            case 10:
                return convertReference(value);
            case 11:
                return convertBsonObjectId(value.getMapValue().getFieldsMap());
            case 12:
                return new GeoPoint(value.getGeoPointValue().getLatitude(), value.getGeoPointValue().getLongitude());
            case 13:
                return convertRegex(value.getMapValue().getFieldsMap());
            case 14:
                return convertArray(value.getArrayValue());
            case 15:
                return convertVectorValue(value.getMapValue().getFieldsMap());
            case 16:
                return convertObject(value.getMapValue().getFieldsMap());
            case 17:
                return MaxKey.instance();
            default:
                throw Assert.fail("Unknown value type: " + value.getValueTypeCase(), new Object[0]);
        }
    }

    Map<String, Object> convertObject(Map<String, Value> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Value> entry : map.entrySet()) {
            map2.put(entry.getKey(), convertValue(entry.getValue()));
        }
        return map2;
    }

    VectorValue convertVectorValue(Map<String, Value> map) {
        List<Value> valuesList = map.get(Values.VECTOR_MAP_VECTORS_KEY).getArrayValue().getValuesList();
        double[] dArr = new double[valuesList.size()];
        for (int i = 0; i < valuesList.size(); i++) {
            dArr[i] = valuesList.get(i).getDoubleValue();
        }
        return new VectorValue(dArr);
    }

    BsonObjectId convertBsonObjectId(Map<String, Value> map) {
        return new BsonObjectId(map.get(Values.RESERVED_OBJECT_ID_KEY).getStringValue());
    }

    BsonTimestamp convertBsonTimestamp(Map<String, Value> map) {
        Map<String, Value> fieldsMap = map.get(Values.RESERVED_BSON_TIMESTAMP_KEY).getMapValue().getFieldsMap();
        return new BsonTimestamp(fieldsMap.get(Values.RESERVED_BSON_TIMESTAMP_SECONDS_KEY).getIntegerValue(), fieldsMap.get(Values.RESERVED_BSON_TIMESTAMP_INCREMENT_KEY).getIntegerValue());
    }

    Blob convertBsonBinary(Map<String, Value> map) {
        ByteString bytesValue = map.get(Values.RESERVED_BSON_BINARY_KEY).getBytesValue();
        return Blob.createBsonBinary(bytesValue.byteAt(0) & 255, bytesValue.substring(1));
    }

    RegexValue convertRegex(Map<String, Value> map) {
        Map<String, Value> fieldsMap = map.get(Values.RESERVED_REGEX_KEY).getMapValue().getFieldsMap();
        return new RegexValue(fieldsMap.get(Values.RESERVED_REGEX_PATTERN_KEY).getStringValue(), fieldsMap.get(Values.RESERVED_REGEX_OPTIONS_KEY).getStringValue());
    }

    Int32Value convertInt32(Map<String, Value> map) {
        return new Int32Value((int) map.get(Values.RESERVED_INT32_KEY).getIntegerValue());
    }

    Decimal128Value convertDecimal128(Map<String, Value> map) {
        return new Decimal128Value(map.get(Values.RESERVED_DECIMAL128_KEY).getStringValue());
    }

    /* JADX INFO: renamed from: com.google.firebase.firestore.UserDataWriter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$DocumentSnapshot$ServerTimestampBehavior;

        static {
            int[] iArr = new int[DocumentSnapshot.ServerTimestampBehavior.values().length];
            $SwitchMap$com$google$firebase$firestore$DocumentSnapshot$ServerTimestampBehavior = iArr;
            try {
                iArr[DocumentSnapshot.ServerTimestampBehavior.PREVIOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$DocumentSnapshot$ServerTimestampBehavior[DocumentSnapshot.ServerTimestampBehavior.ESTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private Object convertServerTimestamp(Value value) {
        int i = AnonymousClass1.$SwitchMap$com$google$firebase$firestore$DocumentSnapshot$ServerTimestampBehavior[this.serverTimestampBehavior.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return convertTimestamp(ServerTimestamps.getLocalWriteTime(value));
        }
        Value previousValue = ServerTimestamps.getPreviousValue(value);
        if (previousValue == null) {
            return null;
        }
        return convertValue(previousValue);
    }

    private Object convertTimestamp(Timestamp timestamp) {
        return new com.google.firebase.Timestamp(timestamp.getSeconds(), timestamp.getNanos());
    }

    private List<Object> convertArray(ArrayValue arrayValue) {
        ArrayList arrayList = new ArrayList(arrayValue.getValuesCount());
        Iterator<Value> it = arrayValue.getValuesList().iterator();
        while (it.hasNext()) {
            arrayList.add(convertValue(it.next()));
        }
        return arrayList;
    }

    private Object convertReference(Value value) {
        DatabaseId databaseIdFromName = DatabaseId.fromName(value.getReferenceValue());
        DocumentKey documentKeyFromName = DocumentKey.fromName(value.getReferenceValue());
        DatabaseId databaseId = this.firestore.getDatabaseId();
        if (!databaseIdFromName.equals(databaseId)) {
            Logger.warn("DocumentSnapshot", "Document %s contains a document reference within a different database (%s/%s) which is not supported. It will be treated as a reference in the current database (%s/%s) instead.", documentKeyFromName.getPath(), databaseIdFromName.getProjectId(), databaseIdFromName.getDatabaseId(), databaseId.getProjectId(), databaseId.getDatabaseId());
        }
        return new DocumentReference(documentKeyFromName, this.firestore);
    }
}
