package com.google.common.base;

/* JADX INFO: loaded from: classes5.dex */
interface PatternCompiler {
    CommonPattern compile(String pattern);

    boolean isPcreLike();
}
