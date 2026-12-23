package com.example.data.remote;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: FirestoreError.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/example/data/remote/OperationType;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CREATE", "UPDATE", "DELETE", "LIST", ShareTarget.METHOD_GET, "WRITE", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public enum OperationType {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    LIST("list"),
    GET("get"),
    WRITE("write");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    public static EnumEntries<OperationType> getEntries() {
        return $ENTRIES;
    }

    OperationType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
