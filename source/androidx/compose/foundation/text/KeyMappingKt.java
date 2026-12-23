package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"commonKeyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "systemShortcutModifiers", "Landroidx/compose/foundation/text/KeyModifiers;", "commonKeyMapping-VSD1kLU", "(I)Landroidx/compose/foundation/text/KeyMapping;", "defaultKeyMapping", "getDefaultKeyMapping", "()Landroidx/compose/foundation/text/KeyMapping;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class KeyMappingKt {
    private static final KeyMapping defaultKeyMapping;

    /* JADX INFO: renamed from: commonKeyMapping-VSD1kLU, reason: not valid java name */
    public static final KeyMapping m1539commonKeyMappingVSD1kLU(final int i) {
        return new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$commonKeyMapping$1
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo1538mapZmokQxo(KeyEvent event) {
                int iM1583getModifiersZmokQxo = KeyModifiersKt.m1583getModifiersZmokQxo(event);
                if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.m1558plus1uj4btU(i, KeyModifiers.INSTANCE.m1581getShiftAuQ4EfA()))) {
                    if (Key.m6161equalsimpl0(KeyEvent_androidKt.m6481getKeyZmokQxo(event), Key.INSTANCE.m6459getZEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    return null;
                }
                if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, i)) {
                    long jM6481getKeyZmokQxo = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6216getCEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6280getInsertEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6347getNumPadInsertEK5gGoQ())) {
                        return KeyCommand.COPY;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6448getVEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6456getXEK5gGoQ())) {
                        return KeyCommand.CUT;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6166getAEK5gGoQ())) {
                        return KeyCommand.SELECT_ALL;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6457getYEK5gGoQ())) {
                        return KeyCommand.REDO;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6459getZEK5gGoQ())) {
                        return KeyCommand.UNDO;
                    }
                    return null;
                }
                if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1581getShiftAuQ4EfA())) {
                    long jM6481getKeyZmokQxo2 = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6238getDirectionLeftEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6340getNumPadDirectionLeftEK5gGoQ())) {
                        return KeyCommand.SELECT_LEFT_CHAR;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6239getDirectionRightEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6341getNumPadDirectionRightEK5gGoQ())) {
                        return KeyCommand.SELECT_RIGHT_CHAR;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6240getDirectionUpEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6342getNumPadDirectionUpEK5gGoQ())) {
                        return KeyCommand.SELECT_UP;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6235getDirectionDownEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6339getNumPadDirectionDownEK5gGoQ())) {
                        return KeyCommand.SELECT_DOWN;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6361getPageUpEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6353getNumPadPageUpEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_UP;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6360getPageDownEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6352getNumPadPageDownEK5gGoQ())) {
                        return KeyCommand.SELECT_PAGE_DOWN;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6314getMoveHomeEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6350getNumPadMoveHomeEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_START;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6313getMoveEndEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6349getNumPadMoveEndEK5gGoQ())) {
                        return KeyCommand.SELECT_LINE_END;
                    }
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6280getInsertEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6347getNumPadInsertEK5gGoQ())) {
                        return KeyCommand.PASTE;
                    }
                    return null;
                }
                if (!KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1580getNoneAuQ4EfA())) {
                    return null;
                }
                long jM6481getKeyZmokQxo3 = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6238getDirectionLeftEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6340getNumPadDirectionLeftEK5gGoQ())) {
                    return KeyCommand.LEFT_CHAR;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6239getDirectionRightEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6341getNumPadDirectionRightEK5gGoQ())) {
                    return KeyCommand.RIGHT_CHAR;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6240getDirectionUpEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6342getNumPadDirectionUpEK5gGoQ())) {
                    return KeyCommand.UP;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6235getDirectionDownEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6339getNumPadDirectionDownEK5gGoQ())) {
                    return KeyCommand.DOWN;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6234getDirectionCenterEK5gGoQ())) {
                    return KeyCommand.CENTER;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6361getPageUpEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6353getNumPadPageUpEK5gGoQ())) {
                    return KeyCommand.PAGE_UP;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6360getPageDownEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6352getNumPadPageDownEK5gGoQ())) {
                    return KeyCommand.PAGE_DOWN;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6314getMoveHomeEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6350getNumPadMoveHomeEK5gGoQ())) {
                    return KeyCommand.LINE_START;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6313getMoveEndEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6349getNumPadMoveEndEK5gGoQ())) {
                    return KeyCommand.LINE_END;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6248getEnterEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6345getNumPadEnterEK5gGoQ())) {
                    return KeyCommand.NEW_LINE;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6179getBackspaceEK5gGoQ())) {
                    return KeyCommand.DELETE_PREV_CHAR;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6233getDeleteEK5gGoQ())) {
                    return KeyCommand.DELETE_NEXT_CHAR;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6363getPasteEK5gGoQ())) {
                    return KeyCommand.PASTE;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6231getCutEK5gGoQ())) {
                    return KeyCommand.CUT;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6228getCopyEK5gGoQ())) {
                    return KeyCommand.COPY;
                }
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6409getTabEK5gGoQ())) {
                    return KeyCommand.TAB;
                }
                return null;
            }
        };
    }

    public static final KeyMapping getDefaultKeyMapping() {
        return defaultKeyMapping;
    }

    static {
        final KeyMapping keyMappingM1539commonKeyMappingVSD1kLU = m1539commonKeyMappingVSD1kLU(KeyModifiers.INSTANCE.m1575getCtrlAuQ4EfA());
        defaultKeyMapping = new KeyMapping() { // from class: androidx.compose.foundation.text.KeyMappingKt$defaultKeyMapping$1$1
            /* JADX WARN: Code duplicated, block: B:22:0x0071  */
            @Override // androidx.compose.foundation.text.KeyMapping
            /* JADX INFO: renamed from: map-ZmokQxo */
            public KeyCommand mo1538mapZmokQxo(KeyEvent event) {
                KeyCommand keyCommand;
                int iM1583getModifiersZmokQxo = KeyModifiersKt.m1583getModifiersZmokQxo(event);
                long jM6481getKeyZmokQxo = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                KeyCommand keyCommand2 = null;
                if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6179getBackspaceEK5gGoQ())) {
                    if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1580getNoneAuQ4EfA()) || KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1581getShiftAuQ4EfA()) || KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1582getShiftMetaAuQ4EfA())) {
                        keyCommand = KeyCommand.DELETE_PREV_CHAR;
                    } else if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1575getCtrlAuQ4EfA()) || KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1578getCtrlShiftAuQ4EfA())) {
                        keyCommand = KeyCommand.DELETE_PREV_WORD;
                    } else {
                        keyCommand = null;
                    }
                } else if ((Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6248getEnterEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo, Key.INSTANCE.m6345getNumPadEnterEK5gGoQ())) && (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1580getNoneAuQ4EfA()) || KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1581getShiftAuQ4EfA()) || KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1575getCtrlAuQ4EfA()) || KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo, KeyModifiers.INSTANCE.m1578getCtrlShiftAuQ4EfA()))) {
                    keyCommand = KeyCommand.NEW_LINE;
                } else {
                    keyCommand = null;
                }
                if (keyCommand != null) {
                    return keyCommand;
                }
                int iM1583getModifiersZmokQxo2 = KeyModifiersKt.m1583getModifiersZmokQxo(event);
                if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo2, KeyModifiers.INSTANCE.m1578getCtrlShiftAuQ4EfA())) {
                    long jM6481getKeyZmokQxo2 = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6238getDirectionLeftEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6340getNumPadDirectionLeftEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_LEFT_WORD;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6239getDirectionRightEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6341getNumPadDirectionRightEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_RIGHT_WORD;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6240getDirectionUpEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6342getNumPadDirectionUpEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_PREV_PARAGRAPH;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6235getDirectionDownEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo2, Key.INSTANCE.m6339getNumPadDirectionDownEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_NEXT_PARAGRAPH;
                    }
                } else if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo2, KeyModifiers.INSTANCE.m1575getCtrlAuQ4EfA())) {
                    long jM6481getKeyZmokQxo3 = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6238getDirectionLeftEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6340getNumPadDirectionLeftEK5gGoQ())) {
                        keyCommand2 = KeyCommand.LEFT_WORD;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6239getDirectionRightEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6341getNumPadDirectionRightEK5gGoQ())) {
                        keyCommand2 = KeyCommand.RIGHT_WORD;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6240getDirectionUpEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6342getNumPadDirectionUpEK5gGoQ())) {
                        keyCommand2 = KeyCommand.PREV_PARAGRAPH;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6235getDirectionDownEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6339getNumPadDirectionDownEK5gGoQ())) {
                        keyCommand2 = KeyCommand.NEXT_PARAGRAPH;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6273getHEK5gGoQ())) {
                        keyCommand2 = KeyCommand.DELETE_PREV_CHAR;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6233getDeleteEK5gGoQ())) {
                        keyCommand2 = KeyCommand.DELETE_NEXT_WORD;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo3, Key.INSTANCE.m6178getBackslashEK5gGoQ())) {
                        keyCommand2 = KeyCommand.DESELECT;
                    }
                } else if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo2, KeyModifiers.INSTANCE.m1581getShiftAuQ4EfA())) {
                    long jM6481getKeyZmokQxo4 = KeyEvent_androidKt.m6481getKeyZmokQxo(event);
                    if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo4, Key.INSTANCE.m6314getMoveHomeEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo4, Key.INSTANCE.m6350getNumPadMoveHomeEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_LINE_START;
                    } else if (Key.m6161equalsimpl0(jM6481getKeyZmokQxo4, Key.INSTANCE.m6313getMoveEndEK5gGoQ()) || Key.m6161equalsimpl0(jM6481getKeyZmokQxo4, Key.INSTANCE.m6349getNumPadMoveEndEK5gGoQ())) {
                        keyCommand2 = KeyCommand.SELECT_LINE_END;
                    }
                } else if (KeyModifiers.m1545equalsimpl0(iM1583getModifiersZmokQxo2, KeyModifiers.INSTANCE.m1572getAltAuQ4EfA()) && Key.m6161equalsimpl0(KeyEvent_androidKt.m6481getKeyZmokQxo(event), Key.INSTANCE.m6233getDeleteEK5gGoQ())) {
                    keyCommand2 = KeyCommand.DELETE_TO_LINE_END;
                }
                return keyCommand2 == null ? keyMappingM1539commonKeyMappingVSD1kLU.mo1538mapZmokQxo(event) : keyCommand2;
            }
        };
    }
}
