package androidx.compose.foundation.layout;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Density;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@LayoutScopeMarker
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\u0016H&J\u0017\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H&¢\u0006\u0004\b\u001c\u0010\u0011J\u0012\u0010\u001a\u001a\u00020\r2\b\b\u0001\u0010\u0015\u001a\u00020\u0016H&J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0017H&¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u000fH&¢\u0006\u0004\b \u0010\u0011J\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000fH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000fH&¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010%\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000fH&¢\u0006\u0004\b&\u0010\u0011J\u001f\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0013H\u0017¢\u0006\u0004\b*\u0010+R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010,\u001a\u00020\u0013*\u00020-8VX\u0097\u0004¢\u0006\f\u0012\u0004\b.\u0010\u000b\u001a\u0004\b/\u00100R\u001e\u0010,\u001a\u00020\u0013*\u00020\u00168VX\u0097\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0011\u001a\u0004\b/\u00101R\u001e\u0010,\u001a\u00020\u0013*\u0002028VX\u0097\u0004¢\u0006\f\u0012\u0004\b.\u00103\u001a\u0004\b/\u00104ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00065À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/GridConfigurationScope;", "Landroidx/compose/ui/unit/Density;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "getConstraints-msEJaDk", "()J", "flow", "Landroidx/compose/foundation/layout/GridFlow;", "getFlow-ITJdzs4", "()I", "setFlow-4t4_IgM", "(I)V", "column", "", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/unit/Dp;", "column-0680j_4", "(F)V", "weight", "Landroidx/compose/foundation/layout/Fr;", "column-XZblgos", "percentage", "", "Landroidx/compose/foundation/layout/GridTrackSize;", "column-118E5d0", "(J)V", "row", "row-0680j_4", "row-XZblgos", "row-118E5d0", "gap", "all", "gap-0680j_4", "gap-YgX7TsA", "(FF)V", "columnGap", "columnGap-0680j_4", "rowGap", "rowGap-0680j_4", "minmax", "min", "max", "minmax-1z8F7YY", "(FF)J", "fr", "", "getFr-9P9H2UQ$annotations", "getFr-9P9H2UQ", "(I)F", "(F)F", "", "(D)V", "(D)F", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface GridConfigurationScope extends Density {
    /* JADX INFO: renamed from: getFr-9P9H2UQ$annotations, reason: not valid java name */
    static /* synthetic */ void m933getFr9P9H2UQ$annotations(double d) {
    }

    /* JADX INFO: renamed from: getFr-9P9H2UQ$annotations, reason: not valid java name */
    static /* synthetic */ void m934getFr9P9H2UQ$annotations(float f) {
    }

    /* JADX INFO: renamed from: getFr-9P9H2UQ$annotations, reason: not valid java name */
    static /* synthetic */ void m935getFr9P9H2UQ$annotations(int i) {
    }

    void column(float percentage);

    /* JADX INFO: renamed from: column-0680j_4, reason: not valid java name */
    void mo936column0680j_4(float size);

    /* JADX INFO: renamed from: column-118E5d0, reason: not valid java name */
    void mo937column118E5d0(long size);

    /* JADX INFO: renamed from: column-XZblgos, reason: not valid java name */
    void mo938columnXZblgos(float weight);

    /* JADX INFO: renamed from: columnGap-0680j_4, reason: not valid java name */
    void mo939columnGap0680j_4(float gap);

    /* JADX INFO: renamed from: gap-0680j_4, reason: not valid java name */
    void mo940gap0680j_4(float all);

    /* JADX INFO: renamed from: gap-YgX7TsA, reason: not valid java name */
    void mo941gapYgX7TsA(float row, float column);

    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    long mo942getConstraintsmsEJaDk();

    /* JADX INFO: renamed from: getFlow-ITJdzs4, reason: not valid java name */
    int mo943getFlowITJdzs4();

    void row(float percentage);

    /* JADX INFO: renamed from: row-0680j_4, reason: not valid java name */
    void mo948row0680j_4(float size);

    /* JADX INFO: renamed from: row-118E5d0, reason: not valid java name */
    void mo949row118E5d0(long size);

    /* JADX INFO: renamed from: row-XZblgos, reason: not valid java name */
    void mo950rowXZblgos(float weight);

    /* JADX INFO: renamed from: rowGap-0680j_4, reason: not valid java name */
    void mo951rowGap0680j_4(float gap);

    /* JADX INFO: renamed from: setFlow-4t4_IgM, reason: not valid java name */
    void mo952setFlow4t4_IgM(int i);

    /* JADX INFO: renamed from: minmax-1z8F7YY, reason: not valid java name */
    default long m947minmax1z8F7YY(float min, float max) {
        return GridTrackSize.INSTANCE.m991MinMax1z8F7YY(min, max);
    }

    /* JADX INFO: renamed from: getFr-9P9H2UQ, reason: not valid java name */
    default float m946getFr9P9H2UQ(int i) {
        return Fr.m927constructorimpl(i);
    }

    /* JADX INFO: renamed from: getFr-9P9H2UQ, reason: not valid java name */
    default float m945getFr9P9H2UQ(float f) {
        return Fr.m927constructorimpl(f);
    }

    /* JADX INFO: renamed from: getFr-9P9H2UQ, reason: not valid java name */
    default float m944getFr9P9H2UQ(double d) {
        return Fr.m927constructorimpl((float) d);
    }
}
