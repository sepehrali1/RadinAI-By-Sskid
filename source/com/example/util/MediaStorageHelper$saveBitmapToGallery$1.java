package com.example.util;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MediaStorageHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
@DebugMetadata(c = "com.example.util.MediaStorageHelper", f = "MediaStorageHelper.kt", i = {0, 0, 0}, l = {52}, m = "saveBitmapToGallery-BWLJW6A", n = {"context", "bitmap", "displayName"}, nl = {77}, s = {"L$0", "L$1", "L$2"}, v = 2)
final class MediaStorageHelper$saveBitmapToGallery$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MediaStorageHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaStorageHelper$saveBitmapToGallery$1(MediaStorageHelper mediaStorageHelper, Continuation<? super MediaStorageHelper$saveBitmapToGallery$1> continuation) {
        super(continuation);
        this.this$0 = mediaStorageHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8905saveBitmapToGalleryBWLJW6A = this.this$0.m8905saveBitmapToGalleryBWLJW6A(null, null, null, this);
        return objM8905saveBitmapToGalleryBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8905saveBitmapToGalleryBWLJW6A : Result.m9344boximpl(objM8905saveBitmapToGalleryBWLJW6A);
    }
}
