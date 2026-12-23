package com.google.firebase.firestore.pipeline;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: options.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H\u0010¢\u0006\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/firestore/pipeline/RawOptions;", "Lcom/google/firebase/firestore/pipeline/AbstractOptions;", Values.RESERVED_REGEX_OPTIONS_KEY, "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "<init>", "(Lcom/google/firebase/firestore/pipeline/InternalOptions;)V", "self", "self$com_google_firebase_firebase_firestore", "Companion", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RawOptions extends AbstractOptions<RawOptions> {
    public static final RawOptions DEFAULT = new RawOptions(InternalOptions.EMPTY);

    private RawOptions(InternalOptions internalOptions) {
        super(internalOptions);
    }

    @Override // com.google.firebase.firestore.pipeline.AbstractOptions
    public RawOptions self$com_google_firebase_firebase_firestore(InternalOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new RawOptions(options);
    }
}
