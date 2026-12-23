package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyMapping.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"platformDefaultKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "getPlatformDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class KeyMapping_androidKt {
    private static final KeyMapping platformDefaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMapping_androidKt$platformDefaultKeyMapping$1
        @Override // androidx.compose.foundation.text.KeyMapping
        /* JADX INFO: renamed from: map-ZmokQxo */
        public KeyCommand mo1538mapZmokQxo(KeyEvent event) {
            int iM1583getModifiersZmokQxo = KeyModifiersKt.m1583getModifiersZmokQxo(event);
            KeyCommand keyCommand = null;
            if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.Companion.m1574getAltShiftAuQ4EfA())) {
                long jM6481getKeyZmokQxo = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.Companion.m6238getDirectionLeftEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LINE_LEFT;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.Companion.m6239getDirectionRightEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_LINE_RIGHT;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.Companion.m6240getDirectionUpEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_HOME;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.Companion.m6235getDirectionDownEK5gGoQ())) {
                    keyCommand = KeyCommand.SELECT_END;
                }
            } else if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.Companion.m1572getAltAuQ4EfA())) {
                long jM6481getKeyZmokQxo2 = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.Companion.m6238getDirectionLeftEK5gGoQ())) {
                    keyCommand = KeyCommand.LINE_LEFT;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.Companion.m6239getDirectionRightEK5gGoQ())) {
                    keyCommand = KeyCommand.LINE_RIGHT;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.Companion.m6240getDirectionUpEK5gGoQ())) {
                    keyCommand = KeyCommand.HOME;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.Companion.m6235getDirectionDownEK5gGoQ())) {
                    keyCommand = KeyCommand.END;
                } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.Companion.m6179getBackspaceEK5gGoQ())) {
                    keyCommand = KeyCommand.DELETE_FROM_LINE_START;
                }
            }
            return keyCommand == null ? KeyMappingKt.getDefaultKeyMapping().mo1538mapZmokQxo(event) : keyCommand;
        }
    };

    public static final KeyMapping getPlatformDefaultKeyMapping() {
        return platformDefaultKeyMapping;
    }
}
