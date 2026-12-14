package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractC3507b;
import com.google.common.collect.AbstractC5431A;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.common.util.concurrent.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5486i extends AbstractC5479b.j {

    /* JADX INFO: renamed from: c */
    private static final b f21783c;

    /* JADX INFO: renamed from: d */
    private static final Logger f21784d = Logger.getLogger(AbstractC5486i.class.getName());

    /* JADX INFO: renamed from: a */
    private volatile Set f21785a = null;

    /* JADX INFO: renamed from: b */
    private volatile int f21786b;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo24148a(AbstractC5486i abstractC5486i, Set set, Set set2);

        /* JADX INFO: renamed from: b */
        abstract int mo24149b(AbstractC5486i abstractC5486i);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends b {

        /* JADX INFO: renamed from: a */
        final AtomicReferenceFieldUpdater f21787a;

        /* JADX INFO: renamed from: b */
        final AtomicIntegerFieldUpdater f21788b;

        c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f21787a = atomicReferenceFieldUpdater;
            this.f21788b = atomicIntegerFieldUpdater;
        }

        @Override // com.google.common.util.concurrent.AbstractC5486i.b
        /* JADX INFO: renamed from: a */
        void mo24148a(AbstractC5486i abstractC5486i, Set set, Set set2) {
            AbstractC3507b.m14233a(this.f21787a, abstractC5486i, set, set2);
        }

        @Override // com.google.common.util.concurrent.AbstractC5486i.b
        /* JADX INFO: renamed from: b */
        int mo24149b(AbstractC5486i abstractC5486i) {
            return this.f21788b.decrementAndGet(abstractC5486i);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends b {
        private d() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractC5486i.b
        /* JADX INFO: renamed from: a */
        void mo24148a(AbstractC5486i abstractC5486i, Set set, Set set2) {
            synchronized (abstractC5486i) {
                try {
                    if (abstractC5486i.f21785a == set) {
                        abstractC5486i.f21785a = set2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractC5486i.b
        /* JADX INFO: renamed from: b */
        int mo24149b(AbstractC5486i abstractC5486i) {
            int iM24144p;
            synchronized (abstractC5486i) {
                iM24144p = AbstractC5486i.m24144p(abstractC5486i);
            }
            return iM24144p;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(AbstractC5486i.class, Set.class, "a"), AtomicIntegerFieldUpdater.newUpdater(AbstractC5486i.class, "b"));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        f21783c = dVar;
        if (th != null) {
            f21784d.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    AbstractC5486i(int i10) {
        this.f21786b = i10;
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ int m24144p(AbstractC5486i abstractC5486i) {
        int i10 = abstractC5486i.f21786b - 1;
        abstractC5486i.f21786b = i10;
        return i10;
    }

    /* JADX INFO: renamed from: q */
    abstract void mo24139q(Set set);

    /* JADX INFO: renamed from: r */
    final void m24145r() {
        this.f21785a = null;
    }

    /* JADX INFO: renamed from: s */
    final int m24146s() {
        return f21783c.mo24149b(this);
    }

    /* JADX INFO: renamed from: t */
    final Set m24147t() {
        Set set = this.f21785a;
        if (set != null) {
            return set;
        }
        Set setM23894c = AbstractC5431A.m23894c();
        mo24139q(setM23894c);
        f21783c.mo24148a(this, null, setM23894c);
        Set set2 = this.f21785a;
        Objects.requireNonNull(set2);
        return set2;
    }
}
