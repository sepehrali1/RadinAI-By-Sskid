package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", "target", "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m7736updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM7568getLengthimpl;
        int iM7570getMinimpl = TextRange.m7570getMinimpl(j);
        int iM7569getMaximpl = TextRange.m7569getMaximpl(j);
        if (TextRange.m7574intersects5zctL8(j2, j)) {
            if (TextRange.m7562contains5zctL8(j2, j)) {
                iM7570getMinimpl = TextRange.m7570getMinimpl(j2);
                iM7569getMaximpl = iM7570getMinimpl;
            } else {
                if (TextRange.m7562contains5zctL8(j, j2)) {
                    iM7568getLengthimpl = TextRange.m7568getLengthimpl(j2);
                } else if (TextRange.m7563containsimpl(j2, iM7570getMinimpl)) {
                    iM7570getMinimpl = TextRange.m7570getMinimpl(j2);
                    iM7568getLengthimpl = TextRange.m7568getLengthimpl(j2);
                } else {
                    iM7569getMaximpl = TextRange.m7570getMinimpl(j2);
                }
                iM7569getMaximpl -= iM7568getLengthimpl;
            }
        } else if (iM7569getMaximpl > TextRange.m7570getMinimpl(j2)) {
            iM7570getMinimpl -= TextRange.m7568getLengthimpl(j2);
            iM7568getLengthimpl = TextRange.m7568getLengthimpl(j2);
            iM7569getMaximpl -= iM7568getLengthimpl;
        }
        return TextRangeKt.TextRange(iM7570getMinimpl, iM7569getMaximpl);
    }
}
