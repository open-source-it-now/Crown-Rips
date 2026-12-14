package p274W9;

import java.util.concurrent.Executor;
import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.ranges.AbstractC8056f;
import p190P9.AbstractC1948K;
import p190P9.AbstractC2024s0;
import p250U9.AbstractC2572F;
import p250U9.AbstractC2574H;

/* JADX INFO: renamed from: W9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorC2776b extends AbstractC2024s0 implements Executor {

    /* JADX INFO: renamed from: d */
    public static final ExecutorC2776b f9883d = new ExecutorC2776b();

    /* JADX INFO: renamed from: e */
    private static final AbstractC1948K f9884e = AbstractC1948K.m7639g1(C2785k.f9901c, AbstractC2574H.m10016e("kotlinx.coroutines.io.parallelism", AbstractC8056f.m34708c(64, AbstractC2572F.m10002a()), 0, 0, 12, null), null, 2, null);

    private ExecutorC2776b() {
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        f9884e.mo7640C0(coroutineContext, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo7640C0(C7991e.f30709a, runnable);
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: f1 */
    public AbstractC1948K mo7642f1(int i10, String str) {
        return C2785k.f9901c.mo7642f1(i10, str);
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // p190P9.AbstractC2024s0
    /* JADX INFO: renamed from: k1 */
    public Executor mo7840k1() {
        return this;
    }
}
