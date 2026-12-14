package p207R2;

import p051E2.C0514e;
import p051E2.InterfaceC0512c;

/* JADX INFO: renamed from: R2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2133c extends AbstractC2138h {

    /* JADX INFO: renamed from: d */
    private C0514e f7286d;

    /* JADX INFO: renamed from: e */
    private boolean f7287e;

    public C2133c(C0514e c0514e, boolean z10) {
        this.f7286d = c0514e;
        this.f7287e = z10;
    }

    @Override // p207R2.AbstractC2131a, p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: D1 */
    public boolean mo8163D1() {
        return this.f7287e;
    }

    @Override // p207R2.InterfaceC2135e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                C0514e c0514e = this.f7286d;
                if (c0514e == null) {
                    return;
                }
                this.f7286d = null;
                c0514e.m2059a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    public synchronized InterfaceC0512c m8177f1() {
        C0514e c0514e;
        c0514e = this.f7286d;
        return c0514e == null ? null : c0514e.m2061d();
    }

    /* JADX INFO: renamed from: g1 */
    public synchronized C0514e m8178g1() {
        return this.f7286d;
    }

    @Override // p207R2.InterfaceC2135e, p207R2.InterfaceC2143m
    public synchronized int getHeight() {
        C0514e c0514e;
        c0514e = this.f7286d;
        return c0514e == null ? 0 : c0514e.m2061d().getHeight();
    }

    @Override // p207R2.InterfaceC2135e, p207R2.InterfaceC2143m
    public synchronized int getWidth() {
        C0514e c0514e;
        c0514e = this.f7286d;
        return c0514e == null ? 0 : c0514e.m2061d().getWidth();
    }

    @Override // p207R2.InterfaceC2135e
    public synchronized boolean isClosed() {
        return this.f7286d == null;
    }

    @Override // p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: y */
    public synchronized int mo8176y() {
        C0514e c0514e;
        c0514e = this.f7286d;
        return c0514e == null ? 0 : c0514e.m2061d().mo2051y();
    }
}
