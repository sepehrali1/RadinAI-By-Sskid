package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public final class MinKey {
    private static final MinKey INSTANCE = new MinKey();

    private MinKey() {
    }

    public static MinKey instance() {
        return INSTANCE;
    }

    public boolean equals(Object obj) {
        return obj == INSTANCE;
    }

    public int hashCode() {
        return "com.google.firebase.firestore.MinKey".hashCode();
    }
}
