package p298Y9;

import android.support.v4.media.session.AbstractC3267b;
import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function1;
import p190P9.AbstractC1948K;
import p190P9.AbstractC1965T;
import p190P9.AbstractC2021r;
import p190P9.C2017p;
import p190P9.InterfaceC1999g1;
import p190P9.InterfaceC2013n;
import p250U9.AbstractC2568B;
import p286X9.InterfaceC2883e;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: Y9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3062f extends C3066j implements InterfaceC3057a {

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f10941i = AtomicReferenceFieldUpdater.newUpdater(C3062f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h */
    private final InterfaceC9350n f10942h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class a implements InterfaceC2013n, InterfaceC1999g1 {

        /* JADX INFO: renamed from: a */
        public final C2017p f10943a;

        /* JADX INFO: renamed from: b */
        public final Object f10944b;

        public a(C2017p c2017p, Object obj) {
            this.f10943a = c2017p;
            this.f10944b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final Unit m11849h(C3062f c3062f, a aVar, Throwable th) {
            c3062f.mo11833c(aVar.f10944b);
            return Unit.f30640a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final Unit m11850m(C3062f c3062f, a aVar, Throwable th, Unit unit, CoroutineContext coroutineContext) {
            C3062f.m11844y().set(c3062f, aVar.f10944b);
            c3062f.mo11833c(aVar.f10944b);
            return Unit.f30640a;
        }

        @Override // p190P9.InterfaceC1999g1
        /* JADX INFO: renamed from: b */
        public void mo7742b(AbstractC2568B abstractC2568B, int i10) {
            this.f10943a.mo7742b(abstractC2568B, i10);
        }

        @Override // p190P9.InterfaceC2013n
        public boolean cancel(Throwable th) {
            return this.f10943a.cancel(th);
        }

        @Override // p190P9.InterfaceC2013n
        /* JADX INFO: renamed from: f */
        public void mo7792f(Function1 function1) {
            this.f10943a.mo7792f(function1);
        }

        @Override // p190P9.InterfaceC2013n
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void mo7790d(Unit unit, InterfaceC9350n interfaceC9350n) {
            C3062f.m11844y().set(C3062f.this, this.f10944b);
            C2017p c2017p = this.f10943a;
            final C3062f c3062f = C3062f.this;
            c2017p.m7824O(unit, new Function1() { // from class: Y9.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C3062f.a.m11849h(c3062f, this, (Throwable) obj);
                }
            });
        }

        @Override // p497o8.InterfaceC8486c
        public CoroutineContext getContext() {
            return this.f10943a.getContext();
        }

        @Override // p190P9.InterfaceC2013n
        /* JADX INFO: renamed from: i */
        public Object mo7793i(Throwable th) {
            return this.f10943a.mo7793i(th);
        }

        @Override // p190P9.InterfaceC2013n
        public boolean isActive() {
            return this.f10943a.isActive();
        }

        @Override // p190P9.InterfaceC2013n
        public boolean isCancelled() {
            return this.f10943a.isCancelled();
        }

        @Override // p190P9.InterfaceC2013n
        public boolean isCompleted() {
            return this.f10943a.isCompleted();
        }

        @Override // p190P9.InterfaceC2013n
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void mo7791e(AbstractC1948K abstractC1948K, Unit unit) {
            this.f10943a.mo7791e(abstractC1948K, unit);
        }

        @Override // p190P9.InterfaceC2013n
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Object mo7794l(Unit unit, Object obj, InterfaceC9350n interfaceC9350n) {
            final C3062f c3062f = C3062f.this;
            Object objMo7794l = this.f10943a.mo7794l(unit, obj, new InterfaceC9350n() { // from class: Y9.d
                @Override // p610x8.InterfaceC9350n
                /* JADX INFO: renamed from: k */
                public final Object mo741k(Object obj2, Object obj3, Object obj4) {
                    return C3062f.a.m11850m(c3062f, this, (Throwable) obj2, (Unit) obj3, (CoroutineContext) obj4);
                }
            });
            if (objMo7794l != null) {
                C3062f.m11844y().set(C3062f.this, this.f10944b);
            }
            return objMo7794l;
        }

        @Override // p190P9.InterfaceC2013n
        /* JADX INFO: renamed from: r */
        public void mo7795r(Object obj) {
            this.f10943a.mo7795r(obj);
        }

        @Override // p497o8.InterfaceC8486c
        public void resumeWith(Object obj) {
            this.f10943a.resumeWith(obj);
        }
    }

    public C3062f(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : AbstractC3063g.f10946a;
        this.f10942h = new InterfaceC9350n() { // from class: Y9.b
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj, Object obj2, Object obj3) {
                C3062f c3062f = this.f10934a;
                AbstractC3267b.m12643a(obj);
                return C3062f.m11838D(c3062f, null, obj2, obj3);
            }
        };
    }

    /* JADX INFO: renamed from: B */
    static /* synthetic */ Object m11836B(C3062f c3062f, Object obj, InterfaceC8486c interfaceC8486c) {
        if (c3062f.mo11832b(obj)) {
            return Unit.f30640a;
        }
        Object objM11837C = c3062f.m11837C(obj, interfaceC8486c);
        return objM11837C == AbstractC8638b.m37196e() ? objM11837C : Unit.f30640a;
    }

    /* JADX INFO: renamed from: C */
    private final Object m11837C(Object obj, InterfaceC8486c interfaceC8486c) {
        C2017p c2017pM7836b = AbstractC2021r.m7836b(AbstractC8638b.m37194c(interfaceC8486c));
        try {
            m11873g(new a(c2017pM7836b, obj));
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
    /* JADX INFO: renamed from: D */
    public static final InterfaceC9350n m11838D(final C3062f c3062f, InterfaceC2883e interfaceC2883e, final Object obj, Object obj2) {
        return new InterfaceC9350n() { // from class: Y9.c
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj3, Object obj4, Object obj5) {
                return C3062f.m11839E(this.f10935a, obj, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m11839E(C3062f c3062f, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        c3062f.mo11833c(obj);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: F */
    private final int m11840F(Object obj) {
        while (!m11875s()) {
            if (obj == null) {
                return 1;
            }
            int iM11845z = m11845z(obj);
            if (iM11845z == 1) {
                return 2;
            }
            if (iM11845z == 2) {
                return 1;
            }
        }
        f10941i.set(this, obj);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m11844y() {
        return f10941i;
    }

    /* JADX INFO: renamed from: z */
    private final int m11845z(Object obj) {
        while (m11846A()) {
            Object obj2 = f10941i.get(this);
            if (obj2 != AbstractC3063g.f10946a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public boolean m11846A() {
        return m11874l() == 0;
    }

    @Override // p298Y9.InterfaceC3057a
    /* JADX INFO: renamed from: a */
    public Object mo11831a(Object obj, InterfaceC8486c interfaceC8486c) {
        return m11836B(this, obj, interfaceC8486c);
    }

    @Override // p298Y9.InterfaceC3057a
    /* JADX INFO: renamed from: b */
    public boolean mo11832b(Object obj) {
        int iM11840F = m11840F(obj);
        if (iM11840F == 0) {
            return true;
        }
        if (iM11840F == 1) {
            return false;
        }
        if (iM11840F != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // p298Y9.InterfaceC3057a
    /* JADX INFO: renamed from: c */
    public void mo11833c(Object obj) {
        while (m11846A()) {
            Object obj2 = f10941i.get(this);
            if (obj2 != AbstractC3063g.f10946a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (AbstractC3507b.m14233a(f10941i, this, obj2, AbstractC3063g.f10946a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + AbstractC1965T.m7665b(this) + "[isLocked=" + m11846A() + ",owner=" + f10941i.get(this) + ']';
    }
}
