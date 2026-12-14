package p214R9;

import android.support.v4.media.session.AbstractC3267b;
import androidx.concurrent.futures.AbstractC3507b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8067g;
import kotlin.text.StringsKt;
import p190P9.AbstractC2021r;
import p190P9.C2017p;
import p190P9.InterfaceC1999g1;
import p190P9.InterfaceC2013n;
import p250U9.AbstractC2568B;
import p250U9.AbstractC2569C;
import p250U9.AbstractC2570D;
import p250U9.AbstractC2587b;
import p250U9.AbstractC2588c;
import p250U9.AbstractC2596k;
import p250U9.AbstractC2609x;
import p250U9.C2585T;
import p286X9.InterfaceC2883e;
import p462l8.AbstractC8196a;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: R9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2207e implements InterfaceC2209g {

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicLongFieldUpdater f7408d = AtomicLongFieldUpdater.newUpdater(C2207e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicLongFieldUpdater f7409e = AtomicLongFieldUpdater.newUpdater(C2207e.class, "receivers$volatile");

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicLongFieldUpdater f7410f = AtomicLongFieldUpdater.newUpdater(C2207e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicLongFieldUpdater f7411i = AtomicLongFieldUpdater.newUpdater(C2207e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7412n = AtomicReferenceFieldUpdater.newUpdater(C2207e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: o */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7413o = AtomicReferenceFieldUpdater.newUpdater(C2207e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: p */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7414p = AtomicReferenceFieldUpdater.newUpdater(C2207e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: q */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7415q = AtomicReferenceFieldUpdater.newUpdater(C2207e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7416r = AtomicReferenceFieldUpdater.newUpdater(C2207e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a */
    private final int f7417a;

    /* JADX INFO: renamed from: b */
    public final Function1 f7418b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c */
    private final InterfaceC9350n f7419c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: R9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a implements InterfaceC2211i, InterfaceC1999g1 {

        /* JADX INFO: renamed from: a */
        private Object f7420a = AbstractC2208f.f7438p;

        /* JADX INFO: renamed from: b */
        private C2017p f7421b;

        public a() {
        }

        /* JADX INFO: renamed from: f */
        private final Object m8464f(C2214l c2214l, int i10, long j10, InterfaceC8486c interfaceC8486c) {
            Boolean boolM34579a;
            Function1 function1;
            C2214l c2214l2;
            C2207e c2207e = C2207e.this;
            C2017p c2017pM7836b = AbstractC2021r.m7836b(AbstractC8638b.m37194c(interfaceC8486c));
            try {
                this.f7421b = c2017pM7836b;
                Object objM8390U0 = c2207e.m8390U0(c2214l, i10, j10, this);
                if (objM8390U0 == AbstractC2208f.f7435m) {
                    c2207e.m8362E0(this, c2214l, i10);
                } else {
                    InterfaceC9350n interfaceC9350nM8356A = null;
                    if (objM8390U0 == AbstractC2208f.f7437o) {
                        if (j10 < c2207e.m8453c0()) {
                            c2214l.m10054c();
                        }
                        C2214l c2214l3 = (C2214l) C2207e.m8393W().get(c2207e);
                        while (true) {
                            if (c2207e.m8456k0()) {
                                m8466h();
                            } else {
                                long andIncrement = C2207e.m8395X().getAndIncrement(c2207e);
                                int i11 = AbstractC2208f.f7424b;
                                long j11 = andIncrement / ((long) i11);
                                int i12 = (int) (andIncrement % ((long) i11));
                                if (c2214l3.f9142c != j11) {
                                    C2214l c2214lM8377N = c2207e.m8377N(j11, c2214l3);
                                    if (c2214lM8377N != null) {
                                        c2214l2 = c2214lM8377N;
                                    }
                                } else {
                                    c2214l2 = c2214l3;
                                }
                                objM8390U0 = c2207e.m8390U0(c2214l2, i12, andIncrement, this);
                                C2214l c2214l4 = c2214l2;
                                if (objM8390U0 == AbstractC2208f.f7435m) {
                                    c2207e.m8362E0(this, c2214l4, i12);
                                } else if (objM8390U0 == AbstractC2208f.f7437o) {
                                    if (andIncrement < c2207e.m8453c0()) {
                                        c2214l4.m10054c();
                                    }
                                    c2214l3 = c2214l4;
                                } else {
                                    if (objM8390U0 == AbstractC2208f.f7436n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    c2214l4.m10054c();
                                    this.f7420a = objM8390U0;
                                    this.f7421b = null;
                                    boolM34579a = AbstractC7993b.m34579a(true);
                                    function1 = c2207e.f7418b;
                                    if (function1 != null) {
                                        interfaceC9350nM8356A = c2207e.m8356A(function1, objM8390U0);
                                    }
                                    c2017pM7836b.mo7790d(boolM34579a, interfaceC9350nM8356A);
                                }
                            }
                        }
                    } else {
                        c2214l.m10054c();
                        this.f7420a = objM8390U0;
                        this.f7421b = null;
                        boolM34579a = AbstractC7993b.m34579a(true);
                        function1 = c2207e.f7418b;
                        if (function1 != null) {
                            interfaceC9350nM8356A = c2207e.m8356A(function1, objM8390U0);
                        }
                        c2017pM7836b.mo7790d(boolM34579a, interfaceC9350nM8356A);
                    }
                }
                Object objM7829y = c2017pM7836b.m7829y();
                if (objM7829y == AbstractC8638b.m37196e()) {
                    AbstractC7999h.m34593c(interfaceC8486c);
                }
                return objM7829y;
            } catch (Throwable th) {
                c2017pM7836b.m7822M();
                throw th;
            }
        }

        /* JADX INFO: renamed from: g */
        private final boolean m8465g() throws Throwable {
            this.f7420a = AbstractC2208f.m8499z();
            Throwable thM8446S = C2207e.this.m8446S();
            if (thM8446S == null) {
                return false;
            }
            throw AbstractC2570D.m10001a(thM8446S);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m8466h() {
            C2017p c2017p = this.f7421b;
            Intrinsics.m34619d(c2017p);
            this.f7421b = null;
            this.f7420a = AbstractC2208f.m8499z();
            Throwable thM8446S = C2207e.this.m8446S();
            if (thM8446S == null) {
                C8208m.a aVar = C8208m.f31136b;
                c2017p.resumeWith(C8208m.m35233b(Boolean.FALSE));
            } else {
                C8208m.a aVar2 = C8208m.f31136b;
                c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(thM8446S)));
            }
        }

        @Override // p214R9.InterfaceC2211i
        /* JADX INFO: renamed from: a */
        public Object mo8467a(InterfaceC8486c interfaceC8486c) throws Throwable {
            C2214l c2214lM8377N;
            boolean zM8465g = true;
            if (this.f7420a == AbstractC2208f.f7438p || this.f7420a == AbstractC2208f.m8499z()) {
                C2207e c2207e = C2207e.this;
                C2214l c2214l = (C2214l) C2207e.m8393W().get(c2207e);
                while (!c2207e.m8456k0()) {
                    long andIncrement = C2207e.m8395X().getAndIncrement(c2207e);
                    int i10 = AbstractC2208f.f7424b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (c2214l.f9142c != j10) {
                        c2214lM8377N = c2207e.m8377N(j10, c2214l);
                        if (c2214lM8377N == null) {
                            continue;
                        }
                    } else {
                        c2214lM8377N = c2214l;
                    }
                    Object objM8390U0 = c2207e.m8390U0(c2214lM8377N, i11, andIncrement, null);
                    if (objM8390U0 == AbstractC2208f.f7435m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM8390U0 == AbstractC2208f.f7437o) {
                        if (andIncrement < c2207e.m8453c0()) {
                            c2214lM8377N.m10054c();
                        }
                        c2214l = c2214lM8377N;
                    } else {
                        if (objM8390U0 == AbstractC2208f.f7436n) {
                            return m8464f(c2214lM8377N, i11, andIncrement, interfaceC8486c);
                        }
                        c2214lM8377N.m10054c();
                        this.f7420a = objM8390U0;
                    }
                }
                zM8465g = m8465g();
            }
            return AbstractC7993b.m34579a(zM8465g);
        }

        @Override // p190P9.InterfaceC1999g1
        /* JADX INFO: renamed from: b */
        public void mo7742b(AbstractC2568B abstractC2568B, int i10) {
            C2017p c2017p = this.f7421b;
            if (c2017p != null) {
                c2017p.mo7742b(abstractC2568B, i10);
            }
        }

        /* JADX INFO: renamed from: i */
        public final boolean m8468i(Object obj) {
            C2017p c2017p = this.f7421b;
            Intrinsics.m34619d(c2017p);
            this.f7421b = null;
            this.f7420a = obj;
            Boolean bool = Boolean.TRUE;
            C2207e c2207e = C2207e.this;
            Function1 function1 = c2207e.f7418b;
            return AbstractC2208f.m8472B(c2017p, bool, function1 != null ? c2207e.m8356A(function1, obj) : null);
        }

        /* JADX INFO: renamed from: j */
        public final void m8469j() {
            C2017p c2017p = this.f7421b;
            Intrinsics.m34619d(c2017p);
            this.f7421b = null;
            this.f7420a = AbstractC2208f.m8499z();
            Throwable thM8446S = C2207e.this.m8446S();
            if (thM8446S == null) {
                C8208m.a aVar = C8208m.f31136b;
                c2017p.resumeWith(C8208m.m35233b(Boolean.FALSE));
            } else {
                C8208m.a aVar2 = C8208m.f31136b;
                c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(thM8446S)));
            }
        }

        @Override // p214R9.InterfaceC2211i
        public Object next() throws Throwable {
            Object obj = this.f7420a;
            if (obj == AbstractC2208f.f7438p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f7420a = AbstractC2208f.f7438p;
            if (obj != AbstractC2208f.m8499z()) {
                return obj;
            }
            throw AbstractC2570D.m10001a(C2207e.this.m8391V());
        }
    }

    /* JADX INFO: renamed from: R9.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements InterfaceC9350n {
        b(Object obj) {
            super(3, obj, C2207e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m8470b(Throwable th, Object obj, CoroutineContext coroutineContext) {
            ((C2207e) this.receiver).m8432v0(th, obj, coroutineContext);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            m8470b((Throwable) obj, obj2, (CoroutineContext) obj3);
            return Unit.f30640a;
        }
    }

    public C2207e(int i10, Function1 function1) {
        this.f7417a = i10;
        this.f7418b = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = AbstractC2208f.m8471A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = m8383Q();
        C2214l c2214l = new C2214l(0L, null, this, 3);
        this.sendSegment$volatile = c2214l;
        this.receiveSegment$volatile = c2214l;
        if (m8420p0()) {
            c2214l = AbstractC2208f.f7423a;
            Intrinsics.m34620e(c2214l, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c2214l;
        this.f7419c = function1 != null ? new InterfaceC9350n() { // from class: R9.b
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj, Object obj2, Object obj3) {
                C2207e c2207e = this.f7403a;
                AbstractC3267b.m12643a(obj);
                return C2207e.m8359C0(c2207e, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = AbstractC2208f.f7441s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final InterfaceC9350n m8356A(final Function1 function1, final Object obj) {
        return new InterfaceC9350n() { // from class: R9.c
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj2, Object obj3, Object obj4) {
                return C2207e.m8357B(function1, obj, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final Unit m8357B(Function1 function1, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        AbstractC2609x.m10136a(function1, obj, coroutineContext);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: C */
    private final boolean m8358C(long j10) {
        return j10 < m8383Q() || j10 < m8447Y() + ((long) this.f7417a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final InterfaceC9350n m8359C0(final C2207e c2207e, final InterfaceC2883e interfaceC2883e, Object obj, final Object obj2) {
        return new InterfaceC9350n(obj2, c2207e, interfaceC2883e) { // from class: R9.d

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object f7406a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C2207e f7407b;

            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj3, Object obj4, Object obj5) {
                return C2207e.m8360D0(this.f7406a, this.f7407b, null, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final Unit m8360D0(Object obj, C2207e c2207e, InterfaceC2883e interfaceC2883e, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        if (obj != AbstractC2208f.m8499z()) {
            AbstractC2609x.m10136a(c2207e.f7418b, obj, interfaceC2883e.getContext());
        }
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: E */
    private final void m8361E(C2214l c2214l, long j10) {
        Object objM10079b = AbstractC2596k.m10079b(null, 1, null);
        loop0: while (c2214l != null) {
            for (int i10 = AbstractC2208f.f7424b - 1; -1 < i10; i10--) {
                if ((c2214l.f9142c * ((long) AbstractC2208f.f7424b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objM8517B = c2214l.m8517B(i10);
                    if (objM8517B != null && objM8517B != AbstractC2208f.f7427e) {
                        if (!(objM8517B instanceof C2225w)) {
                            if (!(objM8517B instanceof InterfaceC1999g1)) {
                                break;
                            }
                            if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                                objM10079b = AbstractC2596k.m10080c(objM10079b, objM8517B);
                                c2214l.m8518C(i10, true);
                                break;
                            }
                        } else {
                            if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                                objM10079b = AbstractC2596k.m10080c(objM10079b, ((C2225w) objM8517B).f7454a);
                                c2214l.m8518C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                            c2214l.m9996t();
                            break;
                        }
                    }
                }
            }
            c2214l = (C2214l) c2214l.m10056h();
        }
        if (objM10079b != null) {
            if (!(objM10079b instanceof ArrayList)) {
                m8371J0((InterfaceC1999g1) objM10079b);
                return;
            }
            Intrinsics.m34620e(objM10079b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM10079b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m8371J0((InterfaceC1999g1) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public final void m8362E0(InterfaceC1999g1 interfaceC1999g1, C2214l c2214l, int i10) {
        m8441B0();
        interfaceC1999g1.mo7742b(c2214l, i10);
    }

    /* JADX INFO: renamed from: F */
    private final C2214l m8363F() {
        Object obj = f7414p.get(this);
        C2214l c2214l = (C2214l) f7412n.get(this);
        if (c2214l.f9142c > ((C2214l) obj).f9142c) {
            obj = c2214l;
        }
        C2214l c2214l2 = (C2214l) f7413o.get(this);
        if (c2214l2.f9142c > ((C2214l) obj).f9142c) {
            obj = c2214l2;
        }
        return (C2214l) AbstractC2587b.m10046b((AbstractC2588c) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final void m8364F0(InterfaceC1999g1 interfaceC1999g1, C2214l c2214l, int i10) {
        interfaceC1999g1.mo7742b(c2214l, i10 + AbstractC2208f.f7424b);
    }

    /* JADX INFO: renamed from: G0 */
    static /* synthetic */ Object m8365G0(C2207e c2207e, InterfaceC8486c interfaceC8486c) throws Throwable {
        C2214l c2214l;
        C2214l c2214l2 = (C2214l) m8393W().get(c2207e);
        while (!c2207e.m8456k0()) {
            long andIncrement = m8395X().getAndIncrement(c2207e);
            int i10 = AbstractC2208f.f7424b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c2214l2.f9142c != j10) {
                C2214l c2214lM8377N = c2207e.m8377N(j10, c2214l2);
                if (c2214lM8377N == null) {
                    continue;
                } else {
                    c2214l = c2214lM8377N;
                }
            } else {
                c2214l = c2214l2;
            }
            C2207e c2207e2 = c2207e;
            Object objM8390U0 = c2207e2.m8390U0(c2214l, i11, andIncrement, null);
            if (objM8390U0 == AbstractC2208f.f7435m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM8390U0 != AbstractC2208f.f7437o) {
                if (objM8390U0 == AbstractC2208f.f7436n) {
                    return c2207e2.m8367H0(c2214l, i11, andIncrement, interfaceC8486c);
                }
                c2214l.m10054c();
                return objM8390U0;
            }
            if (andIncrement < c2207e2.m8453c0()) {
                c2214l.m10054c();
            }
            c2207e = c2207e2;
            c2214l2 = c2214l;
        }
        throw AbstractC2570D.m10001a(c2207e.m8391V());
    }

    /* JADX INFO: renamed from: H */
    private final void m8366H(long j10) {
        m8369I0(m8368I(j10));
    }

    /* JADX INFO: renamed from: H0 */
    private final Object m8367H0(C2214l c2214l, int i10, long j10, InterfaceC8486c interfaceC8486c) {
        C2214l c2214l2;
        C2017p c2017pM7836b = AbstractC2021r.m7836b(AbstractC8638b.m37194c(interfaceC8486c));
        try {
            Object objM8390U0 = m8390U0(c2214l, i10, j10, c2017pM7836b);
            if (objM8390U0 != AbstractC2208f.f7435m) {
                InterfaceC8067g interfaceC8067gM8438z = null;
                interfaceC8067gM8438z = null;
                if (objM8390U0 == AbstractC2208f.f7437o) {
                    if (j10 < m8453c0()) {
                        c2214l.m10054c();
                    }
                    C2214l c2214l3 = (C2214l) m8393W().get(this);
                    while (true) {
                        if (m8456k0()) {
                            m8435x0(c2017pM7836b);
                            break;
                        }
                        long andIncrement = m8395X().getAndIncrement(this);
                        int i11 = AbstractC2208f.f7424b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (c2214l3.f9142c != j11) {
                            C2214l c2214lM8377N = m8377N(j11, c2214l3);
                            if (c2214lM8377N != null) {
                                c2214l2 = c2214lM8377N;
                            }
                        } else {
                            c2214l2 = c2214l3;
                        }
                        objM8390U0 = m8390U0(c2214l2, i12, andIncrement, c2017pM7836b);
                        C2214l c2214l4 = c2214l2;
                        if (objM8390U0 == AbstractC2208f.f7435m) {
                            C2017p c2017p = c2017pM7836b != null ? c2017pM7836b : null;
                            if (c2017p == null) {
                                break;
                            }
                            m8362E0(c2017p, c2214l4, i12);
                            break;
                        }
                        if (objM8390U0 == AbstractC2208f.f7437o) {
                            if (andIncrement < m8453c0()) {
                                c2214l4.m10054c();
                            }
                            c2214l3 = c2214l4;
                        } else {
                            if (objM8390U0 == AbstractC2208f.f7436n) {
                                throw new IllegalStateException("unexpected");
                            }
                            c2214l4.m10054c();
                            Function1 function1 = this.f7418b;
                            if (function1 != null) {
                                interfaceC8067gM8438z = m8438z(function1);
                            }
                        }
                    }
                } else {
                    c2214l.m10054c();
                    Function1 function2 = this.f7418b;
                    if (function2 != null) {
                        interfaceC8067gM8438z = m8438z(function2);
                    }
                }
                c2017pM7836b.mo7790d(objM8390U0, (InterfaceC9350n) interfaceC8067gM8438z);
                break;
            }
            m8362E0(c2017pM7836b, c2214l, i10);
            Object objM7829y = c2017pM7836b.m7829y();
            if (objM7829y == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(interfaceC8486c);
            }
            return objM7829y;
        } catch (Throwable th) {
            c2017pM7836b.m7822M();
            throw th;
        }
    }

    /* JADX INFO: renamed from: I */
    private final C2214l m8368I(long j10) {
        C2214l c2214lM8363F = m8363F();
        if (mo8459o0()) {
            long jM8422q0 = m8422q0(c2214lM8363F);
            if (jM8422q0 != -1) {
                m8444K(jM8422q0);
            }
        }
        m8361E(c2214lM8363F, j10);
        return c2214lM8363F;
    }

    /* JADX INFO: renamed from: I0 */
    private final void m8369I0(C2214l c2214l) {
        Function1 function1 = this.f7418b;
        C2585T c2585tM10137b = null;
        Object objM10079b = AbstractC2596k.m10079b(null, 1, null);
        loop0: do {
            for (int i10 = AbstractC2208f.f7424b - 1; -1 < i10; i10--) {
                long j10 = (c2214l.f9142c * ((long) AbstractC2208f.f7424b)) + ((long) i10);
                while (true) {
                    Object objM8517B = c2214l.m8517B(i10);
                    if (objM8517B == AbstractC2208f.f7431i) {
                        break loop0;
                    }
                    if (objM8517B != AbstractC2208f.f7426d) {
                        if (objM8517B != AbstractC2208f.f7427e && objM8517B != null) {
                            if (!(objM8517B instanceof InterfaceC1999g1) && !(objM8517B instanceof C2225w)) {
                                if (objM8517B != AbstractC2208f.f7429g && objM8517B != AbstractC2208f.f7428f) {
                                    if (objM8517B != AbstractC2208f.f7429g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < m8447Y()) {
                                    break loop0;
                                }
                                InterfaceC1999g1 interfaceC1999g1 = objM8517B instanceof C2225w ? ((C2225w) objM8517B).f7454a : (InterfaceC1999g1) objM8517B;
                                if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                                    if (function1 != null) {
                                        c2585tM10137b = AbstractC2609x.m10137b(function1, c2214l.m8516A(i10), c2585tM10137b);
                                    }
                                    objM10079b = AbstractC2596k.m10080c(objM10079b, interfaceC1999g1);
                                    c2214l.m8525w(i10);
                                    c2214l.m9996t();
                                    break;
                                }
                            }
                        } else {
                            if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                                c2214l.m9996t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < m8447Y()) {
                            break loop0;
                        }
                        if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                            if (function1 != null) {
                                c2585tM10137b = AbstractC2609x.m10137b(function1, c2214l.m8516A(i10), c2585tM10137b);
                            }
                            c2214l.m8525w(i10);
                            c2214l.m9996t();
                            break;
                        }
                    }
                }
            }
            c2214l = (C2214l) c2214l.m10056h();
        } while (c2214l != null);
        if (objM10079b != null) {
            if (objM10079b instanceof ArrayList) {
                Intrinsics.m34620e(objM10079b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM10079b;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    m8372K0((InterfaceC1999g1) arrayList.get(size));
                }
            } else {
                m8372K0((InterfaceC1999g1) objM10079b);
            }
        }
        if (c2585tM10137b != null) {
            throw c2585tM10137b;
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m8370J() {
        m8458m0();
    }

    /* JADX INFO: renamed from: J0 */
    private final void m8371J0(InterfaceC1999g1 interfaceC1999g1) {
        m8374L0(interfaceC1999g1, true);
    }

    /* JADX INFO: renamed from: K0 */
    private final void m8372K0(InterfaceC1999g1 interfaceC1999g1) {
        m8374L0(interfaceC1999g1, false);
    }

    /* JADX INFO: renamed from: L */
    private final void m8373L() {
        C2207e c2207e;
        if (m8420p0()) {
            return;
        }
        C2214l c2214l = (C2214l) f7414p.get(this);
        while (true) {
            long andIncrement = f7410f.getAndIncrement(this);
            int i10 = AbstractC2208f.f7424b;
            long j10 = andIncrement / ((long) i10);
            if (this.m8453c0() <= andIncrement) {
                if (c2214l.f9142c < j10 && c2214l.m10055f() != null) {
                    this.m8430u0(j10, c2214l);
                }
                m8407g0(this, 0L, 1, null);
                return;
            }
            if (c2214l.f9142c != j10) {
                c2207e = this;
                C2214l c2214lM8375M = c2207e.m8375M(j10, c2214l, andIncrement);
                if (c2214lM8375M == null) {
                    continue;
                } else {
                    c2214l = c2214lM8375M;
                }
                this = c2207e;
            } else {
                c2207e = this;
            }
            if (c2207e.m8386S0(c2214l, (int) (andIncrement % ((long) i10)), andIncrement)) {
                m8407g0(c2207e, 0L, 1, null);
                return;
            } else {
                m8407g0(c2207e, 0L, 1, null);
                this = c2207e;
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    private final void m8374L0(InterfaceC1999g1 interfaceC1999g1, boolean z10) {
        if (interfaceC1999g1 instanceof InterfaceC2013n) {
            InterfaceC8486c interfaceC8486c = (InterfaceC8486c) interfaceC1999g1;
            C8208m.a aVar = C8208m.f31136b;
            interfaceC8486c.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(z10 ? m8391V() : m8448Z())));
        } else {
            if (interfaceC1999g1 instanceof a) {
                ((a) interfaceC1999g1).m8469j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC1999g1).toString());
        }
    }

    /* JADX INFO: renamed from: M */
    private final C2214l m8375M(long j10, C2214l c2214l, long j11) {
        Object objM10047c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7414p;
        Function2 function2 = (Function2) AbstractC2208f.m8498y();
        loop0: while (true) {
            objM10047c = AbstractC2587b.m10047c(c2214l, j10, function2);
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
        if (AbstractC2569C.m10000c(objM10047c)) {
            m8370J();
            m8430u0(j10, c2214l);
            m8407g0(this, 0L, 1, null);
            return null;
        }
        C2214l c2214l2 = (C2214l) AbstractC2569C.m9999b(objM10047c);
        if (c2214l2.f9142c <= j10) {
            return c2214l2;
        }
        long j12 = c2214l2.f9142c;
        int i10 = AbstractC2208f.f7424b;
        if (f7410f.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            m8405f0((c2214l2.f9142c * ((long) i10)) - j11);
        } else {
            m8407g0(this, 0L, 1, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    static /* synthetic */ Object m8376M0(C2207e c2207e, Object obj, InterfaceC8486c interfaceC8486c) {
        C2214l c2214l;
        C2214l c2214l2 = (C2214l) m8399a0().get(c2207e);
        while (true) {
            long andIncrement = m8400b0().getAndIncrement(c2207e);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM8417n0 = c2207e.m8417n0(andIncrement);
            int i10 = AbstractC2208f.f7424b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c2214l2.f9142c != j11) {
                C2214l c2214lM8379O = c2207e.m8379O(j11, c2214l2);
                if (c2214lM8379O != null) {
                    c2214l = c2214lM8379O;
                } else if (zM8417n0) {
                    Object objM8437y0 = c2207e.m8437y0(obj, interfaceC8486c);
                    if (objM8437y0 != AbstractC8638b.m37196e()) {
                        break;
                    }
                    return objM8437y0;
                }
            } else {
                c2214l = c2214l2;
            }
            C2207e c2207e2 = c2207e;
            Object obj2 = obj;
            int iM8394W0 = c2207e2.m8394W0(c2214l, i11, obj2, j10, null, zM8417n0);
            if (iM8394W0 == 0) {
                c2214l.m10054c();
                break;
            }
            if (iM8394W0 != 1) {
                if (iM8394W0 == 2) {
                    if (!zM8417n0) {
                        break;
                    }
                    c2214l.m9996t();
                    Object objM8437y1 = c2207e2.m8437y0(obj2, interfaceC8486c);
                    if (objM8437y1 != AbstractC8638b.m37196e()) {
                        break;
                    }
                    return objM8437y1;
                }
                if (iM8394W0 == 3) {
                    Object objM8378N0 = c2207e2.m8378N0(c2214l, i11, obj2, j10, interfaceC8486c);
                    if (objM8378N0 != AbstractC8638b.m37196e()) {
                        break;
                    }
                    return objM8378N0;
                }
                if (iM8394W0 == 4) {
                    if (j10 < c2207e2.m8447Y()) {
                        c2214l.m10054c();
                    }
                    Object objM8437y2 = c2207e2.m8437y0(obj2, interfaceC8486c);
                    if (objM8437y2 != AbstractC8638b.m37196e()) {
                        break;
                    }
                    return objM8437y2;
                }
                if (iM8394W0 == 5) {
                    c2214l.m10054c();
                }
                c2207e = c2207e2;
                c2214l2 = c2214l;
                obj = obj2;
            } else {
                break;
            }
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final C2214l m8377N(long j10, C2214l c2214l) {
        Object objM10047c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7413o;
        Function2 function2 = (Function2) AbstractC2208f.m8498y();
        loop0: while (true) {
            objM10047c = AbstractC2587b.m10047c(c2214l, j10, function2);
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
        if (AbstractC2569C.m10000c(objM10047c)) {
            m8370J();
            if (c2214l.f9142c * ((long) AbstractC2208f.f7424b) < m8453c0()) {
                c2214l.m10054c();
            }
            return null;
        }
        C2214l c2214l2 = (C2214l) AbstractC2569C.m9999b(objM10047c);
        if (!m8420p0() && j10 <= m8383Q() / ((long) AbstractC2208f.f7424b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f7414p;
            while (true) {
                AbstractC2568B abstractC2568B2 = (AbstractC2568B) atomicReferenceFieldUpdater2.get(this);
                if (abstractC2568B2.f9142c >= c2214l2.f9142c || !c2214l2.m9997u()) {
                    break;
                }
                if (AbstractC3507b.m14233a(atomicReferenceFieldUpdater2, this, abstractC2568B2, c2214l2)) {
                    if (!abstractC2568B2.m9995p()) {
                        break;
                    }
                    abstractC2568B2.m10059n();
                    break;
                }
                if (c2214l2.m9995p()) {
                    c2214l2.m10059n();
                }
            }
        }
        long j11 = c2214l2.f9142c;
        if (j11 <= j10) {
            return c2214l2;
        }
        int i10 = AbstractC2208f.f7424b;
        m8397Y0(j11 * ((long) i10));
        if (c2214l2.f9142c * ((long) i10) < m8453c0()) {
            c2214l2.m10054c();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f9  */
    /* JADX INFO: renamed from: N0 */
    private final Object m8378N0(C2214l c2214l, int i10, Object obj, long j10, InterfaceC8486c interfaceC8486c) {
        Unit unit;
        Object objM7829y;
        C2017p c2017pM7836b = AbstractC2021r.m7836b(AbstractC8638b.m37194c(interfaceC8486c));
        try {
            int iM8394W0 = m8394W0(c2214l, i10, obj, j10, c2017pM7836b, false);
            if (iM8394W0 == 0) {
                c2214l.m10054c();
                C8208m.a aVar = C8208m.f31136b;
                unit = Unit.f30640a;
            } else {
                if (iM8394W0 != 1) {
                    if (iM8394W0 != 2) {
                        if (iM8394W0 != 4) {
                            if (iM8394W0 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            c2214l.m10054c();
                            C2214l c2214l2 = (C2214l) m8399a0().get(this);
                            while (true) {
                                long andIncrement = m8400b0().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zM8417n0 = m8417n0(andIncrement);
                                int i11 = AbstractC2208f.f7424b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                if (c2214l2.f9142c != j12) {
                                    C2214l c2214lM8379O = m8379O(j12, c2214l2);
                                    if (c2214lM8379O != null) {
                                        c2214l2 = c2214lM8379O;
                                    } else if (zM8417n0) {
                                    }
                                }
                                int iM8394W1 = m8394W0(c2214l2, i12, obj, j11, c2017pM7836b, zM8417n0);
                                if (iM8394W1 == 0) {
                                    c2214l2.m10054c();
                                    C8208m.a aVar2 = C8208m.f31136b;
                                    unit = Unit.f30640a;
                                } else if (iM8394W1 == 1) {
                                    C8208m.a aVar3 = C8208m.f31136b;
                                    unit = Unit.f30640a;
                                } else if (iM8394W1 == 2) {
                                    if (!zM8417n0) {
                                        C2017p c2017p = c2017pM7836b != null ? c2017pM7836b : null;
                                        if (c2017p == null) {
                                            break;
                                        }
                                        m8364F0(c2017p, c2214l2, i12);
                                        break;
                                    }
                                    c2214l2.m9996t();
                                } else {
                                    if (iM8394W1 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iM8394W1 != 4) {
                                        if (iM8394W1 == 5) {
                                            c2214l2.m10054c();
                                        }
                                    } else if (j11 < m8447Y()) {
                                        c2214l2.m10054c();
                                    }
                                }
                            }
                        } else if (j10 < m8447Y()) {
                            c2214l.m10054c();
                        }
                        m8439z0(obj, c2017pM7836b);
                        break;
                    } else {
                        m8364F0(c2017pM7836b, c2214l, i10);
                    }
                    objM7829y = c2017pM7836b.m7829y();
                    if (objM7829y == AbstractC8638b.m37196e()) {
                        AbstractC7999h.m34593c(interfaceC8486c);
                    }
                    if (objM7829y == AbstractC8638b.m37196e()) {
                        return objM7829y;
                    }
                    return Unit.f30640a;
                }
                C8208m.a aVar4 = C8208m.f31136b;
                unit = Unit.f30640a;
            }
            c2017pM7836b.resumeWith(C8208m.m35233b(unit));
            objM7829y = c2017pM7836b.m7829y();
            if (objM7829y == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(interfaceC8486c);
            }
            if (objM7829y == AbstractC8638b.m37196e()) {
                return objM7829y;
            }
            return Unit.f30640a;
        } catch (Throwable th) {
            c2017pM7836b.m7822M();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final C2214l m8379O(long j10, C2214l c2214l) {
        Object objM10047c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7412n;
        Function2 function2 = (Function2) AbstractC2208f.m8498y();
        loop0: while (true) {
            objM10047c = AbstractC2587b.m10047c(c2214l, j10, function2);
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
        if (AbstractC2569C.m10000c(objM10047c)) {
            m8370J();
            if (c2214l.f9142c * ((long) AbstractC2208f.f7424b) < m8447Y()) {
                c2214l.m10054c();
            }
            return null;
        }
        C2214l c2214l2 = (C2214l) AbstractC2569C.m9999b(objM10047c);
        long j11 = c2214l2.f9142c;
        if (j11 <= j10) {
            return c2214l2;
        }
        int i10 = AbstractC2208f.f7424b;
        m8398Z0(j11 * ((long) i10));
        if (c2214l2.f9142c * ((long) i10) < m8447Y()) {
            c2214l2.m10054c();
        }
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    private final boolean m8380O0(long j10) {
        if (m8417n0(j10)) {
            return false;
        }
        return !m8358C(j10 & 1152921504606846975L);
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m8382P0(Object obj, Object obj2) {
        if (obj instanceof a) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).m8468i(obj2);
        }
        if (obj instanceof InterfaceC2013n) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC2013n interfaceC2013n = (InterfaceC2013n) obj;
            Function1 function1 = this.f7418b;
            return AbstractC2208f.m8472B(interfaceC2013n, obj2, (InterfaceC9350n) (function1 != null ? m8438z(function1) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: renamed from: Q */
    private final long m8383Q() {
        return f7410f.get(this);
    }

    /* JADX INFO: renamed from: Q0 */
    private final boolean m8384Q0(Object obj, C2214l c2214l, int i10) {
        if (obj instanceof InterfaceC2013n) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return AbstractC2208f.m8473C((InterfaceC2013n) obj, Unit.f30640a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: renamed from: S0 */
    private final boolean m8386S0(C2214l c2214l, int i10, long j10) {
        Object objM8517B = c2214l.m8517B(i10);
        if (!(objM8517B instanceof InterfaceC1999g1) || j10 < f7409e.get(this) || !c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7429g)) {
            return m8388T0(c2214l, i10, j10);
        }
        if (m8384Q0(objM8517B, c2214l, i10)) {
            c2214l.m8520F(i10, AbstractC2208f.f7426d);
            return true;
        }
        c2214l.m8520F(i10, AbstractC2208f.f7432j);
        c2214l.m8518C(i10, false);
        return false;
    }

    /* JADX INFO: renamed from: T0 */
    private final boolean m8388T0(C2214l c2214l, int i10, long j10) {
        while (true) {
            Object objM8517B = c2214l.m8517B(i10);
            if (objM8517B instanceof InterfaceC1999g1) {
                if (j10 < f7409e.get(this)) {
                    if (c2214l.m8524v(i10, objM8517B, new C2225w((InterfaceC1999g1) objM8517B))) {
                        return true;
                    }
                } else if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7429g)) {
                    if (m8384Q0(objM8517B, c2214l, i10)) {
                        c2214l.m8520F(i10, AbstractC2208f.f7426d);
                        return true;
                    }
                    c2214l.m8520F(i10, AbstractC2208f.f7432j);
                    c2214l.m8518C(i10, false);
                    return false;
                }
            } else {
                if (objM8517B == AbstractC2208f.f7432j) {
                    return false;
                }
                if (objM8517B == null) {
                    if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7427e)) {
                        return true;
                    }
                } else {
                    if (objM8517B == AbstractC2208f.f7426d || objM8517B == AbstractC2208f.f7430h || objM8517B == AbstractC2208f.f7431i || objM8517B == AbstractC2208f.f7433k || objM8517B == AbstractC2208f.m8499z()) {
                        return true;
                    }
                    if (objM8517B != AbstractC2208f.f7428f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM8517B).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public final Object m8390U0(C2214l c2214l, int i10, long j10, Object obj) {
        Object objM8517B = c2214l.m8517B(i10);
        if (objM8517B == null) {
            if (j10 >= (f7408d.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC2208f.f7436n;
                }
                if (c2214l.m8524v(i10, objM8517B, obj)) {
                    m8373L();
                    return AbstractC2208f.f7435m;
                }
            }
        } else if (objM8517B == AbstractC2208f.f7426d && c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7431i)) {
            m8373L();
            return c2214l.m8519D(i10);
        }
        return m8392V0(c2214l, i10, j10, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final Throwable m8391V() {
        Throwable thM8446S = m8446S();
        return thM8446S == null ? new C2217o("Channel was closed") : thM8446S;
    }

    /* JADX INFO: renamed from: V0 */
    private final Object m8392V0(C2214l c2214l, int i10, long j10, Object obj) {
        while (true) {
            Object objM8517B = c2214l.m8517B(i10);
            if (objM8517B == null || objM8517B == AbstractC2208f.f7427e) {
                if (j10 < (f7408d.get(this) & 1152921504606846975L)) {
                    if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7430h)) {
                        m8373L();
                        return AbstractC2208f.f7437o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC2208f.f7436n;
                    }
                    if (c2214l.m8524v(i10, objM8517B, obj)) {
                        m8373L();
                        return AbstractC2208f.f7435m;
                    }
                }
            } else {
                if (objM8517B != AbstractC2208f.f7426d) {
                    if (objM8517B != AbstractC2208f.f7432j && objM8517B != AbstractC2208f.f7430h) {
                        if (objM8517B == AbstractC2208f.m8499z()) {
                            m8373L();
                            return AbstractC2208f.f7437o;
                        }
                        if (objM8517B != AbstractC2208f.f7429g && c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7428f)) {
                            boolean z10 = objM8517B instanceof C2225w;
                            if (z10) {
                                objM8517B = ((C2225w) objM8517B).f7454a;
                            }
                            if (m8384Q0(objM8517B, c2214l, i10)) {
                                c2214l.m8520F(i10, AbstractC2208f.f7431i);
                                m8373L();
                                return c2214l.m8519D(i10);
                            }
                            c2214l.m8520F(i10, AbstractC2208f.f7432j);
                            c2214l.m8518C(i10, false);
                            if (z10) {
                                m8373L();
                            }
                            return AbstractC2208f.f7437o;
                        }
                    }
                    return AbstractC2208f.f7437o;
                }
                if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7431i)) {
                    m8373L();
                    return c2214l.m8519D(i10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m8393W() {
        return f7413o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public final int m8394W0(C2214l c2214l, int i10, Object obj, long j10, Object obj2, boolean z10) {
        c2214l.m8521G(i10, obj);
        if (z10) {
            return m8396X0(c2214l, i10, obj, j10, obj2, z10);
        }
        Object objM8517B = c2214l.m8517B(i10);
        if (objM8517B == null) {
            if (m8358C(j10)) {
                if (c2214l.m8524v(i10, null, AbstractC2208f.f7426d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c2214l.m8524v(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM8517B instanceof InterfaceC1999g1) {
            c2214l.m8525w(i10);
            if (m8382P0(objM8517B, obj)) {
                c2214l.m8520F(i10, AbstractC2208f.f7431i);
                m8440A0();
                return 0;
            }
            if (c2214l.m8526x(i10, AbstractC2208f.f7433k) == AbstractC2208f.f7433k) {
                return 5;
            }
            c2214l.m8518C(i10, true);
            return 5;
        }
        return m8396X0(c2214l, i10, obj, j10, obj2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final /* synthetic */ AtomicLongFieldUpdater m8395X() {
        return f7409e;
    }

    /* JADX INFO: renamed from: X0 */
    private final int m8396X0(C2214l c2214l, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objM8517B = c2214l.m8517B(i10);
            if (objM8517B == null) {
                if (!m8358C(j10) || z10) {
                    if (z10) {
                        if (c2214l.m8524v(i10, null, AbstractC2208f.f7432j)) {
                            c2214l.m8518C(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c2214l.m8524v(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c2214l.m8524v(i10, null, AbstractC2208f.f7426d)) {
                    return 1;
                }
            } else {
                if (objM8517B != AbstractC2208f.f7427e) {
                    if (objM8517B == AbstractC2208f.f7433k) {
                        c2214l.m8525w(i10);
                        return 5;
                    }
                    if (objM8517B == AbstractC2208f.f7430h) {
                        c2214l.m8525w(i10);
                        return 5;
                    }
                    if (objM8517B == AbstractC2208f.m8499z()) {
                        c2214l.m8525w(i10);
                        m8370J();
                        return 4;
                    }
                    c2214l.m8525w(i10);
                    if (objM8517B instanceof C2225w) {
                        objM8517B = ((C2225w) objM8517B).f7454a;
                    }
                    if (m8382P0(objM8517B, obj)) {
                        c2214l.m8520F(i10, AbstractC2208f.f7431i);
                        m8440A0();
                        return 0;
                    }
                    if (c2214l.m8526x(i10, AbstractC2208f.f7433k) != AbstractC2208f.f7433k) {
                        c2214l.m8518C(i10, true);
                    }
                    return 5;
                }
                if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7426d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private final void m8397Y0(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7409e;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            C2207e c2207e = this;
            long j12 = j10;
            if (f7409e.compareAndSet(c2207e, j11, j12)) {
                return;
            }
            this = c2207e;
            j10 = j12;
        }
    }

    /* JADX INFO: renamed from: Z0 */
    private final void m8398Z0(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7408d;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            long j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
            C2207e c2207e = this;
            if (f7408d.compareAndSet(c2207e, j11, AbstractC2208f.m8496w(j12, (int) (j11 >> 60)))) {
                return;
            } else {
                this = c2207e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m8399a0() {
        return f7412n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m8400b0() {
        return f7408d;
    }

    /* JADX INFO: renamed from: f0 */
    private final void m8405f0(long j10) {
        if ((f7411i.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f7411i.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    static /* synthetic */ void m8407g0(C2207e c2207e, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        c2207e.m8405f0(j10);
    }

    /* JADX INFO: renamed from: h0 */
    private final void m8409h0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7416r;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!AbstractC3507b.m14233a(atomicReferenceFieldUpdater, this, obj, obj == null ? AbstractC2208f.f7439q : AbstractC2208f.f7440r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m8446S());
    }

    /* JADX INFO: renamed from: i0 */
    private final boolean m8411i0(C2214l c2214l, int i10, long j10) {
        Object objM8517B;
        do {
            objM8517B = c2214l.m8517B(i10);
            if (objM8517B != null && objM8517B != AbstractC2208f.f7427e) {
                if (objM8517B == AbstractC2208f.f7426d) {
                    return true;
                }
                if (objM8517B == AbstractC2208f.f7432j || objM8517B == AbstractC2208f.m8499z() || objM8517B == AbstractC2208f.f7431i || objM8517B == AbstractC2208f.f7430h) {
                    return false;
                }
                if (objM8517B == AbstractC2208f.f7429g) {
                    return true;
                }
                return objM8517B != AbstractC2208f.f7428f && j10 == m8447Y();
            }
        } while (!c2214l.m8524v(i10, objM8517B, AbstractC2208f.f7430h));
        m8373L();
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    private final boolean m8413j0(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            m8368I(j10 & 1152921504606846975L);
            return (z10 && m8454e0()) ? false : true;
        }
        if (i10 == 3) {
            m8366H(j10 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    /* JADX INFO: renamed from: l0 */
    private final boolean m8415l0(long j10) {
        return m8413j0(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final boolean m8417n0(long j10) {
        return m8413j0(j10, false);
    }

    /* JADX INFO: renamed from: p0 */
    private final boolean m8420p0() {
        long jM8383Q = m8383Q();
        return jM8383Q == 0 || jM8383Q == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: q0 */
    private final long m8422q0(C2214l c2214l) {
        do {
            int i10 = AbstractC2208f.f7424b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (c2214l.f9142c * ((long) AbstractC2208f.f7424b)) + ((long) i10);
                    if (j10 >= m8447Y()) {
                        while (true) {
                            Object objM8517B = c2214l.m8517B(i10);
                            if (objM8517B != null && objM8517B != AbstractC2208f.f7427e) {
                                if (objM8517B != AbstractC2208f.f7426d) {
                                    break;
                                }
                                return j10;
                            }
                            if (c2214l.m8524v(i10, objM8517B, AbstractC2208f.m8499z())) {
                                c2214l.m9996t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            c2214l = (C2214l) c2214l.m10056h();
        } while (c2214l != null);
        return -1L;
    }

    /* JADX INFO: renamed from: r0 */
    private final void m8424r0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7408d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
            C2207e c2207e = this;
            if (atomicLongFieldUpdater.compareAndSet(c2207e, j10, AbstractC2208f.m8496w(1152921504606846975L & j10, 1))) {
                return;
            } else {
                this = c2207e;
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    private final void m8426s0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7408d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            C2207e c2207e = this;
            if (atomicLongFieldUpdater.compareAndSet(c2207e, j10, AbstractC2208f.m8496w(1152921504606846975L & j10, 3))) {
                return;
            } else {
                this = c2207e;
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    private final void m8428t0() {
        long jM8496w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7408d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jM8496w = AbstractC2208f.m8496w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jM8496w = AbstractC2208f.m8496w(1152921504606846975L & j10, 3);
            }
            C2207e c2207e = this;
            if (atomicLongFieldUpdater.compareAndSet(c2207e, j10, jM8496w)) {
                return;
            } else {
                this = c2207e;
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    private final void m8430u0(long j10, C2214l c2214l) {
        C2214l c2214l2;
        C2214l c2214l3;
        while (c2214l.f9142c < j10 && (c2214l3 = (C2214l) c2214l.m10055f()) != null) {
            c2214l = c2214l3;
        }
        while (true) {
            if (!c2214l.mo9994k() || (c2214l2 = (C2214l) c2214l.m10055f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f7414p;
                while (true) {
                    AbstractC2568B abstractC2568B = (AbstractC2568B) atomicReferenceFieldUpdater.get(this);
                    if (abstractC2568B.f9142c >= c2214l.f9142c) {
                        return;
                    }
                    if (!c2214l.m9997u()) {
                        break;
                    }
                    if (AbstractC3507b.m14233a(atomicReferenceFieldUpdater, this, abstractC2568B, c2214l)) {
                        if (abstractC2568B.m9995p()) {
                            abstractC2568B.m10059n();
                            return;
                        }
                        return;
                    } else if (c2214l.m9995p()) {
                        c2214l.m10059n();
                    }
                }
            } else {
                c2214l = c2214l2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final void m8432v0(Throwable th, Object obj, CoroutineContext coroutineContext) {
        Function1 function1 = this.f7418b;
        Intrinsics.m34619d(function1);
        AbstractC2609x.m10136a(function1, obj, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public final void m8435x0(InterfaceC2013n interfaceC2013n) {
        C8208m.a aVar = C8208m.f31136b;
        interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(m8391V())));
    }

    /* JADX INFO: renamed from: y0 */
    private final Object m8437y0(Object obj, InterfaceC8486c interfaceC8486c) {
        C2585T c2585tM10138c;
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        Function1 function1 = this.f7418b;
        if (function1 == null || (c2585tM10138c = AbstractC2609x.m10138c(function1, obj, null, 2, null)) == null) {
            Throwable thM8448Z = m8448Z();
            C8208m.a aVar = C8208m.f31136b;
            c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(thM8448Z)));
        } else {
            AbstractC8196a.m35223a(c2585tM10138c, m8448Z());
            C8208m.a aVar2 = C8208m.f31136b;
            c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(c2585tM10138c)));
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final InterfaceC8067g m8438z(Function1 function1) {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final void m8439z0(Object obj, InterfaceC2013n interfaceC2013n) {
        Function1 function1 = this.f7418b;
        if (function1 != null) {
            AbstractC2609x.m10136a(function1, obj, interfaceC2013n.getContext());
        }
        Throwable thM8448Z = m8448Z();
        C8208m.a aVar = C8208m.f31136b;
        interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(thM8448Z)));
    }

    /* JADX INFO: renamed from: D */
    public boolean m8442D(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return m8443G(th, true);
    }

    /* JADX INFO: renamed from: G */
    protected boolean m8443G(Throwable th, boolean z10) {
        if (z10) {
            m8424r0();
        }
        boolean zM14233a = AbstractC3507b.m14233a(f7415q, this, AbstractC2208f.f7441s, th);
        if (z10) {
            m8426s0();
        } else {
            m8428t0();
        }
        m8370J();
        m8460w0();
        if (zM14233a) {
            m8409h0();
        }
        return zM14233a;
    }

    /* JADX INFO: renamed from: K */
    protected final void m8444K(long j10) {
        C2214l c2214l;
        C2585T c2585tM10138c;
        C2214l c2214l2 = (C2214l) f7413o.get(this);
        while (true) {
            long j11 = f7409e.get(this);
            if (j10 < Math.max(((long) this.f7417a) + j11, this.m8383Q())) {
                return;
            }
            C2207e c2207e = this;
            this = c2207e;
            if (f7409e.compareAndSet(c2207e, j11, 1 + j11)) {
                int i10 = AbstractC2208f.f7424b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (c2214l2.f9142c != j12) {
                    C2214l c2214lM8377N = this.m8377N(j12, c2214l2);
                    if (c2214lM8377N != null) {
                        c2214l = c2214lM8377N;
                    }
                } else {
                    c2214l = c2214l2;
                }
                Object objM8390U0 = this.m8390U0(c2214l, i11, j11, null);
                if (objM8390U0 != AbstractC2208f.f7437o) {
                    c2214l.m10054c();
                    Function1 function1 = this.f7418b;
                    if (function1 != null && (c2585tM10138c = AbstractC2609x.m10138c(function1, objM8390U0, null, 2, null)) != null) {
                        throw c2585tM10138c;
                    }
                } else if (j11 < this.m8453c0()) {
                    c2214l.m10054c();
                }
                c2214l2 = c2214l;
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    protected final Object m8445R0(Object obj) {
        C2214l c2214lM8379O;
        Object obj2 = AbstractC2208f.f7426d;
        C2214l c2214l = (C2214l) m8399a0().get(this);
        while (true) {
            long andIncrement = m8400b0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM8417n0 = this.m8417n0(andIncrement);
            int i10 = AbstractC2208f.f7424b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c2214l.f9142c != j11) {
                c2214lM8379O = this.m8379O(j11, c2214l);
                if (c2214lM8379O == null) {
                    if (zM8417n0) {
                        return AbstractC2213k.f7447a.m8511a(this.m8448Z());
                    }
                }
            } else {
                c2214lM8379O = c2214l;
            }
            Object obj3 = obj;
            int iM8394W0 = this.m8394W0(c2214lM8379O, i11, obj3, j10, obj2, zM8417n0);
            C2207e c2207e = this;
            c2214l = c2214lM8379O;
            if (iM8394W0 == 0) {
                c2214l.m10054c();
                return AbstractC2213k.f7447a.m8513c(Unit.f30640a);
            }
            if (iM8394W0 == 1) {
                return AbstractC2213k.f7447a.m8513c(Unit.f30640a);
            }
            if (iM8394W0 == 2) {
                if (zM8417n0) {
                    c2214l.m9996t();
                    return AbstractC2213k.f7447a.m8511a(c2207e.m8448Z());
                }
                InterfaceC1999g1 interfaceC1999g1 = obj2 instanceof InterfaceC1999g1 ? (InterfaceC1999g1) obj2 : null;
                if (interfaceC1999g1 != null) {
                    c2207e.m8364F0(interfaceC1999g1, c2214l, i11);
                }
                c2207e.m8444K((c2214l.f9142c * ((long) i10)) + ((long) i11));
                return AbstractC2213k.f7447a.m8513c(Unit.f30640a);
            }
            if (iM8394W0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM8394W0 == 4) {
                if (j10 < c2207e.m8447Y()) {
                    c2214l.m10054c();
                }
                return AbstractC2213k.f7447a.m8511a(c2207e.m8448Z());
            }
            if (iM8394W0 == 5) {
                c2214l.m10054c();
            }
            this = c2207e;
            obj = obj3;
        }
    }

    /* JADX INFO: renamed from: S */
    protected final Throwable m8446S() {
        return (Throwable) f7415q.get(this);
    }

    /* JADX INFO: renamed from: Y */
    public final long m8447Y() {
        return f7409e.get(this);
    }

    /* JADX INFO: renamed from: Z */
    protected final Throwable m8448Z() {
        Throwable thM8446S = m8446S();
        return thM8446S == null ? new C2218p("Channel was closed") : thM8446S;
    }

    @Override // p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: a */
    public Object mo8449a(Object obj, InterfaceC8486c interfaceC8486c) {
        return m8376M0(this, obj, interfaceC8486c);
    }

    /* JADX INFO: renamed from: a1 */
    public final void m8450a1(long j10) {
        C2207e c2207e = this;
        if (c2207e.m8420p0()) {
            return;
        }
        while (c2207e.m8383Q() <= j10) {
            c2207e = this;
        }
        int i10 = AbstractC2208f.f7425c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jM8383Q = c2207e.m8383Q();
            if (jM8383Q == (4611686018427387903L & f7411i.get(c2207e)) && jM8383Q == c2207e.m8383Q()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7411i;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(c2207e);
            if (atomicLongFieldUpdater.compareAndSet(c2207e, j11, AbstractC2208f.m8495v(j11 & 4611686018427387903L, true))) {
                break;
            } else {
                c2207e = this;
            }
        }
        while (true) {
            long jM8383Q2 = c2207e.m8383Q();
            long j12 = f7411i.get(c2207e);
            long j13 = j12 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jM8383Q2 == j13 && jM8383Q2 == c2207e.m8383Q()) {
                break;
            }
            if (z10) {
                c2207e = this;
            } else {
                c2207e = this;
                f7411i.compareAndSet(c2207e, j12, AbstractC2208f.m8495v(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f7411i;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(c2207e);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(c2207e, j14, AbstractC2208f.m8495v(j14 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            c2207e = this;
        }
    }

    @Override // p214R9.InterfaceC2223u
    /* JADX INFO: renamed from: b */
    public Object mo8451b() {
        C2214l c2214lM8377N;
        long j10 = f7409e.get(this);
        long j11 = f7408d.get(this);
        if (m8415l0(j11)) {
            return AbstractC2213k.f7447a.m8511a(m8446S());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return AbstractC2213k.f7447a.m8512b();
        }
        Object obj = AbstractC2208f.f7433k;
        C2214l c2214l = (C2214l) m8393W().get(this);
        while (!this.m8456k0()) {
            long andIncrement = m8395X().getAndIncrement(this);
            int i10 = AbstractC2208f.f7424b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (c2214l.f9142c != j12) {
                c2214lM8377N = this.m8377N(j12, c2214l);
                if (c2214lM8377N == null) {
                    continue;
                }
            } else {
                c2214lM8377N = c2214l;
            }
            C2207e c2207e = this;
            Object objM8390U0 = c2207e.m8390U0(c2214lM8377N, i11, andIncrement, obj);
            c2214l = c2214lM8377N;
            if (objM8390U0 == AbstractC2208f.f7435m) {
                InterfaceC1999g1 interfaceC1999g1 = obj instanceof InterfaceC1999g1 ? (InterfaceC1999g1) obj : null;
                if (interfaceC1999g1 != null) {
                    c2207e.m8362E0(interfaceC1999g1, c2214l, i11);
                }
                c2207e.m8450a1(andIncrement);
                c2214l.m9996t();
                return AbstractC2213k.f7447a.m8512b();
            }
            if (objM8390U0 != AbstractC2208f.f7437o) {
                if (objM8390U0 == AbstractC2208f.f7436n) {
                    throw new IllegalStateException("unexpected");
                }
                c2214l.m10054c();
                return AbstractC2213k.f7447a.m8513c(objM8390U0);
            }
            if (andIncrement < c2207e.m8453c0()) {
                c2214l.m10054c();
            }
            this = c2207e;
        }
        return AbstractC2213k.f7447a.m8511a(this.m8446S());
    }

    @Override // p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: c */
    public boolean mo8452c(Throwable th) {
        return m8443G(th, false);
    }

    /* JADX INFO: renamed from: c0 */
    public final long m8453c0() {
        return f7408d.get(this) & 1152921504606846975L;
    }

    @Override // p214R9.InterfaceC2223u
    public final void cancel(CancellationException cancellationException) {
        m8442D(cancellationException);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m8454e0() {
        while (true) {
            C2214l c2214lM8377N = (C2214l) f7413o.get(this);
            long jM8447Y = m8447Y();
            if (m8453c0() <= jM8447Y) {
                return false;
            }
            int i10 = AbstractC2208f.f7424b;
            long j10 = jM8447Y / ((long) i10);
            if (c2214lM8377N.f9142c == j10 || (c2214lM8377N = m8377N(j10, c2214lM8377N)) != null) {
                c2214lM8377N.m10054c();
                if (m8411i0(c2214lM8377N, (int) (jM8447Y % ((long) i10)), jM8447Y)) {
                    return true;
                }
                f7409e.compareAndSet(this, jM8447Y, 1 + jM8447Y);
            } else if (((C2214l) f7413o.get(this)).f9142c < j10) {
                return false;
            }
        }
    }

    @Override // p214R9.InterfaceC2223u
    public InterfaceC2211i iterator() {
        return new a();
    }

    @Override // p214R9.InterfaceC2223u
    /* JADX INFO: renamed from: k */
    public Object mo8455k(InterfaceC8486c interfaceC8486c) {
        return m8365G0(this, interfaceC8486c);
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m8456k0() {
        return m8415l0(f7408d.get(this));
    }

    @Override // p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: m */
    public Object mo8457m(Object obj) {
        C2214l c2214l;
        if (m8380O0(f7408d.get(this))) {
            return AbstractC2213k.f7447a.m8512b();
        }
        Object obj2 = AbstractC2208f.f7432j;
        C2214l c2214l2 = (C2214l) m8399a0().get(this);
        while (true) {
            long andIncrement = m8400b0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zM8417n0 = this.m8417n0(andIncrement);
            int i10 = AbstractC2208f.f7424b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (c2214l2.f9142c != j11) {
                C2214l c2214lM8379O = this.m8379O(j11, c2214l2);
                if (c2214lM8379O != null) {
                    c2214l = c2214lM8379O;
                } else if (zM8417n0) {
                    return AbstractC2213k.f7447a.m8511a(this.m8448Z());
                }
            } else {
                c2214l = c2214l2;
            }
            int iM8394W0 = this.m8394W0(c2214l, i11, obj, j10, obj2, zM8417n0);
            C2207e c2207e = this;
            c2214l2 = c2214l;
            if (iM8394W0 == 0) {
                c2214l2.m10054c();
                return AbstractC2213k.f7447a.m8513c(Unit.f30640a);
            }
            if (iM8394W0 == 1) {
                return AbstractC2213k.f7447a.m8513c(Unit.f30640a);
            }
            if (iM8394W0 == 2) {
                if (zM8417n0) {
                    c2214l2.m9996t();
                    return AbstractC2213k.f7447a.m8511a(c2207e.m8448Z());
                }
                InterfaceC1999g1 interfaceC1999g1 = obj2 instanceof InterfaceC1999g1 ? (InterfaceC1999g1) obj2 : null;
                if (interfaceC1999g1 != null) {
                    c2207e.m8364F0(interfaceC1999g1, c2214l2, i11);
                }
                c2214l2.m9996t();
                return AbstractC2213k.f7447a.m8512b();
            }
            if (iM8394W0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM8394W0 == 4) {
                if (j10 < c2207e.m8447Y()) {
                    c2214l2.m10054c();
                }
                return AbstractC2213k.f7447a.m8511a(c2207e.m8448Z());
            }
            if (iM8394W0 == 5) {
                c2214l2.m10054c();
            }
            this = c2207e;
            obj = obj;
        }
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m8458m0() {
        return m8417n0(f7408d.get(this));
    }

    /* JADX INFO: renamed from: o0 */
    protected boolean mo8459o0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f7408d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f7417a + ',');
        sb2.append("data=[");
        int i11 = 0;
        List listP = CollectionsKt.m34530p(f7413o.get(this), f7412n.get(this), f7414p.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listP) {
            if (((C2214l) obj) != AbstractC2208f.f7423a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((C2214l) next).f9142c;
            do {
                Object next2 = it.next();
                long j11 = ((C2214l) next2).f9142c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        C2214l c2214l = (C2214l) next;
        long jM8447Y = m8447Y();
        long jM8453c0 = m8453c0();
        loop2: while (true) {
            int i12 = AbstractC2208f.f7424b;
            for (int i13 = i11; i13 < i12; i13++) {
                long j12 = (c2214l.f9142c * ((long) AbstractC2208f.f7424b)) + ((long) i13);
                if (j12 >= jM8453c0 && j12 >= jM8447Y) {
                    break loop2;
                }
                Object objM8517B = c2214l.m8517B(i13);
                Object objM8516A = c2214l.m8516A(i13);
                if (objM8517B instanceof InterfaceC2013n) {
                    string = (j12 >= jM8447Y || j12 < jM8453c0) ? (j12 >= jM8453c0 || j12 < jM8447Y) ? "cont" : "send" : "receive";
                } else if (objM8517B instanceof C2225w) {
                    string = "EB(" + objM8517B + ')';
                } else if (Intrinsics.m34617b(objM8517B, AbstractC2208f.f7428f) || Intrinsics.m34617b(objM8517B, AbstractC2208f.f7429g)) {
                    string = "resuming_sender";
                } else {
                    if (objM8517B != null && !Intrinsics.m34617b(objM8517B, AbstractC2208f.f7427e) && !Intrinsics.m34617b(objM8517B, AbstractC2208f.f7431i) && !Intrinsics.m34617b(objM8517B, AbstractC2208f.f7430h) && !Intrinsics.m34617b(objM8517B, AbstractC2208f.f7433k) && !Intrinsics.m34617b(objM8517B, AbstractC2208f.f7432j) && !Intrinsics.m34617b(objM8517B, AbstractC2208f.m8499z())) {
                        string = objM8517B.toString();
                    }
                }
                if (objM8516A != null) {
                    sb2.append('(' + string + ',' + objM8516A + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            c2214l = (C2214l) c2214l.m10055f();
            if (c2214l == null) {
                break;
            }
            i11 = 0;
        }
        if (StringsKt.m35028i1(sb2) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: A0 */
    protected void m8440A0() {
    }

    /* JADX INFO: renamed from: B0 */
    protected void m8441B0() {
    }

    /* JADX INFO: renamed from: w0 */
    protected void m8460w0() {
    }
}
