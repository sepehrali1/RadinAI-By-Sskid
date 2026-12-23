package com.google.cloud.datastore.core.number;

import com.google.firebase.firestore.Quadruple;

/* JADX INFO: loaded from: classes5.dex */
public final class NumberComparisonHelper {
    public static final double LONG_EXCLUSIVE_UPPER_BOUND_AS_DOUBLE = 9.223372036854776E18d;
    public static final double LONG_INCLUSIVE_LOWER_BOUND_AS_DOUBLE = -9.223372036854776E18d;
    public static final long MAX_SAFE_LONG = 9007199254740992L;
    public static final long MIN_SAFE_LONG = -9007199254740992L;

    public static int firestoreCompareDoubleWithLong(double d, long j) {
        if (Double.isNaN(d) || d < -9.223372036854776E18d) {
            return -1;
        }
        if (d >= 9.223372036854776E18d) {
            return 1;
        }
        int iCompare = Long.compare((long) d, j);
        return iCompare != 0 ? iCompare : firestoreCompareDoubles(d, j);
    }

    public static int firestoreCompareDoubles(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        if (d > d2) {
            return 1;
        }
        if (d == d2) {
            return 0;
        }
        if (Double.isNaN(d2)) {
            return !Double.isNaN(d) ? 1 : 0;
        }
        return -1;
    }

    public static int firestoreCompareQuadruples(Quadruple quadruple, Quadruple quadruple2) {
        if (quadruple.isZero() && quadruple2.isZero()) {
            return 0;
        }
        if (quadruple.isNaN()) {
            return quadruple2.isNaN() ? 0 : -1;
        }
        if (quadruple2.isNaN()) {
            return 1;
        }
        return quadruple.compareTo(quadruple2);
    }

    private NumberComparisonHelper() {
    }
}
