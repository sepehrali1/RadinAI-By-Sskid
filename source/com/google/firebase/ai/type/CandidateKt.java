package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Candidate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\f\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0002\u001a\f\u0010\b\u001a\u00020\u0006*\u00020\u0007H\u0002¨\u0006\t"}, d2 = {"convertUtf8IndexToUtf16", "", "content", "Lcom/google/firebase/ai/type/Content;", "originalIndex", "isAscii", "", "", "isTwoByte", "com.google.firebase-ai-logic-firebase-ai"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class CandidateKt {
    private static final boolean isAscii(char c) {
        return c < 128;
    }

    private static final boolean isTwoByte(char c) {
        return 128 <= c && c < 2048;
    }

    public static final int convertUtf8IndexToUtf16(Content content, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        if (i == 0) {
            return 0;
        }
        Iterator<Part> it = content.getParts().iterator();
        int length = 0;
        int i4 = 0;
        while (it.hasNext()) {
            String strAsTextOrNull = PartKt.asTextOrNull(it.next());
            if (strAsTextOrNull == null) {
                strAsTextOrNull = "";
            }
            int i5 = 0;
            while (i5 < strAsTextOrNull.length()) {
                Character.isHighSurrogate(strAsTextOrNull.charAt(i5));
                char cCharAt = strAsTextOrNull.charAt(i5);
                if (isAscii(cCharAt)) {
                    i2 = 1;
                } else if (isTwoByte(cCharAt)) {
                    i2 = 2;
                } else {
                    i2 = Character.isHighSurrogate(cCharAt) ? 4 : 3;
                }
                i4 += i2;
                if (Character.isHighSurrogate(cCharAt) && (i3 = i5 + 1) < strAsTextOrNull.length()) {
                    i5 = i3;
                }
                i5++;
                if (i4 >= i) {
                    return length + i5;
                }
            }
            length += strAsTextOrNull.length();
        }
        return i;
    }
}
