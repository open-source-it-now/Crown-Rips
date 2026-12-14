package p453l;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: l.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8140c extends AbstractC8142e {

    /* JADX INFO: renamed from: c */
    private static volatile C8140c f30952c;

    /* JADX INFO: renamed from: d */
    private static final Executor f30953d = new Executor() { // from class: l.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C8140c.m35077g().mo35080c(runnable);
        }
    };

    /* JADX INFO: renamed from: e */
    private static final Executor f30954e = new Executor() { // from class: l.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C8140c.m35077g().mo35078a(runnable);
        }
    };

    /* JADX INFO: renamed from: a */
    private AbstractC8142e f30955a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8142e f30956b;

    private C8140c() {
        C8141d c8141d = new C8141d();
        this.f30956b = c8141d;
        this.f30955a = c8141d;
    }

    /* JADX INFO: renamed from: f */
    public static Executor m35076f() {
        return f30954e;
    }

    /* JADX INFO: renamed from: g */
    public static C8140c m35077g() {
        if (f30952c != null) {
            return f30952c;
        }
        synchronized (C8140c.class) {
            try {
                if (f30952c == null) {
                    f30952c = new C8140c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f30952c;
    }

    @Override // p453l.AbstractC8142e
    /* JADX INFO: renamed from: a */
    public void mo35078a(Runnable runnable) {
        this.f30955a.mo35078a(runnable);
    }

    @Override // p453l.AbstractC8142e
    /* JADX INFO: renamed from: b */
    public boolean mo35079b() {
        return this.f30955a.mo35079b();
    }

    @Override // p453l.AbstractC8142e
    /* JADX INFO: renamed from: c */
    public void mo35080c(Runnable runnable) {
        this.f30955a.mo35080c(runnable);
    }
}
