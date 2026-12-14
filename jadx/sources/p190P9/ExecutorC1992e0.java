package p190P9;

import java.util.concurrent.Executor;
import kotlin.coroutines.C7991e;
import p250U9.AbstractC2595j;

/* JADX INFO: renamed from: P9.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ExecutorC1992e0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final AbstractC1948K f6973a;

    public ExecutorC1992e0(AbstractC1948K abstractC1948K) {
        this.f6973a = abstractC1948K;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) throws C1980a0 {
        AbstractC1948K abstractC1948K = this.f6973a;
        C7991e c7991e = C7991e.f30709a;
        if (AbstractC2595j.m10077d(abstractC1948K, c7991e)) {
            AbstractC2595j.m10076c(this.f6973a, c7991e, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.f6973a.toString();
    }
}
