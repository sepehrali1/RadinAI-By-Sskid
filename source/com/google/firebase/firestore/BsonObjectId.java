package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public final class BsonObjectId {
    public final String value;

    public BsonObjectId(String str) {
        this.value = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BsonObjectId) {
            return this.value.equals(((BsonObjectId) obj).value);
        }
        return false;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    public String toString() {
        return "BsonObjectId{value='" + this.value + "'}";
    }
}
