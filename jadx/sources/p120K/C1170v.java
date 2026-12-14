package p120K;

import android.R;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowInsetsController;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1170v {

    /* JADX INFO: renamed from: a */
    public static final C1170v f3808a = new C1170v();

    private C1170v() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m4391a(Resources.Theme theme, View decor, TypedValue tv) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(decor, "decor");
        Intrinsics.checkNotNullParameter(tv, "tv");
        int i10 = (!theme.resolveAttribute(R.attr.windowLightStatusBar, tv, true) || tv.data == 0) ? 0 : 8;
        if (theme.resolveAttribute(R.attr.windowLightNavigationBar, tv, true) && tv.data != 0) {
            i10 |= 16;
        }
        WindowInsetsController windowInsetsController = decor.getWindowInsetsController();
        Intrinsics.m34619d(windowInsetsController);
        windowInsetsController.setSystemBarsAppearance(i10, 24);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m4392b(Resources.Theme theme, View view, TypedValue typedValue, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            typedValue = new TypedValue();
        }
        m4391a(theme, view, typedValue);
    }
}
