package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: RequestOptions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bB\u001d\b\u0017\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/google/firebase/ai/type/RequestOptions;", "", "timeout", "Lkotlin/time/Duration;", "endpoint", "", "apiVersion", "autoFunctionCallingTurnLimit", "", "customApiClientHeader", "<init>", "(JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "timeoutInMillis", "", "(JI)V", "getTimeout-UwyO8pc$com_google_firebase_ai_logic_firebase_ai", "()J", "J", "getEndpoint$com_google_firebase_ai_logic_firebase_ai", "()Ljava/lang/String;", "getApiVersion$com_google_firebase_ai_logic_firebase_ai", "getAutoFunctionCallingTurnLimit$com_google_firebase_ai_logic_firebase_ai", "()I", "getCustomApiClientHeader$com_google_firebase_ai_logic_firebase_ai", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RequestOptions {
    private final String apiVersion;
    private final int autoFunctionCallingTurnLimit;
    private final String customApiClientHeader;
    private final String endpoint;
    private final long timeout;

    public RequestOptions() {
        this(0L, 0, 3, null);
    }

    public RequestOptions(long j) {
        this(j, 0, 2, null);
    }

    public /* synthetic */ RequestOptions(long j, String str, String str2, int i, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, i, str3);
    }

    private RequestOptions(long j, String endpoint, String apiVersion, int i, String str) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
        this.timeout = j;
        this.endpoint = endpoint;
        this.apiVersion = apiVersion;
        this.autoFunctionCallingTurnLimit = i;
        this.customApiClientHeader = str;
    }

    /* JADX INFO: renamed from: getTimeout-UwyO8pc$com_google_firebase_ai_logic_firebase_ai, reason: not valid java name and from getter */
    public final long getTimeout() {
        return this.timeout;
    }

    public /* synthetic */ RequestOptions(long j, String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i2 & 2) != 0 ? "https://firebasevertexai.googleapis.com" : str, (i2 & 4) != 0 ? "v1beta" : str2, i, (i2 & 16) != 0 ? null : str3, null);
    }

    /* JADX INFO: renamed from: getEndpoint$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: getApiVersion$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getApiVersion() {
        return this.apiVersion;
    }

    /* JADX INFO: renamed from: getAutoFunctionCallingTurnLimit$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final int getAutoFunctionCallingTurnLimit() {
        return this.autoFunctionCallingTurnLimit;
    }

    /* JADX INFO: renamed from: getCustomApiClientHeader$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final String getCustomApiClientHeader() {
        return this.customApiClientHeader;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RequestOptions(long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            Duration.Companion companion = Duration.INSTANCE;
            j = Duration.m10765getInWholeMillisecondsimpl(DurationKt.toDuration(180, DurationUnit.SECONDS));
        }
        this(j, (i2 & 2) != 0 ? 10 : i);
    }

    public RequestOptions(long j, int i) {
        this(DurationKt.toDuration(j, DurationUnit.MILLISECONDS), null, null, i, null, 6, null);
    }
}
