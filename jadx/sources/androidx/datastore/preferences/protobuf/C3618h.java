package androidx.datastore.preferences.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3618h implements InterfaceC3601X {

    /* JADX INFO: renamed from: a */
    private final AbstractC3616g f14199a;

    /* JADX INFO: renamed from: b */
    private int f14200b;

    /* JADX INFO: renamed from: c */
    private int f14201c;

    /* JADX INFO: renamed from: d */
    private int f14202d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14203a;

        static {
            int[] iArr = new int[AbstractC3625k0.b.values().length];
            f14203a = iArr;
            try {
                iArr[AbstractC3625k0.b.f14252p.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14256t.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14245c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14258v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14251o.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14250n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14246d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14249i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14247e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14255s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14259w.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14260x.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14261y.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14262z.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14253q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14257u.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14203a[AbstractC3625k0.b.f14248f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C3618h(AbstractC3616g abstractC3616g) {
        AbstractC3616g abstractC3616g2 = (AbstractC3616g) AbstractC3636u.m15581b(abstractC3616g, "input");
        this.f14199a = abstractC3616g2;
        abstractC3616g2.f14174d = this;
    }

    /* JADX INFO: renamed from: O */
    public static C3618h m15210O(AbstractC3616g abstractC3616g) {
        C3618h c3618h = abstractC3616g.f14174d;
        return c3618h != null ? c3618h : new C3618h(abstractC3616g);
    }

    /* JADX INFO: renamed from: P */
    private void m15211P(Object obj, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) {
        int i10 = this.f14201c;
        this.f14201c = AbstractC3625k0.m15494c(AbstractC3625k0.m15492a(this.f14200b), 4);
        try {
            interfaceC3602Y.mo14916g(obj, this, c3628m);
            if (this.f14200b != this.f14201c) {
                throw C3637v.m15594h();
            }
            this.f14201c = i10;
        } catch (Throwable th) {
            this.f14201c = i10;
            throw th;
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m15212Q(Object obj, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) throws C3637v {
        int iMo15136D = this.f14199a.mo15136D();
        AbstractC3616g abstractC3616g = this.f14199a;
        if (abstractC3616g.f14171a >= abstractC3616g.f14172b) {
            throw C3637v.m15595i();
        }
        int iMo15145m = abstractC3616g.mo15145m(iMo15136D);
        this.f14199a.f14171a++;
        interfaceC3602Y.mo14916g(obj, this, c3628m);
        this.f14199a.mo15140a(0);
        AbstractC3616g abstractC3616g2 = this.f14199a;
        abstractC3616g2.f14171a--;
        abstractC3616g2.mo15144l(iMo15145m);
    }

    /* JADX INFO: renamed from: R */
    private Object m15213R(AbstractC3625k0.b bVar, Class cls, C3628m c3628m) {
        switch (a.f14203a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo14961h());
            case 2:
                return mo14979z();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo14969p());
            case 5:
                return Integer.valueOf(mo14960g());
            case 6:
                return Long.valueOf(mo14956c());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo14941B());
            case 9:
                return Long.valueOf(mo14946G());
            case 10:
                return m15220U(cls, c3628m);
            case 11:
                return Integer.valueOf(mo14943D());
            case 12:
                return Long.valueOf(mo14962i());
            case 13:
                return Integer.valueOf(mo14972s());
            case 14:
                return Long.valueOf(mo14973t());
            case 15:
                return mo14947H();
            case 16:
                return Integer.valueOf(mo14964k());
            case 17:
                return Long.valueOf(mo14955b());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: S */
    private Object m15214S(InterfaceC3602Y interfaceC3602Y, C3628m c3628m) {
        Object objMo14911b = interfaceC3602Y.mo14911b();
        m15211P(objMo14911b, interfaceC3602Y, c3628m);
        interfaceC3602Y.mo14912c(objMo14911b);
        return objMo14911b;
    }

    /* JADX INFO: renamed from: T */
    private Object m15215T(InterfaceC3602Y interfaceC3602Y, C3628m c3628m) throws C3637v {
        Object objMo14911b = interfaceC3602Y.mo14911b();
        m15212Q(objMo14911b, interfaceC3602Y, c3628m);
        interfaceC3602Y.mo14912c(objMo14911b);
        return objMo14911b;
    }

    /* JADX INFO: renamed from: W */
    private void m15216W(int i10) throws C3637v {
        if (this.f14199a.mo15142e() != i10) {
            throw C3637v.m15597m();
        }
    }

    /* JADX INFO: renamed from: X */
    private void m15217X(int i10) throws C3637v.a {
        if (AbstractC3625k0.m15493b(this.f14200b) != i10) {
            throw C3637v.m15591e();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m15218Y(int i10) throws C3637v {
        if ((i10 & 3) != 0) {
            throw C3637v.m15594h();
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m15219Z(int i10) throws C3637v {
        if ((i10 & 7) != 0) {
            throw C3637v.m15594h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: A */
    public void mo14940A(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 2) {
            int iMo15136D = this.f14199a.mo15136D();
            m15218Y(iMo15136D);
            int iMo15142e = this.f14199a.mo15142e() + iMo15136D;
            do {
                list.add(Float.valueOf(this.f14199a.mo15152t()));
            } while (this.f14199a.mo15142e() < iMo15142e);
            return;
        }
        if (iM15493b != 5) {
            throw C3637v.m15591e();
        }
        do {
            list.add(Float.valueOf(this.f14199a.mo15152t()));
            if (this.f14199a.mo15143f()) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == this.f14200b);
        this.f14202d = iMo15135C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: B */
    public int mo14941B() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15153u();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: C */
    public boolean mo14942C() {
        int i10;
        if (this.f14199a.mo15143f() || (i10 = this.f14200b) == this.f14201c) {
            return false;
        }
        return this.f14199a.mo15138F(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: D */
    public int mo14943D() throws C3637v.a {
        m15217X(5);
        return this.f14199a.mo15155w();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: E */
    public void mo14944E(List list) throws C3637v.a {
        int iMo15135C;
        if (AbstractC3625k0.m15493b(this.f14200b) != 2) {
            throw C3637v.m15591e();
        }
        do {
            list.add(mo14979z());
            if (this.f14199a.mo15143f()) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == this.f14200b);
        this.f14202d = iMo15135C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: F */
    public void mo14945F(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 1) {
            do {
                list.add(Double.valueOf(this.f14199a.mo15148p()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15136D = this.f14199a.mo15136D();
        m15219Z(iMo15136D);
        int iMo15142e = this.f14199a.mo15142e() + iMo15136D;
        do {
            list.add(Double.valueOf(this.f14199a.mo15148p()));
        } while (this.f14199a.mo15142e() < iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: G */
    public long mo14946G() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15154v();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: H */
    public String mo14947H() throws C3637v.a {
        m15217X(2);
        return this.f14199a.mo15134B();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: I */
    public void mo14948I(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 1) {
            do {
                list.add(Long.valueOf(this.f14199a.mo15151s()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15136D = this.f14199a.mo15136D();
        m15219Z(iMo15136D);
        int iMo15142e = this.f14199a.mo15142e() + iMo15136D;
        do {
            list.add(Long.valueOf(this.f14199a.mo15151s()));
        } while (this.f14199a.mo15142e() < iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: J */
    public void mo14949J(Object obj, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) throws C3637v {
        m15217X(2);
        m15212Q(obj, interfaceC3602Y, c3628m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: K */
    public void mo14950K(Map map, C3581C.a aVar, C3628m c3628m) throws C3637v.a {
        m15217X(2);
        int iMo15145m = this.f14199a.mo15145m(this.f14199a.mo15136D());
        Object objM15213R = aVar.f14083b;
        Object objM15213R2 = aVar.f14085d;
        while (true) {
            try {
                int iMo14976w = mo14976w();
                if (iMo14976w == Integer.MAX_VALUE || this.f14199a.mo15143f()) {
                    break;
                }
                if (iMo14976w == 1) {
                    objM15213R = m15213R(aVar.f14082a, null, null);
                } else if (iMo14976w != 2) {
                    try {
                        if (!mo14942C()) {
                            throw new C3637v("Unable to parse map entry.");
                        }
                    } catch (C3637v.a unused) {
                        if (!mo14942C()) {
                            throw new C3637v("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM15213R2 = m15213R(aVar.f14084c, aVar.f14085d.getClass(), c3628m);
                }
            } catch (Throwable th) {
                this.f14199a.mo15144l(iMo15145m);
                throw th;
            }
        }
        map.put(objM15213R, objM15213R2);
        this.f14199a.mo15144l(iMo15145m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: L */
    public void mo14951L(Object obj, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) throws C3637v.a {
        m15217X(3);
        m15211P(obj, interfaceC3602Y, c3628m);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: M */
    public void mo14952M(List list, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) throws C3637v.a {
        int iMo15135C;
        if (AbstractC3625k0.m15493b(this.f14200b) != 3) {
            throw C3637v.m15591e();
        }
        int i10 = this.f14200b;
        do {
            list.add(m15214S(interfaceC3602Y, c3628m));
            if (this.f14199a.mo15143f() || this.f14202d != 0) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == i10);
        this.f14202d = iMo15135C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: N */
    public void mo14953N(List list, InterfaceC3602Y interfaceC3602Y, C3628m c3628m) throws C3637v.a {
        int iMo15135C;
        if (AbstractC3625k0.m15493b(this.f14200b) != 2) {
            throw C3637v.m15591e();
        }
        int i10 = this.f14200b;
        do {
            list.add(m15215T(interfaceC3602Y, c3628m));
            if (this.f14199a.mo15143f() || this.f14202d != 0) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == i10);
        this.f14202d = iMo15135C;
    }

    /* JADX INFO: renamed from: U */
    public Object m15220U(Class cls, C3628m c3628m) throws C3637v.a {
        m15217X(2);
        return m15215T(C3598U.m14928a().m14930c(cls), c3628m);
    }

    /* JADX INFO: renamed from: V */
    public void m15221V(List list, boolean z10) throws C3637v.a {
        int iMo15135C;
        if (AbstractC3625k0.m15493b(this.f14200b) != 2) {
            throw C3637v.m15591e();
        }
        do {
            list.add(z10 ? mo14947H() : mo14975v());
            if (this.f14199a.mo15143f()) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == this.f14200b);
        this.f14202d = iMo15135C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: a */
    public void mo14954a(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Integer.valueOf(this.f14199a.mo15157y()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Integer.valueOf(this.f14199a.mo15157y()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: b */
    public long mo14955b() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15137E();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: c */
    public long mo14956c() throws C3637v.a {
        m15217X(1);
        return this.f14199a.mo15151s();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: d */
    public void mo14957d(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 2) {
            int iMo15136D = this.f14199a.mo15136D();
            m15218Y(iMo15136D);
            int iMo15142e = this.f14199a.mo15142e() + iMo15136D;
            do {
                list.add(Integer.valueOf(this.f14199a.mo15155w()));
            } while (this.f14199a.mo15142e() < iMo15142e);
            return;
        }
        if (iM15493b != 5) {
            throw C3637v.m15591e();
        }
        do {
            list.add(Integer.valueOf(this.f14199a.mo15155w()));
            if (this.f14199a.mo15143f()) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == this.f14200b);
        this.f14202d = iMo15135C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: e */
    public void mo14958e(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Long.valueOf(this.f14199a.mo15158z()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Long.valueOf(this.f14199a.mo15158z()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: f */
    public void mo14959f(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Integer.valueOf(this.f14199a.mo15136D()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Integer.valueOf(this.f14199a.mo15136D()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: g */
    public int mo14960g() throws C3637v.a {
        m15217X(5);
        return this.f14199a.mo15150r();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: h */
    public boolean mo14961h() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15146n();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: i */
    public long mo14962i() throws C3637v.a {
        m15217X(1);
        return this.f14199a.mo15156x();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: j */
    public void mo14963j(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Long.valueOf(this.f14199a.mo15137E()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Long.valueOf(this.f14199a.mo15137E()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: k */
    public int mo14964k() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15136D();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: l */
    public void mo14965l(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Long.valueOf(this.f14199a.mo15154v()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Long.valueOf(this.f14199a.mo15154v()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: m */
    public void mo14966m(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 1) {
            do {
                list.add(Long.valueOf(this.f14199a.mo15156x()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15136D = this.f14199a.mo15136D();
        m15219Z(iMo15136D);
        int iMo15142e = this.f14199a.mo15142e() + iMo15136D;
        do {
            list.add(Long.valueOf(this.f14199a.mo15156x()));
        } while (this.f14199a.mo15142e() < iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: n */
    public void mo14967n(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Integer.valueOf(this.f14199a.mo15153u()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Integer.valueOf(this.f14199a.mo15153u()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: o */
    public void mo14968o(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Integer.valueOf(this.f14199a.mo15149q()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Integer.valueOf(this.f14199a.mo15149q()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: p */
    public int mo14969p() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15149q();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: q */
    public int mo14970q() {
        return this.f14200b;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: r */
    public void mo14971r(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 2) {
            int iMo15136D = this.f14199a.mo15136D();
            m15218Y(iMo15136D);
            int iMo15142e = this.f14199a.mo15142e() + iMo15136D;
            do {
                list.add(Integer.valueOf(this.f14199a.mo15150r()));
            } while (this.f14199a.mo15142e() < iMo15142e);
            return;
        }
        if (iM15493b != 5) {
            throw C3637v.m15591e();
        }
        do {
            list.add(Integer.valueOf(this.f14199a.mo15150r()));
            if (this.f14199a.mo15143f()) {
                return;
            } else {
                iMo15135C = this.f14199a.mo15135C();
            }
        } while (iMo15135C == this.f14200b);
        this.f14202d = iMo15135C;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    public double readDouble() throws C3637v.a {
        m15217X(1);
        return this.f14199a.mo15148p();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    public float readFloat() throws C3637v.a {
        m15217X(5);
        return this.f14199a.mo15152t();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: s */
    public int mo14972s() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15157y();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: t */
    public long mo14973t() throws C3637v.a {
        m15217X(0);
        return this.f14199a.mo15158z();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: u */
    public void mo14974u(List list) throws C3637v {
        int iMo15135C;
        int iM15493b = AbstractC3625k0.m15493b(this.f14200b);
        if (iM15493b == 0) {
            do {
                list.add(Boolean.valueOf(this.f14199a.mo15146n()));
                if (this.f14199a.mo15143f()) {
                    return;
                } else {
                    iMo15135C = this.f14199a.mo15135C();
                }
            } while (iMo15135C == this.f14200b);
            this.f14202d = iMo15135C;
            return;
        }
        if (iM15493b != 2) {
            throw C3637v.m15591e();
        }
        int iMo15142e = this.f14199a.mo15142e() + this.f14199a.mo15136D();
        do {
            list.add(Boolean.valueOf(this.f14199a.mo15146n()));
        } while (this.f14199a.mo15142e() < iMo15142e);
        m15216W(iMo15142e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: v */
    public String mo14975v() throws C3637v.a {
        m15217X(2);
        return this.f14199a.mo15133A();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: w */
    public int mo14976w() {
        int i10 = this.f14202d;
        if (i10 != 0) {
            this.f14200b = i10;
            this.f14202d = 0;
        } else {
            this.f14200b = this.f14199a.mo15135C();
        }
        int i11 = this.f14200b;
        return (i11 == 0 || i11 == this.f14201c) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : AbstractC3625k0.m15492a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: x */
    public void mo14977x(List list) throws C3637v.a {
        m15221V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: y */
    public void mo14978y(List list) throws C3637v.a {
        m15221V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3601X
    /* JADX INFO: renamed from: z */
    public AbstractC3614f mo14979z() throws C3637v.a {
        m15217X(2);
        return this.f14199a.mo15147o();
    }
}
