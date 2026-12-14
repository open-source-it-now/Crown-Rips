package io.sentry;

import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7574x;
import io.sentry.protocol.EnumC7544H;
import io.sentry.util.AbstractC7670C;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import io.sentry.util.thread.InterfaceC7701a;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.sentry.I3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6959I3 implements InterfaceC7477j0 {

    /* JADX INFO: renamed from: b */
    private final C6994P3 f27617b;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7046a0 f27619d;

    /* JADX INFO: renamed from: e */
    private String f27620e;

    /* JADX INFO: renamed from: g */
    private volatile TimerTask f27622g;

    /* JADX INFO: renamed from: h */
    private volatile TimerTask f27623h;

    /* JADX INFO: renamed from: i */
    private volatile Timer f27624i;

    /* JADX INFO: renamed from: n */
    private EnumC7544H f27629n;

    /* JADX INFO: renamed from: o */
    private final EnumC7521o0 f27630o;

    /* JADX INFO: renamed from: p */
    private final C7550c f27631p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC7458i f27632q;

    /* JADX INFO: renamed from: r */
    private final C7439h4 f27633r;

    /* JADX INFO: renamed from: a */
    private final C7574x f27616a = new C7574x();

    /* JADX INFO: renamed from: c */
    private final List f27618c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    private c f27621f = c.f27636c;

    /* JADX INFO: renamed from: j */
    private final C7678a f27625j = new C7678a();

    /* JADX INFO: renamed from: k */
    private final C7678a f27626k = new C7678a();

    /* JADX INFO: renamed from: l */
    private final AtomicBoolean f27627l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m */
    private final AtomicBoolean f27628m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: io.sentry.I3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6959I3.this.m30482S();
        }
    }

    /* JADX INFO: renamed from: io.sentry.I3$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C6959I3.this.m30481R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.sentry.I3$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c {

        /* JADX INFO: renamed from: c */
        static final c f27636c = m30527d();

        /* JADX INFO: renamed from: a */
        private final boolean f27637a;

        /* JADX INFO: renamed from: b */
        private final EnumC7034X3 f27638b;

        private c(boolean z10, EnumC7034X3 enumC7034X3) {
            this.f27637a = z10;
            this.f27638b = enumC7034X3;
        }

        /* JADX INFO: renamed from: c */
        static c m30526c(EnumC7034X3 enumC7034X3) {
            return new c(true, enumC7034X3);
        }

        /* JADX INFO: renamed from: d */
        private static c m30527d() {
            return new c(false, null);
        }
    }

    C6959I3(C7423f4 c7423f4, InterfaceC7046a0 interfaceC7046a0, C7439h4 c7439h4, InterfaceC7458i interfaceC7458i) {
        this.f27624i = null;
        C7550c c7550c = new C7550c();
        this.f27631p = c7550c;
        AbstractC7706w.m33458c(c7423f4, "context is required");
        AbstractC7706w.m33458c(interfaceC7046a0, "scopes are required");
        C6994P3 c6994p3 = new C6994P3(c7423f4, this, interfaceC7046a0, c7439h4);
        this.f27617b = c6994p3;
        this.f27620e = c7423f4.m32149y();
        this.f27630o = c7423f4.m30641e();
        this.f27619d = interfaceC7046a0;
        Boolean bool = Boolean.TRUE;
        interfaceC7458i = bool.equals(mo30509f()) ? interfaceC7458i : null;
        this.f27632q = interfaceC7458i;
        this.f27629n = c7423f4.m32147A();
        this.f27633r = c7439h4;
        m30484U(c6994p3);
        C7574x c7574xM30479K = m30479K();
        if (!c7574xM30479K.equals(C7574x.f29569b) && bool.equals(mo30509f())) {
            c7550c.m32714v(new C7627s1(c7574xM30479K));
        }
        if (interfaceC7458i != null) {
            interfaceC7458i.mo30458f(this);
        }
        if (c7439h4.m32260l() == null && c7439h4.m32259k() == null) {
            return;
        }
        this.f27624i = new Timer(true);
        m30483T();
        mo30518o();
    }

    /* JADX INFO: renamed from: C */
    private void m30475C() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27625j.m33360a();
        try {
            if (this.f27623h != null) {
                this.f27623h.cancel();
                this.f27628m.set(false);
                this.f27623h = null;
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

    /* JADX INFO: renamed from: D */
    private void m30476D() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27625j.m33360a();
        try {
            if (this.f27622g != null) {
                this.f27622g.cancel();
                this.f27627l.set(false);
                this.f27622g = null;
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

    /* JADX INFO: renamed from: E */
    private InterfaceC7435h0 m30477E(C6999Q3 c6999q3, C7029W3 c7029w3) {
        if (this.f27617b.mo30504a()) {
            return C7406d1.m32081u();
        }
        if (!this.f27630o.equals(c6999q3.m30641e())) {
            return C7406d1.m32081u();
        }
        if (AbstractC7670C.m33338b(this.f27619d.mo30559j().getIgnoredSpanOrigins(), c7029w3.m30796a())) {
            return C7406d1.m32081u();
        }
        C7024V3 c7024v3M30644h = c6999q3.m30644h();
        String strM30642f = c6999q3.m30642f();
        String strM30639c = c6999q3.m30639c();
        if (this.f27618c.size() >= this.f27619d.mo30559j().getMaxSpans()) {
            this.f27619d.mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", strM30642f, strM30639c);
            return C7406d1.m32081u();
        }
        AbstractC7706w.m33458c(c7024v3M30644h, "parentSpanId is required");
        AbstractC7706w.m33458c(strM30642f, "operation is required");
        m30476D();
        C6994P3 c6994p3 = new C6994P3(this, this.f27619d, c6999q3, c7029w3, new InterfaceC7008S3() { // from class: io.sentry.E3
            @Override // io.sentry.InterfaceC7008S3
            /* JADX INFO: renamed from: a */
            public final void mo30270a(C6994P3 c6994p4) {
                C6959I3.m30490y(this.f27586a, c6994p4);
            }
        });
        m30484U(c6994p3);
        this.f27618c.add(c6994p3);
        InterfaceC7458i interfaceC7458i = this.f27632q;
        if (interfaceC7458i != null) {
            interfaceC7458i.mo30454b(c6994p3);
        }
        return c6994p3;
    }

    /* JADX INFO: renamed from: F */
    private InterfaceC7435h0 m30478F(String str, String str2, AbstractC7523o2 abstractC7523o2, EnumC7521o0 enumC7521o0, C7029W3 c7029w3) {
        if (this.f27617b.mo30504a()) {
            return C7406d1.m32081u();
        }
        if (!this.f27630o.equals(enumC7521o0)) {
            return C7406d1.m32081u();
        }
        if (this.f27618c.size() < this.f27619d.mo30559j().getMaxSpans()) {
            return this.f27617b.mo30515l(str, str2, abstractC7523o2, enumC7521o0, c7029w3);
        }
        this.f27619d.mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return C7406d1.m32081u();
    }

    /* JADX INFO: renamed from: K */
    private C7574x m30479K() {
        return !this.f27617b.mo30519p().m30646j().equals(C7574x.f29569b) ? this.f27617b.mo30519p().m30646j() : this.f27619d.mo30559j().getContinuousProfiler().mo30538f();
    }

    /* JADX INFO: renamed from: P */
    private boolean m30480P() {
        ListIterator listIterator = this.f27618c.listIterator();
        while (listIterator.hasNext()) {
            C6994P3 c6994p3 = (C6994P3) listIterator.next();
            if (!c6994p3.mo30504a() && c6994p3.mo30520q() == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m30481R() {
        EnumC7034X3 status = getStatus();
        if (status == null) {
            status = EnumC7034X3.DEADLINE_EXCEEDED;
        }
        mo30507d(status, this.f27633r.m32260l() != null, null);
        this.f27628m.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m30482S() {
        EnumC7034X3 status = getStatus();
        if (status == null) {
            status = EnumC7034X3.OK;
        }
        mo30508e(status);
        this.f27627l.set(false);
    }

    /* JADX INFO: renamed from: T */
    private void m30483T() {
        Long lM32259k = this.f27633r.m32259k();
        if (lM32259k != null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f27625j.m33360a();
            try {
                if (this.f27624i != null) {
                    m30475C();
                    this.f27628m.set(true);
                    this.f27623h = new b();
                    try {
                        this.f27624i.schedule(this.f27623h, lM32259k.longValue());
                    } catch (Throwable th) {
                        this.f27619d.mo30559j().getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to schedule finish timer", th);
                        m30481R();
                    }
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            } catch (Throwable th2) {
                if (interfaceC7411e0M33360a != null) {
                    try {
                        interfaceC7411e0M33360a.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private void m30484U(InterfaceC7435h0 interfaceC7435h0) {
        InterfaceC7701a threadChecker = this.f27619d.mo30559j().getThreadChecker();
        C7574x c7574xM30479K = m30479K();
        if (!c7574xM30479K.equals(C7574x.f29569b) && Boolean.TRUE.equals(interfaceC7435h0.mo30509f())) {
            interfaceC7435h0.mo30506c("profiler_id", c7574xM30479K.toString());
        }
        interfaceC7435h0.mo30506c("thread.id", String.valueOf(threadChecker.mo31310b()));
        interfaceC7435h0.mo30506c("thread.name", threadChecker.mo31309a());
    }

    /* JADX INFO: renamed from: Y */
    private void m30485Y(C7404d c7404d) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27626k.m33360a();
        try {
            if (c7404d.m32074q()) {
                final AtomicReference atomicReference = new AtomicReference();
                this.f27619d.m30830o(new InterfaceC6947G1() { // from class: io.sentry.F3
                    @Override // io.sentry.InterfaceC6947G1
                    /* JADX INFO: renamed from: a */
                    public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                        atomicReference.set(interfaceC7035Y.mo30425x());
                    }
                });
                c7404d.m32058I(mo30519p().m30652p(), (C7574x) atomicReference.get(), this.f27619d.mo30559j(), m30497M(), getName(), m30499O());
                c7404d.m32061b();
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a == null) {
                throw th;
            }
            try {
                interfaceC7411e0M33360a.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m30487v(C6959I3 c6959i3, InterfaceC7035Y interfaceC7035Y, InterfaceC7477j0 interfaceC7477j0) {
        c6959i3.getClass();
        if (interfaceC7477j0 == c6959i3) {
            interfaceC7035Y.mo30417p();
        }
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m30488w(final C6959I3 c6959i3, final InterfaceC7035Y interfaceC7035Y) {
        c6959i3.getClass();
        interfaceC7035Y.mo30391M(new C6937E1.c() { // from class: io.sentry.H3
            @Override // io.sentry.C6937E1.c
            /* JADX INFO: renamed from: a */
            public final void mo30430a(InterfaceC7477j0 interfaceC7477j0) {
                C6959I3.m30487v(this.f27608a, interfaceC7035Y, interfaceC7477j0);
            }
        });
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m30489x(C6959I3 c6959i3, InterfaceC7035Y interfaceC7035Y) {
        c6959i3.getClass();
        interfaceC7035Y.mo30393O(c6959i3);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m30490y(C6959I3 c6959i3, C6994P3 c6994p3) {
        InterfaceC7458i interfaceC7458i = c6959i3.f27632q;
        if (interfaceC7458i != null) {
            interfaceC7458i.mo30453a(c6994p3);
        }
        c cVar = c6959i3.f27621f;
        if (c6959i3.f27633r.m32260l() == null) {
            if (cVar.f27637a) {
                c6959i3.mo30508e(cVar.f27638b);
            }
        } else if (!c6959i3.f27633r.m32265q() || c6959i3.m30480P()) {
            c6959i3.mo30518o();
        }
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m30491z(C6959I3 c6959i3, InterfaceC7008S3 interfaceC7008S3, AtomicReference atomicReference, C6994P3 c6994p3) {
        if (interfaceC7008S3 != null) {
            c6959i3.getClass();
            interfaceC7008S3.mo30270a(c6994p3);
        }
        InterfaceC7433g4 interfaceC7433g4M32262n = c6959i3.f27633r.m32262n();
        if (interfaceC7433g4M32262n != null) {
            interfaceC7433g4M32262n.mo31373a(c6959i3);
        }
        InterfaceC7458i interfaceC7458i = c6959i3.f27632q;
        if (interfaceC7458i != null) {
            atomicReference.set(interfaceC7458i.mo30457e(c6959i3));
        }
    }

    /* JADX INFO: renamed from: G */
    public void m30492G(EnumC7034X3 enumC7034X3, AbstractC7523o2 abstractC7523o2, boolean z10, C6950H c6950h) {
        AbstractC7523o2 abstractC7523o2Mo30520q = this.f27617b.mo30520q();
        if (abstractC7523o2 == null) {
            abstractC7523o2 = abstractC7523o2Mo30520q;
        }
        if (abstractC7523o2 == null) {
            abstractC7523o2 = this.f27619d.mo30559j().getDateProvider().now();
        }
        for (C6994P3 c6994p3 : this.f27618c) {
            if (c6994p3.m30629y().m30799d()) {
                c6994p3.mo30522s(enumC7034X3 != null ? enumC7034X3 : mo30519p().f27730i, abstractC7523o2);
            }
        }
        this.f27621f = c.m30526c(enumC7034X3);
        if (this.f27617b.mo30504a()) {
            return;
        }
        if (!this.f27633r.m32265q() || m30480P()) {
            final AtomicReference atomicReference = new AtomicReference();
            final InterfaceC7008S3 interfaceC7008S3M30619B = this.f27617b.m30619B();
            this.f27617b.m30624G(new InterfaceC7008S3() { // from class: io.sentry.C3
                @Override // io.sentry.InterfaceC7008S3
                /* JADX INFO: renamed from: a */
                public final void mo30270a(C6994P3 c6994p4) {
                    C6959I3.m30491z(this.f27503a, interfaceC7008S3M30619B, atomicReference, c6994p4);
                }
            });
            this.f27617b.mo30522s(this.f27621f.f27638b, abstractC7523o2);
            Boolean bool = Boolean.TRUE;
            C7712v1 c7712v1Mo31004a = (bool.equals(mo30509f()) && bool.equals(m30500Q())) ? this.f27619d.mo30559j().getTransactionProfiler().mo31004a(this, (List) atomicReference.get(), this.f27619d.mo30559j()) : null;
            if (this.f27619d.mo30559j().isContinuousProfilingEnabled()) {
                EnumC7632t1 profileLifecycle = this.f27619d.mo30559j().getProfileLifecycle();
                EnumC7632t1 enumC7632t1 = EnumC7632t1.TRACE;
                if (profileLifecycle == enumC7632t1 && this.f27617b.mo30519p().m30646j().equals(C7574x.f29569b)) {
                    this.f27619d.mo30559j().getContinuousProfiler().mo30535c(enumC7632t1);
                }
            }
            if (atomicReference.get() != null) {
                ((List) atomicReference.get()).clear();
            }
            this.f27619d.m30830o(new InterfaceC6947G1() { // from class: io.sentry.D3
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    C6959I3.m30488w(this.f27514a, interfaceC7035Y);
                }
            });
            C7541E c7541e = new C7541E(this);
            if (this.f27624i != null) {
                InterfaceC7411e0 interfaceC7411e0M33360a = this.f27625j.m33360a();
                try {
                    if (this.f27624i != null) {
                        m30476D();
                        m30475C();
                        this.f27624i.cancel();
                        this.f27624i = null;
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
            if (z10 && this.f27618c.isEmpty() && this.f27633r.m32260l() != null) {
                this.f27619d.mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "Dropping idle transaction %s because it has no child spans", this.f27620e);
            } else {
                c7541e.m32626m0().putAll(this.f27617b.m30627w());
                this.f27619d.mo30567u(c7541e, mo30505b(), c6950h, c7712v1Mo31004a);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public List m30493H() {
        return this.f27618c;
    }

    /* JADX INFO: renamed from: I */
    public C7550c m30494I() {
        return this.f27631p;
    }

    /* JADX INFO: renamed from: J */
    public Map m30495J() {
        return this.f27617b.m30626u();
    }

    /* JADX INFO: renamed from: L */
    C6994P3 m30496L() {
        return this.f27617b;
    }

    /* JADX INFO: renamed from: M */
    public C7415e4 m30497M() {
        return this.f27617b.m30618A();
    }

    /* JADX INFO: renamed from: N */
    public List m30498N() {
        return this.f27618c;
    }

    /* JADX INFO: renamed from: O */
    public EnumC7544H m30499O() {
        return this.f27629n;
    }

    /* JADX INFO: renamed from: Q */
    public Boolean m30500Q() {
        return this.f27617b.m30623F();
    }

    /* JADX INFO: renamed from: V */
    public void m30501V(String str, Number number) {
        if (this.f27617b.m30627w().containsKey(str)) {
            return;
        }
        mo30521r(str, number);
    }

    /* JADX INFO: renamed from: W */
    public void m30502W(String str, Number number, InterfaceC6941F0 interfaceC6941F0) {
        if (this.f27617b.m30627w().containsKey(str)) {
            return;
        }
        mo30512i(str, number, interfaceC6941F0);
    }

    /* JADX INFO: renamed from: X */
    InterfaceC7435h0 m30503X(C7024V3 c7024v3, String str, String str2, AbstractC7523o2 abstractC7523o2, EnumC7521o0 enumC7521o0, C7029W3 c7029w3) {
        C6999Q3 c6999q3M30637a = mo30519p().m30637a(str, c7024v3, null);
        c6999q3M30637a.m30654r(str2);
        c6999q3M30637a.m30655s(enumC7521o0);
        c7029w3.m30803h(abstractC7523o2);
        return m30477E(c6999q3M30637a, c7029w3);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: a */
    public boolean mo30504a() {
        return this.f27617b.mo30504a();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: b */
    public C7360c4 mo30505b() {
        C7404d c7404dM30638b;
        if (!this.f27619d.mo30559j().isTraceSampling() || (c7404dM30638b = mo30519p().m30638b()) == null) {
            return null;
        }
        m30485Y(c7404dM30638b);
        return c7404dM30638b.m32059J();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: c */
    public void mo30506c(String str, Object obj) {
        if (this.f27617b.mo30504a()) {
            this.f27619d.mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
        } else {
            this.f27617b.mo30506c(str, obj);
        }
    }

    @Override // io.sentry.InterfaceC7477j0
    /* JADX INFO: renamed from: d */
    public void mo30507d(EnumC7034X3 enumC7034X3, boolean z10, C6950H c6950h) {
        if (mo30504a()) {
            return;
        }
        AbstractC7523o2 abstractC7523o2Now = this.f27619d.mo30559j().getDateProvider().now();
        ListIterator listIteratorM33365d = AbstractC7680c.m33365d((CopyOnWriteArrayList) this.f27618c);
        while (listIteratorM33365d.hasPrevious()) {
            C6994P3 c6994p3 = (C6994P3) listIteratorM33365d.previous();
            c6994p3.m30624G(null);
            c6994p3.mo30522s(enumC7034X3, abstractC7523o2Now);
        }
        m30492G(enumC7034X3, abstractC7523o2Now, z10, c6950h);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: e */
    public void mo30508e(EnumC7034X3 enumC7034X3) {
        mo30522s(enumC7034X3, null);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: f */
    public Boolean mo30509f() {
        return this.f27617b.mo30509f();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: g */
    public InterfaceC7435h0 mo30510g(String str, String str2, AbstractC7523o2 abstractC7523o2, EnumC7521o0 enumC7521o0) {
        return mo30515l(str, str2, abstractC7523o2, enumC7521o0, new C7029W3());
    }

    @Override // io.sentry.InterfaceC7435h0
    public String getDescription() {
        return this.f27617b.getDescription();
    }

    @Override // io.sentry.InterfaceC7477j0
    public String getName() {
        return this.f27620e;
    }

    @Override // io.sentry.InterfaceC7435h0
    public EnumC7034X3 getStatus() {
        return this.f27617b.getStatus();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: h */
    public void mo30511h() {
        mo30508e(getStatus());
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: i */
    public void mo30512i(String str, Number number, InterfaceC6941F0 interfaceC6941F0) {
        this.f27617b.mo30512i(str, number, interfaceC6941F0);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: j */
    public InterfaceC7411e0 mo30513j() {
        this.f27619d.m30830o(new InterfaceC6947G1() { // from class: io.sentry.G3
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                C6959I3.m30489x(this.f27597a, interfaceC7035Y);
            }
        });
        return C7021V0.m30748c();
    }

    @Override // io.sentry.InterfaceC7477j0
    /* JADX INFO: renamed from: k */
    public InterfaceC7435h0 mo30514k() {
        ListIterator listIteratorM33365d = AbstractC7680c.m33365d((CopyOnWriteArrayList) this.f27618c);
        while (listIteratorM33365d.hasPrevious()) {
            C6994P3 c6994p3 = (C6994P3) listIteratorM33365d.previous();
            if (!c6994p3.mo30504a()) {
                return c6994p3;
            }
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: l */
    public InterfaceC7435h0 mo30515l(String str, String str2, AbstractC7523o2 abstractC7523o2, EnumC7521o0 enumC7521o0, C7029W3 c7029w3) {
        return m30478F(str, str2, abstractC7523o2, enumC7521o0, c7029w3);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: m */
    public void mo30516m(String str) {
        if (this.f27617b.mo30504a()) {
            this.f27619d.mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
        } else {
            this.f27617b.mo30516m(str);
        }
    }

    @Override // io.sentry.InterfaceC7477j0
    /* JADX INFO: renamed from: n */
    public C7574x mo30517n() {
        return this.f27616a;
    }

    @Override // io.sentry.InterfaceC7477j0
    /* JADX INFO: renamed from: o */
    public void mo30518o() {
        Long lM32260l;
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27625j.m33360a();
        try {
            if (this.f27624i != null && (lM32260l = this.f27633r.m32260l()) != null) {
                m30476D();
                this.f27627l.set(true);
                this.f27622g = new a();
                try {
                    this.f27624i.schedule(this.f27622g, lM32260l.longValue());
                } catch (Throwable th) {
                    this.f27619d.mo30559j().getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to schedule finish timer", th);
                    m30482S();
                }
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th2) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: p */
    public C6999Q3 mo30519p() {
        return this.f27617b.mo30519p();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: q */
    public AbstractC7523o2 mo30520q() {
        return this.f27617b.mo30520q();
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: r */
    public void mo30521r(String str, Number number) {
        this.f27617b.mo30521r(str, number);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: s */
    public void mo30522s(EnumC7034X3 enumC7034X3, AbstractC7523o2 abstractC7523o2) {
        m30492G(enumC7034X3, abstractC7523o2, true, null);
    }

    @Override // io.sentry.InterfaceC7435h0
    /* JADX INFO: renamed from: t */
    public AbstractC7523o2 mo30523t() {
        return this.f27617b.mo30523t();
    }
}
