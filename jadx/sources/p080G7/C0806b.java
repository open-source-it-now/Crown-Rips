package p080G7;

import android.app.Activity;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import p043D6.InterfaceC0452i;
import p156N.C1604K0;
import p156N.C1669x0;

/* JADX INFO: renamed from: G7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0806b implements InterfaceC0452i {
    /* JADX INFO: renamed from: g */
    private final boolean m3205g(Resources.Theme theme) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{AbstractC0805a.f2646a});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            return typedArrayObtainStyledAttributes.getBoolean(0, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // p043D6.InterfaceC0452i
    /* JADX INFO: renamed from: b */
    public void mo144b(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Resources.Theme theme = activity.getTheme();
        Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
        if (m3205g(theme)) {
            Window window = activity.getWindow();
            new C1604K0(window, window.getDecorView()).m6010a(C1669x0.o.m6461g());
        }
    }
}
