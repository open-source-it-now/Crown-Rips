package p008A7;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0037e {
    /* JADX INFO: renamed from: a */
    public static final void m145a(Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        window.setNavigationBarContrastEnforced(false);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m146b(Resources.Theme theme, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(theme, "<this>");
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i10});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getBoolean(0, z10);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
