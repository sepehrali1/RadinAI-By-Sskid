package com.example.data.local;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.Preferences;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SettingsPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"%\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"radinDataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "Landroid/content/Context;", "getRadinDataStore", "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "radinDataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SettingsPreferencesKt {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new PropertyReference1Impl(SettingsPreferencesKt.class, "radinDataStore", "getRadinDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1)};
    private static final ReadOnlyProperty radinDataStore$delegate = PreferenceDataStoreDelegateKt.preferencesDataStore$default("radin_settings", null, null, null, 14, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataStore<Preferences> getRadinDataStore(Context context) {
        return (DataStore) radinDataStore$delegate.getValue(context, $$delegatedProperties[0]);
    }
}
