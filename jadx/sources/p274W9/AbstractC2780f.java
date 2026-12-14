package p274W9;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import p190P9.AbstractC2024s0;

/* JADX INFO: renamed from: W9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2780f extends AbstractC2024s0 {

    /* JADX INFO: renamed from: d */
    private final int f9887d;

    /* JADX INFO: renamed from: e */
    private final int f9888e;

    /* JADX INFO: renamed from: f */
    private final long f9889f;

    /* JADX INFO: renamed from: i */
    private final String f9890i;

    /* JADX INFO: renamed from: n */
    private ExecutorC2775a f9891n = m10800m1();

    public AbstractC2780f(int i10, int i11, long j10, String str) {
        this.f9887d = i10;
        this.f9888e = i11;
        this.f9889f = j10;
        this.f9890i = str;
    }

    /* JADX INFO: renamed from: m1 */
    private final ExecutorC2775a m10800m1() {
        return new ExecutorC2775a(this.f9887d, this.f9888e, this.f9889f, this.f9890i);
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        ExecutorC2775a.m10756A(this.f9891n, runnable, false, false, 6, null);
    }

    @Override // p190P9.AbstractC2024s0
    /* JADX INFO: renamed from: k1 */
    public Executor mo7840k1() {
        return this.f9891n;
    }

    /* JADX INFO: renamed from: q1 */
    public final void m10801q1(Runnable runnable, boolean z10, boolean z11) {
        this.f9891n.m10777v(runnable, z10, z11);
    }
}
