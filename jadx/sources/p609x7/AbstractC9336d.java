package p609x7;

import android.view.View;
import expo.modules.kotlin.views.C6303b;
import expo.modules.kotlin.views.C6321t;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2688p;
import p259V6.C2689q;

/* JADX INFO: renamed from: x7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9336d {
    /* JADX INFO: renamed from: a */
    public static final C6303b m39886a(View view, C2689q registry) {
        C6321t c6321tM10429n;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(registry, "registry");
        C2688p c2688pM10426k = registry.m10426k(view.getClass());
        if (c2688pM10426k == null || (c6321tM10429n = registry.m10429n(c2688pM10426k, view.getClass())) == null) {
            return null;
        }
        return c6321tM10429n.m27007c();
    }
}
