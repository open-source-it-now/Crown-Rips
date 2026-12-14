package p250U9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC8040v;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1965T;

/* JADX INFO: renamed from: U9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2601p {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9186a = AtomicReferenceFieldUpdater.newUpdater(C2601p.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9187b = AtomicReferenceFieldUpdater.newUpdater(C2601p.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9188c = AtomicReferenceFieldUpdater.newUpdater(C2601p.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: h */
    private final C2601p m10091h() {
        C2601p c2601p;
        Object obj;
        while (true) {
            C2601p c2601p2 = (C2601p) f9187b.get(this);
            c2601p = c2601p2;
            while (true) {
                C2601p c2601p3 = null;
                while (true) {
                    obj = f9186a.get(c2601p);
                    if (obj == this) {
                        if (c2601p2 != c2601p && !AbstractC3507b.m14233a(f9187b, this, c2601p2, c2601p)) {
                            break;
                        }
                        break;
                    }
                    if (mo10090q()) {
                        return null;
                    }
                    if (!(obj instanceof C2610y)) {
                        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c2601p3 = c2601p;
                        c2601p = (C2601p) obj;
                    } else {
                        if (c2601p3 != null) {
                            break;
                        }
                        c2601p = (C2601p) f9187b.get(c2601p);
                    }
                }
                if (!AbstractC3507b.m14233a(f9186a, c2601p3, c2601p, ((C2610y) obj).f9204a)) {
                    break;
                }
                c2601p = c2601p3;
            }
        }
        return c2601p;
    }

    /* JADX INFO: renamed from: i */
    private final C2601p m10092i(C2601p c2601p) {
        while (c2601p.mo10090q()) {
            c2601p = (C2601p) f9187b.get(c2601p);
        }
        return c2601p;
    }

    /* JADX INFO: renamed from: j */
    private final void m10093j(C2601p c2601p) {
        C2601p c2601p2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9187b;
        do {
            c2601p2 = (C2601p) atomicReferenceFieldUpdater.get(c2601p);
            if (m10102k() != c2601p) {
                return;
            }
        } while (!AbstractC3507b.m14233a(f9187b, c2601p, c2601p2, this));
        if (mo10090q()) {
            c2601p.m10091h();
        }
    }

    /* JADX INFO: renamed from: t */
    private final C2610y m10097t() {
        C2610y c2610y = (C2610y) f9188c.get(this);
        if (c2610y != null) {
            return c2610y;
        }
        C2610y c2610y2 = new C2610y(this);
        f9188c.set(this, c2610y2);
        return c2610y2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10098d(C2601p c2601p, int i10) {
        C2601p c2601pM10104m;
        do {
            c2601pM10104m = m10104m();
            if (c2601pM10104m instanceof C2599n) {
                return (((C2599n) c2601pM10104m).f9185d & i10) == 0 && c2601pM10104m.m10098d(c2601p, i10);
            }
        } while (!c2601pM10104m.m10099e(c2601p, this));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10099e(C2601p c2601p, C2601p c2601p2) {
        f9187b.set(c2601p, this);
        f9186a.set(c2601p, c2601p2);
        if (!AbstractC3507b.m14233a(f9186a, this, c2601p2, c2601p)) {
            return false;
        }
        c2601p.m10093j(c2601p2);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10100f(C2601p c2601p) {
        f9187b.set(c2601p, this);
        f9186a.set(c2601p, this);
        while (m10102k() == this) {
            if (AbstractC3507b.m14233a(f9186a, this, this, c2601p)) {
                c2601p.m10093j(this);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m10101g(int i10) {
        m10098d(new C2599n(i10), i10);
    }

    /* JADX INFO: renamed from: k */
    public final Object m10102k() {
        return f9186a.get(this);
    }

    /* JADX INFO: renamed from: l */
    public final C2601p m10103l() {
        C2601p c2601p;
        Object objM10102k = m10102k();
        C2610y c2610y = objM10102k instanceof C2610y ? (C2610y) objM10102k : null;
        if (c2610y != null && (c2601p = c2610y.f9204a) != null) {
            return c2601p;
        }
        Intrinsics.m34620e(objM10102k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C2601p) objM10102k;
    }

    /* JADX INFO: renamed from: m */
    public final C2601p m10104m() {
        C2601p c2601pM10091h = m10091h();
        return c2601pM10091h == null ? m10092i((C2601p) f9187b.get(this)) : c2601pM10091h;
    }

    /* JADX INFO: renamed from: q */
    public boolean mo10090q() {
        return m10102k() instanceof C2610y;
    }

    /* JADX INFO: renamed from: r */
    public boolean m10105r() {
        return m10106s() == null;
    }

    /* JADX INFO: renamed from: s */
    public final C2601p m10106s() {
        Object objM10102k;
        C2601p c2601p;
        do {
            objM10102k = m10102k();
            if (objM10102k instanceof C2610y) {
                return ((C2610y) objM10102k).f9204a;
            }
            if (objM10102k == this) {
                return (C2601p) objM10102k;
            }
            Intrinsics.m34620e(objM10102k, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            c2601p = (C2601p) objM10102k;
        } while (!AbstractC3507b.m14233a(f9186a, this, objM10102k, c2601p.m10097t()));
        c2601p.m10091h();
        return null;
    }

    public String toString() {
        return new AbstractC8040v(this) { // from class: U9.p.a
            @Override // kotlin.reflect.InterfaceC8072l
            public Object get() {
                return AbstractC1965T.m7664a(this.receiver);
            }
        } + '@' + AbstractC1965T.m7665b(this);
    }
}
