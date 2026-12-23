package kotlin.collections;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;

/* JADX INFO: compiled from: UByteValueSet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\t\bF¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0080\u0004¢\u0006\u0004\b\n\u0010\u000bR\u000f\u0010\u0004\u001a\u00020\u0005X\u0082\u0084\b¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lkotlin/collections/UByteValueSet;", "", "<init>", "()V", "words", "", "add", "", Values.VECTOR_MAP_VECTORS_KEY, "Lkotlin/UByte;", "add-7apg3OU", "(B)Z", "kotlin-stdlib"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class UByteValueSet {
    private final long[] words = new long[4];

    /* JADX INFO: renamed from: add-7apg3OU, reason: not valid java name */
    public final boolean m9821add7apg3OU(byte value) {
        long j = 1 << (value & 63);
        int i = (value & 255) >> 6;
        long[] jArr = this.words;
        long j2 = jArr[i];
        if ((j2 & j) != 0) {
            return false;
        }
        jArr[i] = j2 | j;
        return true;
    }
}
