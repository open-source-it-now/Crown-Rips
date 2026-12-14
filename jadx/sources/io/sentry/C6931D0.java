package io.sentry;

import io.sentry.hints.InterfaceC7440a;
import io.sentry.hints.InterfaceC7444e;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7569s;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.D0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6931D0 implements InterfaceC6925C, Closeable {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f27506a;

    /* JADX INFO: renamed from: b */
    private final C6924B3 f27507b;

    /* JADX INFO: renamed from: c */
    private final C7028W2 f27508c;

    /* JADX INFO: renamed from: d */
    private volatile C6965K f27509d = null;

    public C6931D0(C7725w3 c7725w3) {
        C7725w3 c7725w4 = (C7725w3) AbstractC7706w.m33458c(c7725w3, "The SentryOptions is required.");
        this.f27506a = c7725w4;
        C6919A3 c6919a3 = new C6919A3(c7725w4);
        this.f27508c = new C7028W2(c6919a3);
        this.f27507b = new C6924B3(c6919a3);
    }

    /* JADX INFO: renamed from: A */
    private void m30271A(AbstractC7479j2 abstractC7479j2) {
        C7551d c7551dM32718c = C7551d.m32718c(abstractC7479j2.m32350D(), this.f27506a);
        if (c7551dM32718c != null) {
            abstractC7479j2.m32366T(c7551dM32718c);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m30272B(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32351E() == null) {
            abstractC7479j2.m32367U(this.f27506a.getDist());
        }
    }

    /* JADX INFO: renamed from: C0 */
    private void m30273C0(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32355I() == null) {
            abstractC7479j2.m32371Y("java");
        }
    }

    /* JADX INFO: renamed from: F */
    private void m30274F(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32352F() == null) {
            abstractC7479j2.m32368V(this.f27506a.getEnvironment());
        }
    }

    /* JADX INFO: renamed from: U */
    private void m30275U(C7023V2 c7023v2) {
        Throwable thM32362P = c7023v2.m32362P();
        if (thM32362P != null) {
            c7023v2.m30758A0(this.f27508c.m30794d(thM32362P));
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m30276Y0(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32356J() == null) {
            abstractC7479j2.m32372Z(this.f27506a.getRelease());
        }
    }

    /* JADX INFO: renamed from: f1 */
    private void m30277f1(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32358L() == null) {
            abstractC7479j2.m32374b0(this.f27506a.getSdkVersion());
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m30278g1(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32359M() == null) {
            abstractC7479j2.m32375c0(this.f27506a.getServerName());
        }
        if (this.f27506a.isAttachServerName() && abstractC7479j2.m32359M() == null) {
            m30279i();
            if (this.f27509d != null) {
                abstractC7479j2.m32375c0(this.f27509d.m30547d());
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m30279i() {
        if (this.f27509d == null) {
            this.f27509d = C6965K.m30543e();
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m30280j(C6950H c6950h) {
        return AbstractC7689l.m33397f(c6950h, InterfaceC7444e.class);
    }

    /* JADX INFO: renamed from: k1 */
    private void m30281k1(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32360N() == null) {
            abstractC7479j2.m32377e0(new HashMap(this.f27506a.getTags()));
            return;
        }
        for (Map.Entry<String, String> entry : this.f27506a.getTags().entrySet()) {
            if (!abstractC7479j2.m32360N().containsKey(entry.getKey())) {
                abstractC7479j2.m32376d0(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    private void m30282m1(C7023V2 c7023v2, C6950H c6950h) {
        boolean zMo30895d;
        if (c7023v2.m30772u0() == null) {
            List<C7569s> listM30767p0 = c7023v2.m30767p0();
            ArrayList arrayList = null;
            if (listM30767p0 != null && !listM30767p0.isEmpty()) {
                for (C7569s c7569s : listM30767p0) {
                    if (c7569s.m32935g() != null && c7569s.m32938j() != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(c7569s.m32938j());
                    }
                }
            }
            if (this.f27506a.isAttachThreads() || AbstractC7689l.m33397f(c6950h, InterfaceC7440a.class)) {
                Object objM33396e = AbstractC7689l.m33396e(c6950h);
                boolean zIsAttachStacktrace = this.f27506a.isAttachStacktrace();
                if (objM33396e instanceof InterfaceC7440a) {
                    zMo30895d = ((InterfaceC7440a) objM33396e).mo30895d();
                    zIsAttachStacktrace = true;
                } else {
                    zMo30895d = false;
                }
                c7023v2.m30763F0(this.f27507b.m30256b(arrayList, zMo30895d, zIsAttachStacktrace));
                return;
            }
            if (this.f27506a.isAttachStacktrace()) {
                if ((listM30767p0 == null || listM30767p0.isEmpty()) && !m30280j(c6950h)) {
                    c7023v2.m30763F0(this.f27507b.m30255a(this.f27506a.isAttachStacktrace()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m30283o(AbstractC7479j2 abstractC7479j2) {
        C7545I c7545iM32363Q = abstractC7479j2.m32363Q();
        if (c7545iM32363Q == null) {
            c7545iM32363Q = new C7545I();
            abstractC7479j2.m32378f0(c7545iM32363Q);
        }
        if (c7545iM32363Q.m32648j() == null && this.f27506a.isSendDefaultPii()) {
            c7545iM32363Q.m32654p("{{auto}}");
        }
    }

    /* JADX INFO: renamed from: p */
    private void m30284p(AbstractC7479j2 abstractC7479j2) {
        m30276Y0(abstractC7479j2);
        m30274F(abstractC7479j2);
        m30278g1(abstractC7479j2);
        m30272B(abstractC7479j2);
        m30277f1(abstractC7479j2);
        m30281k1(abstractC7479j2);
        m30283o(abstractC7479j2);
    }

    /* JADX INFO: renamed from: q1 */
    private boolean m30285q1(AbstractC7479j2 abstractC7479j2, C6950H c6950h) {
        if (AbstractC7689l.m33405n(c6950h)) {
            return true;
        }
        this.f27506a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", abstractC7479j2.m32353G());
        return false;
    }

    /* JADX INFO: renamed from: v */
    private void m30286v(AbstractC7479j2 abstractC7479j2) {
        m30273C0(abstractC7479j2);
    }

    /* JADX INFO: renamed from: x0 */
    private void m30287x0(C7023V2 c7023v2) {
        Map mapMo32291a = this.f27506a.getModulesLoader().mo32291a();
        if (mapMo32291a == null) {
            return;
        }
        Map mapM30771t0 = c7023v2.m30771t0();
        if (mapM30771t0 == null) {
            c7023v2.m30762E0(mapMo32291a);
        } else {
            mapM30771t0.putAll(mapMo32291a);
        }
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: c */
    public C7730x3 mo30258c(C7730x3 c7730x3, C6950H c6950h) {
        m30286v(c7730x3);
        if (m30285q1(c7730x3, c6950h)) {
            m30284p(c7730x3);
            C7568r c7568rM33693o = this.f27506a.getSessionReplay().m33693o();
            if (c7568rM33693o != null) {
                c7730x3.m32374b0(c7568rM33693o);
            }
        }
        return c7730x3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f27509d != null) {
            this.f27509d.m30546c();
        }
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        m30286v(c7023v2);
        m30275U(c7023v2);
        m30271A(c7023v2);
        m30287x0(c7023v2);
        if (m30285q1(c7023v2, c6950h)) {
            m30284p(c7023v2);
            m30282m1(c7023v2, c6950h);
        }
        return c7023v2;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: h */
    public C7541E mo30260h(C7541E c7541e, C6950H c6950h) {
        m30286v(c7541e);
        m30271A(c7541e);
        if (m30285q1(c7541e, c6950h)) {
            m30284p(c7541e);
        }
        return c7541e;
    }
}
