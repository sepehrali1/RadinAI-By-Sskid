package com.google.firebase.ai.ondevice.interop;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GenerateContentResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B3\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/google/firebase/ai/ondevice/interop/GenerateContentResponse;", "", "candidates", "", "Lcom/google/firebase/ai/ondevice/interop/Candidate;", "modelVersion", "", "thoughtProcess", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getCandidates", "()Ljava/util/List;", "getModelVersion", "()Ljava/lang/String;", "getThoughtProcess", "com.google.firebase-ai-logic-firebase-ai-ondevice-interop"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerateContentResponse {
    private final List<Candidate> candidates;
    private final String modelVersion;
    private final List<Candidate> thoughtProcess;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenerateContentResponse(List<Candidate> candidates) {
        this(candidates, null, null, 6, null);
        Intrinsics.checkNotNullParameter(candidates, "candidates");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GenerateContentResponse(List<Candidate> candidates, String str) {
        this(candidates, str, null, 4, null);
        Intrinsics.checkNotNullParameter(candidates, "candidates");
    }

    public GenerateContentResponse(List<Candidate> candidates, String str, List<Candidate> thoughtProcess) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(thoughtProcess, "thoughtProcess");
        this.candidates = candidates;
        this.modelVersion = str;
        this.thoughtProcess = thoughtProcess;
    }

    public final List<Candidate> getCandidates() {
        return this.candidates;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public /* synthetic */ GenerateContentResponse(List list, String str, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<Candidate> getThoughtProcess() {
        return this.thoughtProcess;
    }
}
