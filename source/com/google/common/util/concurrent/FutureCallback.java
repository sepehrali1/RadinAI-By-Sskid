package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes5.dex */
public interface FutureCallback<V> {
    void onFailure(Throwable t);

    void onSuccess(V result);
}
