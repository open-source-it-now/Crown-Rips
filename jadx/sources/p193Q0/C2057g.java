package p193Q0;

/* JADX INFO: renamed from: Q0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2057g {

    /* JADX INFO: renamed from: a */
    private final C2056f f7115a = new C2056f();

    /* JADX INFO: renamed from: a */
    public C2056f m7917a() {
        return this.f7115a;
    }

    /* JADX INFO: renamed from: b */
    public void m7918b() {
        if (!m7921e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7919c(Exception exc) {
        if (!m7922f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7920d(Object obj) {
        if (!m7923g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m7921e() {
        return this.f7115a.m7913p();
    }

    /* JADX INFO: renamed from: f */
    public boolean m7922f(Exception exc) {
        return this.f7115a.m7914q(exc);
    }

    /* JADX INFO: renamed from: g */
    public boolean m7923g(Object obj) {
        return this.f7115a.m7915r(obj);
    }
}
