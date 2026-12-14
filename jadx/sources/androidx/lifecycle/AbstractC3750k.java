package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1972W0;
import p190P9.C1995f0;

/* JADX INFO: renamed from: androidx.lifecycle.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3750k {
    /* JADX INFO: renamed from: a */
    public static final AbstractC3746g m16273a(AbstractC3745f abstractC3745f) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        Intrinsics.checkNotNullParameter(abstractC3745f, "<this>");
        do {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) abstractC3745f.m16260c().get();
            if (lifecycleCoroutineScopeImpl2 != null) {
                return lifecycleCoroutineScopeImpl2;
            }
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(abstractC3745f, AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7740c().mo7648k1()));
        } while (!AbstractC3749j.m16272a(abstractC3745f.m16260c(), null, lifecycleCoroutineScopeImpl));
        lifecycleCoroutineScopeImpl.m16211c();
        return lifecycleCoroutineScopeImpl;
    }
}
