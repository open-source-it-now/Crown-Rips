package p008A7;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import p043D6.InterfaceC0452i;
import p156N.C1604K0;
import p156N.C1669x0;

/* JADX INFO: renamed from: A7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0036d implements InterfaceC0452i {
    @Override // p043D6.InterfaceC0452i
    /* JADX INFO: renamed from: b */
    public void mo144b(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Resources.Theme theme = activity.getTheme();
        Window window = activity.getWindow();
        Intrinsics.m34619d(theme);
        if (!AbstractC0037e.m146b(theme, R.attr.enforceNavigationBarContrast, true)) {
            Intrinsics.m34619d(window);
            AbstractC0037e.m145a(window);
        }
        if (AbstractC0037e.m146b(theme, AbstractC0038f.f255a, false)) {
            new C1604K0(window, window.getDecorView()).m6010a(C1669x0.o.m6460f());
        }
    }
}
