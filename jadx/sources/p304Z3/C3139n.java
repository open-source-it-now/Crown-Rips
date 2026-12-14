package p304Z3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p088H3.InterfaceC0855a;

/* JADX INFO: renamed from: Z3.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3139n implements InterfaceC0855a {

    /* JADX INFO: renamed from: g */
    public static final a f11180g = new a(null);

    /* JADX INFO: renamed from: h */
    public static final Executor f11181h = C3128c.f11161c;

    /* JADX INFO: renamed from: i */
    public static final Executor f11182i = C3128c.f11160b;

    /* JADX INFO: renamed from: j */
    private static final C3139n f11183j = new C3139n((Object) null);

    /* JADX INFO: renamed from: k */
    private static final C3139n f11184k = new C3139n(Boolean.TRUE);

    /* JADX INFO: renamed from: l */
    private static final C3139n f11185l = new C3139n(Boolean.FALSE);

    /* JADX INFO: renamed from: m */
    private static final C3139n f11186m = new C3139n(true);

    /* JADX INFO: renamed from: b */
    private boolean f11188b;

    /* JADX INFO: renamed from: c */
    private boolean f11189c;

    /* JADX INFO: renamed from: d */
    private Object f11190d;

    /* JADX INFO: renamed from: e */
    private Exception f11191e;

    /* JADX INFO: renamed from: a */
    private final Object f11187a = new Object();

    /* JADX INFO: renamed from: f */
    private final List f11192f = new ArrayList();

    /* JADX INFO: renamed from: Z3.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final void m12224i(Callable callable, final C3140o c3140o) {
            InterfaceC3126a interfaceC3126a = new InterfaceC3126a() { // from class: Z3.j
                @Override // p304Z3.InterfaceC3126a
                /* JADX INFO: renamed from: b */
                public final Object mo11443b(C3139n c3139n) {
                    return C3139n.a.m12225j(c3140o, c3139n);
                }
            };
            try {
                C3139n c3139n = (C3139n) callable.call();
                synchronized (c3139n.f11187a) {
                    try {
                        if (c3139n.m12213u()) {
                            Intrinsics.m34619d(c3139n);
                            interfaceC3126a.mo11443b(c3139n);
                        } else {
                            c3139n.f11192f.add(interfaceC3126a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (CancellationException unused) {
                c3140o.m12236b();
            } catch (Exception e10) {
                c3140o.m12237c(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final Unit m12225j(C3140o c3140o, C3139n task) {
            Intrinsics.checkNotNullParameter(task, "task");
            if (task.m12212t()) {
                c3140o.m12236b();
            } else if (task.m12214v()) {
                c3140o.m12237c(task.m12210r());
            } else {
                c3140o.m12238d(task.m12211s());
            }
            return Unit.f30640a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public final void m12226l(final C3140o c3140o, final InterfaceC3126a interfaceC3126a, final C3139n c3139n, Executor executor) {
            try {
                executor.execute(new Runnable() { // from class: Z3.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3139n.a.m12227m(interfaceC3126a, c3139n, c3140o);
                    }
                });
            } catch (Exception e10) {
                c3140o.m12237c(new C3127b(e10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final void m12227m(InterfaceC3126a interfaceC3126a, C3139n c3139n, final C3140o c3140o) {
            try {
                C3139n c3139n2 = (C3139n) interfaceC3126a.mo11443b(c3139n);
                if (c3139n2 == null) {
                    c3140o.m12238d(null);
                } else {
                    C3139n.m12198m(c3139n2, new InterfaceC3126a() { // from class: Z3.l
                        @Override // p304Z3.InterfaceC3126a
                        /* JADX INFO: renamed from: b */
                        public final Object mo11443b(C3139n c3139n3) {
                            return C3139n.a.m12228n(c3140o, c3139n3);
                        }
                    }, null, 2, null);
                }
            } catch (CancellationException unused) {
                c3140o.m12236b();
            } catch (Exception e10) {
                c3140o.m12237c(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final Unit m12228n(C3140o c3140o, C3139n task) {
            Intrinsics.checkNotNullParameter(task, "task");
            if (task.m12212t()) {
                c3140o.m12236b();
            } else if (task.m12214v()) {
                c3140o.m12237c(task.m12210r());
            } else {
                c3140o.m12238d(task.m12211s());
            }
            return Unit.f30640a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public final void m12229o(final C3140o c3140o, final InterfaceC3126a interfaceC3126a, final C3139n c3139n, Executor executor) {
            try {
                executor.execute(new Runnable() { // from class: Z3.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3139n.a.m12230p(interfaceC3126a, c3139n, c3140o);
                    }
                });
            } catch (Exception e10) {
                c3140o.m12237c(new C3127b(e10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final void m12230p(InterfaceC3126a interfaceC3126a, C3139n c3139n, C3140o c3140o) {
            try {
                c3140o.m12238d(interfaceC3126a.mo11443b(c3139n));
            } catch (CancellationException unused) {
                c3140o.m12236b();
            } catch (Exception e10) {
                c3140o.m12237c(e10);
            }
        }

        /* JADX INFO: renamed from: h */
        public final C3139n m12231h(final Callable callable, Executor executor) {
            Intrinsics.checkNotNullParameter(callable, "callable");
            Intrinsics.checkNotNullParameter(executor, "executor");
            final C3140o c3140o = new C3140o();
            try {
                executor.execute(new Runnable() { // from class: Z3.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C3139n.a.m12224i(callable, c3140o);
                    }
                });
            } catch (Exception e10) {
                c3140o.m12237c(new C3127b(e10));
            }
            return c3140o.m12235a();
        }

        /* JADX INFO: renamed from: k */
        public final C3139n m12232k() {
            C3139n c3139n = C3139n.f11186m;
            Intrinsics.m34620e(c3139n, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.cancelled>");
            return c3139n;
        }

        /* JADX INFO: renamed from: q */
        public final C3139n m12233q(Exception exc) {
            C3140o c3140o = new C3140o();
            c3140o.m12237c(exc);
            return c3140o.m12235a();
        }

        /* JADX INFO: renamed from: r */
        public final C3139n m12234r(Object obj) {
            if (obj == null) {
                C3139n c3139n = C3139n.f11183j;
                Intrinsics.m34620e(c3139n, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.forResult>");
                return c3139n;
            }
            if (obj instanceof Boolean) {
                C3139n c3139n2 = ((Boolean) obj).booleanValue() ? C3139n.f11184k : C3139n.f11185l;
                Intrinsics.m34620e(c3139n2, "null cannot be cast to non-null type com.facebook.react.runtime.internal.bolts.Task<TResult of com.facebook.react.runtime.internal.bolts.Task.Companion.forResult>");
                return c3139n2;
            }
            C3140o c3140o = new C3140o();
            c3140o.m12238d(obj);
            return c3140o.m12235a();
        }

        private a() {
        }
    }

    public C3139n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final C3139n m12184A(InterfaceC3126a interfaceC3126a, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.m12212t()) {
            return f11180g.m12232k();
        }
        return task.m12214v() ? f11180g.m12233q(task.m12210r()) : m12198m(task, interfaceC3126a, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final C3139n m12185C(InterfaceC3126a interfaceC3126a, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.m12212t()) {
            return f11180g.m12232k();
        }
        return task.m12214v() ? f11180g.m12233q(task.m12210r()) : m12200p(task, interfaceC3126a, null, 2, null);
    }

    /* JADX INFO: renamed from: D */
    private final void m12186D() {
        synchronized (this.f11187a) {
            Iterator it = this.f11192f.iterator();
            while (it.hasNext()) {
                try {
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f11192f.clear();
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ C3139n m12198m(C3139n c3139n, InterfaceC3126a interfaceC3126a, Executor executor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = f11181h;
        }
        return c3139n.m12208l(interfaceC3126a, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m12199n(C3140o c3140o, InterfaceC3126a interfaceC3126a, Executor executor, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        f11180g.m12229o(c3140o, interfaceC3126a, task, executor);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ C3139n m12200p(C3139n c3139n, InterfaceC3126a interfaceC3126a, Executor executor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = f11181h;
        }
        return c3139n.m12209o(interfaceC3126a, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m12201q(C3140o c3140o, InterfaceC3126a interfaceC3126a, Executor executor, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        f11180g.m12226l(c3140o, interfaceC3126a, task, executor);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final C3139n m12202x(C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.m12212t()) {
            return f11180g.m12232k();
        }
        return task.m12214v() ? f11180g.m12233q(task.m12210r()) : f11183j;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ C3139n m12203z(C3139n c3139n, InterfaceC3126a interfaceC3126a, Executor executor, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = f11181h;
        }
        return c3139n.m12216y(interfaceC3126a, executor);
    }

    /* JADX INFO: renamed from: B */
    public final C3139n m12204B(final InterfaceC3126a continuation, Executor executor) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return m12209o(new InterfaceC3126a() { // from class: Z3.g
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return C3139n.m12185C(continuation, c3139n);
            }
        }, executor);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m12205E() {
        synchronized (this.f11187a) {
            if (this.f11188b) {
                return false;
            }
            this.f11188b = true;
            this.f11189c = true;
            this.f11187a.notifyAll();
            m12186D();
            return true;
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m12206F(Exception exc) {
        synchronized (this.f11187a) {
            if (this.f11188b) {
                return false;
            }
            this.f11188b = true;
            this.f11191e = exc;
            this.f11187a.notifyAll();
            m12186D();
            return true;
        }
    }

    /* JADX INFO: renamed from: G */
    public final boolean m12207G(Object obj) {
        synchronized (this.f11187a) {
            if (this.f11188b) {
                return false;
            }
            this.f11188b = true;
            this.f11190d = obj;
            this.f11187a.notifyAll();
            m12186D();
            return true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final C3139n m12208l(final InterfaceC3126a continuation, final Executor executor) {
        boolean zM12213u;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        final C3140o c3140o = new C3140o();
        synchronized (this.f11187a) {
            try {
                zM12213u = m12213u();
                if (!zM12213u) {
                    this.f11192f.add(new InterfaceC3126a() { // from class: Z3.h
                        @Override // p304Z3.InterfaceC3126a
                        /* JADX INFO: renamed from: b */
                        public final Object mo11443b(C3139n c3139n) {
                            return C3139n.m12199n(c3140o, continuation, executor, c3139n);
                        }
                    });
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM12213u) {
            f11180g.m12229o(c3140o, continuation, this, executor);
        }
        return c3140o.m12235a();
    }

    /* JADX INFO: renamed from: o */
    public final C3139n m12209o(final InterfaceC3126a continuation, final Executor executor) {
        boolean zM12213u;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        final C3140o c3140o = new C3140o();
        synchronized (this.f11187a) {
            try {
                zM12213u = m12213u();
                if (!zM12213u) {
                    this.f11192f.add(new InterfaceC3126a() { // from class: Z3.e
                        @Override // p304Z3.InterfaceC3126a
                        /* JADX INFO: renamed from: b */
                        public final Object mo11443b(C3139n c3139n) {
                            return C3139n.m12201q(c3140o, continuation, executor, c3139n);
                        }
                    });
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM12213u) {
            f11180g.m12226l(c3140o, continuation, this, executor);
        }
        return c3140o.m12235a();
    }

    /* JADX INFO: renamed from: r */
    public Exception m12210r() {
        Exception exc;
        synchronized (this.f11187a) {
            exc = this.f11191e;
        }
        return exc;
    }

    /* JADX INFO: renamed from: s */
    public Object m12211s() {
        Object obj;
        synchronized (this.f11187a) {
            obj = this.f11190d;
        }
        return obj;
    }

    /* JADX INFO: renamed from: t */
    public boolean m12212t() {
        boolean z10;
        synchronized (this.f11187a) {
            z10 = this.f11189c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: u */
    public boolean m12213u() {
        boolean z10;
        synchronized (this.f11187a) {
            z10 = this.f11188b;
        }
        return z10;
    }

    /* JADX INFO: renamed from: v */
    public boolean m12214v() {
        boolean z10;
        synchronized (this.f11187a) {
            z10 = m12210r() != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: w */
    public final C3139n m12215w() {
        return m12200p(this, new InterfaceC3126a() { // from class: Z3.d
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return C3139n.m12202x(c3139n);
            }
        }, null, 2, null);
    }

    /* JADX INFO: renamed from: y */
    public final C3139n m12216y(final InterfaceC3126a continuation, Executor executor) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        Intrinsics.checkNotNullParameter(executor, "executor");
        return m12209o(new InterfaceC3126a() { // from class: Z3.f
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return C3139n.m12184A(continuation, c3139n);
            }
        }, executor);
    }

    private C3139n(Object obj) {
        m12207G(obj);
    }

    private C3139n(boolean z10) {
        if (z10) {
            m12205E();
        } else {
            m12207G(null);
        }
    }
}
