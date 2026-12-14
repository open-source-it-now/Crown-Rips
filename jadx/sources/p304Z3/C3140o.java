package p304Z3;

/* JADX INFO: renamed from: Z3.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3140o {

    /* JADX INFO: renamed from: a */
    private final C3139n f11193a = new C3139n();

    /* JADX INFO: renamed from: a */
    public final C3139n m12235a() {
        return this.f11193a;
    }

    /* JADX INFO: renamed from: b */
    public final void m12236b() {
        if (!m12239e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12237c(Exception exc) {
        if (!m12240f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12238d(Object obj) {
        if (!m12241g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12239e() {
        return this.f11193a.m12205E();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12240f(Exception exc) {
        return this.f11193a.m12206F(exc);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12241g(Object obj) {
        return this.f11193a.m12207G(obj);
    }
}
