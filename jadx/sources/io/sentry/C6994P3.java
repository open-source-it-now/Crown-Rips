package io.sentry;

import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7558k;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7706w;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.P3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6994P3 implements InterfaceC7435h0 {

    /* JADX INFO: renamed from: a */
    private AbstractC7523o2 f27708a;

    /* JADX INFO: renamed from: b */
    private AbstractC7523o2 f27709b;

    /* JADX INFO: renamed from: c */
    private final C6999Q3 f27710c;

    /* JADX INFO: renamed from: d */
    private final C6959I3 f27711d;

    /* JADX INFO: renamed from: e */
    private Throwable f27712e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC7046a0 f27713f;

    /* JADX INFO: renamed from: i */
    private final C7029W3 f27716i;

    /* JADX INFO: renamed from: j */
    private InterfaceC7008S3 f27717j;

    /* JADX INFO: renamed from: g */
    private boolean f27714g = false;

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f27715h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: k */
    private final Map f27718k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: l */
    private final Map f27719l = new ConcurrentHashMap();

    /* JADX INFO: renamed from: m */
    private final C7550c f27720m = new C7550c();

    C6994P3(C6959I3 c6959i3, InterfaceC7046a0 interfaceC7046a0, C6999Q3 c6999q3, C7029W3 c7029w3, InterfaceC7008S3 interfaceC7008S3) {
        this.f27710c = c6999q3;
        c6999q3.m30656t(c7029w3.m30796a());
        this.f27711d = (C6959I3) AbstractC7706w.m33458c(c6959i3, "transaction is required");
        this.f27713f = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        this.f27716i = c7029w3;
        this.f27717j = interfaceC7008S3;
        AbstractC7523o2 abstractC7523o2M30798c = c7029w3.m30798c();
        if (abstractC7523o2M30798c != null) {
            this.f27708a = abstractC7523o2M30798c;
        } else {
            this.f27708a = interfaceC7046a0.mo30559j().getDateProvider().now();
        }
    }

    /* JADX INFO: renamed from: I */
    private void m30616I(AbstractC7523o2 abstractC7523o2) {
        this.f27708a = abstractC7523o2;
    }

    /* JADX INFO: renamed from: v */
    private List m30617v() {
        ArrayList arrayList = new ArrayList();
        for (C6994P3 c6994p3 : this.f27711d.m30498N()) {
            if (c6994p3.m30630z() != null && c6994p3.m30630z().equals(m30620C())) {
                arrayList.add(c6994p3);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: A */
    public C7415e4 m30618A() {
        return this.f27710c.m30648l();
    }

    /* JADX INFO: renamed from: B */
    InterfaceC7008S3 m30619B() {
        return this.f27717j;
    }

    /* JADX INFO: renamed from: C */
    public C7024V3 m30620C() {
        return this.f27710c.m30649m();
    }

    /* JADX INFO: renamed from: D */
    public Map m30621D() {
        return this.f27710c.m30651o();
    }

    /* JADX INFO: renamed from: E */
    public C7574x m30622E() {
        return this.f27710c.m30652p();
    }

    /* JADX INFO: renamed from: F */
    public Boolean m30623F() {
        return this.f27710c.m30645i();
    }

    /* JADX INFO: renamed from: G */
    void m30624G(InterfaceC7008S3 interfaceC7008S3) {
        this.f27717j = interfaceC7008S3;
    }

    /* JADX INFO: renamed from: H */
    public boolean m30625H(AbstractC7523o2 abstractC7523o2) {
        if (this.f27709b == null) {
            return false;
        }
        this.f27709b = abstractC7523o2;
        return true;
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: a */
    public boolean mo30504a() {
        return this.f27714g;
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: c */
    public void mo30506c(String str, Object obj) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            this.f27718k.remove(str);
        } else {
            this.f27718k.put(str, obj);
        }
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: e */
    public void mo30508e(EnumC7034X3 enumC7034X3) {
        mo30522s(enumC7034X3, this.f27713f.mo30559j().getDateProvider().now());
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: f */
    public Boolean mo30509f() {
        return this.f27710c.m30647k();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: g */
    public InterfaceC7435h0 mo30510g(String str, String str2, AbstractC7523o2 abstractC7523o2, EnumC7521o0 enumC7521o0) {
        return mo30515l(str, str2, abstractC7523o2, enumC7521o0, new C7029W3());
    }

    @Override // io.sentry.InterfaceC7435h0
    public String getDescription() {
        return this.f27710c.m30639c();
    }

    @Override // io.sentry.InterfaceC7435h0
    public EnumC7034X3 getStatus() {
        return this.f27710c.m30650n();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: h */
    public void mo30511h() {
        mo30508e(this.f27710c.m30650n());
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: i */
    public void mo30512i(String str, Number number, InterfaceC6941F0 interfaceC6941F0) {
        if (mo30504a()) {
            this.f27713f.mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f27719l.put(str, new C7558k(number, interfaceC6941F0.apiName()));
        if (this.f27711d.m30496L() != this) {
            this.f27711d.m30502W(str, number, interfaceC6941F0);
        }
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: l */
    public InterfaceC7435h0 mo30515l(String str, String str2, AbstractC7523o2 abstractC7523o2, EnumC7521o0 enumC7521o0, C7029W3 c7029w3) {
        return this.f27714g ? C7406d1.m32081u() : this.f27711d.m30503X(this.f27710c.m30649m(), str, str2, abstractC7523o2, enumC7521o0, c7029w3);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: m */
    public void mo30516m(String str) {
        this.f27710c.m30654r(str);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: p */
    public C6999Q3 mo30519p() {
        return this.f27710c;
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: q */
    public AbstractC7523o2 mo30520q() {
        return this.f27709b;
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: r */
    public void mo30521r(String str, Number number) {
        if (mo30504a()) {
            this.f27713f.mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f27719l.put(str, new C7558k(number, null));
        if (this.f27711d.m30496L() != this) {
            this.f27711d.m30501V(str, number);
        }
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: s */
    public void mo30522s(EnumC7034X3 enumC7034X3, AbstractC7523o2 abstractC7523o2) {
        AbstractC7523o2 abstractC7523o3;
        if (this.f27714g || !this.f27715h.compareAndSet(false, true)) {
            return;
        }
        this.f27710c.m30658v(enumC7034X3);
        if (abstractC7523o2 == null) {
            abstractC7523o2 = this.f27713f.mo30559j().getDateProvider().now();
        }
        this.f27709b = abstractC7523o2;
        if (this.f27716i.m30801f() || this.f27716i.m30800e()) {
            AbstractC7523o2 abstractC7523o2Mo30523t = null;
            AbstractC7523o2 abstractC7523o2Mo30520q = null;
            for (C6994P3 c6994p3 : this.f27711d.m30496L().m30620C().equals(m30620C()) ? this.f27711d.m30493H() : m30617v()) {
                if (abstractC7523o2Mo30523t == null || c6994p3.mo30523t().m32507d(abstractC7523o2Mo30523t)) {
                    abstractC7523o2Mo30523t = c6994p3.mo30523t();
                }
                if (abstractC7523o2Mo30520q == null || (c6994p3.mo30520q() != null && c6994p3.mo30520q().m32506c(abstractC7523o2Mo30520q))) {
                    abstractC7523o2Mo30520q = c6994p3.mo30520q();
                }
            }
            if (this.f27716i.m30801f() && abstractC7523o2Mo30523t != null && this.f27708a.m32507d(abstractC7523o2Mo30523t)) {
                m30616I(abstractC7523o2Mo30523t);
            }
            if (this.f27716i.m30800e() && abstractC7523o2Mo30520q != null && ((abstractC7523o3 = this.f27709b) == null || abstractC7523o3.m32506c(abstractC7523o2Mo30520q))) {
                m30625H(abstractC7523o2Mo30520q);
            }
        }
        Throwable th = this.f27712e;
        if (th != null) {
            this.f27713f.mo30557h(th, this, this.f27711d.getName());
        }
        InterfaceC7008S3 interfaceC7008S3 = this.f27717j;
        if (interfaceC7008S3 != null) {
            interfaceC7008S3.mo30270a(this);
        }
        this.f27714g = true;
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: t */
    public AbstractC7523o2 mo30523t() {
        return this.f27708a;
    }

    /* JADX INFO: renamed from: u */
    public Map m30626u() {
        return this.f27718k;
    }

    /* JADX INFO: renamed from: w */
    public Map m30627w() {
        return this.f27719l;
    }

    /* JADX INFO: renamed from: x */
    public String m30628x() {
        return this.f27710c.m30642f();
    }

    /* JADX INFO: renamed from: y */
    C7029W3 m30629y() {
        return this.f27716i;
    }

    /* JADX INFO: renamed from: z */
    public C7024V3 m30630z() {
        return this.f27710c.m30644h();
    }

    public C6994P3(C7423f4 c7423f4, C6959I3 c6959i3, InterfaceC7046a0 interfaceC7046a0, C7029W3 c7029w3) {
        C6999Q3 c6999q3 = (C6999Q3) AbstractC7706w.m33458c(c7423f4, "context is required");
        this.f27710c = c6999q3;
        c6999q3.m30656t(c7029w3.m30796a());
        this.f27711d = (C6959I3) AbstractC7706w.m33458c(c6959i3, "sentryTracer is required");
        this.f27713f = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "scopes are required");
        this.f27717j = null;
        AbstractC7523o2 abstractC7523o2M30798c = c7029w3.m30798c();
        if (abstractC7523o2M30798c != null) {
            this.f27708a = abstractC7523o2M30798c;
        } else {
            this.f27708a = interfaceC7046a0.mo30559j().getDateProvider().now();
        }
        this.f27716i = c7029w3;
    }
}
