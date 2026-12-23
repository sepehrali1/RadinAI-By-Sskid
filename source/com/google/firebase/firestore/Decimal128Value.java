package com.google.firebase.firestore;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class Decimal128Value {
    public final String stringValue;
    final Quadruple value;

    public Decimal128Value(String str) {
        Objects.requireNonNull(str, "Provided decimal string must not be null.");
        this.stringValue = str;
        this.value = Quadruple.fromString(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Quadruple quadruple = ((Decimal128Value) obj).value;
            if ((this.value.isZero() && quadruple.isZero()) || this.value.compareTo(quadruple) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.value.isZero()) {
            return Objects.hash(Quadruple.POSITIVE_ZERO);
        }
        return this.value.hashCode();
    }

    public String toString() {
        return "Decimal128Value{value=" + this.stringValue + "}";
    }
}
