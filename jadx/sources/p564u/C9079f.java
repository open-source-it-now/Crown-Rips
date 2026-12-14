package p564u;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p527r.C8846d;
import p527r.C8851i;
import p576v.AbstractC9186h;
import p576v.AbstractC9187i;
import p576v.C9180b;
import p576v.C9183e;

/* JADX INFO: renamed from: u.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9079f extends AbstractC9086m {

    /* JADX INFO: renamed from: M0 */
    private int f34098M0;

    /* JADX INFO: renamed from: Q0 */
    int f34102Q0;

    /* JADX INFO: renamed from: R0 */
    int f34103R0;

    /* JADX INFO: renamed from: S0 */
    int f34104S0;

    /* JADX INFO: renamed from: T0 */
    int f34105T0;

    /* JADX INFO: renamed from: K0 */
    C9180b f34096K0 = new C9180b(this);

    /* JADX INFO: renamed from: L0 */
    public C9183e f34097L0 = new C9183e(this);

    /* JADX INFO: renamed from: N0 */
    protected C9180b.b f34099N0 = null;

    /* JADX INFO: renamed from: O0 */
    private boolean f34100O0 = false;

    /* JADX INFO: renamed from: P0 */
    protected C8846d f34101P0 = new C8846d();

    /* JADX INFO: renamed from: U0 */
    public int f34106U0 = 0;

    /* JADX INFO: renamed from: V0 */
    public int f34107V0 = 0;

    /* JADX INFO: renamed from: W0 */
    C9076c[] f34108W0 = new C9076c[4];

    /* JADX INFO: renamed from: X0 */
    C9076c[] f34109X0 = new C9076c[4];

    /* JADX INFO: renamed from: Y0 */
    public boolean f34110Y0 = false;

    /* JADX INFO: renamed from: Z0 */
    public boolean f34111Z0 = false;

    /* JADX INFO: renamed from: a1 */
    public boolean f34112a1 = false;

    /* JADX INFO: renamed from: b1 */
    public int f34113b1 = 0;

    /* JADX INFO: renamed from: c1 */
    public int f34114c1 = 0;

    /* JADX INFO: renamed from: d1 */
    private int f34115d1 = 257;

    /* JADX INFO: renamed from: e1 */
    public boolean f34116e1 = false;

    /* JADX INFO: renamed from: f1 */
    private boolean f34117f1 = false;

    /* JADX INFO: renamed from: g1 */
    private boolean f34118g1 = false;

    /* JADX INFO: renamed from: h1 */
    int f34119h1 = 0;

    /* JADX INFO: renamed from: i1 */
    private WeakReference f34120i1 = null;

    /* JADX INFO: renamed from: j1 */
    private WeakReference f34121j1 = null;

    /* JADX INFO: renamed from: k1 */
    private WeakReference f34122k1 = null;

    /* JADX INFO: renamed from: l1 */
    private WeakReference f34123l1 = null;

    /* JADX INFO: renamed from: m1 */
    HashSet f34124m1 = new HashSet();

    /* JADX INFO: renamed from: n1 */
    public C9180b.a f34125n1 = new C9180b.a();

    /* JADX INFO: renamed from: M1 */
    public static boolean m38978M1(int i10, C9078e c9078e, C9180b.b bVar, C9180b.a aVar, int i11) {
        int i12;
        int i13;
        if (bVar == null) {
            return false;
        }
        if (c9078e.m38909S() == 8 || (c9078e instanceof C9081h) || (c9078e instanceof C9074a)) {
            aVar.f34436e = 0;
            aVar.f34437f = 0;
            return false;
        }
        aVar.f34432a = c9078e.m38873A();
        aVar.f34433b = c9078e.m38905Q();
        aVar.f34434c = c9078e.m38911T();
        aVar.f34435d = c9078e.m38972x();
        aVar.f34440i = false;
        aVar.f34441j = i11;
        C9078e.b bVar2 = aVar.f34432a;
        C9078e.b bVar3 = C9078e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f34433b == bVar3;
        boolean z12 = z10 && c9078e.f34042c0 > 0.0f;
        boolean z13 = z11 && c9078e.f34042c0 > 0.0f;
        if (z10 && c9078e.m38919X(0) && c9078e.f34079v == 0 && !z12) {
            aVar.f34432a = C9078e.b.WRAP_CONTENT;
            if (z11 && c9078e.f34081w == 0) {
                aVar.f34432a = C9078e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && c9078e.m38919X(1) && c9078e.f34081w == 0 && !z13) {
            aVar.f34433b = C9078e.b.WRAP_CONTENT;
            if (z10 && c9078e.f34079v == 0) {
                aVar.f34433b = C9078e.b.FIXED;
            }
            z11 = false;
        }
        if (c9078e.mo38833k0()) {
            aVar.f34432a = C9078e.b.FIXED;
            z10 = false;
        }
        if (c9078e.mo38834l0()) {
            aVar.f34433b = C9078e.b.FIXED;
            z11 = false;
        }
        if (z12) {
            if (c9078e.f34083x[0] == 4) {
                aVar.f34432a = C9078e.b.FIXED;
            } else if (!z11) {
                C9078e.b bVar4 = aVar.f34433b;
                C9078e.b bVar5 = C9078e.b.FIXED;
                if (bVar4 == bVar5) {
                    i13 = aVar.f34435d;
                } else {
                    aVar.f34432a = C9078e.b.WRAP_CONTENT;
                    bVar.mo14271b(c9078e, aVar);
                    i13 = aVar.f34437f;
                }
                aVar.f34432a = bVar5;
                aVar.f34434c = (int) (c9078e.m38968v() * i13);
            }
        }
        if (z13) {
            if (c9078e.f34083x[1] == 4) {
                aVar.f34433b = C9078e.b.FIXED;
            } else if (!z10) {
                C9078e.b bVar6 = aVar.f34432a;
                C9078e.b bVar7 = C9078e.b.FIXED;
                if (bVar6 == bVar7) {
                    i12 = aVar.f34434c;
                } else {
                    aVar.f34433b = C9078e.b.WRAP_CONTENT;
                    bVar.mo14271b(c9078e, aVar);
                    i12 = aVar.f34436e;
                }
                aVar.f34433b = bVar7;
                if (c9078e.m38970w() == -1) {
                    aVar.f34435d = (int) (i12 / c9078e.m38968v());
                } else {
                    aVar.f34435d = (int) (c9078e.m38968v() * i12);
                }
            }
        }
        bVar.mo14271b(c9078e, aVar);
        c9078e.m38934e1(aVar.f34436e);
        c9078e.m38884F0(aVar.f34437f);
        c9078e.m38882E0(aVar.f34439h);
        c9078e.m38967u0(aVar.f34438g);
        aVar.f34441j = C9180b.a.f34429k;
        return aVar.f34440i;
    }

    /* JADX INFO: renamed from: O1 */
    private void m38979O1() {
        this.f34106U0 = 0;
        this.f34107V0 = 0;
    }

    /* JADX INFO: renamed from: r1 */
    private void m38980r1(C9078e c9078e) {
        int i10 = this.f34106U0 + 1;
        C9076c[] c9076cArr = this.f34109X0;
        if (i10 >= c9076cArr.length) {
            this.f34109X0 = (C9076c[]) Arrays.copyOf(c9076cArr, c9076cArr.length * 2);
        }
        this.f34109X0[this.f34106U0] = new C9076c(c9078e, 0, m38993J1());
        this.f34106U0++;
    }

    /* JADX INFO: renamed from: u1 */
    private void m38981u1(C9077d c9077d, C8851i c8851i) {
        this.f34101P0.m37824h(c8851i, this.f34101P0.m37831q(c9077d), 0, 5);
    }

    /* JADX INFO: renamed from: v1 */
    private void m38982v1(C9077d c9077d, C8851i c8851i) {
        this.f34101P0.m37824h(this.f34101P0.m37831q(c9077d), c8851i, 0, 5);
    }

    /* JADX INFO: renamed from: w1 */
    private void m38983w1(C9078e c9078e) {
        int i10 = this.f34107V0 + 1;
        C9076c[] c9076cArr = this.f34108W0;
        if (i10 >= c9076cArr.length) {
            this.f34108W0 = (C9076c[]) Arrays.copyOf(c9076cArr, c9076cArr.length * 2);
        }
        this.f34108W0[this.f34107V0] = new C9076c(c9078e, 1, m38993J1());
        this.f34107V0++;
    }

    /* JADX INFO: renamed from: A1 */
    public boolean m38984A1(boolean z10) {
        return this.f34097L0.m39439g(z10);
    }

    /* JADX INFO: renamed from: B1 */
    public boolean m38985B1(boolean z10, int i10) {
        return this.f34097L0.m39440h(z10, i10);
    }

    /* JADX INFO: renamed from: C1 */
    public C9180b.b m38986C1() {
        return this.f34099N0;
    }

    /* JADX INFO: renamed from: D1 */
    public int m38987D1() {
        return this.f34115d1;
    }

    /* JADX INFO: renamed from: E1 */
    public C8846d m38988E1() {
        return this.f34101P0;
    }

    /* JADX INFO: renamed from: F1 */
    public boolean m38989F1() {
        return false;
    }

    /* JADX INFO: renamed from: G1 */
    public void m38990G1() {
        this.f34097L0.m39441j();
    }

    /* JADX INFO: renamed from: H1 */
    public void m38991H1() {
        this.f34097L0.m39442k();
    }

    /* JADX INFO: renamed from: I1 */
    public boolean m38992I1() {
        return this.f34118g1;
    }

    /* JADX INFO: renamed from: J1 */
    public boolean m38993J1() {
        return this.f34100O0;
    }

    /* JADX INFO: renamed from: K1 */
    public boolean m38994K1() {
        return this.f34117f1;
    }

    /* JADX INFO: renamed from: L1 */
    public long m38995L1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f34102Q0 = i17;
        this.f34103R0 = i18;
        return this.f34096K0.m39420d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m38996N1(int i10) {
        return (this.f34115d1 & i10) == i10;
    }

    /* JADX INFO: renamed from: P1 */
    public void m38997P1(C9180b.b bVar) {
        this.f34099N0 = bVar;
        this.f34097L0.m39444n(bVar);
    }

    /* JADX INFO: renamed from: Q1 */
    public void m38998Q1(int i10) {
        this.f34115d1 = i10;
        C8846d.f33061r = m38996N1(UserVerificationMethods.USER_VERIFY_NONE);
    }

    /* JADX INFO: renamed from: R1 */
    public void m38999R1(int i10) {
        this.f34098M0 = i10;
    }

    /* JADX INFO: renamed from: S1 */
    public void m39000S1(boolean z10) {
        this.f34100O0 = z10;
    }

    /* JADX INFO: renamed from: T1 */
    public boolean m39001T1(C8846d c8846d, boolean[] zArr) {
        zArr[2] = false;
        boolean zM38996N1 = m38996N1(64);
        mo38948k1(c8846d, zM38996N1);
        int size = this.f34193J0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C9078e c9078e = (C9078e) this.f34193J0.get(i10);
            c9078e.mo38948k1(c8846d, zM38996N1);
            if (c9078e.m38923Z()) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: U1 */
    public void m39002U1() {
        this.f34096K0.m39421e(this);
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: j1 */
    public void mo38946j1(boolean z10, boolean z11) {
        super.mo38946j1(z10, z11);
        int size = this.f34193J0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C9078e) this.f34193J0.get(i10)).mo38946j1(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226 A[LOOP:5: B:123:0x0224->B:124:0x0226, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:164:0x0329 A[PHI: r13 r19
  0x0329: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
  0x0329: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x032d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // p564u.AbstractC9086m
    /* JADX INFO: renamed from: m1 */
    public void mo39003m1() {
        int i10;
        int i11;
        boolean z10;
        int i12;
        ?? r18;
        char c10;
        ?? M39005q1;
        int i13;
        ?? M39001T1;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i14;
        ?? r112;
        ?? r15;
        ?? r16;
        C9078e.b bVar;
        C9078e.b bVar2;
        ?? r10;
        C9078e.b bVar3;
        int i15 = 0;
        this.f34046e0 = 0;
        this.f34048f0 = 0;
        this.f34117f1 = false;
        this.f34118g1 = false;
        int size = this.f34193J0.size();
        int iMax3 = Math.max(0, m38911T());
        int iMax4 = Math.max(0, m38972x());
        C9078e.b[] bVarArr = this.f34035Y;
        boolean z11 = true;
        C9078e.b bVar4 = bVarArr[1];
        C9078e.b bVar5 = bVarArr[0];
        if (this.f34098M0 == 0 && AbstractC9084k.m39083b(this.f34115d1, 1)) {
            AbstractC9186h.m39455h(this, m38986C1());
            for (int i16 = 0; i16 < size; i16++) {
                C9078e c9078e = (C9078e) this.f34193J0.get(i16);
                if (c9078e.m38945j0() && !(c9078e instanceof C9081h) && !(c9078e instanceof C9074a) && !(c9078e instanceof AbstractC9085l) && !c9078e.m38942i0()) {
                    C9078e.b bVarM38966u = c9078e.m38966u(0);
                    C9078e.b bVarM38966u2 = c9078e.m38966u(1);
                    C9078e.b bVar6 = C9078e.b.MATCH_CONSTRAINT;
                    if (bVarM38966u != bVar6 || c9078e.f34079v == 1 || bVarM38966u2 != bVar6 || c9078e.f34081w == 1) {
                        m38978M1(0, c9078e, this.f34099N0, new C9180b.a(), C9180b.a.f34429k);
                    }
                }
            }
        }
        char c11 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = C9078e.b.WRAP_CONTENT) || bVar4 == bVar3) && AbstractC9084k.m39083b(this.f34115d1, UserVerificationMethods.USER_VERIFY_ALL) && AbstractC9187i.m39459c(this, m38986C1()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= m38911T() || iMax3 <= 0) {
                    iMax3 = m38911T();
                } else {
                    m38934e1(iMax3);
                    this.f34117f1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= m38972x() || iMax4 <= 0) {
                    iMax4 = m38972x();
                } else {
                    m38884F0(iMax4);
                    this.f34118g1 = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = m38996N1(64) || m38996N1(128);
        C8846d c8846d = this.f34101P0;
        c8846d.f33076h = false;
        c8846d.f33077i = false;
        if (this.f34115d1 != 0 && z12) {
            c8846d.f33077i = true;
        }
        ArrayList arrayList = this.f34193J0;
        C9078e.b bVarM38873A = m38873A();
        C9078e.b bVar7 = C9078e.b.WRAP_CONTENT;
        boolean z13 = bVarM38873A == bVar7 || m38905Q() == bVar7;
        m38979O1();
        for (int i17 = 0; i17 < size; i17++) {
            C9078e c9078e2 = (C9078e) this.f34193J0.get(i17);
            if (c9078e2 instanceof AbstractC9086m) {
                ((AbstractC9086m) c9078e2).mo39003m1();
            }
        }
        boolean zM38996N1 = m38996N1(64);
        ?? r17 = z10;
        int i18 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i19 = i18 + 1;
            try {
                this.f34101P0.m37817D();
                m38979O1();
                m38950m(this.f34101P0);
                int i20 = i15;
                while (i20 < size) {
                    i12 = i15;
                    try {
                        c10 = c11;
                        try {
                            ((C9078e) this.f34193J0.get(i20)).m38950m(this.f34101P0);
                            i20++;
                            i15 = i12;
                            c11 = c10;
                        } catch (Exception e10) {
                            e = e10;
                            r18 = z11;
                            M39005q1 = r113;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (M39005q1 != 0) {
                                M39001T1 = m39001T1(this.f34101P0, AbstractC9084k.f34179a);
                            } else {
                                mo38948k1(this.f34101P0, zM38996N1);
                                for (i13 = i12; i13 < size; i13++) {
                                    ((C9078e) this.f34193J0.get(i13)).mo38948k1(this.f34101P0, zM38996N1);
                                }
                                M39001T1 = i12;
                            }
                            if (z13) {
                                r19 = M39001T1 == true ? 1 : 0;
                            } else {
                                r19 = M39001T1 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f34060l0, m38911T());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > m38911T()) {
                                m38934e1(iMax);
                                this.f34035Y[i12] = C9078e.b.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.f34062m0, m38972x());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > m38972x()) {
                                m38884F0(iMax2);
                                this.f34035Y[r18] = C9078e.b.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                bVar = this.f34035Y[i12];
                                bVar2 = C9078e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f34035Y[r10] == bVar2) {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i14 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i19 > i14) {
                                r16 = i12;
                            } else {
                                r16 = r112;
                            }
                            i18 = i19;
                            i15 = i12;
                            c11 = c10;
                            z11 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c10 = c11;
                    }
                }
                i12 = i15;
                c10 = c11;
                M39005q1 = m39005q1(this.f34101P0);
                WeakReference weakReference = this.f34120i1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z11;
                } else {
                    boolean z14 = z11;
                    try {
                        m38982v1((C9077d) this.f34120i1.get(), this.f34101P0.m37831q(this.f34025O));
                        this.f34120i1 = null;
                        r18 = z14;
                    } catch (Exception e12) {
                        e = e12;
                        M39005q1 = M39005q1;
                        r18 = z14;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference weakReference2 = this.f34122k1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    m38981u1((C9077d) this.f34122k1.get(), this.f34101P0.m37831q(this.f34027Q));
                    this.f34122k1 = null;
                }
                WeakReference weakReference3 = this.f34121j1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    m38982v1((C9077d) this.f34121j1.get(), this.f34101P0.m37831q(this.f34024N));
                    this.f34121j1 = null;
                }
                WeakReference weakReference4 = this.f34123l1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    m38981u1((C9077d) this.f34123l1.get(), this.f34101P0.m37831q(this.f34026P));
                    this.f34123l1 = null;
                }
                if (M39005q1 != 0) {
                    this.f34101P0.m37836z();
                }
            } catch (Exception e13) {
                e = e13;
                i12 = i15;
                r18 = z11;
                c10 = c11;
                M39005q1 = r113;
            }
            if (M39005q1 != 0) {
                M39001T1 = m39001T1(this.f34101P0, AbstractC9084k.f34179a);
            } else {
                mo38948k1(this.f34101P0, zM38996N1);
                while (i13 < size) {
                    ((C9078e) this.f34193J0.get(i13)).mo38948k1(this.f34101P0, zM38996N1);
                }
                M39001T1 = i12;
            }
            if (z13 || i19 >= 8 || !AbstractC9084k.f34179a[c10]) {
                r19 = M39001T1 == true ? 1 : 0;
            } else {
                int i21 = i12;
                int iMax5 = i21;
                int iMax6 = iMax5;
                ?? r11 = M39001T1;
                while (i21 < size) {
                    C9078e c9078e3 = (C9078e) this.f34193J0.get(i21);
                    iMax5 = Math.max(iMax5, c9078e3.f34046e0 + c9078e3.m38911T());
                    iMax6 = Math.max(iMax6, c9078e3.f34048f0 + c9078e3.m38972x());
                    i21++;
                    r11 = r11 == true ? 1 : 0;
                }
                ?? r116 = r11;
                int iMax7 = Math.max(this.f34060l0, iMax5);
                int iMax8 = Math.max(this.f34062m0, iMax6);
                C9078e.b bVar8 = C9078e.b.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (bVar5 == bVar8) {
                    r17 = r17;
                    r19 = r116;
                    if (m38911T() < iMax7) {
                        m38934e1(iMax7);
                        this.f34035Y[i12] = bVar8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (bVar4 == bVar8 && m38972x() < iMax8) {
                    m38884F0(iMax8);
                    this.f34035Y[r18] = bVar8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f34060l0, m38911T());
            r13 = r17;
            r110 = r19;
            if (iMax > m38911T()) {
                m38934e1(iMax);
                this.f34035Y[i12] = C9078e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f34062m0, m38972x());
            r14 = r13;
            r111 = r110;
            if (iMax2 > m38972x()) {
                m38884F0(iMax2);
                this.f34035Y[r18] = C9078e.b.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                bVar = this.f34035Y[i12];
                bVar2 = C9078e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i11 <= 0 || m38911T() <= i11) {
                    r10 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r12 = r18;
                    this.f34117f1 = r12;
                    this.f34035Y[i12] = C9078e.b.FIXED;
                    m38934e1(i11);
                    boolean z15 = r12 == true ? 1 : 0;
                    r111 = z15 ? 1 : 0;
                    r10 = r12;
                    r14 = z15;
                }
                if (this.f34035Y[r10] == bVar2 || i10 <= 0 || m38972x() <= i10) {
                    i14 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f34118g1 = r10;
                    this.f34035Y[r10] = C9078e.b.FIXED;
                    m38884F0(i10);
                    i14 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i14 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i19 > i14) {
                r16 = i12;
            } else {
                r16 = r112;
            }
            i18 = i19;
            i15 = i12;
            c11 = c10;
            z11 = true;
            r17 = r15;
            r113 = r16;
        }
        int i22 = i15;
        this.f34193J0 = arrayList;
        if (r17 != 0) {
            C9078e.b[] bVarArr2 = this.f34035Y;
            bVarArr2[i22] = bVar5;
            bVarArr2[1] = bVar4;
        }
        mo38965t0(this.f34101P0.m37834v());
    }

    /* JADX INFO: renamed from: p1 */
    void m39004p1(C9078e c9078e, int i10) {
        if (i10 == 0) {
            m38980r1(c9078e);
        } else if (i10 == 1) {
            m38983w1(c9078e);
        }
    }

    @Override // p564u.AbstractC9086m, p564u.C9078e
    /* JADX INFO: renamed from: q0 */
    public void mo38959q0() {
        this.f34101P0.m37817D();
        this.f34102Q0 = 0;
        this.f34104S0 = 0;
        this.f34103R0 = 0;
        this.f34105T0 = 0;
        this.f34116e1 = false;
        super.mo38959q0();
    }

    /* JADX INFO: renamed from: q1 */
    public boolean m39005q1(C8846d c8846d) {
        C9079f c9079f;
        C8846d c8846d2;
        boolean zM38996N1 = m38996N1(64);
        mo38831g(c8846d, zM38996N1);
        int size = this.f34193J0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C9078e c9078e = (C9078e) this.f34193J0.get(i10);
            c9078e.m38898M0(0, false);
            c9078e.m38898M0(1, false);
            if (c9078e instanceof C9074a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                C9078e c9078e2 = (C9078e) this.f34193J0.get(i11);
                if (c9078e2 instanceof C9074a) {
                    ((C9074a) c9078e2).m38840s1();
                }
            }
        }
        this.f34124m1.clear();
        for (int i12 = 0; i12 < size; i12++) {
            C9078e c9078e3 = (C9078e) this.f34193J0.get(i12);
            if (c9078e3.m38935f()) {
                if (c9078e3 instanceof AbstractC9085l) {
                    this.f34124m1.add(c9078e3);
                } else {
                    c9078e3.mo38831g(c8846d, zM38996N1);
                }
            }
        }
        while (this.f34124m1.size() > 0) {
            int size2 = this.f34124m1.size();
            Iterator it = this.f34124m1.iterator();
            while (it.hasNext()) {
                AbstractC9085l abstractC9085l = (AbstractC9085l) ((C9078e) it.next());
                if (abstractC9085l.m39095p1(this.f34124m1)) {
                    abstractC9085l.mo38831g(c8846d, zM38996N1);
                    this.f34124m1.remove(abstractC9085l);
                    break;
                }
            }
            if (size2 == this.f34124m1.size()) {
                Iterator it2 = this.f34124m1.iterator();
                while (it2.hasNext()) {
                    ((C9078e) it2.next()).mo38831g(c8846d, zM38996N1);
                }
                this.f34124m1.clear();
            }
        }
        if (C8846d.f33061r) {
            HashSet<C9078e> hashSet = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                C9078e c9078e4 = (C9078e) this.f34193J0.get(i13);
                if (!c9078e4.m38935f()) {
                    hashSet.add(c9078e4);
                }
            }
            c9079f = this;
            c8846d2 = c8846d;
            c9079f.m38932e(this, c8846d2, hashSet, m38873A() == C9078e.b.WRAP_CONTENT ? 0 : 1, false);
            for (C9078e c9078e5 : hashSet) {
                AbstractC9084k.m39082a(c9079f, c8846d2, c9078e5);
                c9078e5.mo38831g(c8846d2, zM38996N1);
            }
        } else {
            c9079f = this;
            c8846d2 = c8846d;
            for (int i14 = 0; i14 < size; i14++) {
                C9078e c9078e6 = (C9078e) c9079f.f34193J0.get(i14);
                if (c9078e6 instanceof C9079f) {
                    C9078e.b[] bVarArr = c9078e6.f34035Y;
                    C9078e.b bVar = bVarArr[0];
                    C9078e.b bVar2 = bVarArr[1];
                    C9078e.b bVar3 = C9078e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        c9078e6.m38892J0(C9078e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        c9078e6.m38926a1(C9078e.b.FIXED);
                    }
                    c9078e6.mo38831g(c8846d2, zM38996N1);
                    if (bVar == bVar3) {
                        c9078e6.m38892J0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        c9078e6.m38926a1(bVar2);
                    }
                } else {
                    AbstractC9084k.m39082a(c9079f, c8846d2, c9078e6);
                    if (!c9078e6.m38935f()) {
                        c9078e6.mo38831g(c8846d2, zM38996N1);
                    }
                }
            }
        }
        if (c9079f.f34106U0 > 0) {
            AbstractC9075b.m38845b(c9079f, c8846d2, null, 0);
        }
        if (c9079f.f34107V0 > 0) {
            AbstractC9075b.m38845b(c9079f, c8846d2, null, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: s1 */
    public void m39006s1(C9077d c9077d) {
        WeakReference weakReference = this.f34123l1;
        if (weakReference == null || weakReference.get() == null || c9077d.m38853e() > ((C9077d) this.f34123l1.get()).m38853e()) {
            this.f34123l1 = new WeakReference(c9077d);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public void m39007t1(C9077d c9077d) {
        WeakReference weakReference = this.f34121j1;
        if (weakReference == null || weakReference.get() == null || c9077d.m38853e() > ((C9077d) this.f34121j1.get()).m38853e()) {
            this.f34121j1 = new WeakReference(c9077d);
        }
    }

    /* JADX INFO: renamed from: x1 */
    void m39008x1(C9077d c9077d) {
        WeakReference weakReference = this.f34122k1;
        if (weakReference == null || weakReference.get() == null || c9077d.m38853e() > ((C9077d) this.f34122k1.get()).m38853e()) {
            this.f34122k1 = new WeakReference(c9077d);
        }
    }

    /* JADX INFO: renamed from: y1 */
    void m39009y1(C9077d c9077d) {
        WeakReference weakReference = this.f34120i1;
        if (weakReference == null || weakReference.get() == null || c9077d.m38853e() > ((C9077d) this.f34120i1.get()).m38853e()) {
            this.f34120i1 = new WeakReference(c9077d);
        }
    }

    /* JADX INFO: renamed from: z1 */
    public boolean m39010z1(boolean z10) {
        return this.f34097L0.m39438f(z10);
    }
}
