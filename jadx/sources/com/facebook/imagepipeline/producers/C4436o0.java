package com.facebook.imagepipeline.producers;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.o0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4436o0 implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17941a;

    /* JADX INFO: renamed from: b */
    private final int f17942b;

    /* JADX INFO: renamed from: e */
    private final Executor f17945e;

    /* JADX INFO: renamed from: d */
    private final ConcurrentLinkedQueue f17944d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c */
    private int f17943c = 0;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.o0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC4445t {

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class RunnableC9572a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Pair f17947a;

            RunnableC9572a(Pair pair) {
                this.f17947a = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                C4436o0 c4436o0 = C4436o0.this;
                Pair pair = this.f17947a;
                c4436o0.m19727g((InterfaceC4433n) pair.first, (InterfaceC4410b0) pair.second);
            }
        }

        /* JADX INFO: renamed from: p */
        private void m19728p() {
            Pair pair;
            synchronized (C4436o0.this) {
                try {
                    pair = (Pair) C4436o0.this.f17944d.poll();
                    if (pair == null) {
                        C4436o0.this.f17943c--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair != null) {
                C4436o0.this.f17945e.execute(new RunnableC9572a(pair));
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: f */
        protected void mo6565f() {
            m19767o().mo19665a();
            m19728p();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: g */
        protected void mo6566g(Throwable th) {
            m19767o().onFailure(th);
            m19728p();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: h */
        protected void mo6567h(Object obj, int i10) {
            m19767o().mo19667c(obj, i10);
            if (AbstractC4411c.m19659d(i10)) {
                m19728p();
            }
        }

        private a(InterfaceC4433n interfaceC4433n) {
            super(interfaceC4433n);
        }
    }

    public C4436o0(int i10, Executor executor, InterfaceC4408a0 interfaceC4408a0) {
        this.f17942b = i10;
        this.f17945e = (Executor) AbstractC0924k.m3502g(executor);
        this.f17941a = (InterfaceC4408a0) AbstractC0924k.m3502g(interfaceC4408a0);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        boolean z10;
        interfaceC4410b0.mo19658x0().mo9223e(interfaceC4410b0, "ThrottlingProducer");
        synchronized (this) {
            try {
                int i10 = this.f17943c;
                z10 = true;
                if (i10 >= this.f17942b) {
                    this.f17944d.add(Pair.create(interfaceC4433n, interfaceC4410b0));
                } else {
                    this.f17943c = i10 + 1;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            return;
        }
        m19727g(interfaceC4433n, interfaceC4410b0);
    }

    /* JADX INFO: renamed from: g */
    void m19727g(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        interfaceC4410b0.mo19658x0().mo9228j(interfaceC4410b0, "ThrottlingProducer", null);
        this.f17941a.mo19467a(new a(interfaceC4433n), interfaceC4410b0);
    }
}
