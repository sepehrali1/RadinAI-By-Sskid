package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public final class BsonTimestamp {
    public final long increment;
    public final long seconds;

    public BsonTimestamp(long j, long j2) {
        if (j < 0 || j > 4294967295L) {
            throw new IllegalArgumentException(String.format("The field 'seconds' value (%s) does not represent an unsigned 32-bit integer.", Long.valueOf(j)));
        }
        if (j2 < 0 || j2 > 4294967295L) {
            throw new IllegalArgumentException(String.format("The field 'increment' value (%s) does not represent an unsigned 32-bit integer.", Long.valueOf(j2)));
        }
        this.seconds = j;
        this.increment = j2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsonTimestamp)) {
            return false;
        }
        BsonTimestamp bsonTimestamp = (BsonTimestamp) obj;
        return this.seconds == bsonTimestamp.seconds && this.increment == bsonTimestamp.increment;
    }

    public int hashCode() {
        return (int) ((this.seconds * 31) + this.increment);
    }

    public String toString() {
        return "BsonTimestampValue{seconds=" + this.seconds + ", increment=" + this.increment + "}";
    }
}
