package com.google.firebase.ai.type;

import android.graphics.Bitmap;
import android.util.Base64;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import coil.util.Utils;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Part.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\fJ\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/ai/type/ImagePart;", "Lcom/google/firebase/ai/type/Part;", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "displayName", "", "isThought", "", "thoughtSignature", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;ZLjava/lang/String;)V", "(Landroid/graphics/Bitmap;)V", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "getImage", "()Landroid/graphics/Bitmap;", "getDisplayName", "()Ljava/lang/String;", "()Z", "getThoughtSignature", "toInlineDataPart", "Lcom/google/firebase/ai/type/InlineDataPart;", "toInlineDataPart$com_google_firebase_ai_logic_firebase_ai", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ImagePart implements Part {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayName;
    private final Bitmap image;
    private final boolean isThought;
    private final String thoughtSignature;

    @JvmStatic
    public static final ImagePart createWithThinking(Bitmap bitmap, String str, boolean z, String str2) {
        return INSTANCE.createWithThinking(bitmap, str, z, str2);
    }

    public ImagePart(Bitmap image, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.image = image;
        this.displayName = str;
        this.isThought = z;
        this.thoughtSignature = str2;
    }

    public final Bitmap getImage() {
        return this.image;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    @Override // com.google.firebase.ai.type.Part
    /* JADX INFO: renamed from: isThought, reason: from getter */
    public boolean getIsThought() {
        return this.isThought;
    }

    public final String getThoughtSignature() {
        return this.thoughtSignature;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImagePart(Bitmap image) {
        this(image, null, false, null);
        Intrinsics.checkNotNullParameter(image, "image");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImagePart(Bitmap image, String displayName) {
        this(image, displayName, false, null);
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
    }

    /* JADX INFO: compiled from: Part.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007¨\u0006\r"}, d2 = {"Lcom/google/firebase/ai/type/ImagePart$Companion;", "", "<init>", "()V", "createWithThinking", "Lcom/google/firebase/ai/type/ImagePart;", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "displayName", "", "isThought", "", "thoughtSignature", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final ImagePart createWithThinking(Bitmap image, String displayName, boolean isThought, String thoughtSignature) {
            Intrinsics.checkNotNullParameter(image, "image");
            return new ImagePart(image, displayName, isThought, thoughtSignature);
        }
    }

    public final InlineDataPart toInlineDataPart$com_google_firebase_ai_logic_firebase_ai() {
        byte[] bArrDecode = Base64.decode(PartKt.encodeBitmapToBase64Jpeg(this.image), 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return new InlineDataPart(bArrDecode, Utils.MIME_TYPE_JPEG, this.displayName, getIsThought(), this.thoughtSignature);
    }
}
