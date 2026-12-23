package coil.compose;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ContentPainterModifier.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B1\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010(\u001a\u00020)*\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u001c\u00101\u001a\u000202*\u0002032\u0006\u0010+\u001a\u0002042\u0006\u00105\u001a\u000202H\u0016J\u001c\u00106\u001a\u000202*\u0002032\u0006\u0010+\u001a\u0002042\u0006\u00105\u001a\u000202H\u0016J\u001c\u00107\u001a\u000202*\u0002032\u0006\u0010+\u001a\u0002042\u0006\u00108\u001a\u000202H\u0016J\u001c\u00109\u001a\u000202*\u0002032\u0006\u0010+\u001a\u0002042\u0006\u00108\u001a\u000202H\u0016J\u0017\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020.2\u0006\u0010-\u001a\u00020.H\u0002¢\u0006\u0004\b@\u0010>J\f\u0010A\u001a\u00020B*\u00020CH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006D"}, d2 = {"Lcoil/compose/ContentPainterNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "getPainter", "()Landroidx/compose/ui/graphics/painter/Painter;", "setPainter", "(Landroidx/compose/ui/graphics/painter/Painter;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "setAlignment", "(Landroidx/compose/ui/Alignment;)V", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "setContentScale", "(Landroidx/compose/ui/layout/ContentScale;)V", "getAlpha", "()F", "setAlpha", "(F)V", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "maxIntrinsicWidth", "minIntrinsicHeight", "width", "maxIntrinsicHeight", "calculateScaledSize", "Landroidx/compose/ui/geometry/Size;", "dstSize", "calculateScaledSize-E7KxVPU", "(J)J", "modifyConstraints", "modifyConstraints-ZezNO4M", "draw", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "coil-compose-base_release"}, k = 1, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ContentPainterNode extends Modifier.Node implements DrawModifierNode, LayoutModifierNode {
    public static final int $stable = 8;
    private Alignment alignment;
    private float alpha;
    private ColorFilter colorFilter;
    private ContentScale contentScale;
    private Painter painter;

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final Painter getPainter() {
        return this.painter;
    }

    public final void setPainter(Painter painter) {
        this.painter = painter;
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }

    public final ContentScale getContentScale() {
        return this.contentScale;
    }

    public final void setContentScale(ContentScale contentScale) {
        this.contentScale = contentScale;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }

    public ContentPainterNode(Painter painter, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.painter = painter;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = colorFilter;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo66measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableMo6782measureBRTryo0 = measurable.mo6782measureBRTryo0(m8593modifyConstraintsZezNO4M(j));
        return MeasureScope.layout$default(measureScope, placeableMo6782measureBRTryo0.getWidth(), placeableMo6782measureBRTryo0.getHeight(), null, new Function1() { // from class: coil.compose.ContentPainterNode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContentPainterNode.measure_3p2s80s$lambda$0(placeableMo6782measureBRTryo0, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    static final Unit measure_3p2s80s$lambda$0(Placeable placeable, Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.painter.getIntrinsicSize() != Size.INSTANCE.m5144getUnspecifiedNHjbRc()) {
            int iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicWidth(Constraints.m8076getMaxHeightimpl(m8593modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i, 7, null))));
            return Math.max(MathKt.roundToInt(Size.m5136getWidthimpl(m8592calculateScaledSizeE7KxVPU(SizeKt.Size(iMinIntrinsicWidth, i)))), iMinIntrinsicWidth);
        }
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.painter.getIntrinsicSize() != Size.INSTANCE.m5144getUnspecifiedNHjbRc()) {
            int iMaxIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(Constraints.m8076getMaxHeightimpl(m8593modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i, 7, null))));
            return Math.max(MathKt.roundToInt(Size.m5136getWidthimpl(m8592calculateScaledSizeE7KxVPU(SizeKt.Size(iMaxIntrinsicWidth, i)))), iMaxIntrinsicWidth);
        }
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.painter.getIntrinsicSize() != Size.INSTANCE.m5144getUnspecifiedNHjbRc()) {
            int iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicHeight(Constraints.m8077getMaxWidthimpl(m8593modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i, 0, 0, 13, null))));
            return Math.max(MathKt.roundToInt(Size.m5133getHeightimpl(m8592calculateScaledSizeE7KxVPU(SizeKt.Size(i, iMinIntrinsicHeight)))), iMinIntrinsicHeight);
        }
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (this.painter.getIntrinsicSize() != Size.INSTANCE.m5144getUnspecifiedNHjbRc()) {
            int iMaxIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(Constraints.m8077getMaxWidthimpl(m8593modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i, 0, 0, 13, null))));
            return Math.max(MathKt.roundToInt(Size.m5133getHeightimpl(m8592calculateScaledSizeE7KxVPU(SizeKt.Size(i, iMaxIntrinsicHeight)))), iMaxIntrinsicHeight);
        }
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    /* JADX INFO: renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m8592calculateScaledSizeE7KxVPU(long dstSize) {
        if (Size.m5138isEmptyimpl(dstSize)) {
            return Size.INSTANCE.m5145getZeroNHjbRc();
        }
        long intrinsicSize = this.painter.getIntrinsicSize();
        if (intrinsicSize == Size.INSTANCE.m5144getUnspecifiedNHjbRc()) {
            return dstSize;
        }
        float fM5136getWidthimpl = Size.m5136getWidthimpl(intrinsicSize);
        if (Float.isInfinite(fM5136getWidthimpl) || Float.isNaN(fM5136getWidthimpl)) {
            fM5136getWidthimpl = Size.m5136getWidthimpl(dstSize);
        }
        float fM5133getHeightimpl = Size.m5133getHeightimpl(intrinsicSize);
        if (Float.isInfinite(fM5133getHeightimpl) || Float.isNaN(fM5133getHeightimpl)) {
            fM5133getHeightimpl = Size.m5133getHeightimpl(dstSize);
        }
        long jSize = SizeKt.Size(fM5136getWidthimpl, fM5133getHeightimpl);
        long jMo6775computeScaleFactorH7hwNQA = this.contentScale.mo6775computeScaleFactorH7hwNQA(jSize, dstSize);
        float fM6898getScaleXimpl = ScaleFactor.m6898getScaleXimpl(jMo6775computeScaleFactorH7hwNQA);
        if (!Float.isInfinite(fM6898getScaleXimpl) && !Float.isNaN(fM6898getScaleXimpl)) {
            float fM6899getScaleYimpl = ScaleFactor.m6899getScaleYimpl(jMo6775computeScaleFactorH7hwNQA);
            if (!Float.isInfinite(fM6899getScaleYimpl) && !Float.isNaN(fM6899getScaleYimpl)) {
                return ScaleFactorKt.m6914timesmw2e94(jMo6775computeScaleFactorH7hwNQA, jSize);
            }
        }
        return dstSize;
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m8593modifyConstraintsZezNO4M(long constraints) {
        float fM8079getMinWidthimpl;
        int iM8078getMinHeightimpl;
        float fM8622constrainHeightK40F9xA;
        boolean zM8075getHasFixedWidthimpl = Constraints.m8075getHasFixedWidthimpl(constraints);
        boolean zM8074getHasFixedHeightimpl = Constraints.m8074getHasFixedHeightimpl(constraints);
        if (!zM8075getHasFixedWidthimpl || !zM8074getHasFixedHeightimpl) {
            boolean z = Constraints.m8073getHasBoundedWidthimpl(constraints) && Constraints.m8072getHasBoundedHeightimpl(constraints);
            long intrinsicSize = this.painter.getIntrinsicSize();
            if (intrinsicSize != Size.INSTANCE.m5144getUnspecifiedNHjbRc()) {
                if (z && (zM8075getHasFixedWidthimpl || zM8074getHasFixedHeightimpl)) {
                    fM8079getMinWidthimpl = Constraints.m8077getMaxWidthimpl(constraints);
                    iM8078getMinHeightimpl = Constraints.m8076getMaxHeightimpl(constraints);
                } else {
                    float fM5136getWidthimpl = Size.m5136getWidthimpl(intrinsicSize);
                    float fM5133getHeightimpl = Size.m5133getHeightimpl(intrinsicSize);
                    fM8079getMinWidthimpl = (Float.isInfinite(fM5136getWidthimpl) || Float.isNaN(fM5136getWidthimpl)) ? Constraints.m8079getMinWidthimpl(constraints) : UtilsKt.m8623constrainWidthK40F9xA(constraints, fM5136getWidthimpl);
                    if (Float.isInfinite(fM5133getHeightimpl) || Float.isNaN(fM5133getHeightimpl)) {
                        iM8078getMinHeightimpl = Constraints.m8078getMinHeightimpl(constraints);
                    } else {
                        fM8622constrainHeightK40F9xA = UtilsKt.m8622constrainHeightK40F9xA(constraints, fM5133getHeightimpl);
                    }
                    long jM8592calculateScaledSizeE7KxVPU = m8592calculateScaledSizeE7KxVPU(SizeKt.Size(fM8079getMinWidthimpl, fM8622constrainHeightK40F9xA));
                    return Constraints.m8067copyZbe2FdA$default(constraints, ConstraintsKt.m8094constrainWidthK40F9xA(constraints, MathKt.roundToInt(Size.m5136getWidthimpl(jM8592calculateScaledSizeE7KxVPU))), 0, ConstraintsKt.m8093constrainHeightK40F9xA(constraints, MathKt.roundToInt(Size.m5133getHeightimpl(jM8592calculateScaledSizeE7KxVPU))), 0, 10, null);
                }
                fM8622constrainHeightK40F9xA = iM8078getMinHeightimpl;
                long jM8592calculateScaledSizeE7KxVPU2 = m8592calculateScaledSizeE7KxVPU(SizeKt.Size(fM8079getMinWidthimpl, fM8622constrainHeightK40F9xA));
                return Constraints.m8067copyZbe2FdA$default(constraints, ConstraintsKt.m8094constrainWidthK40F9xA(constraints, MathKt.roundToInt(Size.m5136getWidthimpl(jM8592calculateScaledSizeE7KxVPU2))), 0, ConstraintsKt.m8093constrainHeightK40F9xA(constraints, MathKt.roundToInt(Size.m5133getHeightimpl(jM8592calculateScaledSizeE7KxVPU2))), 0, 10, null);
            }
            if (z) {
                return Constraints.m8067copyZbe2FdA$default(constraints, Constraints.m8077getMaxWidthimpl(constraints), 0, Constraints.m8076getMaxHeightimpl(constraints), 0, 10, null);
            }
        }
        return constraints;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        long jM8592calculateScaledSizeE7KxVPU = m8592calculateScaledSizeE7KxVPU(contentDrawScope.mo5886getSizeNHjbRc());
        long jMo4735alignKFBX0sM = this.alignment.mo4735alignKFBX0sM(UtilsKt.m8625toIntSizeuvyYCjk(jM8592calculateScaledSizeE7KxVPU), UtilsKt.m8625toIntSizeuvyYCjk(contentDrawScope.mo5886getSizeNHjbRc()), contentDrawScope.getLayoutDirection());
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        float fM8244component1impl = IntOffset.m8244component1impl(jMo4735alignKFBX0sM);
        float fM8245component2impl = IntOffset.m8245component2impl(jMo4735alignKFBX0sM);
        contentDrawScope2.getDrawContext().getTransform().translate(fM8244component1impl, fM8245component2impl);
        this.painter.m6012drawx_KDEd0(contentDrawScope2, jM8592calculateScaledSizeE7KxVPU, this.alpha, this.colorFilter);
        contentDrawScope2.getDrawContext().getTransform().translate(-fM8244component1impl, -fM8245component2impl);
        contentDrawScope.drawContent();
    }
}
