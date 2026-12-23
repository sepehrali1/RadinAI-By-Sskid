package kotlin.coroutines.debug;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import java.lang.Throwable;
import kotlin.Metadata;
import kotlin.coroutines.debug.StackTraceRecoverable;

/* JADX INFO: compiled from: StackTraceRecoverable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\bg\u0018\u0000*\u0012\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00002\u00020\u0003J\u0011\u0010\u0004\u001a\u0004\u0018\u00018\u0000H¦\u0080\u0004¢\u0006\u0002\u0010\u0005Ê\u0001\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\tÊ\u0001\u0002\b\n¨\u0006\u0006"}, d2 = {"Lkotlin/coroutines/debug/StackTraceRecoverable;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "copyForStackTraceRecovery", "()Ljava/lang/Throwable;", "kotlin-stdlib", "Lkotlin/SinceKotlin;", "version", "2.4", "Lkotlin/coroutines/ExperimentalStdlibCoroutineSupportApi;"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface StackTraceRecoverable<T extends Throwable & StackTraceRecoverable<T>> {
    T copyForStackTraceRecovery();
}
