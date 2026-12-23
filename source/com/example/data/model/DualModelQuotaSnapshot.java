package com.example.data.model;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\bH\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bã\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\t\u0010E\u001a\u00020\tHÆ\u0003J\t\u0010F\u001a\u00020\u000bHÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\t\u0010K\u001a\u00020\tHÆ\u0003J\t\u0010L\u001a\u00020\u000bHÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\t\u0010N\u001a\u00020\u0014HÆ\u0003J\t\u0010O\u001a\u00020\u000bHÆ\u0003J\t\u0010P\u001a\u00020\u000bHÆ\u0003J\t\u0010Q\u001a\u00020\u000bHÆ\u0003J\t\u0010R\u001a\u00020\u0014HÆ\u0003J\t\u0010S\u001a\u00020\u0014HÆ\u0003J\t\u0010T\u001a\u00020\u0014HÆ\u0003J\t\u0010U\u001a\u00020\u0006HÆ\u0003J\t\u0010V\u001a\u00020\u0006HÆ\u0003Jå\u0001\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u0006HÆ\u0001J\u0014\u0010X\u001a\u00020\u00142\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Z\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010[\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0011\u0010\u0012\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u0011\u0010\u0017\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0011\u0010\u0018\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u00101R\u0011\u0010\u0019\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u00101R\u0011\u0010\u001a\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u00101R\u0011\u0010\u001b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0011\u00107\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b8\u00101R\u0011\u00109\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b:\u0010 R\u0011\u0010;\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b<\u0010 R\u0011\u0010=\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b>\u0010&R\u0011\u0010?\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b@\u0010(Ê\u0001\f\b]\u0012\b\b^\u0012\u0004\b\u0003\u0010\u0002¨\u0006\\"}, d2 = {"Lcom/example/data/model/DualModelQuotaSnapshot;", "", "model1Id", "", "model1Name", "model1Used", "", "model1Limit", "model1Status", "Lcom/example/data/model/ModelSlotStatus;", "model1RemainingMs", "", "model2Id", "model2Name", "model2Used", "model2Limit", "model2Status", "model2RemainingMs", "activeSlot", "trialActive", "", "trialStartedMs", "trialEndsMs", "trialRemainingMs", "isUnlimited", "isAdmin", "isSuspended", "cooldownHours", "totalMessagesUsed", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILcom/example/data/model/ModelSlotStatus;JLjava/lang/String;Ljava/lang/String;IILcom/example/data/model/ModelSlotStatus;JIZJJJZZZII)V", "getModel1Id", "()Ljava/lang/String;", "getModel1Name", "getModel1Used", "()I", "getModel1Limit", "getModel1Status", "()Lcom/example/data/model/ModelSlotStatus;", "getModel1RemainingMs", "()J", "getModel2Id", "getModel2Name", "getModel2Used", "getModel2Limit", "getModel2Status", "getModel2RemainingMs", "getActiveSlot", "getTrialActive", "()Z", "getTrialStartedMs", "getTrialEndsMs", "getTrialRemainingMs", "getCooldownHours", "getTotalMessagesUsed", "bothInCooldown", "getBothInCooldown", "activeModelId", "getActiveModelId", "activeModelName", "getActiveModelName", "activeStatus", "getActiveStatus", "soonestCooldownMs", "getSoonestCooldownMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class DualModelQuotaSnapshot {
    public static final int $stable = 0;
    private final int activeSlot;
    private final int cooldownHours;
    private final boolean isAdmin;
    private final boolean isSuspended;
    private final boolean isUnlimited;
    private final String model1Id;
    private final int model1Limit;
    private final String model1Name;
    private final long model1RemainingMs;
    private final ModelSlotStatus model1Status;
    private final int model1Used;
    private final String model2Id;
    private final int model2Limit;
    private final String model2Name;
    private final long model2RemainingMs;
    private final ModelSlotStatus model2Status;
    private final int model2Used;
    private final int totalMessagesUsed;
    private final boolean trialActive;
    private final long trialEndsMs;
    private final long trialRemainingMs;
    private final long trialStartedMs;

    public DualModelQuotaSnapshot() {
        this(null, null, 0, 0, null, 0L, null, null, 0, 0, null, 0L, 0, false, 0L, 0L, 0L, false, false, false, 0, 0, 4194303, null);
    }

    public static /* synthetic */ DualModelQuotaSnapshot copy$default(DualModelQuotaSnapshot dualModelQuotaSnapshot, String str, String str2, int i, int i2, ModelSlotStatus modelSlotStatus, long j, String str3, String str4, int i3, int i4, ModelSlotStatus modelSlotStatus2, long j2, int i5, boolean z, long j3, long j4, long j5, boolean z2, boolean z3, boolean z4, int i6, int i7, int i8, Object obj) {
        int i9;
        int i10;
        String str5 = (i8 & 1) != 0 ? dualModelQuotaSnapshot.model1Id : str;
        String str6 = (i8 & 2) != 0 ? dualModelQuotaSnapshot.model1Name : str2;
        int i11 = (i8 & 4) != 0 ? dualModelQuotaSnapshot.model1Used : i;
        int i12 = (i8 & 8) != 0 ? dualModelQuotaSnapshot.model1Limit : i2;
        ModelSlotStatus modelSlotStatus3 = (i8 & 16) != 0 ? dualModelQuotaSnapshot.model1Status : modelSlotStatus;
        long j6 = (i8 & 32) != 0 ? dualModelQuotaSnapshot.model1RemainingMs : j;
        String str7 = (i8 & 64) != 0 ? dualModelQuotaSnapshot.model2Id : str3;
        String str8 = (i8 & 128) != 0 ? dualModelQuotaSnapshot.model2Name : str4;
        int i13 = (i8 & 256) != 0 ? dualModelQuotaSnapshot.model2Used : i3;
        int i14 = (i8 & 512) != 0 ? dualModelQuotaSnapshot.model2Limit : i4;
        ModelSlotStatus modelSlotStatus4 = (i8 & 1024) != 0 ? dualModelQuotaSnapshot.model2Status : modelSlotStatus2;
        long j7 = (i8 & 2048) != 0 ? dualModelQuotaSnapshot.model2RemainingMs : j2;
        String str9 = str5;
        int i15 = (i8 & 4096) != 0 ? dualModelQuotaSnapshot.activeSlot : i5;
        boolean z5 = (i8 & 8192) != 0 ? dualModelQuotaSnapshot.trialActive : z;
        long j8 = (i8 & 16384) != 0 ? dualModelQuotaSnapshot.trialStartedMs : j3;
        long j9 = (i8 & 32768) != 0 ? dualModelQuotaSnapshot.trialEndsMs : j4;
        long j10 = (i8 & 65536) != 0 ? dualModelQuotaSnapshot.trialRemainingMs : j5;
        boolean z6 = (i8 & 131072) != 0 ? dualModelQuotaSnapshot.isUnlimited : z2;
        boolean z7 = (i8 & 262144) != 0 ? dualModelQuotaSnapshot.isAdmin : z3;
        boolean z8 = z6;
        boolean z9 = (i8 & 524288) != 0 ? dualModelQuotaSnapshot.isSuspended : z4;
        int i16 = (i8 & 1048576) != 0 ? dualModelQuotaSnapshot.cooldownHours : i6;
        if ((i8 & 2097152) != 0) {
            i10 = i16;
            i9 = dualModelQuotaSnapshot.totalMessagesUsed;
        } else {
            i9 = i7;
            i10 = i16;
        }
        return dualModelQuotaSnapshot.copy(str9, str6, i11, i12, modelSlotStatus3, j6, str7, str8, i13, i14, modelSlotStatus4, j7, i15, z5, j8, j9, j10, z8, z7, z9, i10, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getModel1Id() {
        return this.model1Id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getModel2Limit() {
        return this.model2Limit;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final ModelSlotStatus getModel2Status() {
        return this.model2Status;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getModel2RemainingMs() {
        return this.model2RemainingMs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getActiveSlot() {
        return this.activeSlot;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getTrialActive() {
        return this.trialActive;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getTrialStartedMs() {
        return this.trialStartedMs;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final long getTrialEndsMs() {
        return this.trialEndsMs;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getTrialRemainingMs() {
        return this.trialRemainingMs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsUnlimited() {
        return this.isUnlimited;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsAdmin() {
        return this.isAdmin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel1Name() {
        return this.model1Name;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsSuspended() {
        return this.isSuspended;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getCooldownHours() {
        return this.cooldownHours;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getTotalMessagesUsed() {
        return this.totalMessagesUsed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getModel1Used() {
        return this.model1Used;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getModel1Limit() {
        return this.model1Limit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ModelSlotStatus getModel1Status() {
        return this.model1Status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getModel1RemainingMs() {
        return this.model1RemainingMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModel2Id() {
        return this.model2Id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModel2Name() {
        return this.model2Name;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getModel2Used() {
        return this.model2Used;
    }

    public final DualModelQuotaSnapshot copy(String model1Id, String model1Name, int model1Used, int model1Limit, ModelSlotStatus model1Status, long model1RemainingMs, String model2Id, String model2Name, int model2Used, int model2Limit, ModelSlotStatus model2Status, long model2RemainingMs, int activeSlot, boolean trialActive, long trialStartedMs, long trialEndsMs, long trialRemainingMs, boolean isUnlimited, boolean isAdmin, boolean isSuspended, int cooldownHours, int totalMessagesUsed) {
        Intrinsics.checkNotNullParameter(model1Id, "model1Id");
        Intrinsics.checkNotNullParameter(model1Name, "model1Name");
        Intrinsics.checkNotNullParameter(model1Status, "model1Status");
        Intrinsics.checkNotNullParameter(model2Id, "model2Id");
        Intrinsics.checkNotNullParameter(model2Name, "model2Name");
        Intrinsics.checkNotNullParameter(model2Status, "model2Status");
        return new DualModelQuotaSnapshot(model1Id, model1Name, model1Used, model1Limit, model1Status, model1RemainingMs, model2Id, model2Name, model2Used, model2Limit, model2Status, model2RemainingMs, activeSlot, trialActive, trialStartedMs, trialEndsMs, trialRemainingMs, isUnlimited, isAdmin, isSuspended, cooldownHours, totalMessagesUsed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DualModelQuotaSnapshot)) {
            return false;
        }
        DualModelQuotaSnapshot dualModelQuotaSnapshot = (DualModelQuotaSnapshot) other;
        return Intrinsics.areEqual(this.model1Id, dualModelQuotaSnapshot.model1Id) && Intrinsics.areEqual(this.model1Name, dualModelQuotaSnapshot.model1Name) && this.model1Used == dualModelQuotaSnapshot.model1Used && this.model1Limit == dualModelQuotaSnapshot.model1Limit && this.model1Status == dualModelQuotaSnapshot.model1Status && this.model1RemainingMs == dualModelQuotaSnapshot.model1RemainingMs && Intrinsics.areEqual(this.model2Id, dualModelQuotaSnapshot.model2Id) && Intrinsics.areEqual(this.model2Name, dualModelQuotaSnapshot.model2Name) && this.model2Used == dualModelQuotaSnapshot.model2Used && this.model2Limit == dualModelQuotaSnapshot.model2Limit && this.model2Status == dualModelQuotaSnapshot.model2Status && this.model2RemainingMs == dualModelQuotaSnapshot.model2RemainingMs && this.activeSlot == dualModelQuotaSnapshot.activeSlot && this.trialActive == dualModelQuotaSnapshot.trialActive && this.trialStartedMs == dualModelQuotaSnapshot.trialStartedMs && this.trialEndsMs == dualModelQuotaSnapshot.trialEndsMs && this.trialRemainingMs == dualModelQuotaSnapshot.trialRemainingMs && this.isUnlimited == dualModelQuotaSnapshot.isUnlimited && this.isAdmin == dualModelQuotaSnapshot.isAdmin && this.isSuspended == dualModelQuotaSnapshot.isSuspended && this.cooldownHours == dualModelQuotaSnapshot.cooldownHours && this.totalMessagesUsed == dualModelQuotaSnapshot.totalMessagesUsed;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((this.model1Id.hashCode() * 31) + this.model1Name.hashCode()) * 31) + Integer.hashCode(this.model1Used)) * 31) + Integer.hashCode(this.model1Limit)) * 31) + this.model1Status.hashCode()) * 31) + Long.hashCode(this.model1RemainingMs)) * 31) + this.model2Id.hashCode()) * 31) + this.model2Name.hashCode()) * 31) + Integer.hashCode(this.model2Used)) * 31) + Integer.hashCode(this.model2Limit)) * 31) + this.model2Status.hashCode()) * 31) + Long.hashCode(this.model2RemainingMs)) * 31) + Integer.hashCode(this.activeSlot)) * 31) + Boolean.hashCode(this.trialActive)) * 31) + Long.hashCode(this.trialStartedMs)) * 31) + Long.hashCode(this.trialEndsMs)) * 31) + Long.hashCode(this.trialRemainingMs)) * 31) + Boolean.hashCode(this.isUnlimited)) * 31) + Boolean.hashCode(this.isAdmin)) * 31) + Boolean.hashCode(this.isSuspended)) * 31) + Integer.hashCode(this.cooldownHours)) * 31) + Integer.hashCode(this.totalMessagesUsed);
    }

    public String toString() {
        return "DualModelQuotaSnapshot(model1Id=" + this.model1Id + ", model1Name=" + this.model1Name + ", model1Used=" + this.model1Used + ", model1Limit=" + this.model1Limit + ", model1Status=" + this.model1Status + ", model1RemainingMs=" + this.model1RemainingMs + ", model2Id=" + this.model2Id + ", model2Name=" + this.model2Name + ", model2Used=" + this.model2Used + ", model2Limit=" + this.model2Limit + ", model2Status=" + this.model2Status + ", model2RemainingMs=" + this.model2RemainingMs + ", activeSlot=" + this.activeSlot + ", trialActive=" + this.trialActive + ", trialStartedMs=" + this.trialStartedMs + ", trialEndsMs=" + this.trialEndsMs + ", trialRemainingMs=" + this.trialRemainingMs + ", isUnlimited=" + this.isUnlimited + ", isAdmin=" + this.isAdmin + ", isSuspended=" + this.isSuspended + ", cooldownHours=" + this.cooldownHours + ", totalMessagesUsed=" + this.totalMessagesUsed + ")";
    }

    public DualModelQuotaSnapshot(String model1Id, String model1Name, int i, int i2, ModelSlotStatus model1Status, long j, String model2Id, String model2Name, int i3, int i4, ModelSlotStatus model2Status, long j2, int i5, boolean z, long j3, long j4, long j5, boolean z2, boolean z3, boolean z4, int i6, int i7) {
        Intrinsics.checkNotNullParameter(model1Id, "model1Id");
        Intrinsics.checkNotNullParameter(model1Name, "model1Name");
        Intrinsics.checkNotNullParameter(model1Status, "model1Status");
        Intrinsics.checkNotNullParameter(model2Id, "model2Id");
        Intrinsics.checkNotNullParameter(model2Name, "model2Name");
        Intrinsics.checkNotNullParameter(model2Status, "model2Status");
        this.model1Id = model1Id;
        this.model1Name = model1Name;
        this.model1Used = i;
        this.model1Limit = i2;
        this.model1Status = model1Status;
        this.model1RemainingMs = j;
        this.model2Id = model2Id;
        this.model2Name = model2Name;
        this.model2Used = i3;
        this.model2Limit = i4;
        this.model2Status = model2Status;
        this.model2RemainingMs = j2;
        this.activeSlot = i5;
        this.trialActive = z;
        this.trialStartedMs = j3;
        this.trialEndsMs = j4;
        this.trialRemainingMs = j5;
        this.isUnlimited = z2;
        this.isAdmin = z3;
        this.isSuspended = z4;
        this.cooldownHours = i6;
        this.totalMessagesUsed = i7;
    }

    public /* synthetic */ DualModelQuotaSnapshot(String str, String str2, int i, int i2, ModelSlotStatus modelSlotStatus, long j, String str3, String str4, int i3, int i4, ModelSlotStatus modelSlotStatus2, long j2, int i5, boolean z, long j3, long j4, long j5, boolean z2, boolean z3, boolean z4, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "gemini-4-hydrogen" : str, (i8 & 2) != 0 ? "Gemini 4 Hydrogen" : str2, (i8 & 4) != 0 ? 0 : i, (i8 & 8) != 0 ? 15 : i2, (i8 & 16) != 0 ? ModelSlotStatus.AVAILABLE : modelSlotStatus, (i8 & 32) != 0 ? 0L : j, (i8 & 64) != 0 ? "gemini-3.5-flash-lite" : str3, (i8 & 128) != 0 ? "Gemini 3.5 Flash-Lite" : str4, (i8 & 256) != 0 ? 0 : i3, (i8 & 512) != 0 ? 25 : i4, (i8 & 1024) != 0 ? ModelSlotStatus.AVAILABLE : modelSlotStatus2, (i8 & 2048) != 0 ? 0L : j2, (i8 & 4096) != 0 ? 1 : i5, (i8 & 8192) == 0 ? z : true, (i8 & 16384) != 0 ? 0L : j3, (i8 & 32768) != 0 ? 0L : j4, (i8 & 65536) != 0 ? 0L : j5, (i8 & 131072) != 0 ? false : z2, (i8 & 262144) != 0 ? false : z3, (i8 & 524288) != 0 ? false : z4, (i8 & 1048576) != 0 ? 3 : i6, (i8 & 2097152) != 0 ? 0 : i7);
    }

    public final String getModel1Id() {
        return this.model1Id;
    }

    public final String getModel1Name() {
        return this.model1Name;
    }

    public final int getModel1Used() {
        return this.model1Used;
    }

    public final int getModel1Limit() {
        return this.model1Limit;
    }

    public final ModelSlotStatus getModel1Status() {
        return this.model1Status;
    }

    public final long getModel1RemainingMs() {
        return this.model1RemainingMs;
    }

    public final String getModel2Id() {
        return this.model2Id;
    }

    public final String getModel2Name() {
        return this.model2Name;
    }

    public final int getModel2Used() {
        return this.model2Used;
    }

    public final int getModel2Limit() {
        return this.model2Limit;
    }

    public final ModelSlotStatus getModel2Status() {
        return this.model2Status;
    }

    public final long getModel2RemainingMs() {
        return this.model2RemainingMs;
    }

    public final int getActiveSlot() {
        return this.activeSlot;
    }

    public final boolean getTrialActive() {
        return this.trialActive;
    }

    public final long getTrialStartedMs() {
        return this.trialStartedMs;
    }

    public final long getTrialEndsMs() {
        return this.trialEndsMs;
    }

    public final long getTrialRemainingMs() {
        return this.trialRemainingMs;
    }

    public final boolean isUnlimited() {
        return this.isUnlimited;
    }

    public final boolean isAdmin() {
        return this.isAdmin;
    }

    public final boolean isSuspended() {
        return this.isSuspended;
    }

    public final int getCooldownHours() {
        return this.cooldownHours;
    }

    public final int getTotalMessagesUsed() {
        return this.totalMessagesUsed;
    }

    public final boolean getBothInCooldown() {
        return !this.isUnlimited && this.model1Status == ModelSlotStatus.COOLDOWN && this.model2Status == ModelSlotStatus.COOLDOWN;
    }

    public final String getActiveModelId() {
        return this.activeSlot == 2 ? this.model2Id : this.model1Id;
    }

    public final String getActiveModelName() {
        return this.activeSlot == 2 ? this.model2Name : this.model1Name;
    }

    public final ModelSlotStatus getActiveStatus() {
        if (this.isUnlimited) {
            return ModelSlotStatus.AVAILABLE;
        }
        return this.activeSlot == 2 ? this.model2Status : this.model1Status;
    }

    public final long getSoonestCooldownMs() {
        List listListOf = CollectionsKt.listOf((Object[]) new Long[]{Long.valueOf(this.model1RemainingMs), Long.valueOf(this.model2RemainingMs)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((Number) obj).longValue() > 0) {
                arrayList.add(obj);
            }
        }
        Long l = (Long) CollectionsKt.minOrNull((Iterable) arrayList);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }
}
