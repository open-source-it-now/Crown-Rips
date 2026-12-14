package p298Y9;

import androidx.concurrent.futures.AbstractC3507b;
import com.google.android.gms.internal.measurement.AbstractC5128a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2021r;
import p190P9.C2017p;
import p190P9.InterfaceC1999g1;
import p190P9.InterfaceC2013n;
import p250U9.AbstractC2568B;
import p250U9.AbstractC2569C;
import p250U9.AbstractC2587b;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: Y9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3066j {

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f10949c = AtomicReferenceFieldUpdater.newUpdater(C3066j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicLongFieldUpdater f10950d = AtomicLongFieldUpdater.newUpdater(C3066j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f10951e = AtomicReferenceFieldUpdater.newUpdater(C3066j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicLongFieldUpdater f10952f = AtomicLongFieldUpdater.newUpdater(C3066j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f10953g = AtomicIntegerFieldUpdater.newUpdater(C3066j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    private final int f10954a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC9350n f10955b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: renamed from: Y9.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f10956a = new a();

        a() {
            super(2, AbstractC3068l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: b */
        public final C3069m m11876b(long j10, C3069m c3069m) {
            return AbstractC3068l.m11887j(j10, c3069m);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m11876b(((Number) obj).longValue(), (C3069m) obj2);
        }
    }

    /* JADX INFO: renamed from: Y9.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final b f10957a = new b();

        b() {
            super(2, AbstractC3068l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        /* JADX INFO: renamed from: b */
        public final C3069m m11877b(long j10, C3069m c3069m) {
            return AbstractC3068l.m11887j(j10, c3069m);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m11877b(((Number) obj).longValue(), (C3069m) obj2);
        }
    }

    public C3066j(int i10, int i11) {
        this.f10954a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        C3069m c3069m = new C3069m(0L, null, 2);
        this.head$volatile = c3069m;
        this.tail$volatile = c3069m;
        this._availablePermits$volatile = i10 - i11;
        this.f10955b = new InterfaceC9350n() { // from class: Y9.i
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj, Object obj2, Object obj3) {
                return C3066j.m11869r(this.f10948a, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: h */
    private final Object m11860h(InterfaceC8486c interfaceC8486c) {
        C2017p c2017pM7836b = AbstractC2021r.m7836b(AbstractC8638b.m37194c(interfaceC8486c));
        try {
            if (!m11861i(c2017pM7836b)) {
                m11873g(c2017pM7836b);
            }
            Object objM7829y = c2017pM7836b.m7829y();
            if (objM7829y == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(interfaceC8486c);
            }
            return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
        } catch (Throwable th) {
            c2017pM7836b.m7822M();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final boolean m11861i(InterfaceC1999g1 interfaceC1999g1) {
        Object objM10047c;
        C3069m c3069m = (C3069m) f10951e.get(this);
        long andIncrement = f10952f.getAndIncrement(this);
        a aVar = a.f10956a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10951e;
        long j10 = andIncrement / ((long) AbstractC3068l.f10963f);
        loop0: while (true) {
            objM10047c = AbstractC2587b.m10047c(c3069m, j10, aVar);
            if (!AbstractC2569C.m10000c(objM10047c)) {
                AbstractC2568B abstractC2568BM9999b = AbstractC2569C.m9999b(objM10047c);
                while (true) {
                    AbstractC2568B abstractC2568B = (AbstractC2568B) atomicReferenceFieldUpdater.get(this);
                    if (abstractC2568B.f9142c >= abstractC2568BM9999b.f9142c) {
                        break loop0;
                    }
                    if (!abstractC2568BM9999b.m9997u()) {
                        break;
                    }
                    if (AbstractC3507b.m14233a(atomicReferenceFieldUpdater, this, abstractC2568B, abstractC2568BM9999b)) {
                        if (!abstractC2568B.m9995p()) {
                            break loop0;
                        }
                        abstractC2568B.m10059n();
                        break loop0;
                    }
                    if (abstractC2568BM9999b.m9995p()) {
                        abstractC2568BM9999b.m10059n();
                    }
                }
            } else {
                break;
            }
        }
        C3069m c3069m2 = (C3069m) AbstractC2569C.m9999b(objM10047c);
        int i10 = (int) (andIncrement % ((long) AbstractC3068l.f10963f));
        if (AbstractC5128a.m22358a(c3069m2.m11888v(), i10, null, interfaceC1999g1)) {
            interfaceC1999g1.mo7742b(c3069m2, i10);
            return true;
        }
        if (!AbstractC5128a.m22358a(c3069m2.m11888v(), i10, AbstractC3068l.f10959b, AbstractC3068l.f10960c)) {
            return false;
        }
        if (interfaceC1999g1 instanceof InterfaceC2013n) {
            Intrinsics.m34620e(interfaceC1999g1, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC2013n) interfaceC1999g1).mo7790d(Unit.f30640a, this.f10955b);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + interfaceC1999g1).toString());
    }

    /* JADX INFO: renamed from: j */
    private final void m11862j() {
        int i10;
        do {
            i10 = f10953g.get(this);
            if (i10 <= this.f10954a) {
                return;
            }
        } while (!f10953g.compareAndSet(this, i10, this.f10954a));
    }

    /* JADX INFO: renamed from: k */
    private final int m11863k() {
        int andDecrement;
        do {
            andDecrement = f10953g.getAndDecrement(this);
        } while (andDecrement > this.f10954a);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m11869r(C3066j c3066j, Throwable th, Unit unit, CoroutineContext coroutineContext) {
        c3066j.release();
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: t */
    private final boolean m11870t(Object obj) {
        if (!(obj instanceof InterfaceC2013n)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC2013n interfaceC2013n = (InterfaceC2013n) obj;
        Object objMo7794l = interfaceC2013n.mo7794l(Unit.f30640a, null, this.f10955b);
        if (objMo7794l == null) {
            return false;
        }
        interfaceC2013n.mo7795r(objMo7794l);
        return true;
    }

    /* JADX INFO: renamed from: u */
    private final boolean m11871u() {
        Object objM10047c;
        C3069m c3069m = (C3069m) f10949c.get(this);
        long andIncrement = f10950d.getAndIncrement(this);
        long j10 = andIncrement / ((long) AbstractC3068l.f10963f);
        b bVar = b.f10957a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10949c;
        loop0: while (true) {
            objM10047c = AbstractC2587b.m10047c(c3069m, j10, bVar);
            if (AbstractC2569C.m10000c(objM10047c)) {
                break;
            }
            AbstractC2568B abstractC2568BM9999b = AbstractC2569C.m9999b(objM10047c);
            while (true) {
                AbstractC2568B abstractC2568B = (AbstractC2568B) atomicReferenceFieldUpdater.get(this);
                if (abstractC2568B.f9142c >= abstractC2568BM9999b.f9142c) {
                    break loop0;
                }
                if (!abstractC2568BM9999b.m9997u()) {
                    break;
                }
                if (AbstractC3507b.m14233a(atomicReferenceFieldUpdater, this, abstractC2568B, abstractC2568BM9999b)) {
                    if (!abstractC2568B.m9995p()) {
                        break loop0;
                    }
                    abstractC2568B.m10059n();
                    break loop0;
                }
                if (abstractC2568BM9999b.m9995p()) {
                    abstractC2568BM9999b.m10059n();
                }
            }
        }
        C3069m c3069m2 = (C3069m) AbstractC2569C.m9999b(objM10047c);
        c3069m2.m10054c();
        if (c3069m2.f9142c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) AbstractC3068l.f10963f));
        Object andSet = c3069m2.m11888v().getAndSet(i10, AbstractC3068l.f10959b);
        if (andSet != null) {
            if (andSet == AbstractC3068l.f10962e) {
                return false;
            }
            return m11870t(andSet);
        }
        int i11 = AbstractC3068l.f10958a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (c3069m2.m11888v().get(i10) == AbstractC3068l.f10960c) {
                return true;
            }
        }
        return !AbstractC5128a.m22358a(c3069m2.m11888v(), i10, AbstractC3068l.f10959b, AbstractC3068l.f10961d);
    }

    /* JADX INFO: renamed from: d */
    public final Object m11872d(InterfaceC8486c interfaceC8486c) {
        if (m11863k() > 0) {
            return Unit.f30640a;
        }
        Object objM11860h = m11860h(interfaceC8486c);
        return objM11860h == AbstractC8638b.m37196e() ? objM11860h : Unit.f30640a;
    }

    /* JADX INFO: renamed from: g */
    protected final void m11873g(InterfaceC2013n interfaceC2013n) {
        while (m11863k() <= 0) {
            Intrinsics.m34620e(interfaceC2013n, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m11861i((InterfaceC1999g1) interfaceC2013n)) {
                return;
            }
        }
        interfaceC2013n.mo7790d(Unit.f30640a, this.f10955b);
    }

    /* JADX INFO: renamed from: l */
    public final int m11874l() {
        return Math.max(f10953g.get(this), 0);
    }

    public final void release() {
        do {
            int andIncrement = f10953g.getAndIncrement(this);
            if (andIncrement >= this.f10954a) {
                m11862j();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f10954a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m11871u());
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11875s() {
        while (true) {
            int i10 = f10953g.get(this);
            if (i10 > this.f10954a) {
                m11862j();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f10953g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
