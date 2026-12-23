package com.example.data.remote;

import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserInfo;
import com.google.firebase.firestore.FirebaseFirestoreException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FirestoreError.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¨\u0006\u0007"}, d2 = {"handleFirestoreError", "", "exception", "", "operationType", "Lcom/example/data/remote/OperationType;", "path", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class FirestoreErrorKt {
    public static final String handleFirestoreError(Throwable exception, OperationType operationType, String str) throws JSONException {
        Object next;
        FirebaseUser currentUser;
        ArrayList arrayListEmptyList;
        List<? extends UserInfo> providerData;
        Object next2;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Sequence sequenceGenerateSequence = SequencesKt.generateSequence(exception, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.FirestoreErrorKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FirestoreErrorKt.handleFirestoreError$lambda$0((Throwable) obj);
            }
        });
        Iterator it = sequenceGenerateSequence.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Throwable) next) instanceof FirebaseFirestoreException));
        Throwable th = (Throwable) next;
        if (th == null) {
            Iterator it2 = sequenceGenerateSequence.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (((Throwable) next2) instanceof CancellationException);
            Throwable th2 = (Throwable) next2;
            if (th2 != null) {
                exception = th2;
            }
        } else {
            exception = th;
        }
        try {
            currentUser = FirebaseAuth.getInstance().getCurrentUser();
        } catch (Exception unused) {
            currentUser = null;
        }
        if (currentUser == null || (providerData = currentUser.getProviderData()) == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<? extends UserInfo> list = providerData;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (UserInfo userInfo : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("providerId", userInfo.getProviderId());
                jSONObject.put("email", userInfo.getEmail());
                arrayList.add(jSONObject);
            }
            arrayListEmptyList = arrayList;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("userId", currentUser != null ? currentUser.getUid() : null);
        jSONObject2.put("email", currentUser != null ? currentUser.getEmail() : null);
        jSONObject2.put("emailVerified", currentUser != null ? Boolean.valueOf(currentUser.isEmailVerified()) : null);
        jSONObject2.put("tenantId", currentUser != null ? currentUser.getTenantId() : null);
        jSONObject2.put("providerInfo", new JSONArray((Collection) arrayListEmptyList));
        JSONObject jSONObject3 = new JSONObject();
        String message = exception.getMessage();
        if (message == null) {
            message = exception.toString();
        }
        jSONObject3.put("error", message);
        jSONObject3.put("operationType", operationType.getValue());
        jSONObject3.put("path", str);
        jSONObject3.put("authInfo", jSONObject2);
        String string = jSONObject3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Log.e("FirestoreError", "Firestore Error: " + string);
        return string;
    }

    static final Throwable handleFirestoreError$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }
}
