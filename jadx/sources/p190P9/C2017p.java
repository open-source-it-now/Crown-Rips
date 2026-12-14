package p190P9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p250U9.AbstractC2568B;
import p250U9.C2571E;
import p250U9.C2594i;
import p462l8.C8199d;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: P9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2017p extends AbstractC1986c0 implements InterfaceC2013n, InterfaceC7996e, InterfaceC1999g1 {

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f7010f = AtomicIntegerFieldUpdater.newUpdater(C2017p.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7011i = AtomicReferenceFieldUpdater.newUpdater(C2017p.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7012n = AtomicReferenceFieldUpdater.newUpdater(C2017p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    private final InterfaceC8486c f7013d;

    /* JADX INFO: renamed from: e */
    private final CoroutineContext f7014e;

    public C2017p(InterfaceC8486c interfaceC8486c, int i10) {
        super(i10);
        this.f7013d = interfaceC8486c;
        this.f7014e = interfaceC8486c.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C1988d.f6963a;
    }

    /* JADX INFO: renamed from: A */
    private final String m7798A() {
        Object objM7830z = m7830z();
        if (objM7830z instanceof InterfaceC1959P0) {
            return "Active";
        }
        return objM7830z instanceof C2023s ? "Cancelled" : "Completed";
    }

    /* JADX INFO: renamed from: F */
    private final InterfaceC2001h0 m7802F() {
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) getContext().get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 == null) {
            return null;
        }
        InterfaceC2001h0 interfaceC2001h0M7527l = AbstractC1939F0.m7527l(interfaceC1931B0, false, new C2025t(this), 1, null);
        AbstractC3507b.m14233a(f7012n, this, null, interfaceC2001h0M7527l);
        return interfaceC2001h0M7527l;
    }

    /* JADX INFO: renamed from: G */
    private final void m7803G(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7011i;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C1988d) {
                if (AbstractC3507b.m14233a(f7011i, this, obj2, obj)) {
                    return;
                }
            } else if ((obj2 instanceof InterfaceC2011m) || (obj2 instanceof AbstractC2568B)) {
                m7805J(obj, obj2);
            } else {
                if (obj2 instanceof C1932C) {
                    C1932C c1932c = (C1932C) obj2;
                    if (!c1932c.m7496c()) {
                        m7805J(obj, obj2);
                    }
                    if (obj2 instanceof C2023s) {
                        Throwable th = c1932c.f6892a;
                        if (obj instanceof InterfaceC2011m) {
                            m7826o((InterfaceC2011m) obj, th);
                            return;
                        } else {
                            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m7814q((AbstractC2568B) obj, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj2 instanceof C1930B) {
                    C1930B c1930b = (C1930B) obj2;
                    if (c1930b.f6885b != null) {
                        m7805J(obj, obj2);
                    }
                    if (obj instanceof AbstractC2568B) {
                        return;
                    }
                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC2011m interfaceC2011m = (InterfaceC2011m) obj;
                    if (c1930b.m7485c()) {
                        m7826o(interfaceC2011m, c1930b.f6888e);
                        return;
                    } else {
                        if (AbstractC3507b.m14233a(f7011i, this, obj2, C1930B.m7483b(c1930b, null, interfaceC2011m, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (obj instanceof AbstractC2568B) {
                        return;
                    }
                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (AbstractC3507b.m14233a(f7011i, this, obj2, new C1930B(obj2, (InterfaceC2011m) obj, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private final boolean m7804I() {
        if (!AbstractC1989d0.m7716c(this.f6957c)) {
            return false;
        }
        InterfaceC8486c interfaceC8486c = this.f7013d;
        Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C2594i) interfaceC8486c).m10070q();
    }

    /* JADX INFO: renamed from: J */
    private final void m7805J(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final Unit m7806P(Function1 function1, Throwable th, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m7807R(C2017p c2017p, Object obj, int i10, InterfaceC9350n interfaceC9350n, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i11 & 4) != 0) {
            interfaceC9350n = null;
        }
        c2017p.m7825Q(obj, i10, interfaceC9350n);
    }

    /* JADX INFO: renamed from: S */
    private final Object m7808S(InterfaceC1959P0 interfaceC1959P0, Object obj, int i10, InterfaceC9350n interfaceC9350n, Object obj2) {
        if (obj instanceof C1932C) {
            return obj;
        }
        if ((AbstractC1989d0.m7715b(i10) || obj2 != null) && !(interfaceC9350n == null && !(interfaceC1959P0 instanceof InterfaceC2011m) && obj2 == null)) {
            return new C1930B(obj, interfaceC1959P0 instanceof InterfaceC2011m ? (InterfaceC2011m) interfaceC1959P0 : null, interfaceC9350n, obj2, null, 16, null);
        }
        return obj;
    }

    /* JADX INFO: renamed from: T */
    private final boolean m7809T() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7010f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f7010f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    /* JADX INFO: renamed from: U */
    private final C2571E m7810U(Object obj, Object obj2, InterfaceC9350n interfaceC9350n) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7011i;
        while (true) {
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC1959P0)) {
                Object obj4 = obj2;
                if ((obj3 instanceof C1930B) && obj4 != null && ((C1930B) obj3).f6887d == obj4) {
                    return AbstractC2019q.f7017a;
                }
                return null;
            }
            C2017p c2017p = this;
            Object obj5 = obj;
            Object obj6 = obj2;
            InterfaceC9350n interfaceC9350n2 = interfaceC9350n;
            if (AbstractC3507b.m14233a(f7011i, c2017p, obj3, c2017p.m7808S((InterfaceC1959P0) obj3, obj5, this.f6957c, interfaceC9350n2, obj6))) {
                c2017p.m7816u();
                return AbstractC2019q.f7017a;
            }
            this = c2017p;
            obj = obj5;
            interfaceC9350n = interfaceC9350n2;
            obj2 = obj6;
        }
    }

    /* JADX INFO: renamed from: V */
    private final boolean m7811V() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7010f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f7010f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    /* JADX INFO: renamed from: n */
    private final Void m7813n(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    /* JADX INFO: renamed from: q */
    private final void m7814q(AbstractC2568B abstractC2568B, Throwable th) {
        int i10 = f7010f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC2568B.mo8523s(i10, th, getContext());
        } catch (Throwable th2) {
            AbstractC1952M.m7650a(getContext(), new C1934D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: s */
    private final boolean m7815s(Throwable th) {
        if (!m7804I()) {
            return false;
        }
        InterfaceC8486c interfaceC8486c = this.f7013d;
        Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C2594i) interfaceC8486c).m10071s(th);
    }

    /* JADX INFO: renamed from: u */
    private final void m7816u() {
        if (m7804I()) {
            return;
        }
        m7828t();
    }

    /* JADX INFO: renamed from: v */
    private final void m7817v(int i10) {
        if (m7809T()) {
            return;
        }
        AbstractC1989d0.m7714a(this, i10);
    }

    /* JADX INFO: renamed from: x */
    private final InterfaceC2001h0 m7818x() {
        return (InterfaceC2001h0) f7012n.get(this);
    }

    /* JADX INFO: renamed from: E */
    public void m7819E() {
        InterfaceC2001h0 interfaceC2001h0M7802F = m7802F();
        if (interfaceC2001h0M7802F != null && isCompleted()) {
            interfaceC2001h0M7802F.mo7529a();
            f7012n.set(this, C1957O0.f6934a);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m7820H(InterfaceC2011m interfaceC2011m) {
        m7803G(interfaceC2011m);
    }

    /* JADX INFO: renamed from: K */
    protected String mo7598K() {
        return "CancellableContinuation";
    }

    /* JADX INFO: renamed from: L */
    public final void m7821L(Throwable th) {
        if (m7815s(th)) {
            return;
        }
        cancel(th);
        m7816u();
    }

    /* JADX INFO: renamed from: M */
    public final void m7822M() {
        Throwable thM10073u;
        InterfaceC8486c interfaceC8486c = this.f7013d;
        C2594i c2594i = interfaceC8486c instanceof C2594i ? (C2594i) interfaceC8486c : null;
        if (c2594i == null || (thM10073u = c2594i.m10073u(this)) == null) {
            return;
        }
        m7828t();
        cancel(thM10073u);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m7823N() {
        Object obj = f7011i.get(this);
        if ((obj instanceof C1930B) && ((C1930B) obj).f6887d != null) {
            m7828t();
            return false;
        }
        f7010f.set(this, 536870911);
        f7011i.set(this, C1988d.f6963a);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public void m7824O(Object obj, final Function1 function1) {
        m7825Q(obj, this.f6957c, function1 != null ? new InterfaceC9350n() { // from class: P9.o
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj2, Object obj3, Object obj4) {
                return C2017p.m7806P(function1, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        } : null);
    }

    /* JADX INFO: renamed from: Q */
    public final void m7825Q(Object obj, int i10, InterfaceC9350n interfaceC9350n) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7011i;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC1959P0)) {
                C2017p c2017p = this;
                Object obj3 = obj;
                InterfaceC9350n interfaceC9350n2 = interfaceC9350n;
                if (obj2 instanceof C2023s) {
                    C2023s c2023s = (C2023s) obj2;
                    if (c2023s.m7839e()) {
                        if (interfaceC9350n2 != null) {
                            c2017p.m7827p(interfaceC9350n2, c2023s.f6892a, obj3);
                            return;
                        }
                        return;
                    }
                }
                c2017p.m7813n(obj3);
                throw new C8199d();
            }
            C2017p c2017p2 = this;
            Object obj4 = obj;
            int i11 = i10;
            InterfaceC9350n interfaceC9350n3 = interfaceC9350n;
            if (AbstractC3507b.m14233a(f7011i, c2017p2, obj2, c2017p2.m7808S((InterfaceC1959P0) obj2, obj4, i11, interfaceC9350n3, null))) {
                c2017p2.m7816u();
                c2017p2.m7817v(i11);
                return;
            } else {
                this = c2017p2;
                obj = obj4;
                i10 = i11;
                interfaceC9350n = interfaceC9350n3;
            }
        }
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: a */
    public void mo7704a(Object obj, Throwable th) {
        Throwable th2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7011i;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC1959P0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C1932C) {
                return;
            }
            if (obj2 instanceof C1930B) {
                C1930B c1930b = (C1930B) obj2;
                if (c1930b.m7485c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th3 = th;
                th2 = th3;
                if (AbstractC3507b.m14233a(f7011i, this, obj2, C1930B.m7483b(c1930b, null, null, null, null, th3, 15, null))) {
                    c1930b.m7486d(this, th2);
                    return;
                }
            } else {
                th2 = th;
                if (AbstractC3507b.m14233a(f7011i, this, obj2, new C1930B(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            }
            th = th2;
        }
    }

    @Override // p190P9.InterfaceC1999g1
    /* JADX INFO: renamed from: b */
    public void mo7742b(AbstractC2568B abstractC2568B, int i10) {
        int i11;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7010f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        m7803G(abstractC2568B);
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: c */
    public final InterfaceC8486c mo7705c() {
        return this.f7013d;
    }

    @Override // p190P9.InterfaceC2013n
    public boolean cancel(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7011i;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC1959P0)) {
                return false;
            }
        } while (!AbstractC3507b.m14233a(f7011i, this, obj, new C2023s(this, th, (obj instanceof InterfaceC2011m) || (obj instanceof AbstractC2568B))));
        InterfaceC1959P0 interfaceC1959P0 = (InterfaceC1959P0) obj;
        if (interfaceC1959P0 instanceof InterfaceC2011m) {
            m7826o((InterfaceC2011m) obj, th);
        } else if (interfaceC1959P0 instanceof AbstractC2568B) {
            m7814q((AbstractC2568B) obj, th);
        }
        m7816u();
        m7817v(this.f6957c);
        return true;
    }

    @Override // p190P9.InterfaceC2013n
    /* JADX INFO: renamed from: d */
    public void mo7790d(Object obj, InterfaceC9350n interfaceC9350n) {
        m7825Q(obj, this.f6957c, interfaceC9350n);
    }

    @Override // p190P9.InterfaceC2013n
    /* JADX INFO: renamed from: e */
    public void mo7791e(AbstractC1948K abstractC1948K, Object obj) {
        InterfaceC8486c interfaceC8486c = this.f7013d;
        C2594i c2594i = interfaceC8486c instanceof C2594i ? (C2594i) interfaceC8486c : null;
        m7807R(this, obj, (c2594i != null ? c2594i.f9170d : null) == abstractC1948K ? 4 : this.f6957c, null, 4, null);
    }

    @Override // p190P9.InterfaceC2013n
    /* JADX INFO: renamed from: f */
    public void mo7792f(Function1 function1) {
        AbstractC2021r.m7837c(this, new InterfaceC2011m.a(function1));
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: g */
    public Throwable mo7706g(Object obj) {
        Throwable thMo7706g = super.mo7706g(obj);
        if (thMo7706g != null) {
            return thMo7706g;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC7996e
    public InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.f7013d;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        return this.f7014e;
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: h */
    public Object mo7707h(Object obj) {
        return obj instanceof C1930B ? ((C1930B) obj).f6884a : obj;
    }

    @Override // p190P9.InterfaceC2013n
    /* JADX INFO: renamed from: i */
    public Object mo7793i(Throwable th) {
        return m7810U(new C1932C(th, false, 2, null), null, null);
    }

    @Override // p190P9.InterfaceC2013n
    public boolean isActive() {
        return m7830z() instanceof InterfaceC1959P0;
    }

    @Override // p190P9.InterfaceC2013n
    public boolean isCancelled() {
        return m7830z() instanceof C2023s;
    }

    @Override // p190P9.InterfaceC2013n
    public boolean isCompleted() {
        return !(m7830z() instanceof InterfaceC1959P0);
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: k */
    public Object mo7709k() {
        return m7830z();
    }

    @Override // p190P9.InterfaceC2013n
    /* JADX INFO: renamed from: l */
    public Object mo7794l(Object obj, Object obj2, InterfaceC9350n interfaceC9350n) {
        return m7810U(obj, obj2, interfaceC9350n);
    }

    /* JADX INFO: renamed from: o */
    public final void m7826o(InterfaceC2011m interfaceC2011m, Throwable th) {
        try {
            interfaceC2011m.mo7728a(th);
        } catch (Throwable th2) {
            AbstractC1952M.m7650a(getContext(), new C1934D("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m7827p(InterfaceC9350n interfaceC9350n, Throwable th, Object obj) {
        try {
            interfaceC9350n.mo741k(th, obj, getContext());
        } catch (Throwable th2) {
            AbstractC1952M.m7650a(getContext(), new C1934D("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // p190P9.InterfaceC2013n
    /* JADX INFO: renamed from: r */
    public void mo7795r(Object obj) {
        m7817v(this.f6957c);
    }

    @Override // p497o8.InterfaceC8486c
    public void resumeWith(Object obj) {
        m7807R(this, AbstractC1936E.m7503c(obj, this), this.f6957c, null, 4, null);
    }

    /* JADX INFO: renamed from: t */
    public final void m7828t() {
        InterfaceC2001h0 interfaceC2001h0M7818x = m7818x();
        if (interfaceC2001h0M7818x == null) {
            return;
        }
        interfaceC2001h0M7818x.mo7529a();
        f7012n.set(this, C1957O0.f6934a);
    }

    public String toString() {
        return mo7598K() + '(' + AbstractC1965T.m7666c(this.f7013d) + "){" + m7798A() + "}@" + AbstractC1965T.m7665b(this);
    }

    /* JADX INFO: renamed from: w */
    public Throwable mo7599w(InterfaceC1931B0 interfaceC1931B0) {
        return interfaceC1931B0.getCancellationException();
    }

    /* JADX INFO: renamed from: y */
    public final Object m7829y() {
        InterfaceC1931B0 interfaceC1931B0;
        boolean zM7804I = m7804I();
        if (m7811V()) {
            if (m7818x() == null) {
                m7802F();
            }
            if (zM7804I) {
                m7822M();
            }
            return AbstractC8638b.m37196e();
        }
        if (zM7804I) {
            m7822M();
        }
        Object objM7830z = m7830z();
        if (objM7830z instanceof C1932C) {
            throw ((C1932C) objM7830z).f6892a;
        }
        if (!AbstractC1989d0.m7715b(this.f6957c) || (interfaceC1931B0 = (InterfaceC1931B0) getContext().get(InterfaceC1931B0.f6889j)) == null || interfaceC1931B0.isActive()) {
            return mo7707h(objM7830z);
        }
        CancellationException cancellationException = interfaceC1931B0.getCancellationException();
        mo7704a(objM7830z, cancellationException);
        throw cancellationException;
    }

    /* JADX INFO: renamed from: z */
    public final Object m7830z() {
        return f7011i.get(this);
    }
}
