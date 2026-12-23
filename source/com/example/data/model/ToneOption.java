package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinPersonalities.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/example/data/model/ToneOption;", "", "id", "", "labelFa", "labelEn", "instruction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLabelFa", "getLabelEn", "getInstruction", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class ToneOption {
    public static final int $stable = 0;
    private final String id;
    private final String instruction;
    private final String labelEn;
    private final String labelFa;

    public static /* synthetic */ ToneOption copy$default(ToneOption toneOption, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toneOption.id;
        }
        if ((i & 2) != 0) {
            str2 = toneOption.labelFa;
        }
        if ((i & 4) != 0) {
            str3 = toneOption.labelEn;
        }
        if ((i & 8) != 0) {
            str4 = toneOption.instruction;
        }
        return toneOption.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabelFa() {
        return this.labelFa;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabelEn() {
        return this.labelEn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInstruction() {
        return this.instruction;
    }

    public final ToneOption copy(String id, String labelFa, String labelEn, String instruction) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(labelFa, "labelFa");
        Intrinsics.checkNotNullParameter(labelEn, "labelEn");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        return new ToneOption(id, labelFa, labelEn, instruction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToneOption)) {
            return false;
        }
        ToneOption toneOption = (ToneOption) other;
        return Intrinsics.areEqual(this.id, toneOption.id) && Intrinsics.areEqual(this.labelFa, toneOption.labelFa) && Intrinsics.areEqual(this.labelEn, toneOption.labelEn) && Intrinsics.areEqual(this.instruction, toneOption.instruction);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.labelFa.hashCode()) * 31) + this.labelEn.hashCode()) * 31) + this.instruction.hashCode();
    }

    public String toString() {
        return "ToneOption(id=" + this.id + ", labelFa=" + this.labelFa + ", labelEn=" + this.labelEn + ", instruction=" + this.instruction + ")";
    }

    public ToneOption(String id, String labelFa, String labelEn, String instruction) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(labelFa, "labelFa");
        Intrinsics.checkNotNullParameter(labelEn, "labelEn");
        Intrinsics.checkNotNullParameter(instruction, "instruction");
        this.id = id;
        this.labelFa = labelFa;
        this.labelEn = labelEn;
        this.instruction = instruction;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabelFa() {
        return this.labelFa;
    }

    public final String getLabelEn() {
        return this.labelEn;
    }

    public final String getInstruction() {
        return this.instruction;
    }
}
