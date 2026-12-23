package com.example.util;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: ReferralHashUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/example/util/ReferralHashUtil;", "", "<init>", "()V", "normalize", "", "raw", "sha256Hex", "maskCodeHint", "formatRemainingHms", "millis", "", "formatRemainingDaysHours", "isFa", "", "formatDate", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ReferralHashUtil {
    public static final int $stable = 0;
    public static final ReferralHashUtil INSTANCE = new ReferralHashUtil();

    private ReferralHashUtil() {
    }

    public final String normalize(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String string = StringsKt.trim((CharSequence) raw).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String sha256Hex(String raw) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strNormalize = normalize(raw);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strNormalize.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.util.ReferralHashUtil$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReferralHashUtil.sha256Hex$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    static final CharSequence sha256Hex$lambda$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String maskCodeHint(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strNormalize = normalize(raw);
        if (strNormalize.length() <= 4) {
            return "****";
        }
        if (strNormalize.length() <= 7) {
            return StringsKt.take(strNormalize, 2) + "****" + StringsKt.takeLast(strNormalize, 1);
        }
        return StringsKt.take(strNormalize, 3) + "-****-" + StringsKt.takeLast(strNormalize, 2);
    }

    public final String formatRemainingHms(long millis) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(millis, 0L) / 1000;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCoerceAtLeast / 3600), Long.valueOf((jCoerceAtLeast % 3600) / 60), Long.valueOf(jCoerceAtLeast % 60)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String formatRemainingDaysHours(long millis, boolean isFa) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(millis, 0L);
        long j = jCoerceAtLeast / 86400000;
        long j2 = (jCoerceAtLeast % 86400000) / DurationKt.MILLIS_IN_HOUR;
        long j3 = (jCoerceAtLeast % DurationKt.MILLIS_IN_HOUR) / 60000;
        if (isFa) {
            if (j > 0) {
                return j + " روز و " + j2 + " ساعت";
            }
            return j2 + " ساعت و " + j3 + " دقیقه";
        }
        if (j > 0) {
            return j + "d " + j2 + "h";
        }
        return j2 + "h " + j3 + "m";
    }

    public final String formatDate(long millis) {
        if (millis <= 0) {
            return "—";
        }
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
