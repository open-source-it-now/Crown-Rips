package p062F1;

/* JADX INFO: renamed from: F1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0596c implements InterfaceC0595b {

    /* JADX INFO: renamed from: a */
    private static C0596c f2022a;

    private C0596c() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C0596c m2371b() {
        try {
            if (f2022a == null) {
                f2022a = new C0596c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2022a;
    }

    @Override // p062F1.InterfaceC0595b
    /* JADX INFO: renamed from: a */
    public void mo2370a(InterfaceC0594a interfaceC0594a) {
    }
}
