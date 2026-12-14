package p250U9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2588c {

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9164a = AtomicReferenceFieldUpdater.newUpdater(AbstractC2588c.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9165b = AtomicReferenceFieldUpdater.newUpdater(AbstractC2588c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC2588c(AbstractC2588c abstractC2588c) {
        this._prev$volatile = abstractC2588c;
    }

    /* JADX INFO: renamed from: d */
    private final AbstractC2588c m10049d() {
        AbstractC2588c abstractC2588cM10056h = m10056h();
        while (abstractC2588cM10056h != null && abstractC2588cM10056h.mo9994k()) {
            abstractC2588cM10056h = (AbstractC2588c) f9165b.get(abstractC2588cM10056h);
        }
        return abstractC2588cM10056h;
    }

    /* JADX INFO: renamed from: e */
    private final AbstractC2588c m10050e() {
        AbstractC2588c abstractC2588cM10055f;
        AbstractC2588c abstractC2588cM10055f2 = m10055f();
        Intrinsics.m34619d(abstractC2588cM10055f2);
        while (abstractC2588cM10055f2.mo9994k() && (abstractC2588cM10055f = abstractC2588cM10055f2.m10055f()) != null) {
            abstractC2588cM10055f2 = abstractC2588cM10055f;
        }
        return abstractC2588cM10055f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final Object m10051g() {
        return f9164a.get(this);
    }

    /* JADX INFO: renamed from: c */
    public final void m10054c() {
        f9165b.set(this, null);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC2588c m10055f() {
        Object objM10051g = m10051g();
        if (objM10051g == AbstractC2587b.f9163a) {
            return null;
        }
        return (AbstractC2588c) objM10051g;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC2588c m10056h() {
        return (AbstractC2588c) f9165b.get(this);
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo9994k();

    /* JADX INFO: renamed from: l */
    public final boolean m10057l() {
        return m10055f() == null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m10058m() {
        return AbstractC3507b.m14233a(f9164a, this, null, AbstractC2587b.f9163a);
    }

    /* JADX INFO: renamed from: n */
    public final void m10059n() {
        Object obj;
        if (m10057l()) {
            return;
        }
        while (true) {
            AbstractC2588c abstractC2588cM10049d = m10049d();
            AbstractC2588c abstractC2588cM10050e = m10050e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9165b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC2588cM10050e);
            } while (!AbstractC3507b.m14233a(atomicReferenceFieldUpdater, abstractC2588cM10050e, obj, ((AbstractC2588c) obj) == null ? null : abstractC2588cM10049d));
            if (abstractC2588cM10049d != null) {
                f9164a.set(abstractC2588cM10049d, abstractC2588cM10050e);
            }
            if (!abstractC2588cM10050e.mo9994k() || abstractC2588cM10050e.m10057l()) {
                if (abstractC2588cM10049d == null || !abstractC2588cM10049d.mo9994k()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m10060o(AbstractC2588c abstractC2588c) {
        return AbstractC3507b.m14233a(f9164a, this, null, abstractC2588c);
    }
}
