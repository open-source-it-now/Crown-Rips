package androidx.fragment.app;

import android.view.View;
import androidx.collection.C3487a;
import androidx.transition.C3888e;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3668F {

    /* JADX INFO: renamed from: a */
    static final AbstractC3686H f14549a = new C3685G();

    /* JADX INFO: renamed from: b */
    static final AbstractC3686H f14550b = m15822b();

    /* JADX INFO: renamed from: a */
    static void m15821a(Fragment fragment, Fragment fragment2, boolean z10, C3487a c3487a, boolean z11) {
        if (z10) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC3686H m15822b() {
        try {
            return (AbstractC3686H) C3888e.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    static void m15823c(C3487a c3487a, C3487a c3487a2) {
        for (int size = c3487a.size() - 1; size >= 0; size--) {
            if (!c3487a2.containsKey((String) c3487a.m14200k(size))) {
                c3487a.m14198i(size);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    static void m15824d(ArrayList arrayList, int i10) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i10);
        }
    }
}
