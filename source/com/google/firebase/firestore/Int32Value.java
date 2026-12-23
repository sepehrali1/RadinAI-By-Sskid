package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public final class Int32Value {
    public final int value;

    public Int32Value(int i) {
        this.value = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Int32Value) && this.value == ((Int32Value) obj).value;
    }

    public int hashCode() {
        return this.value;
    }

    public String toString() {
        return "Int32Value{value=" + this.value + "}";
    }
}
