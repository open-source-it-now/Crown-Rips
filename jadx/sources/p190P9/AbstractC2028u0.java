package p190P9;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: P9.u0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2028u0 {
    /* JADX INFO: renamed from: a */
    public static final Executor m7845a(AbstractC1948K abstractC1948K) {
        Executor executorMo7840k1;
        AbstractC2024s0 abstractC2024s0 = abstractC1948K instanceof AbstractC2024s0 ? (AbstractC2024s0) abstractC1948K : null;
        return (abstractC2024s0 == null || (executorMo7840k1 = abstractC2024s0.mo7840k1()) == null) ? new ExecutorC1992e0(abstractC1948K) : executorMo7840k1;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC1948K m7846b(Executor executor) {
        AbstractC1948K abstractC1948K;
        ExecutorC1992e0 executorC1992e0 = executor instanceof ExecutorC1992e0 ? (ExecutorC1992e0) executor : null;
        return (executorC1992e0 == null || (abstractC1948K = executorC1992e0.f6973a) == null) ? new C2026t0(executor) : abstractC1948K;
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC2024s0 m7847c(ExecutorService executorService) {
        return new C2026t0(executorService);
    }
}
