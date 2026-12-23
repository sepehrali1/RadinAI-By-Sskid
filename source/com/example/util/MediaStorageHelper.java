package com.example.util;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.net.Uri;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.content.FileProvider;
import coil.util.Utils;
import com.example.data.model.PendingAttachment;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MediaStorageHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ2\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fJ.\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0017\u0010\rJ \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fJ(\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0015J\u0010\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0002J*\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00152\b\b\u0002\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J*\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00152\b\b\u0002\u0010*\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J(\u0010+\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J>\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00103\u001a\u0002002\u0006\u00104\u001a\u000205H\u0086@¢\u0006\u0002\u00106J\u0018\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u000200H\u0002Ê\u0001\f\b;\u0012\b\b<\u0012\u0004\b\u0003\u0010\u0002¨\u0006:"}, d2 = {"Lcom/example/util/MediaStorageHelper;", "", "<init>", "()V", "libraryDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "saveBitmapToLibrary", "bitmap", "Landroid/graphics/Bitmap;", "prefix", "", "(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTextToLibrary", "content", "ext", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAudioOutputFile", "saveBitmapToGallery", "Lkotlin/Result;", "Landroid/net/Uri;", "displayName", "saveBitmapToGallery-BWLJW6A", "shareText", "", ContentType.Text.TYPE, LinkHeader.Parameters.Title, "shareFile", "file", "mimeType", "inspectUri", "Lcom/example/data/model/PendingAttachment;", "uri", "guessMime", "name", "loadScaledBitmap", "maxDim", "", "(Landroid/content/Context;Landroid/net/Uri;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readBytesLimited", "", "maxBytes", "readTextPreview", "maxChars", "enhanceBitmap", "source", "contrast", "", "brightness", "saturation", "sharpenAmount", "upscale", "", "(Landroid/graphics/Bitmap;FFFFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applySimpleSharpen", "src", "amount", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MediaStorageHelper {
    public static final int $stable = 0;
    public static final MediaStorageHelper INSTANCE = new MediaStorageHelper();

    private MediaStorageHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File libraryDir(Context context) {
        File file = new File(context.getFilesDir(), "radin_library");
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: com.example.util.MediaStorageHelper$saveBitmapToLibrary$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStorageHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.MediaStorageHelper$saveBitmapToLibrary$2", f = "MediaStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $prefix;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05042(Context context, String str, Bitmap bitmap, Continuation<? super C05042> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$prefix = str;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05042(this.$context, this.$prefix, this.$bitmap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((C05042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                File file = new File(MediaStorageHelper.INSTANCE.libraryDir(this.$context), this.$prefix + "_" + System.currentTimeMillis() + ".png");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.$bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    return file;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object saveBitmapToLibrary$default(MediaStorageHelper mediaStorageHelper, Context context, Bitmap bitmap, String str, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "radin_img";
        }
        return mediaStorageHelper.saveBitmapToLibrary(context, bitmap, str, continuation);
    }

    public final Object saveBitmapToLibrary(Context context, Bitmap bitmap, String str, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C05042(context, str, bitmap, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.util.MediaStorageHelper$saveTextToLibrary$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStorageHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.MediaStorageHelper$saveTextToLibrary$2", f = "MediaStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $ext;
        final /* synthetic */ String $prefix;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05052(Context context, String str, String str2, String str3, Continuation<? super C05052> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$prefix = str;
            this.$ext = str2;
            this.$content = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05052(this.$context, this.$prefix, this.$ext, this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return ((C05052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                File file = new File(MediaStorageHelper.INSTANCE.libraryDir(this.$context), this.$prefix + "_" + System.currentTimeMillis() + "." + this.$ext);
                FilesKt.writeText(file, this.$content, Charsets.UTF_8);
                return file;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ Object saveTextToLibrary$default(MediaStorageHelper mediaStorageHelper, Context context, String str, String str2, String str3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "radin_doc";
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            str3 = "txt";
        }
        return mediaStorageHelper.saveTextToLibrary(context, str, str4, str3, continuation);
    }

    public final Object saveTextToLibrary(Context context, String str, String str2, String str3, Continuation<? super File> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C05052(context, str2, str3, str, null), continuation);
    }

    public static /* synthetic */ File createAudioOutputFile$default(MediaStorageHelper mediaStorageHelper, Context context, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "radin_tts";
        }
        return mediaStorageHelper.createAudioOutputFile(context, str);
    }

    public final File createAudioOutputFile(Context context, String prefix) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return new File(libraryDir(context), prefix + "_" + System.currentTimeMillis() + ".wav");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: saveBitmapToGallery-BWLJW6A, reason: not valid java name */
    public final Object m8905saveBitmapToGalleryBWLJW6A(Context context, Bitmap bitmap, String str, Continuation<? super Result<? extends Uri>> continuation) {
        MediaStorageHelper$saveBitmapToGallery$1 mediaStorageHelper$saveBitmapToGallery$1;
        if (continuation instanceof MediaStorageHelper$saveBitmapToGallery$1) {
            mediaStorageHelper$saveBitmapToGallery$1 = (MediaStorageHelper$saveBitmapToGallery$1) continuation;
            if ((mediaStorageHelper$saveBitmapToGallery$1.label & Integer.MIN_VALUE) != 0) {
                mediaStorageHelper$saveBitmapToGallery$1.label -= Integer.MIN_VALUE;
            } else {
                mediaStorageHelper$saveBitmapToGallery$1 = new MediaStorageHelper$saveBitmapToGallery$1(this, continuation);
            }
        } else {
            mediaStorageHelper$saveBitmapToGallery$1 = new MediaStorageHelper$saveBitmapToGallery$1(this, continuation);
        }
        Object objWithContext = mediaStorageHelper$saveBitmapToGallery$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mediaStorageHelper$saveBitmapToGallery$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            MediaStorageHelper$saveBitmapToGallery$2 mediaStorageHelper$saveBitmapToGallery$2 = new MediaStorageHelper$saveBitmapToGallery$2(context, str, bitmap, null);
            mediaStorageHelper$saveBitmapToGallery$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            mediaStorageHelper$saveBitmapToGallery$1.L$1 = SpillingKt.nullOutSpilledVariable(bitmap);
            mediaStorageHelper$saveBitmapToGallery$1.L$2 = SpillingKt.nullOutSpilledVariable(str);
            mediaStorageHelper$saveBitmapToGallery$1.label = 1;
            objWithContext = BuildersKt.withContext(io2, mediaStorageHelper$saveBitmapToGallery$2, mediaStorageHelper$saveBitmapToGallery$1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).getValue();
    }

    public static /* synthetic */ void shareText$default(MediaStorageHelper mediaStorageHelper, Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "RADIN BOT";
        }
        mediaStorageHelper.shareText(context, str, str2);
    }

    public final void shareText(Context context, String text, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(title, "title");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", text);
        context.startActivity(Intent.createChooser(intent, title).addFlags(GroupFlagsKt.IsMovableContentFlag));
    }

    public static /* synthetic */ void shareFile$default(MediaStorageHelper mediaStorageHelper, Context context, File file, String str, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = "RADIN BOT";
        }
        mediaStorageHelper.shareFile(context, file, str, str2);
    }

    public final void shareFile(Context context, File file, String mimeType, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(title, "title");
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(mimeType);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.addFlags(1);
        context.startActivity(Intent.createChooser(intent, title).addFlags(GroupFlagsKt.IsMovableContentFlag));
    }

    public final PendingAttachment inspectUri(Context context, Uri uri) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
        String str = "file";
        long j = 0;
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    int columnIndex = cursor2.getColumnIndex("_display_name");
                    int columnIndex2 = cursor2.getColumnIndex("_size");
                    if (columnIndex >= 0 && (string = cursor2.getString(columnIndex)) != null) {
                        str = string;
                    }
                    if (columnIndex2 >= 0) {
                        j = cursor2.getLong(columnIndex2);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        long j2 = j;
        String type = context.getContentResolver().getType(uri);
        if (type == null) {
            type = guessMime(str);
        }
        String str2 = str;
        String string2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new PendingAttachment(string2, str2, type, j2);
    }

    private final String guessMime(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.endsWith$default(lowerCase, ".pdf", false, 2, (Object) null)) {
            return "application/pdf";
        }
        if (StringsKt.endsWith$default(lowerCase, ".png", false, 2, (Object) null)) {
            return "image/png";
        }
        if (StringsKt.endsWith$default(lowerCase, ".jpg", false, 2, (Object) null) || StringsKt.endsWith$default(lowerCase, ".jpeg", false, 2, (Object) null)) {
            return Utils.MIME_TYPE_JPEG;
        }
        if (StringsKt.endsWith$default(lowerCase, ".csv", false, 2, (Object) null)) {
            return "text/csv";
        }
        if (StringsKt.endsWith$default(lowerCase, ".txt", false, 2, (Object) null)) {
            return "text/plain";
        }
        if (StringsKt.endsWith$default(lowerCase, ".docx", false, 2, (Object) null)) {
            return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        }
        return StringsKt.endsWith$default(lowerCase, ".xlsx", false, 2, (Object) null) ? "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" : "application/octet-stream";
    }

    /* JADX INFO: renamed from: com.example.util.MediaStorageHelper$loadScaledBitmap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStorageHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.MediaStorageHelper$loadScaledBitmap$2", f = "MediaStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $maxDim;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05012(Context context, Uri uri, int i, Continuation<? super C05012> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.$maxDim = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05012(this.$context, this.$uri, this.$maxDim, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((C05012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(this.$uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    BitmapFactory.decodeStream(inputStream, null, options);
                    CloseableKt.closeFinally(inputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            }
            int i = 1;
            while (Math.max(options.outWidth, options.outHeight) / i > this.$maxDim * 2) {
                i *= 2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            InputStream inputStreamOpenInputStream2 = this.$context.getContentResolver().openInputStream(this.$uri);
            if (inputStreamOpenInputStream2 != null) {
                InputStream inputStream2 = inputStreamOpenInputStream2;
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream2, null, options2);
                    CloseableKt.closeFinally(inputStream2, null);
                    if (bitmapDecodeStream != null) {
                        float fMax = this.$maxDim / Math.max(bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        return fMax < 1.0f ? Bitmap.createScaledBitmap(bitmapDecodeStream, RangesKt.coerceAtLeast(MathKt.roundToInt(bitmapDecodeStream.getWidth() * fMax), 1), RangesKt.coerceAtLeast(MathKt.roundToInt(bitmapDecodeStream.getHeight() * fMax), 1), true) : bitmapDecodeStream;
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStream2, th3);
                        throw th4;
                    }
                }
            }
            return null;
        }
    }

    public static /* synthetic */ Object loadScaledBitmap$default(MediaStorageHelper mediaStorageHelper, Context context, Uri uri, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 1440;
        }
        return mediaStorageHelper.loadScaledBitmap(context, uri, i, continuation);
    }

    public final Object loadScaledBitmap(Context context, Uri uri, int i, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C05012(context, uri, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.util.MediaStorageHelper$readBytesLimited$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStorageHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.MediaStorageHelper$readBytesLimited$2", f = "MediaStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $maxBytes;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05022(Context context, Uri uri, int i, Continuation<? super C05022> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.$maxBytes = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05022(this.$context, this.$uri, this.$maxBytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C05022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(this.$uri);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            InputStream inputStream = inputStreamOpenInputStream;
            int i = this.$maxBytes;
            try {
                byte[] bytes = ByteStreamsKt.readBytes(inputStream);
                if (bytes.length > i) {
                    bytes = null;
                }
                CloseableKt.closeFinally(inputStream, null);
                return bytes;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        }
    }

    public static /* synthetic */ Object readBytesLimited$default(MediaStorageHelper mediaStorageHelper, Context context, Uri uri, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 12582912;
        }
        return mediaStorageHelper.readBytesLimited(context, uri, i, continuation);
    }

    public final Object readBytesLimited(Context context, Uri uri, int i, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C05022(context, uri, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.util.MediaStorageHelper$readTextPreview$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaStorageHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.MediaStorageHelper$readTextPreview$2", f = "MediaStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C05032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $maxChars;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05032(Context context, Uri uri, int i, Continuation<? super C05032> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.$maxChars = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05032(this.$context, this.$uri, this.$maxChars, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C05032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                InputStream inputStreamOpenInputStream = this.$context.getContentResolver().openInputStream(this.$uri);
                if (inputStreamOpenInputStream != null) {
                    InputStream inputStream = inputStreamOpenInputStream;
                    int i = this.$maxChars;
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8));
                        try {
                            char[] cArr = new char[i];
                            int i2 = bufferedReader.read(cArr);
                            String str = i2 > 0 ? new String(cArr, 0, i2) : "";
                            CloseableKt.closeFinally(bufferedReader, null);
                            CloseableKt.closeFinally(inputStream, null);
                            return str;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream, th3);
                            throw th4;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return "";
        }
    }

    public static /* synthetic */ Object readTextPreview$default(MediaStorageHelper mediaStorageHelper, Context context, Uri uri, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 24000;
        }
        return mediaStorageHelper.readTextPreview(context, uri, i, continuation);
    }

    public final Object readTextPreview(Context context, Uri uri, int i, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C05032(context, uri, i, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.util.MediaStorageHelper$enhanceBitmap$2, reason: invalid class name */
    /* JADX INFO: compiled from: MediaStorageHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.MediaStorageHelper$enhanceBitmap$2", f = "MediaStorageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ float $brightness;
        final /* synthetic */ float $contrast;
        final /* synthetic */ float $saturation;
        final /* synthetic */ float $sharpenAmount;
        final /* synthetic */ Bitmap $source;
        final /* synthetic */ boolean $upscale;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Bitmap bitmap, float f, float f2, float f3, float f4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$upscale = z;
            this.$source = bitmap;
            this.$contrast = f;
            this.$brightness = f2;
            this.$sharpenAmount = f3;
            this.$saturation = f4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$upscale, this.$source, this.$contrast, this.$brightness, this.$sharpenAmount, this.$saturation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapCreateScaledBitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int width = (!this.$upscale || this.$source.getWidth() >= 1800) ? this.$source.getWidth() : MathKt.roundToInt(this.$source.getWidth() * 1.5f);
            int height = (!this.$upscale || this.$source.getHeight() >= 1800) ? this.$source.getHeight() : MathKt.roundToInt(this.$source.getHeight() * 1.5f);
            if (width != this.$source.getWidth() || height != this.$source.getHeight()) {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.$source, width, height, true);
            } else {
                bitmapCreateScaledBitmap = this.$source.copy(Bitmap.Config.ARGB_8888, true);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(this.$saturation);
            float f = (((this.$contrast * (-0.5f)) + 0.5f) * 255.0f) + (this.$brightness * 60.0f);
            float f2 = this.$contrast;
            colorMatrix.postConcat(new ColorMatrix(new float[]{f2, 0.0f, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, 0.0f, f, 0.0f, 0.0f, f2, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
            Paint paint = new Paint(3);
            paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            canvas.drawBitmap(bitmapCreateScaledBitmap, 0.0f, 0.0f, paint);
            return (this.$sharpenAmount <= 0.05f || bitmapCreateBitmap.getWidth() * bitmapCreateBitmap.getHeight() > 4000000) ? bitmapCreateBitmap : MediaStorageHelper.INSTANCE.applySimpleSharpen(bitmapCreateBitmap, RangesKt.coerceIn(this.$sharpenAmount, 0.0f, 1.0f));
        }
    }

    public final Object enhanceBitmap(Bitmap bitmap, float f, float f2, float f3, float f4, boolean z, Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(z, bitmap, f, f2, f4, f3, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap applySimpleSharpen(Bitmap src, float amount) {
        int width = src.getWidth();
        int height = src.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        src.getPixels(iArr, 0, width, 0, 0, width, height);
        float f = 0.65f * amount;
        float f2 = (4.0f * f) + 1.0f;
        boolean z = false;
        System.arraycopy(iArr, 0, iArr2, 0, i);
        int i2 = height - 1;
        int i3 = 1;
        while (i3 < i2) {
            int i4 = i3 * width;
            int i5 = width - 1;
            int i6 = 1;
            while (i6 < i5) {
                int i7 = i4 + i6;
                int i8 = iArr[i7];
                int i9 = iArr[i7 - width];
                int i10 = iArr[i7 + width];
                int i11 = iArr[i7 - 1];
                float f3 = f;
                int i12 = iArr[i7 + 1];
                int[] iArr3 = iArr;
                float f4 = f2;
                int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt((((i8 >>> 16) & 255) * f4) - ((((((i9 >>> 16) & 255) + ((i10 >>> 16) & 255)) + ((i11 >>> 16) & 255)) + ((i12 >>> 16) & 255)) * f3)), 0, 255);
                iArr2[i7] = RangesKt.coerceIn(MathKt.roundToInt(((i8 & 255) * f4) - (((((i9 & 255) + (i10 & 255)) + (i11 & 255)) + (i12 & 255)) * f3)), 0, 255) | (RangesKt.coerceIn(MathKt.roundToInt((((i8 >>> 8) & 255) * f4) - ((((((i9 >>> 8) & 255) + ((i10 >>> 8) & 255)) + ((i11 >>> 8) & 255)) + ((i12 >>> 8) & 255)) * f3)), 0, 255) << 8) | (((i8 >>> 24) & 255) << 24) | (iCoerceIn << 16);
                i6++;
                f = f3;
                z = false;
                iArr = iArr3;
                f2 = f4;
                i2 = i2;
            }
            i3++;
            i2 = i2;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }
}
