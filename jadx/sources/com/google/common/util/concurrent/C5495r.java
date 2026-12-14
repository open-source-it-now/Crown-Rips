package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5495r {

    /* JADX INFO: renamed from: a */
    private final AtomicReference f21804a = new AtomicReference(AbstractC5502y.m24181h());

    /* JADX INFO: renamed from: b */
    private d f21805b = new d(null);

    /* JADX INFO: renamed from: com.google.common.util.concurrent.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC5487j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f21806a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5487j f21807b;

        a(C5495r c5495r, c cVar, InterfaceC5487j interfaceC5487j) {
            this.f21806a = cVar;
            this.f21807b = interfaceC5487j;
        }

        @Override // com.google.common.util.concurrent.InterfaceC5487j
        public ListenableFuture call() {
            return !this.f21806a.m24167e() ? AbstractC5502y.m24178e() : this.f21807b.call();
        }

        public String toString() {
            return this.f21807b.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum b {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.common.util.concurrent.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AtomicReference implements Executor, Runnable {

        /* JADX INFO: renamed from: a */
        C5495r f21812a;

        /* JADX INFO: renamed from: b */
        Executor f21813b;

        /* JADX INFO: renamed from: c */
        Runnable f21814c;

        /* JADX INFO: renamed from: d */
        Thread f21815d;

        /* synthetic */ c(Executor executor, C5495r c5495r, AbstractC5494q abstractC5494q) {
            this(executor, c5495r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public boolean m24166d() {
            return compareAndSet(b.NOT_RUN, b.CANCELLED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public boolean m24167e() {
            return compareAndSet(b.NOT_RUN, b.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (get() == b.CANCELLED) {
                this.f21813b = null;
                this.f21812a = null;
                return;
            }
            this.f21815d = Thread.currentThread();
            try {
                C5495r c5495r = this.f21812a;
                Objects.requireNonNull(c5495r);
                d dVar = c5495r.f21805b;
                if (dVar.f21816a == this.f21815d) {
                    this.f21812a = null;
                    AbstractC8985n.m38510p(dVar.f21817b == null);
                    dVar.f21817b = runnable;
                    Executor executor = this.f21813b;
                    Objects.requireNonNull(executor);
                    dVar.f21818c = executor;
                    this.f21813b = null;
                } else {
                    Executor executor2 = this.f21813b;
                    Objects.requireNonNull(executor2);
                    this.f21813b = null;
                    this.f21814c = runnable;
                    executor2.execute(this);
                }
            } finally {
                this.f21815d = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            AbstractC5494q abstractC5494q = null;
            if (threadCurrentThread != this.f21815d) {
                Runnable runnable = this.f21814c;
                Objects.requireNonNull(runnable);
                this.f21814c = null;
                runnable.run();
                return;
            }
            d dVar = new d(abstractC5494q);
            dVar.f21816a = threadCurrentThread;
            C5495r c5495r = this.f21812a;
            Objects.requireNonNull(c5495r);
            c5495r.f21805b = dVar;
            this.f21812a = null;
            try {
                Runnable runnable2 = this.f21814c;
                Objects.requireNonNull(runnable2);
                this.f21814c = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = dVar.f21817b;
                    if (runnable3 == null || (executor = dVar.f21818c) == null) {
                        break;
                    }
                    dVar.f21817b = null;
                    dVar.f21818c = null;
                    executor.execute(runnable3);
                }
                dVar.f21816a = null;
            } catch (Throwable th) {
                dVar.f21816a = null;
                throw th;
            }
        }

        private c(Executor executor, C5495r c5495r) {
            super(b.NOT_RUN);
            this.f21813b = executor;
            this.f21812a = c5495r;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.r$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        Thread f21816a;

        /* JADX INFO: renamed from: b */
        Runnable f21817b;

        /* JADX INFO: renamed from: c */
        Executor f21818c;

        private d() {
        }

        /* synthetic */ d(AbstractC5494q abstractC5494q) {
            this();
        }
    }

    private C5495r() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24158a(RunnableFutureC5476M runnableFutureC5476M, C5475L c5475l, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, c cVar) {
        if (runnableFutureC5476M.isDone()) {
            c5475l.setFuture(listenableFuture);
        } else if (listenableFuture2.isCancelled() && cVar.m24166d()) {
            runnableFutureC5476M.cancel(false);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C5495r m24161d() {
        return new C5495r();
    }

    /* JADX INFO: renamed from: e */
    public ListenableFuture m24162e(InterfaceC5487j interfaceC5487j, Executor executor) {
        AbstractC8985n.m38504j(interfaceC5487j);
        AbstractC8985n.m38504j(executor);
        final c cVar = new c(executor, this, null);
        a aVar = new a(this, cVar, interfaceC5487j);
        final C5475L c5475lM24081n = C5475L.m24081n();
        final ListenableFuture listenableFuture = (ListenableFuture) this.f21804a.getAndSet(c5475lM24081n);
        final RunnableFutureC5476M runnableFutureC5476MM24082r = RunnableFutureC5476M.m24082r(aVar);
        listenableFuture.addListener(runnableFutureC5476MM24082r, cVar);
        final ListenableFuture listenableFutureM24182i = AbstractC5502y.m24182i(runnableFutureC5476MM24082r);
        Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.p
            @Override // java.lang.Runnable
            public final void run() {
                C5495r.m24158a(runnableFutureC5476MM24082r, c5475lM24081n, listenableFuture, listenableFutureM24182i, cVar);
            }
        };
        listenableFutureM24182i.addListener(runnable, AbstractC5470G.m24063a());
        runnableFutureC5476MM24082r.addListener(runnable, AbstractC5470G.m24063a());
        return listenableFutureM24182i;
    }
}
