package p459l5;

/* JADX INFO: renamed from: l5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8169d implements InterfaceC8171f {

    /* JADX INFO: renamed from: c */
    private static final Object f31080c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile InterfaceC8171f f31081a;

    /* JADX INFO: renamed from: b */
    private volatile Object f31082b = f31080c;

    private C8169d(InterfaceC8171f interfaceC8171f) {
        this.f31081a = interfaceC8171f;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8171f m35200a(InterfaceC8171f interfaceC8171f) {
        interfaceC8171f.getClass();
        return interfaceC8171f instanceof C8169d ? interfaceC8171f : new C8169d(interfaceC8171f);
    }

    @Override // p459l5.InterfaceC8171f
    public final Object zza() {
        Object objZza;
        Object obj = this.f31082b;
        Object obj2 = f31080c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f31082b;
                if (objZza == obj2) {
                    objZza = this.f31081a.zza();
                    Object obj3 = this.f31082b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f31082b = objZza;
                    this.f31081a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}
