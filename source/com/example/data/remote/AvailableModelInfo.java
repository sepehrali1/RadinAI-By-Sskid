package com.example.data.remote;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeminiEngine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bÊ\u0001\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001c"}, d2 = {"Lcom/example/data/remote/AvailableModelInfo;", "", "id", "", "name", "roleFa", "roleEn", "thinkingSupport", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getRoleFa", "getRoleEn", "getThinkingSupport", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class AvailableModelInfo {
    public static final int $stable = 0;
    private final String id;
    private final String name;
    private final String roleEn;
    private final String roleFa;
    private final String thinkingSupport;

    public static /* synthetic */ AvailableModelInfo copy$default(AvailableModelInfo availableModelInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = availableModelInfo.id;
        }
        if ((i & 2) != 0) {
            str2 = availableModelInfo.name;
        }
        if ((i & 4) != 0) {
            str3 = availableModelInfo.roleFa;
        }
        if ((i & 8) != 0) {
            str4 = availableModelInfo.roleEn;
        }
        if ((i & 16) != 0) {
            str5 = availableModelInfo.thinkingSupport;
        }
        String str6 = str5;
        String str7 = str3;
        return availableModelInfo.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRoleFa() {
        return this.roleFa;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRoleEn() {
        return this.roleEn;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThinkingSupport() {
        return this.thinkingSupport;
    }

    public final AvailableModelInfo copy(String id, String name, String roleFa, String roleEn, String thinkingSupport) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(roleFa, "roleFa");
        Intrinsics.checkNotNullParameter(roleEn, "roleEn");
        Intrinsics.checkNotNullParameter(thinkingSupport, "thinkingSupport");
        return new AvailableModelInfo(id, name, roleFa, roleEn, thinkingSupport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableModelInfo)) {
            return false;
        }
        AvailableModelInfo availableModelInfo = (AvailableModelInfo) other;
        return Intrinsics.areEqual(this.id, availableModelInfo.id) && Intrinsics.areEqual(this.name, availableModelInfo.name) && Intrinsics.areEqual(this.roleFa, availableModelInfo.roleFa) && Intrinsics.areEqual(this.roleEn, availableModelInfo.roleEn) && Intrinsics.areEqual(this.thinkingSupport, availableModelInfo.thinkingSupport);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.roleFa.hashCode()) * 31) + this.roleEn.hashCode()) * 31) + this.thinkingSupport.hashCode();
    }

    public String toString() {
        return "AvailableModelInfo(id=" + this.id + ", name=" + this.name + ", roleFa=" + this.roleFa + ", roleEn=" + this.roleEn + ", thinkingSupport=" + this.thinkingSupport + ")";
    }

    public AvailableModelInfo(String id, String name, String roleFa, String roleEn, String thinkingSupport) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(roleFa, "roleFa");
        Intrinsics.checkNotNullParameter(roleEn, "roleEn");
        Intrinsics.checkNotNullParameter(thinkingSupport, "thinkingSupport");
        this.id = id;
        this.name = name;
        this.roleFa = roleFa;
        this.roleEn = roleEn;
        this.thinkingSupport = thinkingSupport;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRoleFa() {
        return this.roleFa;
    }

    public final String getRoleEn() {
        return this.roleEn;
    }

    public final String getThinkingSupport() {
        return this.thinkingSupport;
    }
}
