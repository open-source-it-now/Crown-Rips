package p274W9;

import androidx.concurrent.futures.AbstractC3507b;
import com.google.android.gms.internal.measurement.AbstractC5128a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C8009E;

/* JADX INFO: renamed from: W9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2786l {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9902b = AtomicReferenceFieldUpdater.newUpdater(C2786l.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9903c = AtomicIntegerFieldUpdater.newUpdater(C2786l.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9904d = AtomicIntegerFieldUpdater.newUpdater(C2786l.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9905e = AtomicIntegerFieldUpdater.newUpdater(C2786l.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    private final AtomicReferenceArray f9906a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: b */
    private final AbstractRunnableC2782h m10805b(AbstractRunnableC2782h abstractRunnableC2782h) {
        if (m10808e() == 127) {
            return abstractRunnableC2782h;
        }
        if (abstractRunnableC2782h.f9893b) {
            f9905e.incrementAndGet(this);
        }
        int i10 = f9903c.get(this) & 127;
        while (this.f9906a.get(i10) != null) {
            Thread.yield();
        }
        this.f9906a.lazySet(i10, abstractRunnableC2782h);
        f9903c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private final void m10806c(AbstractRunnableC2782h abstractRunnableC2782h) {
        if (abstractRunnableC2782h == null || !abstractRunnableC2782h.f9893b) {
            return;
        }
        f9905e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: e */
    private final int m10808e() {
        return f9903c.get(this) - f9904d.get(this);
    }

    /* JADX INFO: renamed from: m */
    private final AbstractRunnableC2782h m10812m() {
        AbstractRunnableC2782h abstractRunnableC2782h;
        while (true) {
            int i10 = f9904d.get(this);
            if (i10 - f9903c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f9904d.compareAndSet(this, i10, i10 + 1) && (abstractRunnableC2782h = (AbstractRunnableC2782h) this.f9906a.getAndSet(i11, null)) != null) {
                m10806c(abstractRunnableC2782h);
                return abstractRunnableC2782h;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final boolean m10813n(C2778d c2778d) {
        AbstractRunnableC2782h abstractRunnableC2782hM10812m = m10812m();
        if (abstractRunnableC2782hM10812m == null) {
            return false;
        }
        c2778d.m10108a(abstractRunnableC2782hM10812m);
        return true;
    }

    /* JADX INFO: renamed from: o */
    private final AbstractRunnableC2782h m10814o(boolean z10) {
        AbstractRunnableC2782h abstractRunnableC2782h;
        do {
            abstractRunnableC2782h = (AbstractRunnableC2782h) f9902b.get(this);
            if (abstractRunnableC2782h == null || abstractRunnableC2782h.f9893b != z10) {
                int i10 = f9904d.get(this);
                int i11 = f9903c.get(this);
                while (i10 != i11) {
                    if (z10 && f9905e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    AbstractRunnableC2782h abstractRunnableC2782hM10816q = m10816q(i11, z10);
                    if (abstractRunnableC2782hM10816q != null) {
                        return abstractRunnableC2782hM10816q;
                    }
                }
                return null;
            }
        } while (!AbstractC3507b.m14233a(f9902b, this, abstractRunnableC2782h, null));
        return abstractRunnableC2782h;
    }

    /* JADX INFO: renamed from: p */
    private final AbstractRunnableC2782h m10815p(int i10) {
        int i11 = f9904d.get(this);
        int i12 = f9903c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f9905e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            AbstractRunnableC2782h abstractRunnableC2782hM10816q = m10816q(i11, z10);
            if (abstractRunnableC2782hM10816q != null) {
                return abstractRunnableC2782hM10816q;
            }
            i11 = i13;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    private final AbstractRunnableC2782h m10816q(int i10, boolean z10) {
        int i11 = i10 & 127;
        AbstractRunnableC2782h abstractRunnableC2782h = (AbstractRunnableC2782h) this.f9906a.get(i11);
        if (abstractRunnableC2782h == null || abstractRunnableC2782h.f9893b != z10 || !AbstractC5128a.m22358a(this.f9906a, i11, abstractRunnableC2782h, null)) {
            return null;
        }
        if (z10) {
            f9905e.decrementAndGet(this);
        }
        return abstractRunnableC2782h;
    }

    /* JADX INFO: renamed from: s */
    private final long m10817s(int i10, C8009E c8009e) {
        AbstractRunnableC2782h abstractRunnableC2782h;
        do {
            abstractRunnableC2782h = (AbstractRunnableC2782h) f9902b.get(this);
            if (abstractRunnableC2782h == null) {
                return -2L;
            }
            if (((abstractRunnableC2782h.f9893b ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jMo10799a = AbstractC2784j.f9900f.mo10799a() - abstractRunnableC2782h.f9892a;
            long j10 = AbstractC2784j.f9896b;
            if (jMo10799a < j10) {
                return j10 - jMo10799a;
            }
        } while (!AbstractC3507b.m14233a(f9902b, this, abstractRunnableC2782h, null));
        c8009e.f30725a = abstractRunnableC2782h;
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC2782h m10818a(AbstractRunnableC2782h abstractRunnableC2782h, boolean z10) {
        if (z10) {
            return m10805b(abstractRunnableC2782h);
        }
        AbstractRunnableC2782h abstractRunnableC2782h2 = (AbstractRunnableC2782h) f9902b.getAndSet(this, abstractRunnableC2782h);
        if (abstractRunnableC2782h2 == null) {
            return null;
        }
        return m10805b(abstractRunnableC2782h2);
    }

    /* JADX INFO: renamed from: i */
    public final int m10819i() {
        Object obj = f9902b.get(this);
        int iM10808e = m10808e();
        return obj != null ? iM10808e + 1 : iM10808e;
    }

    /* JADX INFO: renamed from: j */
    public final void m10820j(C2778d c2778d) {
        AbstractRunnableC2782h abstractRunnableC2782h = (AbstractRunnableC2782h) f9902b.getAndSet(this, null);
        if (abstractRunnableC2782h != null) {
            c2778d.m10108a(abstractRunnableC2782h);
        }
        while (m10813n(c2778d)) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final AbstractRunnableC2782h m10821k() {
        AbstractRunnableC2782h abstractRunnableC2782h = (AbstractRunnableC2782h) f9902b.getAndSet(this, null);
        return abstractRunnableC2782h == null ? m10812m() : abstractRunnableC2782h;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractRunnableC2782h m10822l() {
        return m10814o(true);
    }

    /* JADX INFO: renamed from: r */
    public final long m10823r(int i10, C8009E c8009e) {
        AbstractRunnableC2782h abstractRunnableC2782hM10812m = i10 == 3 ? m10812m() : m10815p(i10);
        if (abstractRunnableC2782hM10812m == null) {
            return m10817s(i10, c8009e);
        }
        c8009e.f30725a = abstractRunnableC2782hM10812m;
        return -1L;
    }
}
