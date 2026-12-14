package p014B1;

/* JADX INFO: renamed from: B1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0126g implements InterfaceC0120a {

    /* JADX INFO: renamed from: a */
    private static C0126g f493a;

    private C0126g() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C0126g m521b() {
        try {
            if (f493a == null) {
                f493a = new C0126g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f493a;
    }

    @Override // p014B1.InterfaceC0120a
    /* JADX INFO: renamed from: a */
    public void mo505a(InterfaceC0120a.a aVar, Class cls, String str, Throwable th) {
    }
}
