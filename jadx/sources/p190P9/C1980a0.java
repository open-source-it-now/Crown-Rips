package p190P9;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: P9.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1980a0 extends Exception {

    /* JADX INFO: renamed from: a */
    private final Throwable f6953a;

    public C1980a0(Throwable th, AbstractC1948K abstractC1948K, CoroutineContext coroutineContext) {
        super("Coroutine dispatcher " + abstractC1948K + " threw an exception, context = " + coroutineContext, th);
        this.f6953a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f6953a;
    }
}
