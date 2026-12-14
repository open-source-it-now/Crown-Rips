package p190P9;

/* JADX INFO: renamed from: P9.D0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1935D0 extends C1943H0 implements InterfaceC1928A {

    /* JADX INFO: renamed from: c */
    private final boolean f6894c;

    public C1935D0(InterfaceC1931B0 interfaceC1931B0) {
        super(true);
        m7584b0(interfaceC1931B0);
        this.f6894c = m7498I0();
    }

    /* JADX INFO: renamed from: I0 */
    private final boolean m7498I0() {
        C1943H0 c1943h0M7531u;
        InterfaceC2027u interfaceC2027uM7580V = m7580V();
        C2029v c2029v = interfaceC2027uM7580V instanceof C2029v ? (C2029v) interfaceC2027uM7580V : null;
        if (c2029v != null && (c1943h0M7531u = c2029v.m7531u()) != null) {
            while (!c1943h0M7531u.mo7499Q()) {
                InterfaceC2027u interfaceC2027uM7580V2 = c1943h0M7531u.m7580V();
                C2029v c2029v2 = interfaceC2027uM7580V2 instanceof C2029v ? (C2029v) interfaceC2027uM7580V2 : null;
                if (c2029v2 == null || (c1943h0M7531u = c2029v2.m7531u()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: Q */
    public boolean mo7499Q() {
        return this.f6894c;
    }

    @Override // p190P9.C1943H0
    /* JADX INFO: renamed from: S */
    public boolean mo7500S() {
        return true;
    }
}
