package p250U9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.InterfaceC7996e;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1936E;
import p190P9.AbstractC1948K;
import p190P9.AbstractC1965T;
import p190P9.AbstractC1986c0;
import p190P9.AbstractC2010l0;
import p190P9.C1978Z0;
import p190P9.C1980a0;
import p190P9.C2017p;
import p190P9.InterfaceC2013n;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: U9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2594i extends AbstractC1986c0 implements InterfaceC7996e, InterfaceC8486c {

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9169n = AtomicReferenceFieldUpdater.newUpdater(C2594i.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d */
    public final AbstractC1948K f9170d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8486c f9171e;

    /* JADX INFO: renamed from: f */
    public Object f9172f;

    /* JADX INFO: renamed from: i */
    public final Object f9173i;

    public C2594i(AbstractC1948K abstractC1948K, InterfaceC8486c interfaceC8486c) {
        super(-1);
        this.f9170d = abstractC1948K;
        this.f9171e = interfaceC8486c;
        this.f9172f = AbstractC2595j.f9174a;
        this.f9173i = AbstractC2578L.m10024g(getContext());
    }

    /* JADX INFO: renamed from: o */
    private final C2017p m10066o() {
        Object obj = f9169n.get(this);
        if (obj instanceof C2017p) {
            return (C2017p) obj;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC7996e
    public InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.f9171e;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    @Override // p497o8.InterfaceC8486c
    public CoroutineContext getContext() {
        return this.f9171e.getContext();
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: k */
    public Object mo7709k() {
        Object obj = this.f9172f;
        this.f9172f = AbstractC2595j.f9174a;
        return obj;
    }

    /* JADX INFO: renamed from: m */
    public final void m10068m() {
        while (f9169n.get(this) == AbstractC2595j.f9175b) {
        }
    }

    /* JADX INFO: renamed from: n */
    public final C2017p m10069n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9169n;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f9169n.set(this, AbstractC2595j.f9175b);
                return null;
            }
            if (obj instanceof C2017p) {
                if (AbstractC3507b.m14233a(f9169n, this, obj, AbstractC2595j.f9175b)) {
                    return (C2017p) obj;
                }
            } else if (obj != AbstractC2595j.f9175b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10070q() {
        return f9169n.get(this) != null;
    }

    @Override // p497o8.InterfaceC8486c
    public void resumeWith(Object obj) throws C1980a0 {
        Object objM7502b = AbstractC1936E.m7502b(obj);
        if (AbstractC2595j.m10077d(this.f9170d, getContext())) {
            this.f9172f = objM7502b;
            this.f6957c = 0;
            AbstractC2595j.m10076c(this.f9170d, getContext(), this);
            return;
        }
        AbstractC2010l0 abstractC2010l0M7692b = C1978Z0.f6950a.m7692b();
        if (abstractC2010l0M7692b.m7762K1()) {
            this.f9172f = objM7502b;
            this.f6957c = 0;
            abstractC2010l0M7692b.m7768v1(this);
            return;
        }
        abstractC2010l0M7692b.m7761I1(true);
        try {
            CoroutineContext context = getContext();
            Object objM10026i = AbstractC2578L.m10026i(context, this.f9173i);
            try {
                this.f9171e.resumeWith(obj);
                Unit unit = Unit.f30640a;
                AbstractC2578L.m10023f(context, objM10026i);
                while (abstractC2010l0M7692b.m7765N1()) {
                }
            } catch (Throwable th) {
                AbstractC2578L.m10023f(context, objM10026i);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                m7708j(th2);
            } finally {
                abstractC2010l0M7692b.m7767k1(true);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m10071s(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9169n;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C2571E c2571e = AbstractC2595j.f9175b;
            if (Intrinsics.m34617b(obj, c2571e)) {
                if (AbstractC3507b.m14233a(f9169n, this, c2571e, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (AbstractC3507b.m14233a(f9169n, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m10072t() {
        m10068m();
        C2017p c2017pM10066o = m10066o();
        if (c2017pM10066o != null) {
            c2017pM10066o.m7828t();
        }
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f9170d + ", " + AbstractC1965T.m7666c(this.f9171e) + ']';
    }

    /* JADX INFO: renamed from: u */
    public final Throwable m10073u(InterfaceC2013n interfaceC2013n) {
        C2571E c2571e;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9169n;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c2571e = AbstractC2595j.f9175b;
            if (obj != c2571e) {
                if (obj instanceof Throwable) {
                    if (AbstractC3507b.m14233a(f9169n, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!AbstractC3507b.m14233a(f9169n, this, c2571e, interfaceC2013n));
        return null;
    }

    @Override // p190P9.AbstractC1986c0
    /* JADX INFO: renamed from: c */
    public InterfaceC8486c mo7705c() {
        return this;
    }
}
