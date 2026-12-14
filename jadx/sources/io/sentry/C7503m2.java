package io.sentry;

import io.sentry.clientreport.EnumC7390f;
import io.sentry.clientreport.InterfaceC7392h;
import io.sentry.exception.C7417b;
import io.sentry.hints.InterfaceC7440a;
import io.sentry.hints.InterfaceC7441b;
import io.sentry.hints.InterfaceC7442c;
import io.sentry.hints.InterfaceC7444e;
import io.sentry.hints.InterfaceC7445f;
import io.sentry.hints.InterfaceC7457r;
import io.sentry.logger.C7499h;
import io.sentry.logger.InterfaceC7494c;
import io.sentry.metrics.C7512h;
import io.sentry.metrics.InterfaceC7507c;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7554g;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;
import io.sentry.transport.InterfaceC7652p;
import io.sentry.util.AbstractC7669B;
import io.sentry.util.AbstractC7675H;
import io.sentry.util.AbstractC7682e;
import io.sentry.util.AbstractC7684g;
import io.sentry.util.AbstractC7685h;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7709z;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.m2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7503m2 implements InterfaceC7356c0 {

    /* JADX INFO: renamed from: b */
    private final C7725w3 f29252b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7652p f29253c;

    /* JADX INFO: renamed from: e */
    private final InterfaceC7494c f29255e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC7507c f29256f;

    /* JADX INFO: renamed from: d */
    private final b f29254d = new b();

    /* JADX INFO: renamed from: a */
    private boolean f29251a = true;

    /* JADX INFO: renamed from: io.sentry.m2$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements Comparator {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C7410e c7410e, C7410e c7410e2) {
            return c7410e.m32112r().compareTo(c7410e2.m32112r());
        }
    }

    public C7503m2(C7725w3 c7725w3) {
        this.f29252b = (C7725w3) AbstractC7706w.m33458c(c7725w3, "SentryOptions is required.");
        InterfaceC7488l0 transportFactory = c7725w3.getTransportFactory();
        if (transportFactory instanceof C7436h1) {
            transportFactory = new C7045a();
            c7725w3.setTransportFactory(transportFactory);
        }
        this.f29253c = transportFactory.mo30828a(c7725w3, new C6927C1(c7725w3).m30269a());
        if (c7725w3.getLogs().m33619b()) {
            this.f29255e = c7725w3.getLogs().m33618a().mo30926a(c7725w3, this);
        } else {
            this.f29255e = C7499h.m32429c();
        }
        if (c7725w3.getMetrics().m33623b()) {
            this.f29256f = c7725w3.getMetrics().m33622a().mo30928a(c7725w3, this);
        } else {
            this.f29256f = C7512h.m32470c();
        }
    }

    /* JADX INFO: renamed from: A */
    private void m32430A(InterfaceC7035Y interfaceC7035Y, C6950H c6950h) {
        InterfaceC7477j0 interfaceC7477j0Mo30413l = interfaceC7035Y.mo30413l();
        if (interfaceC7477j0Mo30413l == null || !AbstractC7689l.m33397f(c6950h, InterfaceC7457r.class)) {
            return;
        }
        Object objM33396e = AbstractC7689l.m33396e(c6950h);
        if (!(objM33396e instanceof InterfaceC7445f)) {
            interfaceC7477j0Mo30413l.mo30507d(EnumC7034X3.ABORTED, false, null);
        } else {
            ((InterfaceC7445f) objM33396e).mo30745h(interfaceC7477j0Mo30413l.mo30517n());
            interfaceC7477j0Mo30413l.mo30507d(EnumC7034X3.ABORTED, false, c6950h);
        }
    }

    /* JADX INFO: renamed from: B */
    private List m32431B(C6950H c6950h) {
        List listM30442e = c6950h.m30442e();
        C7346b c7346bM30444g = c6950h.m30444g();
        if (c7346bM30444g != null) {
            listM30442e.add(c7346bM30444g);
        }
        C7346b c7346bM30446i = c6950h.m30446i();
        if (c7346bM30446i != null) {
            listM30442e.add(c7346bM30446i);
        }
        C7346b c7346bM30445h = c6950h.m30445h();
        if (c7346bM30445h != null) {
            listM30442e.add(c7346bM30445h);
        }
        return listM30442e;
    }

    /* JADX INFO: renamed from: C */
    private C7360c4 m32432C(InterfaceC7035Y interfaceC7035Y, C6950H c6950h, AbstractC7479j2 abstractC7479j2, String str) {
        if (AbstractC7689l.m33397f(c6950h, InterfaceC7442c.class)) {
            if (abstractC7479j2 != null) {
                return C7404d.m32044c(abstractC7479j2, str, this.f29252b).m32059J();
            }
            return null;
        }
        if (interfaceC7035Y == null) {
            return null;
        }
        InterfaceC7477j0 interfaceC7477j0Mo30413l = interfaceC7035Y.mo30413l();
        return interfaceC7477j0Mo30413l != null ? interfaceC7477j0Mo30413l.mo30505b() : AbstractC7675H.m33352g(interfaceC7035Y, this.f29252b).m33642h();
    }

    /* JADX INFO: renamed from: D */
    private C7360c4 m32433D(InterfaceC7035Y interfaceC7035Y, C6950H c6950h, C7023V2 c7023v2) {
        return m32432C(interfaceC7035Y, c6950h, c7023v2, c7023v2 != null ? c7023v2.m30774w0() : null);
    }

    /* JADX INFO: renamed from: E */
    private C7023V2 m32434E(C7023V2 c7023v2, C6950H c6950h, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC6925C interfaceC6925C = (InterfaceC6925C) it.next();
            try {
                boolean z10 = interfaceC6925C instanceof InterfaceC7355c;
                boolean zM33397f = AbstractC7689l.m33397f(c6950h, InterfaceC7442c.class);
                if (zM33397f && z10) {
                    c7023v2 = interfaceC6925C.mo30259g(c7023v2, c6950h);
                } else if (!zM33397f && !z10) {
                    c7023v2 = interfaceC6925C.mo30259g(c7023v2, c6950h);
                }
            } catch (Throwable th) {
                this.f29252b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "An exception occurred while processing event by processor: %s", interfaceC6925C.getClass().getName());
            }
            if (c7023v2 == null) {
                this.f29252b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Event was dropped by a processor: %s", interfaceC6925C.getClass().getName());
                this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.EVENT_PROCESSOR, EnumC7482k.Error);
                break;
            }
        }
        return c7023v2;
    }

    /* JADX INFO: renamed from: F */
    private C7730x3 m32435F(C7730x3 c7730x3, C6950H c6950h, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC6925C interfaceC6925C = (InterfaceC6925C) it.next();
            try {
                c7730x3 = interfaceC6925C.mo30258c(c7730x3, c6950h);
            } catch (Throwable th) {
                this.f29252b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "An exception occurred while processing replay event by processor: %s", interfaceC6925C.getClass().getName());
            }
            if (c7730x3 == null) {
                this.f29252b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Replay event was dropped by a processor: %s", interfaceC6925C.getClass().getName());
                this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.EVENT_PROCESSOR, EnumC7482k.Replay);
                break;
            }
        }
        return c7730x3;
    }

    /* JADX INFO: renamed from: G */
    private C7541E m32436G(C7541E c7541e, C6950H c6950h, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC6925C interfaceC6925C = (InterfaceC6925C) it.next();
            int size = c7541e.m32628o0().size();
            try {
                c7541e = interfaceC6925C.mo30260h(c7541e, c6950h);
            } catch (Throwable th) {
                this.f29252b.getLogger().mo30528a(EnumC7422f3.ERROR, th, "An exception occurred while processing transaction by processor: %s", interfaceC6925C.getClass().getName());
            }
            int size2 = c7541e == null ? 0 : c7541e.m32628o0().size();
            if (c7541e == null) {
                this.f29252b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Transaction was dropped by a processor: %s", interfaceC6925C.getClass().getName());
                InterfaceC7392h clientReportRecorder = this.f29252b.getClientReportRecorder();
                EnumC7390f enumC7390f = EnumC7390f.EVENT_PROCESSOR;
                clientReportRecorder.mo32022a(enumC7390f, EnumC7482k.Transaction);
                this.f29252b.getClientReportRecorder().mo32024c(enumC7390f, EnumC7482k.Span, size + 1);
                break;
            }
            if (size2 < size) {
                int i10 = size - size2;
                this.f29252b.getLogger().mo30530c(EnumC7422f3.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i10), interfaceC6925C.getClass().getName());
                this.f29252b.getClientReportRecorder().mo32024c(EnumC7390f.EVENT_PROCESSOR, EnumC7482k.Span, i10);
            }
        }
        return c7541e;
    }

    /* JADX INFO: renamed from: H */
    private boolean m32437H() {
        C7709z c7709zM33335a = this.f29252b.getSampleRate() == null ? null : AbstractC7669B.m33335a();
        return this.f29252b.getSampleRate() == null || c7709zM33335a == null || this.f29252b.getSampleRate().doubleValue() >= c7709zM33335a.m33466c();
    }

    /* JADX INFO: renamed from: I */
    private C7574x m32438I(C7580q2 c7580q2, C6950H c6950h) {
        C7725w3.b beforeEnvelopeCallback = this.f29252b.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                beforeEnvelopeCallback.mo30676c(c7580q2, c6950h);
            } catch (Throwable th) {
                this.f29252b.getLogger().mo30529b(EnumC7422f3.ERROR, "The BeforeEnvelope callback threw an exception.", th);
            }
        }
        C7408d3.m32082d().m32085c(this.f29252b.getLogger());
        if (c6950h == null) {
            this.f29253c.m33304i1(c7580q2);
        } else {
            this.f29253c.mo33281h0(c7580q2, c6950h);
        }
        C7574x c7574xM32993a = c7580q2.m32968b().m32993a();
        return c7574xM32993a != null ? c7574xM32993a : C7574x.f29569b;
    }

    /* JADX INFO: renamed from: J */
    private boolean m32439J(AbstractC7479j2 abstractC7479j2, C6950H c6950h) {
        if (AbstractC7689l.m33405n(c6950h)) {
            return true;
        }
        this.f29252b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Event was cached so not applying scope: %s", abstractC7479j2.m32353G());
        return false;
    }

    /* JADX INFO: renamed from: K */
    private boolean m32440K(C6974L3 c6974l3, C6974L3 c6974l4) {
        if (c6974l4 == null) {
            return false;
        }
        if (c6974l3 == null) {
            return true;
        }
        C6974L3.b bVarM30584l = c6974l4.m30584l();
        C6974L3.b bVar = C6974L3.b.Crashed;
        if (bVarM30584l != bVar || c6974l3.m30584l() == bVar) {
            return c6974l4.m30578e() > 0 && c6974l3.m30578e() <= 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    private void m32441L(AbstractC7479j2 abstractC7479j2, Collection collection) {
        List listM32348B = abstractC7479j2.m32348B();
        if (listM32348B == null || collection.isEmpty()) {
            return;
        }
        listM32348B.addAll(collection);
        Collections.sort(listM32348B, this.f29254d);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m32443n(C7503m2 c7503m2, C7023V2 c7023v2, C6950H c6950h, C6974L3 c6974l3) {
        if (c6974l3 == null) {
            c7503m2.f29252b.getLogger().mo30530c(EnumC7422f3.INFO, "Session is null on scope.withSession", new Object[0]);
            return;
        }
        c7503m2.getClass();
        String strMo30896g = null;
        C6974L3.b bVar = c7023v2.m30776y0() ? C6974L3.b.Crashed : null;
        boolean z10 = C6974L3.b.Crashed == bVar || c7023v2.m30777z0();
        String str = (c7023v2.m32357K() == null || c7023v2.m32357K().m32883l() == null || !c7023v2.m32357K().m32883l().containsKey("user-agent")) ? null : (String) c7023v2.m32357K().m32883l().get("user-agent");
        Object objM33396e = AbstractC7689l.m33396e(c6950h);
        if (objM33396e instanceof InterfaceC7440a) {
            strMo30896g = ((InterfaceC7440a) objM33396e).mo30896g();
            bVar = C6974L3.b.Abnormal;
        }
        if (c6974l3.m30589q(bVar, str, z10, strMo30896g) && c6974l3.m30585m()) {
            c6974l3.m30576c();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m32444o(InterfaceC7035Y interfaceC7035Y, C6950H c6950h) {
        if (interfaceC7035Y != null) {
            c6950h.m30438a(interfaceC7035Y.mo30384F());
        }
    }

    /* JADX INFO: renamed from: p */
    private AbstractC7479j2 m32445p(AbstractC7479j2 abstractC7479j2, InterfaceC7035Y interfaceC7035Y) {
        if (interfaceC7035Y != null) {
            if (abstractC7479j2.m32357K() == null) {
                abstractC7479j2.m32373a0(interfaceC7035Y.mo30396R());
            }
            if (abstractC7479j2.m32363Q() == null) {
                abstractC7479j2.m32378f0(interfaceC7035Y.mo30395Q());
            }
            if (abstractC7479j2.m32360N() == null) {
                abstractC7479j2.m32377e0(new HashMap(interfaceC7035Y.mo30381C()));
            } else {
                for (Map.Entry entry : interfaceC7035Y.mo30381C().entrySet()) {
                    if (!abstractC7479j2.m32360N().containsKey(entry.getKey())) {
                        abstractC7479j2.m32360N().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            if (abstractC7479j2.m32348B() == null) {
                abstractC7479j2.m32365S(new ArrayList(interfaceC7035Y.mo30423v()));
            } else {
                m32441L(abstractC7479j2, interfaceC7035Y.mo30423v());
            }
            if (abstractC7479j2.m32354H() == null) {
                abstractC7479j2.m32370X(new HashMap(interfaceC7035Y.getExtras()));
            } else {
                for (Map.Entry entry2 : interfaceC7035Y.getExtras().entrySet()) {
                    if (!abstractC7479j2.m32354H().containsKey(entry2.getKey())) {
                        abstractC7479j2.m32354H().put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
            C7550c c7550cM32349C = abstractC7479j2.m32349C();
            for (Map.Entry entry3 : new C7550c(interfaceC7035Y.mo30386H()).mo32160b()) {
                if (!c7550cM32349C.mo32159a(entry3.getKey())) {
                    c7550cM32349C.mo32169l((String) entry3.getKey(), entry3.getValue());
                }
            }
        }
        return abstractC7479j2;
    }

    /* JADX INFO: renamed from: q */
    private C7023V2 m32446q(C7023V2 c7023v2, InterfaceC7035Y interfaceC7035Y, C6950H c6950h) {
        C7554g c7554gMo30408g;
        if (interfaceC7035Y == null) {
            return c7023v2;
        }
        m32445p(c7023v2, interfaceC7035Y);
        if (c7023v2.m30774w0() == null) {
            c7023v2.m30765H0(interfaceC7035Y.mo30398T());
        }
        if (c7023v2.m30768q0() == null) {
            c7023v2.m30759B0(interfaceC7035Y.mo30394P());
        }
        if (interfaceC7035Y.mo30424w() != null) {
            c7023v2.m30760C0(interfaceC7035Y.mo30424w());
        }
        InterfaceC7435h0 interfaceC7435h0Mo30420s = interfaceC7035Y.mo30420s();
        if (c7023v2.m32349C().mo32167j() == null) {
            if (interfaceC7435h0Mo30420s == null) {
                c7023v2.m32349C().mo32181z(C7423f4.m32146x(interfaceC7035Y.mo30426y()));
            } else {
                c7023v2.m32349C().mo32181z(interfaceC7435h0Mo30420s.mo30519p());
            }
        }
        if (c7023v2.m32349C().mo32164f() == null && (c7554gMo30408g = interfaceC7035Y.mo30408g()) != null) {
            c7023v2.m32349C().mo32175r(c7554gMo30408g);
        }
        return m32434E(c7023v2, c6950h, interfaceC7035Y.mo30397S());
    }

    /* JADX INFO: renamed from: r */
    private C7730x3 m32447r(C7730x3 c7730x3, InterfaceC7035Y interfaceC7035Y) {
        if (interfaceC7035Y != null) {
            if (c7730x3.m32357K() == null) {
                c7730x3.m32373a0(interfaceC7035Y.mo30396R());
            }
            if (c7730x3.m32363Q() == null) {
                c7730x3.m32378f0(interfaceC7035Y.mo30395Q());
            }
            if (c7730x3.m32360N() == null) {
                c7730x3.m32377e0(new HashMap(interfaceC7035Y.mo30381C()));
            } else {
                for (Map.Entry entry : interfaceC7035Y.mo30381C().entrySet()) {
                    if (!c7730x3.m32360N().containsKey(entry.getKey())) {
                        c7730x3.m32360N().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            C7550c c7550cM32349C = c7730x3.m32349C();
            for (Map.Entry entry2 : new C7550c(interfaceC7035Y.mo30386H()).mo32160b()) {
                if (!c7550cM32349C.mo32159a(entry2.getKey())) {
                    c7550cM32349C.mo32169l((String) entry2.getKey(), entry2.getValue());
                }
            }
            InterfaceC7435h0 interfaceC7435h0Mo30420s = interfaceC7035Y.mo30420s();
            if (c7730x3.m32349C().mo32167j() == null) {
                if (interfaceC7435h0Mo30420s == null) {
                    c7730x3.m32349C().mo32181z(C7423f4.m32146x(interfaceC7035Y.mo30426y()));
                    return c7730x3;
                }
                c7730x3.m32349C().mo32181z(interfaceC7435h0Mo30420s.mo30519p());
            }
        }
        return c7730x3;
    }

    /* JADX INFO: renamed from: s */
    private C7580q2 m32448s(AbstractC7479j2 abstractC7479j2, List list, C6974L3 c6974l3, C7360c4 c7360c4, C7712v1 c7712v1) {
        C7574x c7574x;
        ArrayList arrayList = new ArrayList();
        if (abstractC7479j2 != null) {
            arrayList.add(C7012T2.m30690E(this.f29252b.getSerializer(), abstractC7479j2));
            c7574x = abstractC7479j2.m32353G();
        } else {
            c7574x = null;
        }
        if (c6974l3 != null) {
            arrayList.add(C7012T2.m30696K(this.f29252b.getSerializer(), c6974l3));
        }
        if (c7712v1 != null) {
            arrayList.add(C7012T2.m30694I(c7712v1, this.f29252b.getMaxTraceFileSize(), this.f29252b.getSerializer()));
            if (c7574x == null) {
                c7574x = new C7574x(c7712v1.m33499B());
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C7012T2.m30688C(this.f29252b.getSerializer(), this.f29252b.getLogger(), (C7346b) it.next(), this.f29252b.getMaxAttachmentSize()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C7580q2(new C7585r2(c7574x, this.f29252b.getSdkVersion(), c7360c4), arrayList);
    }

    /* JADX INFO: renamed from: t */
    private C7580q2 m32449t(C7480j3 c7480j3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C7012T2.m30691F(this.f29252b.getSerializer(), c7480j3));
        return new C7580q2(new C7585r2(null, this.f29252b.getSdkVersion(), null), arrayList);
    }

    /* JADX INFO: renamed from: u */
    private C7580q2 m32450u(C7517n3 c7517n3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C7012T2.m30692G(this.f29252b.getSerializer(), c7517n3));
        return new C7580q2(new C7585r2(null, this.f29252b.getSdkVersion(), null), arrayList);
    }

    /* JADX INFO: renamed from: v */
    private C7580q2 m32451v(C7730x3 c7730x3, C6917A1 c6917a1, C7360c4 c7360c4, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C7012T2.m30695J(this.f29252b.getSerializer(), this.f29252b.getLogger(), c7730x3, c6917a1, z10));
        return new C7580q2(new C7585r2(c7730x3.m32353G(), this.f29252b.getSessionReplay().m33693o(), c7360c4), arrayList);
    }

    /* JADX INFO: renamed from: w */
    private C7023V2 m32452w(C7023V2 c7023v2, C6950H c6950h) {
        C7725w3.c beforeSend = this.f29252b.getBeforeSend();
        if (beforeSend == null) {
            return c7023v2;
        }
        try {
            return beforeSend.mo33008a(c7023v2, c6950h);
        } catch (Throwable th) {
            this.f29252b.getLogger().mo30529b(EnumC7422f3.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    private C7730x3 m32453x(C7730x3 c7730x3, C6950H c6950h) {
        this.f29252b.getBeforeSendReplay();
        return c7730x3;
    }

    /* JADX INFO: renamed from: y */
    private C7541E m32454y(C7541E c7541e, C6950H c6950h) {
        this.f29252b.getBeforeSendTransaction();
        return c7541e;
    }

    /* JADX INFO: renamed from: z */
    private List m32455z(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7346b c7346b = (C7346b) it.next();
            if (c7346b.m31896k()) {
                arrayList.add(c7346b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M */
    C6974L3 m32456M(final C7023V2 c7023v2, final C6950H c6950h, InterfaceC7035Y interfaceC7035Y) {
        if (AbstractC7689l.m33405n(c6950h)) {
            if (interfaceC7035Y != null) {
                return interfaceC7035Y.mo30427z(new C6937E1.b() { // from class: io.sentry.l2
                    @Override // io.sentry.C6937E1.b
                    /* JADX INFO: renamed from: a */
                    public final void mo30429a(C6974L3 c6974l3) {
                        C7503m2.m32443n(this.f29230a, c7023v2, c6950h, c6974l3);
                    }
                });
            }
            this.f29252b.getLogger().mo30530c(EnumC7422f3.INFO, "Scope is null on client.captureEvent", new Object[0]);
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: a */
    public void mo30806a(boolean z10) {
        long shutdownTimeoutMillis;
        this.f29252b.getLogger().mo30530c(EnumC7422f3.INFO, "Closing SentryClient.", new Object[0]);
        if (z10) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = this.f29252b.getShutdownTimeoutMillis();
            } catch (IOException e10) {
                this.f29252b.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to close the connection to the Sentry Server.", e10);
            }
        }
        mo30807b(shutdownTimeoutMillis);
        this.f29255e.mo30850a(z10);
        this.f29256f.mo30927a(z10);
        this.f29253c.mo33277a(z10);
        for (InterfaceC6925C interfaceC6925C : this.f29252b.getEventProcessors()) {
            if (interfaceC6925C instanceof Closeable) {
                try {
                    ((Closeable) interfaceC6925C).close();
                } catch (IOException e11) {
                    this.f29252b.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to close the event processor {}.", interfaceC6925C, e11);
                }
            }
        }
        this.f29251a = false;
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: b */
    public void mo30807b(long j10) {
        this.f29255e.mo32422b(j10);
        this.f29256f.mo32463b(j10);
        this.f29253c.mo33278b(j10);
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: c */
    public void mo30808c(C6974L3 c6974l3, C6950H c6950h) {
        AbstractC7706w.m33458c(c6974l3, "Session is required.");
        if (c6974l3.m30581h() == null || c6974l3.m30581h().isEmpty()) {
            this.f29252b.getLogger().mo30530c(EnumC7422f3.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
            return;
        }
        try {
            mo30811g(C7580q2.m32967a(this.f29252b.getSerializer(), c6974l3, this.f29252b.getSdkVersion()), c6950h);
        } catch (IOException e10) {
            this.f29252b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to capture session.", e10);
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: d */
    public C7662z mo30809d() {
        return this.f29253c.mo33279d();
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: e */
    public boolean mo31905e() {
        return this.f29253c.mo33280e();
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: f */
    public void mo30810f(C7480j3 c7480j3) {
        try {
            m32438I(m32449t(c7480j3), null);
        } catch (IOException e10) {
            this.f29252b.getLogger().mo30528a(EnumC7422f3.WARNING, e10, "Capturing logs failed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: g */
    public C7574x mo30811g(C7580q2 c7580q2, C6950H c6950h) {
        AbstractC7706w.m33458c(c7580q2, "SentryEnvelope is required.");
        if (c6950h == null) {
            c6950h = new C6950H();
        }
        try {
            c6950h.m30439b();
            return m32438I(c7580q2, c6950h);
        } catch (IOException e10) {
            this.f29252b.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to capture envelope.", e10);
            return C7574x.f29569b;
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: h */
    public C7574x mo30812h(C7730x3 c7730x3, InterfaceC7035Y interfaceC7035Y, C6950H c6950h) {
        AbstractC7706w.m33458c(c7730x3, "SessionReplay is required.");
        if (c6950h == null) {
            c6950h = new C6950H();
        }
        if (m32439J(c7730x3, c6950h)) {
            m32447r(c7730x3, interfaceC7035Y);
        }
        ILogger logger = this.f29252b.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "Capturing session replay: %s", c7730x3.m32353G());
        C7574x c7574x = C7574x.f29569b;
        C7574x c7574xM32353G = c7730x3.m32353G() != null ? c7730x3.m32353G() : c7574x;
        C7730x3 c7730x3M32435F = m32435F(c7730x3, c6950h, this.f29252b.getEventProcessors());
        if (c7730x3M32435F != null && (c7730x3M32435F = m32453x(c7730x3M32435F, c6950h)) == null) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Event was dropped by beforeSendReplay", new Object[0]);
            this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.BEFORE_SEND, EnumC7482k.Replay);
        }
        if (c7730x3M32435F == null) {
            return c7574x;
        }
        try {
            C7580q2 c7580q2M32451v = m32451v(c7730x3M32435F, c6950h.m30443f(), m32432C(interfaceC7035Y, c6950h, c7730x3M32435F, null), AbstractC7689l.m33397f(c6950h, InterfaceC7442c.class));
            c6950h.m30439b();
            this.f29253c.mo33281h0(c7580q2M32451v, c6950h);
            return c7574xM32353G;
        } catch (IOException e10) {
            this.f29252b.getLogger().mo30528a(EnumC7422f3.WARNING, e10, "Capturing event %s failed.", c7574xM32353G);
            return C7574x.f29569b;
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: i */
    public C7574x mo30813i(C7541E c7541e, C7360c4 c7360c4, InterfaceC7035Y interfaceC7035Y, C6950H c6950h, C7712v1 c7712v1) {
        AbstractC7706w.m33458c(c7541e, "Transaction is required.");
        if (c6950h == null) {
            c6950h = new C6950H();
        }
        if (m32439J(c7541e, c6950h)) {
            m32444o(interfaceC7035Y, c6950h);
        }
        ILogger logger = this.f29252b.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "Capturing transaction: %s", c7541e.m32353G());
        if (AbstractC7675H.m33351f(this.f29252b.getIgnoredTransactions(), c7541e.m32629p0())) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Transaction was dropped as transaction name %s is ignored", c7541e.m32629p0());
            InterfaceC7392h clientReportRecorder = this.f29252b.getClientReportRecorder();
            EnumC7390f enumC7390f = EnumC7390f.EVENT_PROCESSOR;
            clientReportRecorder.mo32022a(enumC7390f, EnumC7482k.Transaction);
            this.f29252b.getClientReportRecorder().mo32024c(enumC7390f, EnumC7482k.Span, c7541e.m32628o0().size() + 1);
            return C7574x.f29569b;
        }
        C7574x c7574x = C7574x.f29569b;
        C7574x c7574xM32353G = c7541e.m32353G() != null ? c7541e.m32353G() : c7574x;
        if (m32439J(c7541e, c6950h)) {
            c7541e = (C7541E) m32445p(c7541e, interfaceC7035Y);
            if (c7541e != null && interfaceC7035Y != null) {
                c7541e = m32436G(c7541e, c6950h, interfaceC7035Y.mo30397S());
            }
            if (c7541e == null) {
                this.f29252b.getLogger().mo30530c(enumC7422f3, "Transaction was dropped by applyScope", new Object[0]);
            }
        }
        if (c7541e != null) {
            c7541e = m32436G(c7541e, c6950h, this.f29252b.getEventProcessors());
        }
        if (c7541e == null) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Transaction was dropped by Event processors.", new Object[0]);
            return c7574x;
        }
        int size = c7541e.m32628o0().size();
        C7541E c7541eM32454y = m32454y(c7541e, c6950h);
        int size2 = c7541eM32454y == null ? 0 : c7541eM32454y.m32628o0().size();
        if (c7541eM32454y == null) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Transaction was dropped by beforeSendTransaction.", new Object[0]);
            InterfaceC7392h clientReportRecorder2 = this.f29252b.getClientReportRecorder();
            EnumC7390f enumC7390f2 = EnumC7390f.BEFORE_SEND;
            clientReportRecorder2.mo32022a(enumC7390f2, EnumC7482k.Transaction);
            this.f29252b.getClientReportRecorder().mo32024c(enumC7390f2, EnumC7482k.Span, size + 1);
            return c7574x;
        }
        if (size2 < size) {
            int i10 = size - size2;
            this.f29252b.getLogger().mo30530c(enumC7422f3, "%d spans were dropped by beforeSendTransaction.", Integer.valueOf(i10));
            this.f29252b.getClientReportRecorder().mo32024c(EnumC7390f.BEFORE_SEND, EnumC7482k.Span, i10);
        }
        try {
            C7580q2 c7580q2M32448s = m32448s(c7541eM32454y, m32455z(m32431B(c6950h)), null, c7360c4, c7712v1);
            c6950h.m30439b();
            return c7580q2M32448s != null ? m32438I(c7580q2M32448s, c6950h) : c7574xM32353G;
        } catch (C7417b | IOException e10) {
            this.f29252b.getLogger().mo30528a(EnumC7422f3.WARNING, e10, "Capturing transaction %s failed.", c7574xM32353G);
            return C7574x.f29569b;
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    public boolean isEnabled() {
        return this.f29251a;
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: j */
    public void mo30814j(C7517n3 c7517n3) {
        try {
            m32438I(m32450u(c7517n3), null);
        } catch (IOException e10) {
            this.f29252b.getLogger().mo30528a(EnumC7422f3.WARNING, e10, "Capturing metrics failed.", new Object[0]);
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: k */
    public C7574x mo30815k(C7584r1 c7584r1, InterfaceC7035Y interfaceC7035Y) {
        AbstractC7706w.m33458c(c7584r1, "profileChunk is required.");
        this.f29252b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Capturing profile chunk: %s", c7584r1.m32983n());
        C7574x c7574xM32983n = c7584r1.m32983n();
        C7551d c7551dM32718c = C7551d.m32718c(c7584r1.m32984o(), this.f29252b);
        if (c7551dM32718c != null) {
            c7584r1.m32987r(c7551dM32718c);
        }
        try {
            return m32438I(new C7580q2(new C7585r2(c7574xM32983n, this.f29252b.getSdkVersion(), null), Collections.singletonList(C7012T2.m30693H(c7584r1, this.f29252b.getSerializer(), this.f29252b.getProfilerConverter()))), null);
        } catch (C7417b | IOException e10) {
            this.f29252b.getLogger().mo30528a(EnumC7422f3.WARNING, e10, "Capturing profile chunk %s failed.", c7574xM32983n);
            return C7574x.f29569b;
        }
    }

    @Override // io.sentry.InterfaceC7356c0
    /* JADX INFO: renamed from: l */
    public C7574x mo30816l(C7023V2 c7023v2, InterfaceC7035Y interfaceC7035Y, C6950H c6950h) {
        C7023V2 c7023v3;
        C7503m2 c7503m2;
        AbstractC7706w.m33458c(c7023v2, "SentryEvent is required.");
        if (c6950h == null) {
            c6950h = new C6950H();
        }
        if (m32439J(c7023v2, c6950h)) {
            m32444o(interfaceC7035Y, c6950h);
        }
        ILogger logger = this.f29252b.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "Capturing event: %s", c7023v2.m32353G());
        Throwable thM32361O = c7023v2.m32361O();
        if (thM32361O != null && AbstractC7685h.m33388b(this.f29252b.getIgnoredExceptionsForType(), thM32361O)) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Event was dropped as the exception %s is ignored", thM32361O.getClass());
            this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.EVENT_PROCESSOR, EnumC7482k.Error);
            return C7574x.f29569b;
        }
        if (AbstractC7682e.m33380a(this.f29252b.getIgnoredErrors(), c7023v2)) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Event was dropped as it matched a string/pattern in ignoredErrors", c7023v2.m30770s0());
            this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.EVENT_PROCESSOR, EnumC7482k.Error);
            return C7574x.f29569b;
        }
        boolean z10 = false;
        if (m32439J(c7023v2, c6950h) && (c7023v2 = m32446q(c7023v2, interfaceC7035Y, c6950h)) == null) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Event was dropped by applyScope", new Object[0]);
            return C7574x.f29569b;
        }
        C7023V2 c7023v2M32434E = m32434E(c7023v2, c6950h, this.f29252b.getEventProcessors());
        if (c7023v2M32434E != null && (c7023v2M32434E = m32452w(c7023v2M32434E, c6950h)) == null) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Event was dropped by beforeSend", new Object[0]);
            this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.BEFORE_SEND, EnumC7482k.Error);
        }
        if (c7023v2M32434E != null) {
            c7023v2M32434E = AbstractC7684g.m33383b(c7023v2M32434E, c6950h, this.f29252b);
        }
        if (c7023v2M32434E == null) {
            return C7574x.f29569b;
        }
        C6974L3 c6974l3Mo30427z = interfaceC7035Y != null ? interfaceC7035Y.mo30427z(new C6937E1.b() { // from class: io.sentry.k2
            @Override // io.sentry.C6937E1.b
            /* JADX INFO: renamed from: a */
            public final void mo30429a(C6974L3 c6974l3) {
                C7503m2.m32442m(c6974l3);
            }
        }) : null;
        C6974L3 c6974l3M32456M = (c6974l3Mo30427z == null || !c6974l3Mo30427z.m30585m()) ? m32456M(c7023v2M32434E, c6950h, interfaceC7035Y) : null;
        if (m32437H()) {
            c7023v3 = c7023v2M32434E;
        } else {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Event %s was dropped due to sampling decision.", c7023v2M32434E.m32353G());
            this.f29252b.getClientReportRecorder().mo32022a(EnumC7390f.SAMPLE_RATE, EnumC7482k.Error);
            c7023v3 = null;
        }
        boolean zM32440K = m32440K(c6974l3Mo30427z, c6974l3M32456M);
        if (c7023v3 == null && !zM32440K) {
            this.f29252b.getLogger().mo30530c(enumC7422f3, "Not sending session update for dropped event as it did not cause the session health to change.", new Object[0]);
            return C7574x.f29569b;
        }
        C7574x c7574xM32438I = C7574x.f29569b;
        if (c7023v3 != null && c7023v3.m32353G() != null) {
            c7574xM32438I = c7023v3.m32353G();
        }
        boolean zM33397f = AbstractC7689l.m33397f(c6950h, InterfaceC7442c.class);
        if (AbstractC7689l.m33397f(c6950h, InterfaceC7444e.class) && !AbstractC7689l.m33397f(c6950h, InterfaceC7441b.class)) {
            z10 = true;
        }
        if (c7023v3 != null && !zM33397f && !z10 && (c7023v3.m30777z0() || c7023v3.m30776y0())) {
            this.f29252b.getReplayController().mo30634g(Boolean.valueOf(c7023v3.m30776y0()));
        }
        try {
            c7503m2 = this;
            try {
                C7580q2 c7580q2M32448s = c7503m2.m32448s(c7023v3, c7023v3 != null ? m32431B(c6950h) : null, c6974l3M32456M, m32433D(interfaceC7035Y, c6950h, c7023v3), null);
                c6950h.m30439b();
                if (c7580q2M32448s != null) {
                    c7574xM32438I = c7503m2.m32438I(c7580q2M32448s, c6950h);
                }
            } catch (C7417b | IOException e10) {
                e = e10;
                c7503m2.f29252b.getLogger().mo30528a(EnumC7422f3.WARNING, e, "Capturing event %s failed.", c7574xM32438I);
                c7574xM32438I = C7574x.f29569b;
            }
        } catch (C7417b | IOException e11) {
            e = e11;
            c7503m2 = this;
        }
        if (interfaceC7035Y != null) {
            c7503m2.m32430A(interfaceC7035Y, c6950h);
        }
        return c7574xM32438I;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m32442m(C6974L3 c6974l3) {
    }
}
