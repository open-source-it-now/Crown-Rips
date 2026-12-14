package p274W9;

import p190P9.AbstractC1965T;

/* JADX INFO: renamed from: W9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2783i extends AbstractRunnableC2782h {

    /* JADX INFO: renamed from: c */
    public final Runnable f9894c;

    public C2783i(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f9894c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9894c.run();
    }

    public String toString() {
        return "Task[" + AbstractC1965T.m7664a(this.f9894c) + '@' + AbstractC1965T.m7665b(this.f9894c) + ", " + this.f9892a + ", " + AbstractC2784j.m10804c(this.f9893b) + ']';
    }
}
