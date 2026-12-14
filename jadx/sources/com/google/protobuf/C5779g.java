package com.google.protobuf;

import com.google.android.gms.common.api.Api;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5779g implements InterfaceC5759Q {

    /* JADX INFO: renamed from: a */
    private final AbstractC5778f f22359a;

    /* JADX INFO: renamed from: b */
    private int f22360b;

    /* JADX INFO: renamed from: c */
    private int f22361c;

    /* JADX INFO: renamed from: d */
    private int f22362d = 0;

    /* JADX INFO: renamed from: com.google.protobuf.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22363a;

        static {
            int[] iArr = new int[AbstractC5777e0.b.values().length];
            f22363a = iArr;
            try {
                iArr[AbstractC5777e0.b.f22312p.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22316t.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22305c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22318v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22311o.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22310n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22306d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22309i.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22307e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22315s.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22319w.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22320x.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22321y.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22322z.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22313q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22317u.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f22363a[AbstractC5777e0.b.f22308f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C5779g(AbstractC5778f abstractC5778f) {
        AbstractC5778f abstractC5778f2 = (AbstractC5778f) AbstractC5789q.m24955b(abstractC5778f, "input");
        this.f22359a = abstractC5778f2;
        abstractC5778f2.f22340d = this;
    }

    /* JADX INFO: renamed from: O */
    public static C5779g m24890O(AbstractC5778f abstractC5778f) {
        C5779g c5779g = abstractC5778f.f22340d;
        return c5779g != null ? c5779g : new C5779g(abstractC5778f);
    }

    /* JADX INFO: renamed from: P */
    private void m24891P(Object obj, InterfaceC5760S interfaceC5760S, C5782j c5782j) {
        int i10 = this.f22361c;
        this.f22361c = AbstractC5777e0.m24822c(AbstractC5777e0.m24820a(this.f22360b), 4);
        try {
            interfaceC5760S.mo24556g(obj, this, c5782j);
            if (this.f22360b != this.f22361c) {
                throw C5790r.m24970h();
            }
            this.f22361c = i10;
        } catch (Throwable th) {
            this.f22361c = i10;
            throw th;
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m24892Q(Object obj, InterfaceC5760S interfaceC5760S, C5782j c5782j) throws C5790r {
        int iMo24834D = this.f22359a.mo24834D();
        AbstractC5778f abstractC5778f = this.f22359a;
        if (abstractC5778f.f22337a >= abstractC5778f.f22338b) {
            throw C5790r.m24971i();
        }
        int iMo24843m = abstractC5778f.mo24843m(iMo24834D);
        this.f22359a.f22337a++;
        interfaceC5760S.mo24556g(obj, this, c5782j);
        this.f22359a.mo24838a(0);
        AbstractC5778f abstractC5778f2 = this.f22359a;
        abstractC5778f2.f22337a--;
        abstractC5778f2.mo24842l(iMo24843m);
    }

    /* JADX INFO: renamed from: R */
    private Object m24893R(AbstractC5777e0.b bVar, Class cls, C5782j c5782j) {
        switch (a.f22363a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(mo24597h());
            case 2:
                return mo24615z();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(mo24605p());
            case 5:
                return Integer.valueOf(mo24596g());
            case 6:
                return Long.valueOf(mo24592c());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(mo24577B());
            case 9:
                return Long.valueOf(mo24582G());
            case 10:
                return m24900U(cls, c5782j);
            case 11:
                return Integer.valueOf(mo24579D());
            case 12:
                return Long.valueOf(mo24598i());
            case 13:
                return Integer.valueOf(mo24608s());
            case 14:
                return Long.valueOf(mo24609t());
            case 15:
                return mo24583H();
            case 16:
                return Integer.valueOf(mo24600k());
            case 17:
                return Long.valueOf(mo24591b());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    /* JADX INFO: renamed from: S */
    private Object m24894S(InterfaceC5760S interfaceC5760S, C5782j c5782j) {
        Object objMo24551b = interfaceC5760S.mo24551b();
        m24891P(objMo24551b, interfaceC5760S, c5782j);
        interfaceC5760S.mo24552c(objMo24551b);
        return objMo24551b;
    }

    /* JADX INFO: renamed from: T */
    private Object m24895T(InterfaceC5760S interfaceC5760S, C5782j c5782j) throws C5790r {
        Object objMo24551b = interfaceC5760S.mo24551b();
        m24892Q(objMo24551b, interfaceC5760S, c5782j);
        interfaceC5760S.mo24552c(objMo24551b);
        return objMo24551b;
    }

    /* JADX INFO: renamed from: W */
    private void m24896W(int i10) throws C5790r {
        if (this.f22359a.mo24840e() != i10) {
            throw C5790r.m24973m();
        }
    }

    /* JADX INFO: renamed from: X */
    private void m24897X(int i10) throws C5790r.a {
        if (AbstractC5777e0.m24821b(this.f22360b) != i10) {
            throw C5790r.m24967e();
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m24898Y(int i10) throws C5790r {
        if ((i10 & 3) != 0) {
            throw C5790r.m24970h();
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m24899Z(int i10) throws C5790r {
        if ((i10 & 7) != 0) {
            throw C5790r.m24970h();
        }
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: A */
    public void mo24576A(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 2) {
            int iMo24834D = this.f22359a.mo24834D();
            m24898Y(iMo24834D);
            int iMo24840e = this.f22359a.mo24840e() + iMo24834D;
            do {
                list.add(Float.valueOf(this.f22359a.mo24850t()));
            } while (this.f22359a.mo24840e() < iMo24840e);
            return;
        }
        if (iM24821b != 5) {
            throw C5790r.m24967e();
        }
        do {
            list.add(Float.valueOf(this.f22359a.mo24850t()));
            if (this.f22359a.mo24841f()) {
                return;
            } else {
                iMo24833C = this.f22359a.mo24833C();
            }
        } while (iMo24833C == this.f22360b);
        this.f22362d = iMo24833C;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: B */
    public int mo24577B() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24851u();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: C */
    public boolean mo24578C() {
        int i10;
        if (this.f22359a.mo24841f() || (i10 = this.f22360b) == this.f22361c) {
            return false;
        }
        return this.f22359a.mo24836F(i10);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: D */
    public int mo24579D() throws C5790r.a {
        m24897X(5);
        return this.f22359a.mo24853w();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: E */
    public void mo24580E(List list) throws C5790r.a {
        int iMo24833C;
        if (AbstractC5777e0.m24821b(this.f22360b) != 2) {
            throw C5790r.m24967e();
        }
        do {
            list.add(mo24615z());
            if (this.f22359a.mo24841f()) {
                return;
            } else {
                iMo24833C = this.f22359a.mo24833C();
            }
        } while (iMo24833C == this.f22360b);
        this.f22362d = iMo24833C;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: F */
    public void mo24581F(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 1) {
            do {
                list.add(Double.valueOf(this.f22359a.mo24846p()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24834D = this.f22359a.mo24834D();
        m24899Z(iMo24834D);
        int iMo24840e = this.f22359a.mo24840e() + iMo24834D;
        do {
            list.add(Double.valueOf(this.f22359a.mo24846p()));
        } while (this.f22359a.mo24840e() < iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: G */
    public long mo24582G() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24852v();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: H */
    public String mo24583H() throws C5790r.a {
        m24897X(2);
        return this.f22359a.mo24832B();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: I */
    public void mo24584I(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 1) {
            do {
                list.add(Long.valueOf(this.f22359a.mo24849s()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24834D = this.f22359a.mo24834D();
        m24899Z(iMo24834D);
        int iMo24840e = this.f22359a.mo24840e() + iMo24834D;
        do {
            list.add(Long.valueOf(this.f22359a.mo24849s()));
        } while (this.f22359a.mo24840e() < iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: J */
    public void mo24585J(List list, InterfaceC5760S interfaceC5760S, C5782j c5782j) throws C5790r.a {
        int iMo24833C;
        if (AbstractC5777e0.m24821b(this.f22360b) != 3) {
            throw C5790r.m24967e();
        }
        int i10 = this.f22360b;
        do {
            list.add(m24894S(interfaceC5760S, c5782j));
            if (this.f22359a.mo24841f() || this.f22362d != 0) {
                return;
            } else {
                iMo24833C = this.f22359a.mo24833C();
            }
        } while (iMo24833C == i10);
        this.f22362d = iMo24833C;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: K */
    public void mo24586K(Object obj, InterfaceC5760S interfaceC5760S, C5782j c5782j) throws C5790r.a {
        m24897X(3);
        m24891P(obj, interfaceC5760S, c5782j);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: L */
    public void mo24587L(List list, InterfaceC5760S interfaceC5760S, C5782j c5782j) throws C5790r.a {
        int iMo24833C;
        if (AbstractC5777e0.m24821b(this.f22360b) != 2) {
            throw C5790r.m24967e();
        }
        int i10 = this.f22360b;
        do {
            list.add(m24895T(interfaceC5760S, c5782j));
            if (this.f22359a.mo24841f() || this.f22362d != 0) {
                return;
            } else {
                iMo24833C = this.f22359a.mo24833C();
            }
        } while (iMo24833C == i10);
        this.f22362d = iMo24833C;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: M */
    public void mo24588M(Object obj, InterfaceC5760S interfaceC5760S, C5782j c5782j) throws C5790r {
        m24897X(2);
        m24892Q(obj, interfaceC5760S, c5782j);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: N */
    public void mo24589N(Map map, C5795w.a aVar, C5782j c5782j) throws C5790r.a {
        m24897X(2);
        int iMo24843m = this.f22359a.mo24843m(this.f22359a.mo24834D());
        Object objM24893R = aVar.f22410b;
        Object objM24893R2 = aVar.f22412d;
        while (true) {
            try {
                int iMo24612w = mo24612w();
                if (iMo24612w == Integer.MAX_VALUE || this.f22359a.mo24841f()) {
                    break;
                }
                if (iMo24612w == 1) {
                    objM24893R = m24893R(aVar.f22409a, null, null);
                } else if (iMo24612w != 2) {
                    try {
                        if (!mo24578C()) {
                            throw new C5790r("Unable to parse map entry.");
                        }
                    } catch (C5790r.a unused) {
                        if (!mo24578C()) {
                            throw new C5790r("Unable to parse map entry.");
                        }
                    }
                } else {
                    objM24893R2 = m24893R(aVar.f22411c, aVar.f22412d.getClass(), c5782j);
                }
            } catch (Throwable th) {
                this.f22359a.mo24842l(iMo24843m);
                throw th;
            }
        }
        map.put(objM24893R, objM24893R2);
        this.f22359a.mo24842l(iMo24843m);
    }

    /* JADX INFO: renamed from: U */
    public Object m24900U(Class cls, C5782j c5782j) throws C5790r.a {
        m24897X(2);
        return m24895T(C5756N.m24564a().m24566c(cls), c5782j);
    }

    /* JADX INFO: renamed from: V */
    public void m24901V(List list, boolean z10) throws C5790r.a {
        int iMo24833C;
        int iMo24833C2;
        if (AbstractC5777e0.m24821b(this.f22360b) != 2) {
            throw C5790r.m24967e();
        }
        if (!(list instanceof InterfaceC5792t) || z10) {
            do {
                list.add(z10 ? mo24583H() : mo24611v());
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        InterfaceC5792t interfaceC5792t = (InterfaceC5792t) list;
        do {
            interfaceC5792t.mo24677U(mo24615z());
            if (this.f22359a.mo24841f()) {
                return;
            } else {
                iMo24833C2 = this.f22359a.mo24833C();
            }
        } while (iMo24833C2 == this.f22360b);
        this.f22362d = iMo24833C2;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: a */
    public void mo24590a(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Integer.valueOf(this.f22359a.mo24855y()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Integer.valueOf(this.f22359a.mo24855y()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: b */
    public long mo24591b() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24835E();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: c */
    public long mo24592c() throws C5790r.a {
        m24897X(1);
        return this.f22359a.mo24849s();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: d */
    public void mo24593d(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 2) {
            int iMo24834D = this.f22359a.mo24834D();
            m24898Y(iMo24834D);
            int iMo24840e = this.f22359a.mo24840e() + iMo24834D;
            do {
                list.add(Integer.valueOf(this.f22359a.mo24853w()));
            } while (this.f22359a.mo24840e() < iMo24840e);
            return;
        }
        if (iM24821b != 5) {
            throw C5790r.m24967e();
        }
        do {
            list.add(Integer.valueOf(this.f22359a.mo24853w()));
            if (this.f22359a.mo24841f()) {
                return;
            } else {
                iMo24833C = this.f22359a.mo24833C();
            }
        } while (iMo24833C == this.f22360b);
        this.f22362d = iMo24833C;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: e */
    public void mo24594e(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Long.valueOf(this.f22359a.mo24856z()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Long.valueOf(this.f22359a.mo24856z()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: f */
    public void mo24595f(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Integer.valueOf(this.f22359a.mo24834D()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Integer.valueOf(this.f22359a.mo24834D()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: g */
    public int mo24596g() throws C5790r.a {
        m24897X(5);
        return this.f22359a.mo24848r();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: h */
    public boolean mo24597h() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24844n();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: i */
    public long mo24598i() throws C5790r.a {
        m24897X(1);
        return this.f22359a.mo24854x();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: j */
    public void mo24599j(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Long.valueOf(this.f22359a.mo24835E()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Long.valueOf(this.f22359a.mo24835E()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: k */
    public int mo24600k() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24834D();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: l */
    public void mo24601l(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Long.valueOf(this.f22359a.mo24852v()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Long.valueOf(this.f22359a.mo24852v()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: m */
    public void mo24602m(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 1) {
            do {
                list.add(Long.valueOf(this.f22359a.mo24854x()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24834D = this.f22359a.mo24834D();
        m24899Z(iMo24834D);
        int iMo24840e = this.f22359a.mo24840e() + iMo24834D;
        do {
            list.add(Long.valueOf(this.f22359a.mo24854x()));
        } while (this.f22359a.mo24840e() < iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: n */
    public void mo24603n(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Integer.valueOf(this.f22359a.mo24851u()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Integer.valueOf(this.f22359a.mo24851u()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: o */
    public void mo24604o(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Integer.valueOf(this.f22359a.mo24847q()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Integer.valueOf(this.f22359a.mo24847q()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: p */
    public int mo24605p() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24847q();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: q */
    public int mo24606q() {
        return this.f22360b;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: r */
    public void mo24607r(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 2) {
            int iMo24834D = this.f22359a.mo24834D();
            m24898Y(iMo24834D);
            int iMo24840e = this.f22359a.mo24840e() + iMo24834D;
            do {
                list.add(Integer.valueOf(this.f22359a.mo24848r()));
            } while (this.f22359a.mo24840e() < iMo24840e);
            return;
        }
        if (iM24821b != 5) {
            throw C5790r.m24967e();
        }
        do {
            list.add(Integer.valueOf(this.f22359a.mo24848r()));
            if (this.f22359a.mo24841f()) {
                return;
            } else {
                iMo24833C = this.f22359a.mo24833C();
            }
        } while (iMo24833C == this.f22360b);
        this.f22362d = iMo24833C;
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    public double readDouble() throws C5790r.a {
        m24897X(1);
        return this.f22359a.mo24846p();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    public float readFloat() throws C5790r.a {
        m24897X(5);
        return this.f22359a.mo24850t();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: s */
    public int mo24608s() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24855y();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: t */
    public long mo24609t() throws C5790r.a {
        m24897X(0);
        return this.f22359a.mo24856z();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: u */
    public void mo24610u(List list) throws C5790r {
        int iMo24833C;
        int iM24821b = AbstractC5777e0.m24821b(this.f22360b);
        if (iM24821b == 0) {
            do {
                list.add(Boolean.valueOf(this.f22359a.mo24844n()));
                if (this.f22359a.mo24841f()) {
                    return;
                } else {
                    iMo24833C = this.f22359a.mo24833C();
                }
            } while (iMo24833C == this.f22360b);
            this.f22362d = iMo24833C;
            return;
        }
        if (iM24821b != 2) {
            throw C5790r.m24967e();
        }
        int iMo24840e = this.f22359a.mo24840e() + this.f22359a.mo24834D();
        do {
            list.add(Boolean.valueOf(this.f22359a.mo24844n()));
        } while (this.f22359a.mo24840e() < iMo24840e);
        m24896W(iMo24840e);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: v */
    public String mo24611v() throws C5790r.a {
        m24897X(2);
        return this.f22359a.mo24831A();
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: w */
    public int mo24612w() {
        int i10 = this.f22362d;
        if (i10 != 0) {
            this.f22360b = i10;
            this.f22362d = 0;
        } else {
            this.f22360b = this.f22359a.mo24833C();
        }
        int i11 = this.f22360b;
        return (i11 == 0 || i11 == this.f22361c) ? Api.BaseClientBuilder.API_PRIORITY_OTHER : AbstractC5777e0.m24820a(i11);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: x */
    public void mo24613x(List list) throws C5790r.a {
        m24901V(list, false);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: y */
    public void mo24614y(List list) throws C5790r.a {
        m24901V(list, true);
    }

    @Override // com.google.protobuf.InterfaceC5759Q
    /* JADX INFO: renamed from: z */
    public AbstractC5776e mo24615z() throws C5790r.a {
        m24897X(2);
        return this.f22359a.mo24845o();
    }
}
