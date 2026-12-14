package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3622j implements InterfaceC3627l0 {

    /* JADX INFO: renamed from: a */
    private final AbstractC3620i f14237a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14238a;

        static {
            int[] iArr = new int[AbstractC3625k0.b.values().length];
            f14238a = iArr;
            try {
                iArr[AbstractC3625k0.b.f14252p.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14251o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14249i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14259w.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14261y.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14257u.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14250n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14247e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14260x.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14262z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14248f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14238a[AbstractC3625k0.b.f14253q.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private C3622j(AbstractC3620i abstractC3620i) {
        AbstractC3620i abstractC3620i2 = (AbstractC3620i) AbstractC3636u.m15581b(abstractC3620i, "output");
        this.f14237a = abstractC3620i2;
        abstractC3620i2.f14206a = this;
    }

    /* JADX INFO: renamed from: P */
    public static C3622j m15406P(AbstractC3620i abstractC3620i) {
        C3622j c3622j = abstractC3620i.f14206a;
        return c3622j != null ? c3622j : new C3622j(abstractC3620i);
    }

    /* JADX INFO: renamed from: Q */
    private void m15407Q(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.mo15306a0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15262d = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15262d += AbstractC3620i.m15262d(((Boolean) list.get(i12)).booleanValue());
        }
        this.f14237a.mo15299O0(iM15262d);
        while (i11 < list.size()) {
            this.f14237a.m15307b0(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: R */
    private void m15408R(int i10, boolean z10, Object obj, C3581C.a aVar) {
        this.f14237a.mo15297M0(i10, 2);
        this.f14237a.mo15299O0(C3581C.m14808b(aVar, Boolean.valueOf(z10), obj));
        C3581C.m14810e(this.f14237a, aVar, Boolean.valueOf(z10), obj);
    }

    /* JADX INFO: renamed from: S */
    private void m15409S(int i10, C3581C.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            Object obj = map.get(Integer.valueOf(i13));
            this.f14237a.mo15297M0(i10, 2);
            this.f14237a.mo15299O0(C3581C.m14808b(aVar, Integer.valueOf(i13), obj));
            C3581C.m14810e(this.f14237a, aVar, Integer.valueOf(i13), obj);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m15410T(int i10, C3581C.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = ((Long) it.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            Object obj = map.get(Long.valueOf(j10));
            this.f14237a.mo15297M0(i10, 2);
            this.f14237a.mo15299O0(C3581C.m14808b(aVar, Long.valueOf(j10), obj));
            C3581C.m14810e(this.f14237a, aVar, Long.valueOf(j10), obj);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m15411U(int i10, C3581C.a aVar, Map map) {
        switch (a.f14238a[aVar.f14082a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    m15408R(i10, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    m15408R(i10, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m15409S(i10, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                m15410T(i10, aVar, map);
                return;
            case 12:
                m15412V(i10, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f14082a);
        }
    }

    /* JADX INFO: renamed from: V */
    private void m15412V(int i10, C3581C.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = (String) it.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            this.f14237a.mo15297M0(i10, 2);
            this.f14237a.mo15299O0(C3581C.m14808b(aVar, str, obj));
            C3581C.m14810e(this.f14237a, aVar, str, obj);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m15413W(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15312g0(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15267i = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15267i += AbstractC3620i.m15267i(((Double) list.get(i12)).doubleValue());
        }
        this.f14237a.mo15299O0(iM15267i);
        while (i11 < list.size()) {
            this.f14237a.m15313h0(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: X */
    private void m15414X(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15314i0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15269k = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15269k += AbstractC3620i.m15269k(((Integer) list.get(i12)).intValue());
        }
        this.f14237a.mo15299O0(iM15269k);
        while (i11 < list.size()) {
            this.f14237a.m15315j0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m15415Y(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.mo15316k0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15271m = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15271m += AbstractC3620i.m15271m(((Integer) list.get(i12)).intValue());
        }
        this.f14237a.mo15299O0(iM15271m);
        while (i11 < list.size()) {
            this.f14237a.mo15317l0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m15416Z(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.mo15318m0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15273o = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15273o += AbstractC3620i.m15273o(((Long) list.get(i12)).longValue());
        }
        this.f14237a.mo15299O0(iM15273o);
        while (i11 < list.size()) {
            this.f14237a.mo15319n0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m15417a0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15320o0(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15275q = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15275q += AbstractC3620i.m15275q(((Float) list.get(i12)).floatValue());
        }
        this.f14237a.mo15299O0(iM15275q);
        while (i11 < list.size()) {
            this.f14237a.m15321p0(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m15418b0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.mo15326u0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15280v = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15280v += AbstractC3620i.m15280v(((Integer) list.get(i12)).intValue());
        }
        this.f14237a.mo15299O0(iM15280v);
        while (i11 < list.size()) {
            this.f14237a.mo15327v0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m15419c0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15328w0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15282x = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15282x += AbstractC3620i.m15282x(((Long) list.get(i12)).longValue());
        }
        this.f14237a.mo15299O0(iM15282x);
        while (i11 < list.size()) {
            this.f14237a.m15329x0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: d0 */
    private void m15420d0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15287C0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15243F = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15243F += AbstractC3620i.m15243F(((Integer) list.get(i12)).intValue());
        }
        this.f14237a.mo15299O0(iM15243F);
        while (i11 < list.size()) {
            this.f14237a.m15288D0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m15421e0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15289E0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15245H = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15245H += AbstractC3620i.m15245H(((Long) list.get(i12)).longValue());
        }
        this.f14237a.mo15299O0(iM15245H);
        while (i11 < list.size()) {
            this.f14237a.m15290F0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m15422g0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15293I0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15249L = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15249L += AbstractC3620i.m15249L(((Long) list.get(i12)).longValue());
        }
        this.f14237a.mo15299O0(iM15249L);
        while (i11 < list.size()) {
            this.f14237a.m15294J0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m15423i0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.mo15300P0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15256S = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15256S += AbstractC3620i.m15256S(((Long) list.get(i12)).longValue());
        }
        this.f14237a.mo15299O0(iM15256S);
        while (i11 < list.size()) {
            this.f14237a.mo15301Q0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: A */
    public void mo15424A(int i10, List list, boolean z10) {
        m15407Q(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: B */
    public void mo15425B(int i10, List list, boolean z10) {
        m15448h0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: C */
    public void mo15426C(int i10, List list, boolean z10) {
        m15422g0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: D */
    public void mo15427D(int i10, long j10) {
        this.f14237a.m15293I0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: E */
    public void mo15428E(int i10, float f10) {
        this.f14237a.m15320o0(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: F */
    public void mo15429F(int i10) {
        this.f14237a.mo15297M0(i10, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: G */
    public void mo15430G(int i10, List list, boolean z10) {
        m15445f0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: H */
    public void mo15431H(int i10, int i11) {
        this.f14237a.m15314i0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: I */
    public void mo15432I(int i10, List list, boolean z10) {
        m15419c0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: J */
    public void mo15433J(int i10, List list, boolean z10) {
        m15414X(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: K */
    public void mo15434K(int i10, List list, boolean z10) {
        m15413W(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: L */
    public void mo15435L(int i10, C3581C.a aVar, Map map) {
        if (this.f14237a.m15304X()) {
            m15411U(i10, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f14237a.mo15297M0(i10, 2);
            this.f14237a.mo15299O0(C3581C.m14808b(aVar, entry.getKey(), entry.getValue()));
            C3581C.m14810e(this.f14237a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: M */
    public void mo15436M(int i10, int i11) {
        this.f14237a.m15291G0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: N */
    public void mo15437N(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f14237a.mo15310e0(i10, (AbstractC3614f) list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: O */
    public void mo15438O(int i10, Object obj, InterfaceC3602Y interfaceC3602Y) {
        this.f14237a.m15323r0(i10, (InterfaceC3588J) obj, interfaceC3602Y);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: a */
    public void mo15439a(int i10, List list, boolean z10) {
        m15417a0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: b */
    public void mo15440b(int i10, int i11) {
        this.f14237a.mo15298N0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: c */
    public final void mo15441c(int i10, Object obj) {
        if (obj instanceof AbstractC3614f) {
            this.f14237a.mo15286B0(i10, (AbstractC3614f) obj);
        } else {
            this.f14237a.mo15285A0(i10, (InterfaceC3588J) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: d */
    public void mo15442d(int i10, int i11) {
        this.f14237a.mo15316k0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: e */
    public void mo15443e(int i10, double d10) {
        this.f14237a.m15312g0(i10, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: f */
    public void mo15444f(int i10, List list, boolean z10) {
        m15421e0(i10, list, z10);
    }

    /* JADX INFO: renamed from: f0 */
    public void m15445f0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.m15291G0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15247J = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15247J += AbstractC3620i.m15247J(((Integer) list.get(i12)).intValue());
        }
        this.f14237a.mo15299O0(iM15247J);
        while (i11 < list.size()) {
            this.f14237a.m15292H0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: g */
    public void mo15446g(int i10, List list, boolean z10) {
        m15423i0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: h */
    public void mo15447h(int i10, long j10) {
        this.f14237a.mo15318m0(i10, j10);
    }

    /* JADX INFO: renamed from: h0 */
    public void m15448h0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f14237a.mo15298N0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f14237a.mo15297M0(i10, 2);
        int iM15254Q = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM15254Q += AbstractC3620i.m15254Q(((Integer) list.get(i12)).intValue());
        }
        this.f14237a.mo15299O0(iM15254Q);
        while (i11 < list.size()) {
            this.f14237a.mo15299O0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: i */
    public InterfaceC3627l0.a mo15449i() {
        return InterfaceC3627l0.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: j */
    public void mo15450j(int i10, List list, InterfaceC3602Y interfaceC3602Y) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo15466z(i10, list.get(i11), interfaceC3602Y);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: k */
    public void mo15451k(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f14237a.mo15295K0(i10, (String) list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: l */
    public void mo15452l(int i10, List list, InterfaceC3602Y interfaceC3602Y) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            mo15438O(i10, list.get(i11), interfaceC3602Y);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: m */
    public void mo15453m(int i10, String str) {
        this.f14237a.mo15295K0(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: n */
    public void mo15454n(int i10, long j10) {
        this.f14237a.mo15300P0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: o */
    public void mo15455o(int i10, List list, boolean z10) {
        m15418b0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: p */
    public void mo15456p(int i10, long j10) {
        this.f14237a.m15328w0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: q */
    public void mo15457q(int i10, boolean z10) {
        this.f14237a.mo15306a0(i10, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: r */
    public void mo15458r(int i10, int i11) {
        this.f14237a.m15287C0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: s */
    public void mo15459s(int i10) {
        this.f14237a.mo15297M0(i10, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: t */
    public void mo15460t(int i10, int i11) {
        this.f14237a.mo15326u0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: u */
    public void mo15461u(int i10, List list, boolean z10) {
        m15416Z(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: v */
    public void mo15462v(int i10, List list, boolean z10) {
        m15420d0(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: w */
    public void mo15463w(int i10, AbstractC3614f abstractC3614f) {
        this.f14237a.mo15310e0(i10, abstractC3614f);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: x */
    public void mo15464x(int i10, long j10) {
        this.f14237a.m15289E0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: y */
    public void mo15465y(int i10, List list, boolean z10) {
        m15415Y(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3627l0
    /* JADX INFO: renamed from: z */
    public void mo15466z(int i10, Object obj, InterfaceC3602Y interfaceC3602Y) {
        this.f14237a.mo15330y0(i10, (InterfaceC3588J) obj, interfaceC3602Y);
    }
}
