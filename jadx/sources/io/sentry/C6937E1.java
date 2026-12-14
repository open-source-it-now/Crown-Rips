package io.sentry;

import io.sentry.featureflags.C7424a;
import io.sentry.featureflags.InterfaceC7425b;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7554g;
import io.sentry.protocol.C7562o;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7683f;
import io.sentry.util.AbstractC7685h;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import io.sentry.util.C7707x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.E1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6937E1 implements InterfaceC7035Y {

    /* JADX INFO: renamed from: a */
    private volatile C7574x f27558a;

    /* JADX INFO: renamed from: b */
    private EnumC7422f3 f27559b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7477j0 f27560c;

    /* JADX INFO: renamed from: d */
    private WeakReference f27561d;

    /* JADX INFO: renamed from: e */
    private String f27562e;

    /* JADX INFO: renamed from: f */
    private C7545I f27563f;

    /* JADX INFO: renamed from: g */
    private String f27564g;

    /* JADX INFO: renamed from: h */
    private C7562o f27565h;

    /* JADX INFO: renamed from: i */
    private List f27566i;

    /* JADX INFO: renamed from: j */
    private volatile Queue f27567j;

    /* JADX INFO: renamed from: k */
    private Map f27568k;

    /* JADX INFO: renamed from: l */
    private Map f27569l;

    /* JADX INFO: renamed from: m */
    private List f27570m;

    /* JADX INFO: renamed from: n */
    private volatile C7725w3 f27571n;

    /* JADX INFO: renamed from: o */
    private volatile C6974L3 f27572o;

    /* JADX INFO: renamed from: p */
    private final C7678a f27573p;

    /* JADX INFO: renamed from: q */
    private final C7678a f27574q;

    /* JADX INFO: renamed from: r */
    private final C7678a f27575r;

    /* JADX INFO: renamed from: s */
    private C7550c f27576s;

    /* JADX INFO: renamed from: t */
    private List f27577t;

    /* JADX INFO: renamed from: u */
    private C7728x1 f27578u;

    /* JADX INFO: renamed from: v */
    private C7574x f27579v;

    /* JADX INFO: renamed from: w */
    private InterfaceC7356c0 f27580w;

    /* JADX INFO: renamed from: x */
    private final Map f27581x;

    /* JADX INFO: renamed from: y */
    private final InterfaceC7425b f27582y;

    /* JADX INFO: renamed from: io.sentry.E1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo30428a(C7728x1 c7728x1);
    }

    /* JADX INFO: renamed from: io.sentry.E1$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo30429a(C6974L3 c6974l3);
    }

    /* JADX INFO: renamed from: io.sentry.E1$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo30430a(InterfaceC7477j0 interfaceC7477j0);
    }

    /* JADX INFO: renamed from: io.sentry.E1$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d {

        /* JADX INFO: renamed from: a */
        private final C6974L3 f27583a;

        /* JADX INFO: renamed from: b */
        private final C6974L3 f27584b;

        public d(C6974L3 c6974l3, C6974L3 c6974l4) {
            this.f27584b = c6974l3;
            this.f27583a = c6974l4;
        }

        /* JADX INFO: renamed from: a */
        public C6974L3 m30431a() {
            return this.f27584b;
        }

        /* JADX INFO: renamed from: b */
        public C6974L3 m30432b() {
            return this.f27583a;
        }
    }

    public C6937E1(C7725w3 c7725w3) {
        this.f27561d = new WeakReference(null);
        this.f27566i = new ArrayList();
        this.f27568k = new ConcurrentHashMap();
        this.f27569l = new ConcurrentHashMap();
        this.f27570m = new CopyOnWriteArrayList();
        this.f27573p = new C7678a();
        this.f27574q = new C7678a();
        this.f27575r = new C7678a();
        this.f27576s = new C7550c();
        this.f27577t = new CopyOnWriteArrayList();
        C7574x c7574x = C7574x.f29569b;
        this.f27579v = c7574x;
        this.f27580w = C7031X0.m30805m();
        this.f27581x = Collections.synchronizedMap(new WeakHashMap());
        this.f27571n = (C7725w3) AbstractC7706w.m33458c(c7725w3, "SentryOptions is required.");
        this.f27567j = m30378e(this.f27571n.getMaxBreadcrumbs());
        this.f27582y = C7424a.m32151a(c7725w3);
        this.f27578u = new C7728x1();
        this.f27558a = c7574x;
    }

    /* JADX INFO: renamed from: V */
    private C7410e m30377V(C7725w3.a aVar, C7410e c7410e, C6950H c6950h) {
        try {
            return aVar.mo31537a(c7410e, c6950h);
        } catch (Throwable th) {
            this.f27571n.getLogger().mo30529b(EnumC7422f3.ERROR, "The BeforeBreadcrumbCallback callback threw an exception. Exception details will be added to the breadcrumb.", th);
            if (th.getMessage() != null) {
                c7410e.m32116x("sentry:message", th.getMessage());
            }
            return c7410e;
        }
    }

    /* JADX INFO: renamed from: e */
    static Queue m30378e(int i10) {
        return i10 > 0 ? C7050a4.m30848d(new C7418f(i10)) : new C7663u();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: A */
    public void mo30379A(String str) {
        this.f27564g = str;
        C7550c c7550cMo30386H = mo30386H();
        C7548a c7548aMo32162d = c7550cMo30386H.mo32162d();
        if (c7548aMo32162d == null) {
            c7548aMo32162d = new C7548a();
            c7550cMo30386H.mo32172o(c7548aMo32162d);
        }
        if (str == null) {
            c7548aMo32162d.m32705x(null);
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            c7548aMo32162d.m32705x(arrayList);
        }
        Iterator<InterfaceC7040Z> it = this.f27571n.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30467l(c7550cMo30386H);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: B */
    public InterfaceC7356c0 mo30380B() {
        return this.f27580w;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: C */
    public Map mo30381C() {
        return AbstractC7680c.m33363b(this.f27568k);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: D */
    public void mo30382D() {
        this.f27567j.clear();
        Iterator<InterfaceC7040Z> it = this.f27571n.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30464g(this.f27567j);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: E */
    public List mo30383E() {
        return this.f27570m;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: F */
    public List mo30384F() {
        return new CopyOnWriteArrayList(this.f27577t);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: G */
    public void mo30385G(C7023V2 c7023v2) {
        C7707x c7707x;
        InterfaceC7435h0 interfaceC7435h0;
        if (!this.f27571n.isTracingEnabled() || c7023v2.m32361O() == null || (c7707x = (C7707x) this.f27581x.get(AbstractC7685h.m33387a(c7023v2.m32361O()))) == null) {
            return;
        }
        WeakReference weakReference = (WeakReference) c7707x.m33459a();
        if (c7023v2.m32349C().mo32167j() == null && weakReference != null && (interfaceC7435h0 = (InterfaceC7435h0) weakReference.get()) != null) {
            c7023v2.m32349C().mo32181z(interfaceC7435h0.mo30519p());
        }
        String str = (String) c7707x.m33460b();
        if (c7023v2.m30774w0() != null || str == null) {
            return;
        }
        c7023v2.m30765H0(str);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: H */
    public C7550c mo30386H() {
        return this.f27576s;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: I */
    public void mo30387I(String str, Object obj) {
        if (str == null) {
            return;
        }
        this.f27576s.mo32169l(str, obj);
        Iterator<InterfaceC7040Z> it = this.f27571n.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30467l(this.f27576s);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: J */
    public void mo30388J() {
        this.f27572o = null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: K */
    public C7728x1 mo30389K(a aVar) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27575r.m33360a();
        try {
            aVar.mo30428a(this.f27578u);
            C7728x1 c7728x1 = new C7728x1(this.f27578u);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return c7728x1;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: L */
    public String mo30390L() {
        return this.f27564g;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: M */
    public void mo30391M(c cVar) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27574q.m33360a();
        try {
            cVar.mo30430a(this.f27560c);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: N */
    public void mo30392N(C7574x c7574x) {
        this.f27558a = c7574x;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: O */
    public void mo30393O(InterfaceC7477j0 interfaceC7477j0) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27574q.m33360a();
        try {
            this.f27560c = interfaceC7477j0;
            for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
                if (interfaceC7477j0 != null) {
                    interfaceC7040Z.mo30468m(interfaceC7477j0.getName());
                    interfaceC7040Z.mo30819j(interfaceC7477j0.mo30519p(), this);
                } else {
                    interfaceC7040Z.mo30468m(null);
                    interfaceC7040Z.mo30819j(null, this);
                }
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: P */
    public List mo30394P() {
        return this.f27566i;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: Q */
    public C7545I mo30395Q() {
        return this.f27563f;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: R */
    public C7562o mo30396R() {
        return this.f27565h;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: S */
    public List mo30397S() {
        return AbstractC7683f.m33381a(this.f27570m);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: T */
    public String mo30398T() {
        InterfaceC7477j0 interfaceC7477j0 = this.f27560c;
        return interfaceC7477j0 != null ? interfaceC7477j0.getName() : this.f27562e;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: U */
    public void mo30399U(C7728x1 c7728x1) {
        this.f27578u = c7728x1;
        C6999Q3 c6999q3M33641g = c7728x1.m33641g();
        Iterator<InterfaceC7040Z> it = this.f27571n.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30819j(c6999q3M33641g, this);
        }
    }

    /* JADX INFO: renamed from: W */
    public C7574x m30400W() {
        return this.f27558a;
    }

    /* JADX INFO: renamed from: X */
    public void m30401X(String str) {
        if (str == null) {
            return;
        }
        this.f27569l.remove(str);
        for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
            interfaceC7040Z.mo30460b(str);
            interfaceC7040Z.mo30465h(this.f27569l);
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m30402Y(String str) {
        if (str == null) {
            return;
        }
        this.f27568k.remove(str);
        for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
            interfaceC7040Z.mo30463f(str);
            interfaceC7040Z.mo30462e(this.f27568k);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: a */
    public void mo30403a(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            m30401X(str);
            return;
        }
        this.f27569l.put(str, str2);
        for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
            interfaceC7040Z.mo30459a(str, str2);
            interfaceC7040Z.mo30465h(this.f27569l);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m30404b() {
        this.f27577t.clear();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: c */
    public void mo30405c(C7410e c7410e) {
        mo30407f(c7410e, null);
    }

    @Override // io.sentry.InterfaceC7035Y
    public void clear() {
        this.f27559b = null;
        this.f27563f = null;
        this.f27565h = null;
        this.f27564g = null;
        this.f27566i.clear();
        mo30382D();
        this.f27568k.clear();
        this.f27569l.clear();
        this.f27570m.clear();
        mo30417p();
        m30404b();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: d */
    public void mo30406d(String str, String str2) {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            m30402Y(str);
            return;
        }
        this.f27568k.put(str, str2);
        for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
            interfaceC7040Z.mo30461d(str, str2);
            interfaceC7040Z.mo30462e(this.f27568k);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: f */
    public void mo30407f(C7410e c7410e, C6950H c6950h) {
        if (c7410e == null || (this.f27567j instanceof C7663u)) {
            return;
        }
        if (c6950h == null) {
            c6950h = new C6950H();
        }
        C7725w3.a beforeBreadcrumb = this.f27571n.getBeforeBreadcrumb();
        if (beforeBreadcrumb != null) {
            c7410e = m30377V(beforeBreadcrumb, c7410e, c6950h);
        }
        if (c7410e == null) {
            this.f27571n.getLogger().mo30530c(EnumC7422f3.INFO, "Breadcrumb was dropped by beforeBreadcrumb", new Object[0]);
            return;
        }
        this.f27567j.add(c7410e);
        for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
            interfaceC7040Z.mo30818c(c7410e);
            interfaceC7040Z.mo30464g(this.f27567j);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: g */
    public C7554g mo30408g() {
        return this.f27582y.mo32154g();
    }

    @Override // io.sentry.InterfaceC7035Y
    public Map getExtras() {
        return this.f27569l;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: h */
    public void mo30409h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str) {
        AbstractC7706w.m33458c(th, "throwable is required");
        AbstractC7706w.m33458c(interfaceC7435h0, "span is required");
        AbstractC7706w.m33458c(str, "transactionName is required");
        Throwable thM33387a = AbstractC7685h.m33387a(th);
        if (this.f27581x.containsKey(thM33387a)) {
            return;
        }
        this.f27581x.put(thM33387a, new C7707x(new WeakReference(interfaceC7435h0), str));
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: i */
    public void mo30410i(C7574x c7574x) {
        this.f27579v = c7574x;
        Iterator<InterfaceC7040Z> it = this.f27571n.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30466i(c7574x);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: j */
    public C7725w3 mo30411j() {
        return this.f27571n;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: k */
    public void mo30412k(C7545I c7545i) {
        this.f27563f = c7545i;
        Iterator<InterfaceC7040Z> it = this.f27571n.getScopeObservers().iterator();
        while (it.hasNext()) {
            it.next().mo30820k(c7545i);
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: l */
    public InterfaceC7477j0 mo30413l() {
        return this.f27560c;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: m */
    public C6974L3 mo30414m() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27573p.m33360a();
        try {
            C6974L3 c6974l3 = null;
            if (this.f27572o != null) {
                this.f27572o.m30576c();
                this.f27571n.getContinuousProfiler().mo30537e();
                C6974L3 c6974l3Clone = this.f27572o.clone();
                this.f27572o = null;
                c6974l3 = c6974l3Clone;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return c6974l3;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: n */
    public d mo30415n() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27573p.m33360a();
        try {
            if (this.f27572o != null) {
                this.f27572o.m30576c();
                this.f27571n.getContinuousProfiler().mo30537e();
            }
            C6974L3 c6974l3 = this.f27572o;
            d dVar = null;
            if (this.f27571n.getRelease() != null) {
                this.f27572o = new C6974L3(this.f27571n.getDistinctId(), this.f27563f, this.f27571n.getEnvironment(), this.f27571n.getRelease());
                dVar = new d(this.f27572o.clone(), c6974l3 != null ? c6974l3.clone() : null);
            } else {
                this.f27571n.getLogger().mo30530c(EnumC7422f3.WARNING, "Release is not set on SentryOptions. Session could not be started", new Object[0]);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return dVar;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: o */
    public void mo30416o(C7725w3 c7725w3) {
        this.f27571n = c7725w3;
        Queue queue = this.f27567j;
        this.f27567j = m30378e(c7725w3.getMaxBreadcrumbs());
        Iterator it = queue.iterator();
        while (it.hasNext()) {
            mo30405c((C7410e) it.next());
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: p */
    public void mo30417p() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27574q.m33360a();
        try {
            this.f27560c = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            this.f27562e = null;
            for (InterfaceC7040Z interfaceC7040Z : this.f27571n.getScopeObservers()) {
                interfaceC7040Z.mo30468m(null);
                interfaceC7040Z.mo30819j(null, this);
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: q */
    public InterfaceC7425b mo30418q() {
        return this.f27582y;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: r */
    public void mo30419r(InterfaceC7356c0 interfaceC7356c0) {
        this.f27580w = interfaceC7356c0;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: s */
    public InterfaceC7435h0 mo30420s() {
        InterfaceC7435h0 interfaceC7435h0Mo30514k;
        InterfaceC7435h0 interfaceC7435h0 = (InterfaceC7435h0) this.f27561d.get();
        if (interfaceC7435h0 != null) {
            return interfaceC7435h0;
        }
        InterfaceC7477j0 interfaceC7477j0 = this.f27560c;
        return (interfaceC7477j0 == null || (interfaceC7435h0Mo30514k = interfaceC7477j0.mo30514k()) == null) ? interfaceC7477j0 : interfaceC7435h0Mo30514k;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: t */
    public void mo30421t(String str) {
        if (str == null) {
            return;
        }
        this.f27576s.mo32171n(str);
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: u */
    public C6974L3 mo30422u() {
        return this.f27572o;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: v */
    public Queue mo30423v() {
        return this.f27567j;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: w */
    public EnumC7422f3 mo30424w() {
        return this.f27559b;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: x */
    public C7574x mo30425x() {
        return this.f27579v;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: y */
    public C7728x1 mo30426y() {
        return this.f27578u;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: z */
    public C6974L3 mo30427z(b bVar) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27573p.m33360a();
        try {
            bVar.mo30429a(this.f27572o);
            C6974L3 c6974l3Clone = this.f27572o != null ? this.f27572o.clone() : null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return c6974l3Clone;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7035Y m40408clone() {
        return new C6937E1(this);
    }

    private C6937E1(C6937E1 c6937e1) {
        this.f27561d = new WeakReference(null);
        this.f27566i = new ArrayList();
        this.f27568k = new ConcurrentHashMap();
        this.f27569l = new ConcurrentHashMap();
        this.f27570m = new CopyOnWriteArrayList();
        this.f27573p = new C7678a();
        this.f27574q = new C7678a();
        this.f27575r = new C7678a();
        this.f27576s = new C7550c();
        this.f27577t = new CopyOnWriteArrayList();
        this.f27579v = C7574x.f29569b;
        this.f27580w = C7031X0.m30805m();
        this.f27581x = Collections.synchronizedMap(new WeakHashMap());
        this.f27560c = c6937e1.f27560c;
        this.f27562e = c6937e1.f27562e;
        this.f27561d = c6937e1.f27561d;
        this.f27572o = c6937e1.f27572o;
        this.f27571n = c6937e1.f27571n;
        this.f27559b = c6937e1.f27559b;
        this.f27580w = c6937e1.f27580w;
        this.f27558a = c6937e1.m30400W();
        C7545I c7545i = c6937e1.f27563f;
        this.f27563f = c7545i != null ? new C7545I(c7545i) : null;
        this.f27564g = c6937e1.f27564g;
        this.f27579v = c6937e1.f27579v;
        C7562o c7562o = c6937e1.f27565h;
        this.f27565h = c7562o != null ? new C7562o(c7562o) : null;
        this.f27566i = new ArrayList(c6937e1.f27566i);
        this.f27570m = new CopyOnWriteArrayList(c6937e1.f27570m);
        C7410e[] c7410eArr = (C7410e[]) c6937e1.f27567j.toArray(new C7410e[0]);
        Queue queueM30378e = m30378e(c6937e1.f27571n.getMaxBreadcrumbs());
        for (C7410e c7410e : c7410eArr) {
            queueM30378e.add(new C7410e(c7410e));
        }
        this.f27567j = queueM30378e;
        Map map = c6937e1.f27568k;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null) {
                concurrentHashMap.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        this.f27568k = concurrentHashMap;
        Map map2 = c6937e1.f27569l;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry entry2 : map2.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap2.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        this.f27569l = concurrentHashMap2;
        this.f27576s = new C7550c(c6937e1.f27576s);
        this.f27577t = new CopyOnWriteArrayList(c6937e1.f27577t);
        this.f27582y = c6937e1.f27582y.m40415clone();
        this.f27578u = new C7728x1(c6937e1.f27578u);
    }
}
