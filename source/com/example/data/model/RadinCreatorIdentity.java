package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/example/data/model/RadinCreatorIdentity;", "", "<init>", "()V", "DEFAULT_CREATOR_NAME", "", "DEFAULT_CREATOR_TELEGRAM", "DEFAULT_OFFICIAL_REPLY", "TELEGRAM_HANDLE_REGEX", "Lkotlin/text/Regex;", "normalizedHandle", "raw", "formattedHandle", "telegramUrlOrNull", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinCreatorIdentity {
    public static final int $stable = 0;
    public static final String DEFAULT_CREATOR_NAME = "رادین اسدزاده";
    public static final String DEFAULT_CREATOR_TELEGRAM = "@XXXXXREDF7";
    public static final String DEFAULT_OFFICIAL_REPLY = "سلام! 🐆 من RADIN BOT هستم؛ دستیار هوشمند و استودیوی خلاق شما با هویت پلنگ آبی نئونی.\nسازنده و توسعه\u200cدهنده من رادین اسدزاده است.\nآیدی تلگرام سازنده: @XXXXXREDF7\nاو خالق، طراح و برنامه\u200cنویس RADIN BOT است.\nبرای ارتباط با سازنده، پشتیبانی، پیشنهاد یا گزارش مشکلات می\u200cتوانید از طریق آیدی تلگرام بالا اقدام کنید.\nTHINK SMARTER. WITH RADIN.";
    public static final RadinCreatorIdentity INSTANCE = new RadinCreatorIdentity();
    private static final Regex TELEGRAM_HANDLE_REGEX = new Regex("^[A-Za-z][A-Za-z0-9_]{3,31}$");

    private RadinCreatorIdentity() {
    }

    public final String normalizedHandle(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        return StringsKt.removePrefix(StringsKt.trim((CharSequence) raw).toString(), (CharSequence) "@");
    }

    public final String formattedHandle(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strNormalizedHandle = normalizedHandle(raw);
        return StringsKt.isBlank(strNormalizedHandle) ? DEFAULT_CREATOR_TELEGRAM : "@" + strNormalizedHandle;
    }

    public final String telegramUrlOrNull(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strNormalizedHandle = normalizedHandle(raw);
        if (TELEGRAM_HANDLE_REGEX.matches(strNormalizedHandle)) {
            return "https://t.me/" + strNormalizedHandle;
        }
        return null;
    }
}
