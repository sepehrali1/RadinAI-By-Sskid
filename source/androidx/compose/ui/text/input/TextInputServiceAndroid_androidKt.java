package androidx.compose.ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.emoji2.text.EmojiCompat;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0002\u001a\u001c\u0010\u0005\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\fH\u0000\u001a\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"DEBUG_CLASS", "", "updateWithEmojiCompat", "", "Landroid/view/inputmethod/EditorInfo;", "update", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "asExecutor", "Ljava/util/concurrent/Executor;", "Landroid/view/Choreographer;", "hasFlag", "", "bits", "", "flag", "ui"}, k = 2, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TextInputServiceAndroid_androidKt {
    private static final String DEBUG_CLASS = "TextInputServiceAndroid";

    private static final boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWithEmojiCompat(EditorInfo editorInfo) {
        if (EmojiCompat.isConfigured()) {
            EmojiCompat.get().updateEditorInfo(editorInfo);
        }
    }

    public static final void update(EditorInfo editorInfo, ImeOptions imeOptions, TextFieldValue textFieldValue) {
        String privateImeOptions;
        int imeAction = imeOptions.getImeAction();
        int i = 6;
        if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7753getDefaulteUduSuo())) {
            if (!imeOptions.getSingleLine()) {
                i = 0;
            }
        } else if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7757getNoneeUduSuo())) {
            i = 1;
        } else if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7755getGoeUduSuo())) {
            i = 2;
        } else if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7756getNexteUduSuo())) {
            i = 5;
        } else if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7758getPreviouseUduSuo())) {
            i = 7;
        } else if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7759getSearcheUduSuo())) {
            i = 3;
        } else if (ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7760getSendeUduSuo())) {
            i = 4;
        } else if (!ImeAction.m7740equalsimpl0(imeAction, ImeAction.INSTANCE.m7754getDoneeUduSuo())) {
            throw new IllegalStateException("invalid ImeAction".toString());
        }
        editorInfo.imeOptions = i;
        PlatformImeOptions platformImeOptions = imeOptions.getPlatformImeOptions();
        if (platformImeOptions != null && (privateImeOptions = platformImeOptions.getPrivateImeOptions()) != null) {
            editorInfo.privateImeOptions = privateImeOptions;
        }
        int keyboardType = imeOptions.getKeyboardType();
        if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7814getTextPjHm6EE())) {
            editorInfo.inputType = 1;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7807getAsciiPjHm6EE())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7810getNumberPjHm6EE())) {
            editorInfo.inputType = 2;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7813getPhonePjHm6EE())) {
            editorInfo.inputType = 3;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7816getUriPjHm6EE())) {
            editorInfo.inputType = 17;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7809getEmailPjHm6EE())) {
            editorInfo.inputType = 33;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7812getPasswordPjHm6EE())) {
            editorInfo.inputType = 129;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7811getNumberPasswordPjHm6EE())) {
            editorInfo.inputType = 18;
        } else if (KeyboardType.m7793equalsimpl0(keyboardType, KeyboardType.INSTANCE.m7808getDecimalPjHm6EE())) {
            editorInfo.inputType = 8194;
        } else {
            throw new IllegalStateException("Invalid Keyboard Type".toString());
        }
        if (!imeOptions.getSingleLine() && hasFlag(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (ImeAction.m7740equalsimpl0(imeOptions.getImeAction(), ImeAction.INSTANCE.m7753getDefaulteUduSuo())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (hasFlag(editorInfo.inputType, 1)) {
            int capitalization = imeOptions.getCapitalization();
            if (KeyboardCapitalization.m7776equalsimpl0(capitalization, KeyboardCapitalization.INSTANCE.m7785getCharactersIUNYP9k())) {
                editorInfo.inputType |= 4096;
            } else if (KeyboardCapitalization.m7776equalsimpl0(capitalization, KeyboardCapitalization.INSTANCE.m7789getWordsIUNYP9k())) {
                editorInfo.inputType |= 8192;
            } else if (KeyboardCapitalization.m7776equalsimpl0(capitalization, KeyboardCapitalization.INSTANCE.m7787getSentencesIUNYP9k())) {
                editorInfo.inputType |= 16384;
            }
            if (imeOptions.getAutoCorrect()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = TextRange.m7572getStartimpl(textFieldValue.getSelection());
        editorInfo.initialSelEnd = TextRange.m7567getEndimpl(textFieldValue.getSelection());
        EditorInfoCompat.setInitialSurroundingText(editorInfo, textFieldValue.getText());
        editorInfo.imeOptions |= GroupFlagsKt.HasAuxSlotFlag;
    }

    public static final Executor asExecutor(final Choreographer choreographer) {
        return new Executor() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j) {
                        runnable.run();
                    }
                });
            }
        };
    }
}
