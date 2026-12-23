package com.example.data.remote;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: GeminiEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"TAG", "", "PRIMARY_TIMEOUT_MS", "", "FALLBACK_TIMEOUT_MS", "IMAGE_TIMEOUT_MS", "DEEP_TIMEOUT_MS", "TRANSIENT_HTTP_REGEX", "Lkotlin/text/Regex;", "NON_TRANSIENT_HTTP_REGEX", "TRANSIENT_PHRASES", "", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GeminiEngineKt {
    private static final long DEEP_TIMEOUT_MS = 60000;
    private static final long FALLBACK_TIMEOUT_MS = 35000;
    private static final long IMAGE_TIMEOUT_MS = 65000;
    private static final long PRIMARY_TIMEOUT_MS = 25000;
    private static final String TAG = "GeminiEngine";
    private static final Regex TRANSIENT_HTTP_REGEX = new Regex("\\b(?:429|503|504)\\b");
    private static final Regex NON_TRANSIENT_HTTP_REGEX = new Regex("\\b(?:400|401|403)\\b");
    private static final List<String> TRANSIENT_PHRASES = CollectionsKt.listOf((Object[]) new String[]{"unavailable", "overloaded", "high demand", "resource exhausted", "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"});
}
