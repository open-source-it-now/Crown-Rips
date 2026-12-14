package p190P9;

import android.support.v4.media.session.AbstractC3267b;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: P9.d1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1990d1 extends AbstractC1948K {

    /* JADX INFO: renamed from: c */
    public static final C1990d1 f6964c = new C1990d1();

    private C1990d1() {
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        AbstractC3267b.m12643a(coroutineContext.get(AbstractC2002h1.f6991b));
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: Y0 */
    public boolean mo7641Y0(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
