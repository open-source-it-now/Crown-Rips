package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC5436F;
import com.google.common.collect.AbstractC5445h;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5485h extends AbstractC5486i {

    /* JADX INFO: renamed from: n */
    private static final Logger f21776n = Logger.getLogger(AbstractC5485h.class.getName());

    /* JADX INFO: renamed from: e */
    private AbstractC5445h f21777e;

    /* JADX INFO: renamed from: f */
    private final boolean f21778f;

    /* JADX INFO: renamed from: i */
    private final boolean f21779i;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum a {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    AbstractC5485h(AbstractC5445h abstractC5445h, boolean z10, boolean z11) {
        super(abstractC5445h.size());
        this.f21777e = (AbstractC5445h) AbstractC8985n.m38504j(abstractC5445h);
        this.f21778f = z10;
        this.f21779i = z11;
    }

    /* JADX INFO: renamed from: B */
    private void m24128B(Throwable th) {
        AbstractC8985n.m38504j(th);
        if (this.f21778f && !setException(th) && m24133w(m24147t(), th)) {
            m24129D(th);
        } else if (th instanceof Error) {
            m24129D(th);
        }
    }

    /* JADX INFO: renamed from: D */
    private static void m24129D(Throwable th) {
        f21776n.log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
    }

    /* JADX INFO: renamed from: E */
    private void m24130E(AbstractC5445h abstractC5445h) {
        if (abstractC5445h != null) {
            AbstractC5436F it = abstractC5445h.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Future future = (Future) it.next();
                if (!future.isCancelled()) {
                    m24134y(i10, future);
                }
                i10++;
            }
        }
        m24145r();
        mo24136A();
        mo24138F(a.ALL_INPUT_FUTURES_PROCESSED);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m24132v(AbstractC5485h abstractC5485h, ListenableFuture listenableFuture, int i10) {
        abstractC5485h.getClass();
        try {
            if (listenableFuture.isCancelled()) {
                abstractC5485h.f21777e = null;
                abstractC5485h.cancel(false);
            } else {
                abstractC5485h.m24134y(i10, listenableFuture);
            }
        } finally {
            abstractC5485h.m24135z(null);
        }
    }

    /* JADX INFO: renamed from: w */
    private static boolean m24133w(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    private void m24134y(int i10, Future future) {
        try {
            mo24140x(i10, AbstractC5502y.m24177d(future));
        } catch (ExecutionException e10) {
            m24128B(e10.getCause());
        } catch (Throwable th) {
            m24128B(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m24135z(AbstractC5445h abstractC5445h) {
        int iM24146s = m24146s();
        AbstractC8985n.m38511q(iM24146s >= 0, "Less than 0 remaining futures");
        if (iM24146s == 0) {
            m24130E(abstractC5445h);
        }
    }

    /* JADX INFO: renamed from: A */
    abstract void mo24136A();

    /* JADX INFO: renamed from: C */
    final void m24137C() {
        Objects.requireNonNull(this.f21777e);
        if (this.f21777e.isEmpty()) {
            mo24136A();
            return;
        }
        if (!this.f21778f) {
            final AbstractC5445h abstractC5445h = this.f21779i ? this.f21777e : null;
            Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21774a.m24135z(abstractC5445h);
                }
            };
            AbstractC5436F it = this.f21777e.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).addListener(runnable, AbstractC5470G.m24063a());
            }
            return;
        }
        AbstractC5436F it2 = this.f21777e.iterator();
        final int i10 = 0;
        while (it2.hasNext()) {
            final ListenableFuture listenableFuture = (ListenableFuture) it2.next();
            listenableFuture.addListener(new Runnable() { // from class: com.google.common.util.concurrent.f
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5485h.m24132v(this.f21771a, listenableFuture, i10);
                }
            }, AbstractC5470G.m24063a());
            i10++;
        }
    }

    /* JADX INFO: renamed from: F */
    void mo24138F(a aVar) {
        AbstractC8985n.m38504j(aVar);
        this.f21777e = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final void afterDone() {
        super.afterDone();
        AbstractC5445h abstractC5445h = this.f21777e;
        mo24138F(a.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (abstractC5445h != null)) {
            boolean zWasInterrupted = wasInterrupted();
            AbstractC5436F it = abstractC5445h.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zWasInterrupted);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final String pendingToString() {
        AbstractC5445h abstractC5445h = this.f21777e;
        if (abstractC5445h == null) {
            return super.pendingToString();
        }
        String strValueOf = String.valueOf(abstractC5445h);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 8);
        sb2.append("futures=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractC5486i
    /* JADX INFO: renamed from: q */
    final void mo24139q(Set set) {
        AbstractC8985n.m38504j(set);
        if (isCancelled()) {
            return;
        }
        Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
        Objects.requireNonNull(thTryInternalFastPathGetFailure);
        m24133w(set, thTryInternalFastPathGetFailure);
    }

    /* JADX INFO: renamed from: x */
    abstract void mo24140x(int i10, Object obj);
}
