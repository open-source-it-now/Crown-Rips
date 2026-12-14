package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3617g0 {

    /* JADX INFO: renamed from: f */
    private static final C3617g0 f14193f = new C3617g0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    private int f14194a;

    /* JADX INFO: renamed from: b */
    private int[] f14195b;

    /* JADX INFO: renamed from: c */
    private Object[] f14196c;

    /* JADX INFO: renamed from: d */
    private int f14197d;

    /* JADX INFO: renamed from: e */
    private boolean f14198e;

    private C3617g0() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: b */
    private void m15192b(int i10) {
        int[] iArr = this.f14195b;
        if (i10 > iArr.length) {
            int i11 = this.f14194a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f14195b = Arrays.copyOf(iArr, i10);
            this.f14196c = Arrays.copyOf(this.f14196c, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3617g0 m15193c() {
        return f14193f;
    }

    /* JADX INFO: renamed from: f */
    private static int m15194f(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    /* JADX INFO: renamed from: g */
    private static int m15195g(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    static C3617g0 m15196j(C3617g0 c3617g0, C3617g0 c3617g1) {
        int i10 = c3617g0.f14194a + c3617g1.f14194a;
        int[] iArrCopyOf = Arrays.copyOf(c3617g0.f14195b, i10);
        System.arraycopy(c3617g1.f14195b, 0, iArrCopyOf, c3617g0.f14194a, c3617g1.f14194a);
        Object[] objArrCopyOf = Arrays.copyOf(c3617g0.f14196c, i10);
        System.arraycopy(c3617g1.f14196c, 0, objArrCopyOf, c3617g0.f14194a, c3617g1.f14194a);
        return new C3617g0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: k */
    static C3617g0 m15197k() {
        return new C3617g0();
    }

    /* JADX INFO: renamed from: l */
    private static boolean m15198l(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m15199o(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    private static void m15200q(int i10, Object obj, InterfaceC3627l0 interfaceC3627l0) {
        int iM15492a = AbstractC3625k0.m15492a(i10);
        int iM15493b = AbstractC3625k0.m15493b(i10);
        if (iM15493b == 0) {
            interfaceC3627l0.mo15456p(iM15492a, ((Long) obj).longValue());
            return;
        }
        if (iM15493b == 1) {
            interfaceC3627l0.mo15447h(iM15492a, ((Long) obj).longValue());
            return;
        }
        if (iM15493b == 2) {
            interfaceC3627l0.mo15463w(iM15492a, (AbstractC3614f) obj);
            return;
        }
        if (iM15493b != 3) {
            if (iM15493b != 5) {
                throw new RuntimeException(C3637v.m15591e());
            }
            interfaceC3627l0.mo15442d(iM15492a, ((Integer) obj).intValue());
        } else if (interfaceC3627l0.mo15449i() == InterfaceC3627l0.a.ASCENDING) {
            interfaceC3627l0.mo15459s(iM15492a);
            ((C3617g0) obj).m15209r(interfaceC3627l0);
            interfaceC3627l0.mo15429F(iM15492a);
        } else {
            interfaceC3627l0.mo15429F(iM15492a);
            ((C3617g0) obj).m15209r(interfaceC3627l0);
            interfaceC3627l0.mo15459s(iM15492a);
        }
    }

    /* JADX INFO: renamed from: a */
    void m15201a() {
        if (!this.f14198e) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: d */
    public int m15202d() {
        int iM15255R;
        int i10 = this.f14197d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f14194a; i12++) {
            int i13 = this.f14195b[i12];
            int iM15492a = AbstractC3625k0.m15492a(i13);
            int iM15493b = AbstractC3625k0.m15493b(i13);
            if (iM15493b == 0) {
                iM15255R = AbstractC3620i.m15255R(iM15492a, ((Long) this.f14196c[i12]).longValue());
            } else if (iM15493b == 1) {
                iM15255R = AbstractC3620i.m15272n(iM15492a, ((Long) this.f14196c[i12]).longValue());
            } else if (iM15493b == 2) {
                iM15255R = AbstractC3620i.m15264f(iM15492a, (AbstractC3614f) this.f14196c[i12]);
            } else if (iM15493b == 3) {
                iM15255R = (AbstractC3620i.m15252O(iM15492a) * 2) + ((C3617g0) this.f14196c[i12]).m15202d();
            } else {
                if (iM15493b != 5) {
                    throw new IllegalStateException(C3637v.m15591e());
                }
                iM15255R = AbstractC3620i.m15270l(iM15492a, ((Integer) this.f14196c[i12]).intValue());
            }
            i11 += iM15255R;
        }
        this.f14197d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public int m15203e() {
        int i10 = this.f14197d;
        if (i10 != -1) {
            return i10;
        }
        int iM15241D = 0;
        for (int i11 = 0; i11 < this.f14194a; i11++) {
            iM15241D += AbstractC3620i.m15241D(AbstractC3625k0.m15492a(this.f14195b[i11]), (AbstractC3614f) this.f14196c[i11]);
        }
        this.f14197d = iM15241D;
        return iM15241D;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3617g0)) {
            return false;
        }
        C3617g0 c3617g0 = (C3617g0) obj;
        int i10 = this.f14194a;
        return i10 == c3617g0.f14194a && m15199o(this.f14195b, c3617g0.f14195b, i10) && m15198l(this.f14196c, c3617g0.f14196c, this.f14194a);
    }

    /* JADX INFO: renamed from: h */
    public void m15204h() {
        if (this.f14198e) {
            this.f14198e = false;
        }
    }

    public int hashCode() {
        int i10 = this.f14194a;
        return ((((527 + i10) * 31) + m15194f(this.f14195b, i10)) * 31) + m15195g(this.f14196c, this.f14194a);
    }

    /* JADX INFO: renamed from: i */
    C3617g0 m15205i(C3617g0 c3617g0) {
        if (c3617g0.equals(m15193c())) {
            return this;
        }
        m15201a();
        int i10 = this.f14194a + c3617g0.f14194a;
        m15192b(i10);
        System.arraycopy(c3617g0.f14195b, 0, this.f14195b, this.f14194a, c3617g0.f14194a);
        System.arraycopy(c3617g0.f14196c, 0, this.f14196c, this.f14194a, c3617g0.f14194a);
        this.f14194a = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    final void m15206m(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f14194a; i11++) {
            AbstractC3590L.m14848d(sb2, i10, String.valueOf(AbstractC3625k0.m15492a(this.f14195b[i11])), this.f14196c[i11]);
        }
    }

    /* JADX INFO: renamed from: n */
    void m15207n(int i10, Object obj) {
        m15201a();
        m15192b(this.f14194a + 1);
        int[] iArr = this.f14195b;
        int i11 = this.f14194a;
        iArr[i11] = i10;
        this.f14196c[i11] = obj;
        this.f14194a = i11 + 1;
    }

    /* JADX INFO: renamed from: p */
    void m15208p(InterfaceC3627l0 interfaceC3627l0) {
        if (interfaceC3627l0.mo15449i() == InterfaceC3627l0.a.DESCENDING) {
            for (int i10 = this.f14194a - 1; i10 >= 0; i10--) {
                interfaceC3627l0.mo15441c(AbstractC3625k0.m15492a(this.f14195b[i10]), this.f14196c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f14194a; i11++) {
            interfaceC3627l0.mo15441c(AbstractC3625k0.m15492a(this.f14195b[i11]), this.f14196c[i11]);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m15209r(InterfaceC3627l0 interfaceC3627l0) {
        if (this.f14194a == 0) {
            return;
        }
        if (interfaceC3627l0.mo15449i() == InterfaceC3627l0.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f14194a; i10++) {
                m15200q(this.f14195b[i10], this.f14196c[i10], interfaceC3627l0);
            }
            return;
        }
        for (int i11 = this.f14194a - 1; i11 >= 0; i11--) {
            m15200q(this.f14195b[i11], this.f14196c[i11], interfaceC3627l0);
        }
    }

    private C3617g0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f14197d = -1;
        this.f14194a = i10;
        this.f14195b = iArr;
        this.f14196c = objArr;
        this.f14198e = z10;
    }
}
