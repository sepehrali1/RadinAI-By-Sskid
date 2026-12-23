package com.google.firebase.firestore;

/* JADX INFO: loaded from: classes5.dex */
public final class MaxKey {
    private static final MaxKey INSTANCE = new MaxKey();

    private MaxKey() {
    }

    public static MaxKey instance() {
        return INSTANCE;
    }

    public boolean equals(Object obj) {
        return obj == INSTANCE;
    }

    public int hashCode() {
        return "com.google.firebase.firestore.MaxKey".hashCode();
    }
}
