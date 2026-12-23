package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes4.dex */
final class ap extends an {
    private final ar a;

    ap(ar arVar, int i) {
        super(arVar.size(), i);
        this.a = arVar;
    }

    @Override // com.google.android.play.integrity.internal.an
    protected final Object a(int i) {
        return this.a.get(i);
    }
}
