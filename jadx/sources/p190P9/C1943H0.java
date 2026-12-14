package p190P9;

import android.support.v4.media.session.AbstractC3267b;
import androidx.concurrent.futures.AbstractC3507b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8002k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8091i;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p250U9.C2601p;
import p286X9.C2880b;
import p286X9.C2882d;
import p286X9.InterfaceC2879a;
import p286X9.InterfaceC2881c;
import p286X9.InterfaceC2883e;
import p462l8.AbstractC8196a;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: P9.H0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1943H0 implements InterfaceC1931B0, InterfaceC2031w, InterfaceC1961Q0 {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6898a = AtomicReferenceFieldUpdater.newUpdater(C1943H0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6899b = AtomicReferenceFieldUpdater.newUpdater(C1943H0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: P9.H0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends C2017p {

        /* JADX INFO: renamed from: o */
        private final C1943H0 f6900o;

        public a(InterfaceC8486c interfaceC8486c, C1943H0 c1943h0) {
            super(interfaceC8486c, 1);
            this.f6900o = c1943h0;
        }

        @Override // p190P9.C2017p
        /* JADX INFO: renamed from: K */
        protected String mo7598K() {
            return "AwaitContinuation";
        }

        @Override // p190P9.C2017p
        /* JADX INFO: renamed from: w */
        public Throwable mo7599w(InterfaceC1931B0 interfaceC1931B0) {
            Throwable thM7607e;
            Object objM7581W = this.f6900o.m7581W();
            if (!(objM7581W instanceof c) || (thM7607e = ((c) objM7581W).m7607e()) == null) {
                return objM7581W instanceof C1932C ? ((C1932C) objM7581W).f6892a : interfaceC1931B0.getCancellationException();
            }
            return thM7607e;
        }
    }

    /* JADX INFO: renamed from: P9.H0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractC1941G0 {

        /* JADX INFO: renamed from: e */
        private final C1943H0 f6901e;

        /* JADX INFO: renamed from: f */
        private final c f6902f;

        /* JADX INFO: renamed from: i */
        private final C2029v f6903i;

        /* JADX INFO: renamed from: n */
        private final Object f6904n;

        public b(C1943H0 c1943h0, c cVar, C2029v c2029v, Object obj) {
            this.f6901e = c1943h0;
            this.f6902f = cVar;
            this.f6903i = c2029v;
            this.f6904n = obj;
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: v */
        public boolean mo7481v() {
            return false;
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: w */
        public void mo7482w(Throwable th) {
            this.f6901e.m7542K(this.f6902f, this.f6903i, this.f6904n);
        }
    }

    /* JADX INFO: renamed from: P9.H0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements InterfaceC2034x0 {

        /* JADX INFO: renamed from: b */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f6905b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f6906c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f6907d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a */
        private final C1953M0 f6908a;

        public c(C1953M0 c1953m0, boolean z10, Throwable th) {
            this.f6908a = c1953m0;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        /* JADX INFO: renamed from: c */
        private final ArrayList m7600c() {
            return new ArrayList(4);
        }

        /* JADX INFO: renamed from: d */
        private final Object m7601d() {
            return f6907d.get(this);
        }

        /* JADX INFO: renamed from: n */
        private final void m7605n(Object obj) {
            f6907d.set(this, obj);
        }

        /* JADX INFO: renamed from: a */
        public final void m7606a(Throwable th) {
            Throwable thM7607e = m7607e();
            if (thM7607e == null) {
                m7613o(th);
                return;
            }
            if (th == thM7607e) {
                return;
            }
            Object objM7601d = m7601d();
            if (objM7601d == null) {
                m7605n(th);
                return;
            }
            if (objM7601d instanceof Throwable) {
                if (th == objM7601d) {
                    return;
                }
                ArrayList arrayListM7600c = m7600c();
                arrayListM7600c.add(objM7601d);
                arrayListM7600c.add(th);
                m7605n(arrayListM7600c);
                return;
            }
            if (objM7601d instanceof ArrayList) {
                ((ArrayList) objM7601d).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + objM7601d).toString());
        }

        @Override // p190P9.InterfaceC2034x0
        /* JADX INFO: renamed from: b */
        public C1953M0 mo7530b() {
            return this.f6908a;
        }

        /* JADX INFO: renamed from: e */
        public final Throwable m7607e() {
            return (Throwable) f6906c.get(this);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m7608i() {
            return m7607e() != null;
        }

        @Override // p190P9.InterfaceC2034x0
        public boolean isActive() {
            return m7607e() == null;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m7609j() {
            return f6905b.get(this) == 1;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m7610k() {
            return m7601d() == AbstractC1945I0.f6923e;
        }

        /* JADX INFO: renamed from: l */
        public final List m7611l(Throwable th) {
            ArrayList arrayListM7600c;
            Object objM7601d = m7601d();
            if (objM7601d == null) {
                arrayListM7600c = m7600c();
            } else if (objM7601d instanceof Throwable) {
                ArrayList arrayListM7600c2 = m7600c();
                arrayListM7600c2.add(objM7601d);
                arrayListM7600c = arrayListM7600c2;
            } else {
                if (!(objM7601d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM7601d).toString());
                }
                arrayListM7600c = (ArrayList) objM7601d;
            }
            Throwable thM7607e = m7607e();
            if (thM7607e != null) {
                arrayListM7600c.add(0, thM7607e);
            }
            if (th != null && !Intrinsics.m34617b(th, thM7607e)) {
                arrayListM7600c.add(th);
            }
            m7605n(AbstractC1945I0.f6923e);
            return arrayListM7600c;
        }

        /* JADX INFO: renamed from: m */
        public final void m7612m(boolean z10) {
            f6905b.set(this, z10 ? 1 : 0);
        }

        /* JADX INFO: renamed from: o */
        public final void m7613o(Throwable th) {
            f6906c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + m7608i() + ", completing=" + m7609j() + ", rootCause=" + m7607e() + ", exceptions=" + m7601d() + ", list=" + mo7530b() + ']';
        }
    }

    /* JADX INFO: renamed from: P9.H0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class d extends AbstractC1941G0 {
        public d(InterfaceC2883e interfaceC2883e) {
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: v */
        public boolean mo7481v() {
            return false;
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: w */
        public void mo7482w(Throwable th) {
            Object objM7581W = C1943H0.this.m7581W();
            if (!(objM7581W instanceof C1932C)) {
                AbstractC1945I0.m7638h(objM7581W);
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: P9.H0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class e extends AbstractC1941G0 {
        public e(InterfaceC2883e interfaceC2883e) {
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: v */
        public boolean mo7481v() {
            return false;
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: w */
        public void mo7482w(Throwable th) {
            Unit unit = Unit.f30640a;
            throw null;
        }
    }

    /* JADX INFO: renamed from: P9.H0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC8002k implements Function2 {

        /* JADX INFO: renamed from: b */
        Object f6911b;

        /* JADX INFO: renamed from: c */
        Object f6912c;

        /* JADX INFO: renamed from: d */
        int f6913d;

        /* JADX INFO: renamed from: e */
        private /* synthetic */ Object f6914e;

        f(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC8091i abstractC8091i, InterfaceC8486c interfaceC8486c) {
            return ((f) create(abstractC8091i, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            f fVar = C1943H0.this.new f(interfaceC8486c);
            fVar.f6914e = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p512p8.AbstractC8638b.m37196e()
                int r1 = r5.f6913d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f6912c
                U9.p r1 = (p250U9.C2601p) r1
                java.lang.Object r3 = r5.f6911b
                U9.o r3 = (p250U9.AbstractC2600o) r3
                java.lang.Object r4 = r5.f6914e
                kotlin.sequences.i r4 = (kotlin.sequences.AbstractC8091i) r4
                p462l8.AbstractC8209n.m35242b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L26:
                p462l8.AbstractC8209n.m35242b(r6)
                goto L86
            L2a:
                p462l8.AbstractC8209n.m35242b(r6)
                java.lang.Object r6 = r5.f6914e
                kotlin.sequences.i r6 = (kotlin.sequences.AbstractC8091i) r6
                P9.H0 r1 = p190P9.C1943H0.this
                java.lang.Object r1 = r1.m7581W()
                boolean r4 = r1 instanceof p190P9.C2029v
                if (r4 == 0) goto L48
                P9.v r1 = (p190P9.C2029v) r1
                P9.w r1 = r1.f7022e
                r5.f6913d = r3
                java.lang.Object r5 = r6.mo34764g(r1, r5)
                if (r5 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof p190P9.InterfaceC2034x0
                if (r3 == 0) goto L86
                P9.x0 r1 = (p190P9.InterfaceC2034x0) r1
                P9.M0 r1 = r1.mo7530b()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.m10102k()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                kotlin.jvm.internal.Intrinsics.m34620e(r3, r4)
                U9.p r3 = (p250U9.C2601p) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = kotlin.jvm.internal.Intrinsics.m34617b(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof p190P9.C2029v
                if (r6 == 0) goto L81
                r6 = r1
                P9.v r6 = (p190P9.C2029v) r6
                P9.w r6 = r6.f7022e
                r5.f6914e = r4
                r5.f6911b = r3
                r5.f6912c = r1
                r5.f6913d = r2
                java.lang.Object r6 = r4.mo34764g(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                U9.p r1 = r1.m10103l()
                goto L63
            L86:
                kotlin.Unit r5 = kotlin.Unit.f30640a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p190P9.C1943H0.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: P9.H0$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class g extends AbstractC8029k implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        public static final g f6916a = new g();

        g() {
            super(3, C1943H0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7615b(C1943H0 c1943h0, InterfaceC2883e interfaceC2883e, Object obj) {
            c1943h0.m7558o0(interfaceC2883e, obj);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            AbstractC3267b.m12643a(obj2);
            m7615b((C1943H0) obj, null, obj3);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: P9.H0$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class h extends AbstractC8029k implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        public static final h f6917a = new h();

        h() {
            super(3, C1943H0.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(C1943H0 c1943h0, Object obj, Object obj2) {
            return c1943h0.m7557n0(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: P9.H0$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class i extends AbstractC8029k implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        public static final i f6918a = new i();

        i() {
            super(3, C1943H0.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7617b(C1943H0 c1943h0, InterfaceC2883e interfaceC2883e, Object obj) {
            c1943h0.m7565u0(interfaceC2883e, obj);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            AbstractC3267b.m12643a(obj2);
            m7617b((C1943H0) obj, null, obj3);
            return Unit.f30640a;
        }
    }

    public C1943H0(boolean z10) {
        this._state$volatile = z10 ? AbstractC1945I0.f6925g : AbstractC1945I0.f6924f;
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ CancellationException m7533B0(C1943H0 c1943h0, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return c1943h0.m7570A0(th, str);
    }

    /* JADX INFO: renamed from: D0 */
    private final boolean m7534D0(InterfaceC2034x0 interfaceC2034x0, Object obj) throws Throwable {
        if (!AbstractC3507b.m14233a(f6898a, this, interfaceC2034x0, AbstractC1945I0.m7637g(obj))) {
            return false;
        }
        m7591p0(null);
        mo7592q0(obj);
        m7541J(interfaceC2034x0, obj);
        return true;
    }

    /* JADX INFO: renamed from: E0 */
    private final boolean m7535E0(InterfaceC2034x0 interfaceC2034x0, Throwable th) throws Throwable {
        C1953M0 c1953m0M7547T = m7547T(interfaceC2034x0);
        if (c1953m0M7547T == null) {
            return false;
        }
        if (!AbstractC3507b.m14233a(f6898a, this, interfaceC2034x0, new c(c1953m0M7547T, false, th))) {
            return false;
        }
        m7554l0(c1953m0M7547T, th);
        return true;
    }

    /* JADX INFO: renamed from: F */
    private final Object m7536F(Object obj) {
        Object objM7537F0;
        do {
            Object objM7581W = m7581W();
            if (!(objM7581W instanceof InterfaceC2034x0) || ((objM7581W instanceof c) && ((c) objM7581W).m7609j())) {
                return AbstractC1945I0.f6919a;
            }
            objM7537F0 = m7537F0(objM7581W, new C1932C(m7543L(obj), false, 2, null));
        } while (objM7537F0 == AbstractC1945I0.f6921c);
        return objM7537F0;
    }

    /* JADX INFO: renamed from: F0 */
    private final Object m7537F0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC2034x0)) {
            return AbstractC1945I0.f6919a;
        }
        if ((!(obj instanceof C2008k0) && !(obj instanceof AbstractC1941G0)) || (obj instanceof C2029v) || (obj2 instanceof C1932C)) {
            return m7539G0((InterfaceC2034x0) obj, obj2);
        }
        return m7534D0((InterfaceC2034x0) obj, obj2) ? obj2 : AbstractC1945I0.f6921c;
    }

    /* JADX INFO: renamed from: G */
    private final boolean m7538G(Throwable th) {
        if (mo7586d0()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        InterfaceC2027u interfaceC2027uM7580V = m7580V();
        if (interfaceC2027uM7580V == null || interfaceC2027uM7580V == C1957O0.f6934a) {
            return z10;
        }
        return interfaceC2027uM7580V.mo7653c(th) || z10;
    }

    /* JADX INFO: renamed from: G0 */
    private final Object m7539G0(InterfaceC2034x0 interfaceC2034x0, Object obj) throws Throwable {
        C1953M0 c1953m0M7547T = m7547T(interfaceC2034x0);
        if (c1953m0M7547T == null) {
            return AbstractC1945I0.f6921c;
        }
        c cVar = interfaceC2034x0 instanceof c ? (c) interfaceC2034x0 : null;
        if (cVar == null) {
            cVar = new c(c1953m0M7547T, false, null);
        }
        C8009E c8009e = new C8009E();
        synchronized (cVar) {
            if (cVar.m7609j()) {
                return AbstractC1945I0.f6919a;
            }
            cVar.m7612m(true);
            if (cVar != interfaceC2034x0 && !AbstractC3507b.m14233a(f6898a, this, interfaceC2034x0, cVar)) {
                return AbstractC1945I0.f6921c;
            }
            boolean zM7608i = cVar.m7608i();
            C1932C c1932c = obj instanceof C1932C ? (C1932C) obj : null;
            if (c1932c != null) {
                cVar.m7606a(c1932c.f6892a);
            }
            Throwable thM7607e = zM7608i ? null : cVar.m7607e();
            c8009e.f30725a = thM7607e;
            Unit unit = Unit.f30640a;
            if (thM7607e != null) {
                m7554l0(c1953m0M7547T, thM7607e);
            }
            C2029v c2029vM7553k0 = m7553k0(c1953m0M7547T);
            if (c2029vM7553k0 != null && m7540H0(cVar, c2029vM7553k0, obj)) {
                return AbstractC1945I0.f6920b;
            }
            c1953m0M7547T.m10101g(2);
            C2029v c2029vM7553k1 = m7553k0(c1953m0M7547T);
            return (c2029vM7553k1 == null || !m7540H0(cVar, c2029vM7553k1, obj)) ? m7544M(cVar, obj) : AbstractC1945I0.f6920b;
        }
    }

    /* JADX INFO: renamed from: H0 */
    private final boolean m7540H0(c cVar, C2029v c2029v, Object obj) {
        while (AbstractC1937E0.m7514k(c2029v.f7022e, false, new b(this, cVar, c2029v, obj)) == C1957O0.f6934a) {
            c2029v = m7553k0(c2029v);
            if (c2029v == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: J */
    private final void m7541J(InterfaceC2034x0 interfaceC2034x0, Object obj) throws Throwable {
        InterfaceC2027u interfaceC2027uM7580V = m7580V();
        if (interfaceC2027uM7580V != null) {
            interfaceC2027uM7580V.mo7529a();
            m7595w0(C1957O0.f6934a);
        }
        C1932C c1932c = obj instanceof C1932C ? (C1932C) obj : null;
        Throwable th = c1932c != null ? c1932c.f6892a : null;
        if (!(interfaceC2034x0 instanceof AbstractC1941G0)) {
            C1953M0 c1953m0Mo7530b = interfaceC2034x0.mo7530b();
            if (c1953m0Mo7530b != null) {
                m7555m0(c1953m0Mo7530b, th);
                return;
            }
            return;
        }
        try {
            ((AbstractC1941G0) interfaceC2034x0).mo7482w(th);
        } catch (Throwable th2) {
            mo7583a0(new C1934D("Exception in completion handler " + interfaceC2034x0 + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m7542K(c cVar, C2029v c2029v, Object obj) {
        C2029v c2029vM7553k0 = m7553k0(c2029v);
        if (c2029vM7553k0 == null || !m7540H0(cVar, c2029vM7553k0, obj)) {
            cVar.mo7530b().m10101g(2);
            C2029v c2029vM7553k1 = m7553k0(c2029v);
            if (c2029vM7553k1 == null || !m7540H0(cVar, c2029vM7553k1, obj)) {
                mo7596x(m7544M(cVar, obj));
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private final Throwable m7543L(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C1933C0(mo7576H(), null, this) : th;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC1961Q0) obj).mo7571B();
    }

    /* JADX INFO: renamed from: M */
    private final Object m7544M(c cVar, Object obj) throws Throwable {
        boolean zM7608i;
        Throwable thM7546P;
        C1932C c1932c = obj instanceof C1932C ? (C1932C) obj : null;
        Throwable th = c1932c != null ? c1932c.f6892a : null;
        synchronized (cVar) {
            zM7608i = cVar.m7608i();
            List listM7611l = cVar.m7611l(th);
            thM7546P = m7546P(cVar, listM7611l);
            if (thM7546P != null) {
                m7566w(thM7546P, listM7611l);
            }
        }
        if (thM7546P != null && thM7546P != th) {
            obj = new C1932C(thM7546P, false, 2, null);
        }
        if (thM7546P != null && (m7538G(thM7546P) || mo7582Z(thM7546P))) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C1932C) obj).m7496c();
        }
        if (!zM7608i) {
            m7591p0(thM7546P);
        }
        mo7592q0(obj);
        AbstractC3507b.m14233a(f6898a, this, cVar, AbstractC1945I0.m7637g(obj));
        m7541J(cVar, obj);
        return obj;
    }

    /* JADX INFO: renamed from: O */
    private final Throwable m7545O(Object obj) {
        C1932C c1932c = obj instanceof C1932C ? (C1932C) obj : null;
        if (c1932c != null) {
            return c1932c.f6892a;
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    private final Throwable m7546P(c cVar, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.m7608i()) {
                return new C1933C0(mo7576H(), null, this);
            }
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) list.get(0);
        if (th2 instanceof C1981a1) {
            for (Object obj2 : list) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof C1981a1)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* JADX INFO: renamed from: T */
    private final C1953M0 m7547T(InterfaceC2034x0 interfaceC2034x0) {
        C1953M0 c1953m0Mo7530b = interfaceC2034x0.mo7530b();
        if (c1953m0Mo7530b != null) {
            return c1953m0Mo7530b;
        }
        if (interfaceC2034x0 instanceof C2008k0) {
            return new C1953M0();
        }
        if (interfaceC2034x0 instanceof AbstractC1941G0) {
            m7563t0((AbstractC1941G0) interfaceC2034x0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC2034x0).toString());
    }

    /* JADX INFO: renamed from: e0 */
    private final boolean m7550e0() {
        Object objM7581W;
        do {
            objM7581W = m7581W();
            if (!(objM7581W instanceof InterfaceC2034x0)) {
                return false;
            }
        } while (m7567y0(objM7581W) < 0);
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    private final Object m7551f0(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        AbstractC2021r.m7835a(c2017p, AbstractC1939F0.m7527l(this, false, new C1964S0(c2017p), 1, null));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    /* JADX INFO: renamed from: g0 */
    private final Object m7552g0(Object obj) throws Throwable {
        Throwable thM7543L = null;
        while (true) {
            Object objM7581W = m7581W();
            if (objM7581W instanceof c) {
                synchronized (objM7581W) {
                    if (((c) objM7581W).m7610k()) {
                        return AbstractC1945I0.f6922d;
                    }
                    boolean zM7608i = ((c) objM7581W).m7608i();
                    if (obj != null || !zM7608i) {
                        if (thM7543L == null) {
                            thM7543L = m7543L(obj);
                        }
                        ((c) objM7581W).m7606a(thM7543L);
                    }
                    Throwable thM7607e = zM7608i ? null : ((c) objM7581W).m7607e();
                    if (thM7607e != null) {
                        m7554l0(((c) objM7581W).mo7530b(), thM7607e);
                    }
                    return AbstractC1945I0.f6919a;
                }
            }
            if (!(objM7581W instanceof InterfaceC2034x0)) {
                return AbstractC1945I0.f6922d;
            }
            if (thM7543L == null) {
                thM7543L = m7543L(obj);
            }
            InterfaceC2034x0 interfaceC2034x0 = (InterfaceC2034x0) objM7581W;
            if (!interfaceC2034x0.isActive()) {
                Object objM7537F0 = m7537F0(objM7581W, new C1932C(thM7543L, false, 2, null));
                if (objM7537F0 == AbstractC1945I0.f6919a) {
                    throw new IllegalStateException(("Cannot happen in " + objM7581W).toString());
                }
                if (objM7537F0 != AbstractC1945I0.f6921c) {
                    return objM7537F0;
                }
            } else if (m7535E0(interfaceC2034x0, thM7543L)) {
                return AbstractC1945I0.f6919a;
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    private final C2029v m7553k0(C2601p c2601p) {
        while (c2601p.mo10090q()) {
            c2601p = c2601p.m10104m();
        }
        while (true) {
            c2601p = c2601p.m10103l();
            if (!c2601p.mo10090q()) {
                if (c2601p instanceof C2029v) {
                    return (C2029v) c2601p;
                }
                if (c2601p instanceof C1953M0) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    private final void m7554l0(C1953M0 c1953m0, Throwable th) throws Throwable {
        m7591p0(th);
        c1953m0.m10101g(4);
        Object objM10102k = c1953m0.m10102k();
        Intrinsics.m34620e(objM10102k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C1934D c1934d = null;
        for (C2601p c2601pM10103l = (C2601p) objM10102k; !Intrinsics.m34617b(c2601pM10103l, c1953m0); c2601pM10103l = c2601pM10103l.m10103l()) {
            if ((c2601pM10103l instanceof AbstractC1941G0) && ((AbstractC1941G0) c2601pM10103l).mo7481v()) {
                try {
                    ((AbstractC1941G0) c2601pM10103l).mo7482w(th);
                } catch (Throwable th2) {
                    if (c1934d != null) {
                        AbstractC8196a.m35223a(c1934d, th2);
                    } else {
                        c1934d = new C1934D("Exception in completion handler " + c2601pM10103l + " for " + this, th2);
                        Unit unit = Unit.f30640a;
                    }
                }
            }
        }
        if (c1934d != null) {
            mo7583a0(c1934d);
        }
        m7538G(th);
    }

    /* JADX INFO: renamed from: m0 */
    private final void m7555m0(C1953M0 c1953m0, Throwable th) throws Throwable {
        c1953m0.m10101g(1);
        Object objM10102k = c1953m0.m10102k();
        Intrinsics.m34620e(objM10102k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C1934D c1934d = null;
        for (C2601p c2601pM10103l = (C2601p) objM10102k; !Intrinsics.m34617b(c2601pM10103l, c1953m0); c2601pM10103l = c2601pM10103l.m10103l()) {
            if (c2601pM10103l instanceof AbstractC1941G0) {
                try {
                    ((AbstractC1941G0) c2601pM10103l).mo7482w(th);
                } catch (Throwable th2) {
                    if (c1934d != null) {
                        AbstractC8196a.m35223a(c1934d, th2);
                    } else {
                        c1934d = new C1934D("Exception in completion handler " + c2601pM10103l + " for " + this, th2);
                        Unit unit = Unit.f30640a;
                    }
                }
            }
        }
        if (c1934d != null) {
            mo7583a0(c1934d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final Object m7557n0(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof C1932C) {
            throw ((C1932C) obj2).f6892a;
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final void m7558o0(InterfaceC2883e interfaceC2883e, Object obj) {
        Object objM7581W;
        do {
            objM7581W = m7581W();
            if (!(objM7581W instanceof InterfaceC2034x0)) {
                if (!(objM7581W instanceof C1932C)) {
                    objM7581W = AbstractC1945I0.m7638h(objM7581W);
                }
                interfaceC2883e.m11240b(objM7581W);
                return;
            }
        } while (m7567y0(objM7581W) < 0);
        interfaceC2883e.m11239a(AbstractC1939F0.m7527l(this, false, new d(interfaceC2883e), 1, null));
    }

    /* JADX INFO: renamed from: s0 */
    private final void m7561s0(C2008k0 c2008k0) {
        C1953M0 c1953m0 = new C1953M0();
        Object c2032w0 = c1953m0;
        if (!c2008k0.isActive()) {
            c2032w0 = new C2032w0(c1953m0);
        }
        AbstractC3507b.m14233a(f6898a, this, c2008k0, c2032w0);
    }

    /* JADX INFO: renamed from: t0 */
    private final void m7563t0(AbstractC1941G0 abstractC1941G0) {
        abstractC1941G0.m10100f(new C1953M0());
        AbstractC3507b.m14233a(f6898a, this, abstractC1941G0, abstractC1941G0.m10103l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final void m7565u0(InterfaceC2883e interfaceC2883e, Object obj) {
        if (m7550e0()) {
            interfaceC2883e.m11239a(AbstractC1939F0.m7527l(this, false, new e(interfaceC2883e), 1, null));
        } else {
            interfaceC2883e.m11240b(Unit.f30640a);
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m7566w(Throwable th, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Throwable th2 = (Throwable) it.next();
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                AbstractC8196a.m35223a(th, th2);
            }
        }
    }

    /* JADX INFO: renamed from: y0 */
    private final int m7567y0(Object obj) {
        if (obj instanceof C2008k0) {
            if (((C2008k0) obj).isActive()) {
                return 0;
            }
            if (!AbstractC3507b.m14233a(f6898a, this, obj, AbstractC1945I0.f6925g)) {
                return -1;
            }
            mo7593r0();
            return 1;
        }
        if (!(obj instanceof C2032w0)) {
            return 0;
        }
        if (!AbstractC3507b.m14233a(f6898a, this, obj, ((C2032w0) obj).mo7530b())) {
            return -1;
        }
        mo7593r0();
        return 1;
    }

    /* JADX INFO: renamed from: z */
    private final Object m7568z(InterfaceC8486c interfaceC8486c) {
        a aVar = new a(AbstractC8638b.m37194c(interfaceC8486c), this);
        aVar.m7819E();
        AbstractC2021r.m7835a(aVar, AbstractC1939F0.m7527l(this, false, new C1962R0(aVar), 1, null));
        Object objM7829y = aVar.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: z0 */
    private final String m7569z0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC2034x0) {
                return ((InterfaceC2034x0) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof C1932C ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.m7608i()) {
            return "Cancelling";
        }
        return cVar.m7609j() ? "Completing" : "Active";
    }

    /* JADX INFO: renamed from: A0 */
    protected final CancellationException m7570A0(Throwable th, String str) {
        CancellationException c1933c0 = th instanceof CancellationException ? (CancellationException) th : null;
        if (c1933c0 == null) {
            if (str == null) {
                str = mo7576H();
            }
            c1933c0 = new C1933C0(str, th, this);
        }
        return c1933c0;
    }

    @Override // p190P9.InterfaceC1961Q0
    /* JADX INFO: renamed from: B */
    public CancellationException mo7571B() {
        Throwable thM7607e;
        Object objM7581W = m7581W();
        if (objM7581W instanceof c) {
            thM7607e = ((c) objM7581W).m7607e();
        } else if (objM7581W instanceof C1932C) {
            thM7607e = ((C1932C) objM7581W).f6892a;
        } else {
            if (objM7581W instanceof InterfaceC2034x0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM7581W).toString());
            }
            thM7607e = null;
        }
        CancellationException cancellationException = thM7607e instanceof CancellationException ? (CancellationException) thM7607e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new C1933C0("Parent job is " + m7569z0(objM7581W), thM7607e, this);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m7572C(Throwable th) {
        return m7574D(th);
    }

    /* JADX INFO: renamed from: C0 */
    public final String m7573C0() {
        return mo7590j0() + '{' + m7569z0(m7581W()) + '}';
    }

    /* JADX INFO: renamed from: D */
    public final boolean m7574D(Object obj) throws Throwable {
        Object objM7552g0 = AbstractC1945I0.f6919a;
        if (mo7500S() && (objM7552g0 = m7536F(obj)) == AbstractC1945I0.f6920b) {
            return true;
        }
        if (objM7552g0 == AbstractC1945I0.f6919a) {
            objM7552g0 = m7552g0(obj);
        }
        if (objM7552g0 == AbstractC1945I0.f6919a || objM7552g0 == AbstractC1945I0.f6920b) {
            return true;
        }
        if (objM7552g0 == AbstractC1945I0.f6922d) {
            return false;
        }
        mo7596x(objM7552g0);
        return true;
    }

    /* JADX INFO: renamed from: E */
    public void mo7575E(Throwable th) throws Throwable {
        m7574D(th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: H */
    public String mo7576H() {
        return "Job was cancelled";
    }

    /* JADX INFO: renamed from: I */
    public boolean mo7577I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m7574D(th) && mo7499Q();
    }

    /* JADX INFO: renamed from: N */
    public final Object m7578N() throws Throwable {
        Object objM7581W = m7581W();
        if (objM7581W instanceof InterfaceC2034x0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objM7581W instanceof C1932C) {
            throw ((C1932C) objM7581W).f6892a;
        }
        return AbstractC1945I0.m7638h(objM7581W);
    }

    /* JADX INFO: renamed from: Q */
    public boolean mo7499Q() {
        return true;
    }

    /* JADX INFO: renamed from: R */
    protected final InterfaceC2881c m7579R() {
        g gVar = g.f6916a;
        Intrinsics.m34620e(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        InterfaceC9350n interfaceC9350n = (InterfaceC9350n) C8015K.m34641f(gVar, 3);
        h hVar = h.f6917a;
        Intrinsics.m34620e(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new C2882d(this, interfaceC9350n, (InterfaceC9350n) C8015K.m34641f(hVar, 3), null, 8, null);
    }

    /* JADX INFO: renamed from: S */
    public boolean mo7500S() {
        return false;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2027u m7580V() {
        return (InterfaceC2027u) f6899b.get(this);
    }

    /* JADX INFO: renamed from: W */
    public final Object m7581W() {
        return f6898a.get(this);
    }

    /* JADX INFO: renamed from: Z */
    protected boolean mo7582Z(Throwable th) {
        return false;
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2027u attachChild(InterfaceC2031w interfaceC2031w) {
        C2029v c2029v = new C2029v(interfaceC2031w);
        c2029v.m7532x(this);
        while (true) {
            Object objM7581W = m7581W();
            if (objM7581W instanceof C2008k0) {
                C2008k0 c2008k0 = (C2008k0) objM7581W;
                if (!c2008k0.isActive()) {
                    m7561s0(c2008k0);
                } else if (AbstractC3507b.m14233a(f6898a, this, objM7581W, c2029v)) {
                    return c2029v;
                }
            } else {
                Throwable thM7607e = null;
                if (!(objM7581W instanceof InterfaceC2034x0)) {
                    Object objM7581W2 = m7581W();
                    C1932C c1932c = objM7581W2 instanceof C1932C ? (C1932C) objM7581W2 : null;
                    c2029v.mo7482w(c1932c != null ? c1932c.f6892a : null);
                    return C1957O0.f6934a;
                }
                C1953M0 c1953m0Mo7530b = ((InterfaceC2034x0) objM7581W).mo7530b();
                if (c1953m0Mo7530b != null) {
                    if (!c1953m0Mo7530b.m10098d(c2029v, 7)) {
                        boolean zM10098d = c1953m0Mo7530b.m10098d(c2029v, 3);
                        Object objM7581W3 = m7581W();
                        if (objM7581W3 instanceof c) {
                            thM7607e = ((c) objM7581W3).m7607e();
                        } else {
                            C1932C c1932c2 = objM7581W3 instanceof C1932C ? (C1932C) objM7581W3 : null;
                            if (c1932c2 != null) {
                                thM7607e = c1932c2.f6892a;
                            }
                        }
                        c2029v.mo7482w(thM7607e);
                        if (!zM10098d) {
                            return C1957O0.f6934a;
                        }
                    }
                    return c2029v;
                }
                Intrinsics.m34620e(objM7581W, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m7563t0((AbstractC1941G0) objM7581W);
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    protected final void m7584b0(InterfaceC1931B0 interfaceC1931B0) {
        if (interfaceC1931B0 == null) {
            m7595w0(C1957O0.f6934a);
            return;
        }
        interfaceC1931B0.start();
        InterfaceC2027u interfaceC2027uAttachChild = interfaceC1931B0.attachChild(this);
        m7595w0(interfaceC2027uAttachChild);
        if (isCompleted()) {
            interfaceC2027uAttachChild.mo7529a();
            m7595w0(C1957O0.f6934a);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC2001h0 m7585c0(boolean z10, AbstractC1941G0 abstractC1941G0) {
        boolean z11;
        boolean zM10098d;
        abstractC1941G0.m7532x(this);
        while (true) {
            Object objM7581W = m7581W();
            z11 = true;
            if (!(objM7581W instanceof C2008k0)) {
                if (!(objM7581W instanceof InterfaceC2034x0)) {
                    z11 = false;
                    break;
                }
                InterfaceC2034x0 interfaceC2034x0 = (InterfaceC2034x0) objM7581W;
                C1953M0 c1953m0Mo7530b = interfaceC2034x0.mo7530b();
                if (c1953m0Mo7530b == null) {
                    Intrinsics.m34620e(objM7581W, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m7563t0((AbstractC1941G0) objM7581W);
                } else {
                    if (abstractC1941G0.mo7481v()) {
                        c cVar = interfaceC2034x0 instanceof c ? (c) interfaceC2034x0 : null;
                        Throwable thM7607e = cVar != null ? cVar.m7607e() : null;
                        if (thM7607e != null) {
                            if (z10) {
                                abstractC1941G0.mo7482w(thM7607e);
                            }
                            return C1957O0.f6934a;
                        }
                        zM10098d = c1953m0Mo7530b.m10098d(abstractC1941G0, 5);
                    } else {
                        zM10098d = c1953m0Mo7530b.m10098d(abstractC1941G0, 1);
                    }
                    if (zM10098d) {
                        break;
                    }
                }
            } else {
                C2008k0 c2008k0 = (C2008k0) objM7581W;
                if (!c2008k0.isActive()) {
                    m7561s0(c2008k0);
                } else if (AbstractC3507b.m14233a(f6898a, this, objM7581W, abstractC1941G0)) {
                    break;
                }
            }
        }
        if (z11) {
            return abstractC1941G0;
        }
        if (z10) {
            Object objM7581W2 = m7581W();
            C1932C c1932c = objM7581W2 instanceof C1932C ? (C1932C) objM7581W2 : null;
            abstractC1941G0.mo7482w(c1932c != null ? c1932c.f6892a : null);
        }
        return C1957O0.f6934a;
    }

    @Override // p190P9.InterfaceC1931B0
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    /* JADX INFO: renamed from: d0 */
    protected boolean mo7586d0() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return InterfaceC1931B0.a.m7489c(this, obj, function2);
    }

    @Override // p190P9.InterfaceC2031w
    /* JADX INFO: renamed from: g */
    public final void mo7587g(InterfaceC1961Q0 interfaceC1961Q0) throws Throwable {
        m7574D(interfaceC1961Q0);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return InterfaceC1931B0.a.m7490d(this, interfaceC7986b);
    }

    @Override // p190P9.InterfaceC1931B0
    public final CancellationException getCancellationException() {
        Object objM7581W = m7581W();
        if (!(objM7581W instanceof c)) {
            if (objM7581W instanceof InterfaceC2034x0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM7581W instanceof C1932C) {
                return m7533B0(this, ((C1932C) objM7581W).f6892a, null, 1, null);
            }
            return new C1933C0(AbstractC1965T.m7664a(this) + " has completed normally", null, this);
        }
        Throwable thM7607e = ((c) objM7581W).m7607e();
        if (thM7607e != null) {
            CancellationException cancellationExceptionM7570A0 = m7570A0(thM7607e, AbstractC1965T.m7664a(this) + " is cancelling");
            if (cancellationExceptionM7570A0 != null) {
                return cancellationExceptionM7570A0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // p190P9.InterfaceC1931B0
    public final Sequence getChildren() {
        return AbstractC8092j.m34769b(new f(null));
    }

    public final Throwable getCompletionExceptionOrNull() {
        Object objM7581W = m7581W();
        if (objM7581W instanceof InterfaceC2034x0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        return m7545O(objM7581W);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.InterfaceC7986b getKey() {
        return InterfaceC1931B0.f6889j;
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2879a getOnJoin() {
        i iVar = i.f6918a;
        Intrinsics.m34620e(iVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new C2880b(this, (InterfaceC9350n) C8015K.m34641f(iVar, 3), null, 4, null);
    }

    @Override // p190P9.InterfaceC1931B0
    public InterfaceC1931B0 getParent() {
        InterfaceC2027u interfaceC2027uM7580V = m7580V();
        if (interfaceC2027uM7580V != null) {
            return interfaceC2027uM7580V.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m7588h0(Object obj) {
        Object objM7537F0;
        do {
            objM7537F0 = m7537F0(m7581W(), obj);
            if (objM7537F0 == AbstractC1945I0.f6919a) {
                return false;
            }
            if (objM7537F0 == AbstractC1945I0.f6920b) {
                return true;
            }
        } while (objM7537F0 == AbstractC1945I0.f6921c);
        mo7596x(objM7537F0);
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public final Object m7589i0(Object obj) {
        Object objM7537F0;
        do {
            objM7537F0 = m7537F0(m7581W(), obj);
            if (objM7537F0 == AbstractC1945I0.f6919a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, m7545O(obj));
            }
        } while (objM7537F0 == AbstractC1945I0.f6921c);
        return objM7537F0;
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2001h0 invokeOnCompletion(Function1 function1) {
        return m7585c0(true, new C1929A0(function1));
    }

    @Override // p190P9.InterfaceC1931B0
    public boolean isActive() {
        Object objM7581W = m7581W();
        return (objM7581W instanceof InterfaceC2034x0) && ((InterfaceC2034x0) objM7581W).isActive();
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean isCancelled() {
        Object objM7581W = m7581W();
        if (objM7581W instanceof C1932C) {
            return true;
        }
        return (objM7581W instanceof c) && ((c) objM7581W).m7608i();
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean isCompleted() {
        return !(m7581W() instanceof InterfaceC2034x0);
    }

    /* JADX INFO: renamed from: j0 */
    public String mo7590j0() {
        return AbstractC1965T.m7664a(this);
    }

    @Override // p190P9.InterfaceC1931B0
    public final Object join(InterfaceC8486c interfaceC8486c) {
        if (m7550e0()) {
            Object objM7551f0 = m7551f0(interfaceC8486c);
            return objM7551f0 == AbstractC8638b.m37196e() ? objM7551f0 : Unit.f30640a;
        }
        AbstractC1937E0.m7512i(interfaceC8486c.getContext());
        return Unit.f30640a;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.InterfaceC7986b interfaceC7986b) {
        return InterfaceC1931B0.a.m7491e(this, interfaceC7986b);
    }

    @Override // p190P9.InterfaceC1931B0
    public InterfaceC1931B0 plus(InterfaceC1931B0 interfaceC1931B0) {
        return InterfaceC1931B0.a.m7492f(this, interfaceC1931B0);
    }

    @Override // p190P9.InterfaceC1931B0
    public final boolean start() {
        int iM7567y0;
        do {
            iM7567y0 = m7567y0(m7581W());
            if (iM7567y0 == 0) {
                return false;
            }
        } while (iM7567y0 != 1);
        return true;
    }

    public String toString() {
        return m7573C0() + '@' + AbstractC1965T.m7665b(this);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m7594v0(AbstractC1941G0 abstractC1941G0) {
        Object objM7581W;
        do {
            objM7581W = m7581W();
            if (!(objM7581W instanceof AbstractC1941G0)) {
                if (!(objM7581W instanceof InterfaceC2034x0) || ((InterfaceC2034x0) objM7581W).mo7530b() == null) {
                    return;
                }
                abstractC1941G0.m10105r();
                return;
            }
            if (objM7581W != abstractC1941G0) {
                return;
            }
        } while (!AbstractC3507b.m14233a(f6898a, this, objM7581W, AbstractC1945I0.f6925g));
    }

    /* JADX INFO: renamed from: w0 */
    public final void m7595w0(InterfaceC2027u interfaceC2027u) {
        f6899b.set(this, interfaceC2027u);
    }

    /* JADX INFO: renamed from: y */
    protected final Object m7597y(InterfaceC8486c interfaceC8486c) throws Throwable {
        Object objM7581W;
        do {
            objM7581W = m7581W();
            if (!(objM7581W instanceof InterfaceC2034x0)) {
                if (objM7581W instanceof C1932C) {
                    throw ((C1932C) objM7581W).f6892a;
                }
                return AbstractC1945I0.m7638h(objM7581W);
            }
        } while (m7567y0(objM7581W) < 0);
        return m7568z(interfaceC8486c);
    }

    @Override // p190P9.InterfaceC1931B0
    public /* synthetic */ boolean cancel(Throwable th) throws Throwable {
        Throwable c1933c0;
        if (th == null || (c1933c0 = m7533B0(this, th, null, 1, null)) == null) {
            c1933c0 = new C1933C0(mo7576H(), null, this);
        }
        mo7575E(c1933c0);
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return InterfaceC1931B0.a.m7493g(this, coroutineContext);
    }

    @Override // p190P9.InterfaceC1931B0
    public final InterfaceC2001h0 invokeOnCompletion(boolean z10, boolean z11, Function1 function1) {
        AbstractC1941G0 c1929a0;
        if (z10) {
            c1929a0 = new C2038z0(function1);
        } else {
            c1929a0 = new C1929A0(function1);
        }
        return m7585c0(z11, c1929a0);
    }

    @Override // p190P9.InterfaceC1931B0
    public void cancel(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new C1933C0(mo7576H(), null, this);
        }
        mo7575E(cancellationException);
    }

    /* JADX INFO: renamed from: a0 */
    public void mo7583a0(Throwable th) throws Throwable {
        throw th;
    }

    /* JADX INFO: renamed from: p0 */
    protected void m7591p0(Throwable th) {
    }

    /* JADX INFO: renamed from: q0 */
    protected void mo7592q0(Object obj) {
    }

    /* JADX INFO: renamed from: x */
    protected void mo7596x(Object obj) {
    }

    /* JADX INFO: renamed from: r0 */
    protected void mo7593r0() {
    }
}
