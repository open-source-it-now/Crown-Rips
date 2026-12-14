package io.sentry;

import io.sentry.featureflags.C7424a;
import io.sentry.featureflags.InterfaceC7425b;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7554g;
import io.sentry.protocol.C7562o;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7683f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7434h implements InterfaceC7035Y {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7035Y f29139a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7035Y f29140b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7035Y f29141c;

    /* JADX INFO: renamed from: io.sentry.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29142a;

        static {
            int[] iArr = new int[EnumC6957I1.values().length];
            f29142a = iArr;
            try {
                iArr[EnumC6957I1.CURRENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29142a[EnumC6957I1.ISOLATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29142a[EnumC6957I1.GLOBAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29142a[EnumC6957I1.COMBINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C7434h(InterfaceC7035Y interfaceC7035Y, InterfaceC7035Y interfaceC7035Y2, InterfaceC7035Y interfaceC7035Y3) {
        this.f29139a = interfaceC7035Y;
        this.f29140b = interfaceC7035Y2;
        this.f29141c = interfaceC7035Y3;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC7035Y m32236b() {
        return m32237e(null);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: A */
    public void mo30379A(String str) {
        m32236b().mo30379A(str);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: B */
    public InterfaceC7356c0 mo30380B() {
        InterfaceC7356c0 interfaceC7356c0Mo30380B = this.f29141c.mo30380B();
        if (!(interfaceC7356c0Mo30380B instanceof C7031X0)) {
            return interfaceC7356c0Mo30380B;
        }
        InterfaceC7356c0 interfaceC7356c0Mo30380B2 = this.f29140b.mo30380B();
        return !(interfaceC7356c0Mo30380B2 instanceof C7031X0) ? interfaceC7356c0Mo30380B2 : this.f29139a.mo30380B();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: C */
    public Map mo30381C() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(this.f29139a.mo30381C());
        concurrentHashMap.putAll(this.f29140b.mo30381C());
        concurrentHashMap.putAll(this.f29141c.mo30381C());
        return concurrentHashMap;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: D */
    public void mo30382D() {
        m32236b().mo30382D();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: E */
    public List mo30383E() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.f29139a.mo30383E());
        copyOnWriteArrayList.addAll(this.f29140b.mo30383E());
        copyOnWriteArrayList.addAll(this.f29141c.mo30383E());
        Collections.sort(copyOnWriteArrayList);
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: F */
    public List mo30384F() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.addAll(this.f29139a.mo30384F());
        copyOnWriteArrayList.addAll(this.f29140b.mo30384F());
        copyOnWriteArrayList.addAll(this.f29141c.mo30384F());
        return copyOnWriteArrayList;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: G */
    public void mo30385G(C7023V2 c7023v2) {
        this.f29139a.mo30385G(c7023v2);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: H */
    public C7550c mo30386H() {
        return new C7428g(this.f29139a.mo30386H(), this.f29140b.mo30386H(), this.f29141c.mo30386H(), mo30411j().getDefaultScopeType());
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: I */
    public void mo30387I(String str, Object obj) {
        m32236b().mo30387I(str, obj);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: J */
    public void mo30388J() {
        m32236b().mo30388J();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: K */
    public C7728x1 mo30389K(C6937E1.a aVar) {
        return m32236b().mo30389K(aVar);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: L */
    public String mo30390L() {
        String strMo30390L = this.f29141c.mo30390L();
        if (strMo30390L != null) {
            return strMo30390L;
        }
        String strMo30390L2 = this.f29140b.mo30390L();
        return strMo30390L2 != null ? strMo30390L2 : this.f29139a.mo30390L();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: M */
    public void mo30391M(C6937E1.c cVar) {
        m32236b().mo30391M(cVar);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: N */
    public void mo30392N(C7574x c7574x) {
        this.f29139a.mo30392N(c7574x);
        this.f29140b.mo30392N(c7574x);
        this.f29141c.mo30392N(c7574x);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: O */
    public void mo30393O(InterfaceC7477j0 interfaceC7477j0) {
        m32236b().mo30393O(interfaceC7477j0);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: P */
    public List mo30394P() {
        List listMo30394P = this.f29141c.mo30394P();
        if (!listMo30394P.isEmpty()) {
            return listMo30394P;
        }
        List listMo30394P2 = this.f29140b.mo30394P();
        return !listMo30394P2.isEmpty() ? listMo30394P2 : this.f29139a.mo30394P();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: Q */
    public C7545I mo30395Q() {
        C7545I c7545iMo30395Q = this.f29141c.mo30395Q();
        if (c7545iMo30395Q != null) {
            return c7545iMo30395Q;
        }
        C7545I c7545iMo30395Q2 = this.f29140b.mo30395Q();
        return c7545iMo30395Q2 != null ? c7545iMo30395Q2 : this.f29139a.mo30395Q();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: R */
    public C7562o mo30396R() {
        C7562o c7562oMo30396R = this.f29141c.mo30396R();
        if (c7562oMo30396R != null) {
            return c7562oMo30396R;
        }
        C7562o c7562oMo30396R2 = this.f29140b.mo30396R();
        return c7562oMo30396R2 != null ? c7562oMo30396R2 : this.f29139a.mo30396R();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: S */
    public List mo30397S() {
        return AbstractC7683f.m33381a(mo30383E());
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: T */
    public String mo30398T() {
        String strMo30398T = this.f29141c.mo30398T();
        if (strMo30398T != null) {
            return strMo30398T;
        }
        String strMo30398T2 = this.f29140b.mo30398T();
        return strMo30398T2 != null ? strMo30398T2 : this.f29139a.mo30398T();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: U */
    public void mo30399U(C7728x1 c7728x1) {
        m32236b().mo30399U(c7728x1);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: a */
    public void mo30403a(String str, String str2) {
        m32236b().mo30403a(str, str2);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: c */
    public void mo30405c(C7410e c7410e) {
        m32236b().mo30405c(c7410e);
    }

    @Override // io.sentry.InterfaceC7035Y
    public void clear() {
        m32236b().clear();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: d */
    public void mo30406d(String str, String str2) {
        m32236b().mo30406d(str, str2);
    }

    /* JADX INFO: renamed from: e */
    InterfaceC7035Y m32237e(EnumC6957I1 enumC6957I1) {
        if (enumC6957I1 != null) {
            int i10 = a.f29142a[enumC6957I1.ordinal()];
            if (i10 == 1) {
                return this.f29141c;
            }
            if (i10 == 2) {
                return this.f29140b;
            }
            if (i10 == 3) {
                return this.f29139a;
            }
            if (i10 == 4) {
                return this;
            }
        }
        int i11 = a.f29142a[mo30411j().getDefaultScopeType().ordinal()];
        if (i11 == 1) {
            return this.f29141c;
        }
        if (i11 != 2) {
            return i11 != 3 ? this.f29141c : this.f29139a;
        }
        return this.f29140b;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: f */
    public void mo30407f(C7410e c7410e, C6950H c6950h) {
        m32236b().mo30407f(c7410e, c6950h);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: g */
    public C7554g mo30408g() {
        return mo30418q().mo32154g();
    }

    @Override // io.sentry.InterfaceC7035Y
    public Map getExtras() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.putAll(this.f29139a.getExtras());
        concurrentHashMap.putAll(this.f29140b.getExtras());
        concurrentHashMap.putAll(this.f29141c.getExtras());
        return concurrentHashMap;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: h */
    public void mo30409h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str) {
        this.f29139a.mo30409h(th, interfaceC7435h0, str);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: i */
    public void mo30410i(C7574x c7574x) {
        m32236b().mo30410i(c7574x);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: j */
    public C7725w3 mo30411j() {
        return this.f29139a.mo30411j();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: k */
    public void mo30412k(C7545I c7545i) {
        m32236b().mo30412k(c7545i);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: l */
    public InterfaceC7477j0 mo30413l() {
        InterfaceC7477j0 interfaceC7477j0Mo30413l = this.f29141c.mo30413l();
        if (interfaceC7477j0Mo30413l != null) {
            return interfaceC7477j0Mo30413l;
        }
        InterfaceC7477j0 interfaceC7477j0Mo30413l2 = this.f29140b.mo30413l();
        return interfaceC7477j0Mo30413l2 != null ? interfaceC7477j0Mo30413l2 : this.f29139a.mo30413l();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: m */
    public C6974L3 mo30414m() {
        return m32236b().mo30414m();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: n */
    public C6937E1.d mo30415n() {
        return m32236b().mo30415n();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: o */
    public void mo30416o(C7725w3 c7725w3) {
        this.f29139a.mo30416o(c7725w3);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: p */
    public void mo30417p() {
        m32236b().mo30417p();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: q */
    public InterfaceC7425b mo30418q() {
        return C7424a.m32153c(mo30411j(), this.f29139a.mo30418q(), this.f29140b.mo30418q(), this.f29141c.mo30418q());
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: r */
    public void mo30419r(InterfaceC7356c0 interfaceC7356c0) {
        m32236b().mo30419r(interfaceC7356c0);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: s */
    public InterfaceC7435h0 mo30420s() {
        InterfaceC7435h0 interfaceC7435h0Mo30420s = this.f29141c.mo30420s();
        if (interfaceC7435h0Mo30420s != null) {
            return interfaceC7435h0Mo30420s;
        }
        InterfaceC7435h0 interfaceC7435h0Mo30420s2 = this.f29140b.mo30420s();
        return interfaceC7435h0Mo30420s2 != null ? interfaceC7435h0Mo30420s2 : this.f29139a.mo30420s();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: t */
    public void mo30421t(String str) {
        m32236b().mo30421t(str);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: u */
    public C6974L3 mo30422u() {
        C6974L3 c6974l3Mo30422u = this.f29141c.mo30422u();
        if (c6974l3Mo30422u != null) {
            return c6974l3Mo30422u;
        }
        C6974L3 c6974l3Mo30422u2 = this.f29140b.mo30422u();
        return c6974l3Mo30422u2 != null ? c6974l3Mo30422u2 : this.f29139a.mo30422u();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: v */
    public Queue mo30423v() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f29139a.mo30423v());
        arrayList.addAll(this.f29140b.mo30423v());
        arrayList.addAll(this.f29141c.mo30423v());
        Collections.sort(arrayList);
        Queue queueM30378e = C6937E1.m30378e(this.f29141c.mo30411j().getMaxBreadcrumbs());
        queueM30378e.addAll(arrayList);
        return queueM30378e;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: w */
    public EnumC7422f3 mo30424w() {
        EnumC7422f3 enumC7422f3Mo30424w = this.f29141c.mo30424w();
        if (enumC7422f3Mo30424w != null) {
            return enumC7422f3Mo30424w;
        }
        EnumC7422f3 enumC7422f3Mo30424w2 = this.f29140b.mo30424w();
        return enumC7422f3Mo30424w2 != null ? enumC7422f3Mo30424w2 : this.f29139a.mo30424w();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: x */
    public C7574x mo30425x() {
        C7574x c7574xMo30425x = this.f29141c.mo30425x();
        C7574x c7574x = C7574x.f29569b;
        if (!c7574x.equals(c7574xMo30425x)) {
            return c7574xMo30425x;
        }
        C7574x c7574xMo30425x2 = this.f29140b.mo30425x();
        return !c7574x.equals(c7574xMo30425x2) ? c7574xMo30425x2 : this.f29139a.mo30425x();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: y */
    public C7728x1 mo30426y() {
        return m32236b().mo30426y();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: z */
    public C6974L3 mo30427z(C6937E1.b bVar) {
        return m32236b().mo30427z(bVar);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7035Y m40418clone() {
        return new C7434h(this.f29139a, this.f29140b.m40408clone(), this.f29141c.m40408clone());
    }
}
