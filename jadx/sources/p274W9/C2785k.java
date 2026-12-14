package p274W9;

import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC1948K;
import p250U9.AbstractC2598m;

/* JADX INFO: renamed from: W9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2785k extends AbstractC1948K {

    /* JADX INFO: renamed from: c */
    public static final C2785k f9901c = new C2785k();

    private C2785k() {
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        C2777c.f9885o.m10801q1(runnable, true, false);
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        AbstractC2598m.m10088a(i10);
        return i10 >= AbstractC2784j.f9898d ? AbstractC2598m.m10089b(this, str) : super.mo7642f1(i10, str);
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return "Dispatchers.IO";
    }
}
