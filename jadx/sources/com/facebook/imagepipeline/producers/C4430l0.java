package com.facebook.imagepipeline.producers;

import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p219S2.C2302a;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4430l0 implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: c */
    public static final a f17929c = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17930a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4432m0 f17931b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final String m19719c(InterfaceC4410b0 interfaceC4410b0) {
            if (!C2302a.m9014b()) {
                return null;
            }
            return "ThreadHandoffProducer_produceResults_" + interfaceC4410b0.getId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final boolean m19720d(InterfaceC4410b0 interfaceC4410b0) {
            return interfaceC4410b0.mo19655j().mo5604F().m5712k() && Looper.getMainLooper().getThread() != Thread.currentThread();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4426j0 f17932a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4430l0 f17933b;

        b(AbstractC4426j0 abstractC4426j0, C4430l0 c4430l0) {
            this.f17932a = abstractC4426j0;
            this.f17933b = c4430l0;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17932a.m3097a();
            this.f17933b.m19716d().mo19470a(this.f17932a);
        }
    }

    public C4430l0(InterfaceC4408a0 inputProducer, InterfaceC4432m0 threadHandoffProducerQueue) {
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
        Intrinsics.checkNotNullParameter(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        this.f17930a = inputProducer;
        this.f17931b = threadHandoffProducerQueue;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n consumer, InterfaceC4410b0 context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C2918b.m11442d()) {
            InterfaceC4414d0 interfaceC4414d0Mo19658x0 = context.mo19658x0();
            a aVar = f17929c;
            if (aVar.m19720d(context)) {
                interfaceC4414d0Mo19658x0.mo9223e(context, "BackgroundThreadHandoffProducer");
                interfaceC4414d0Mo19658x0.mo9228j(context, "BackgroundThreadHandoffProducer", null);
                this.f17930a.mo19467a(consumer, context);
                return;
            } else {
                c cVar = new c(consumer, interfaceC4414d0Mo19658x0, context, this);
                context.mo19654i(new b(cVar, this));
                this.f17931b.mo19471b(C2302a.m9013a(cVar, aVar.m19719c(context)));
                return;
            }
        }
        C2918b.m11439a("ThreadHandoffProducer#produceResults");
        try {
            InterfaceC4414d0 interfaceC4414d0Mo19658x1 = context.mo19658x0();
            a aVar2 = f17929c;
            if (aVar2.m19720d(context)) {
                interfaceC4414d0Mo19658x1.mo9223e(context, "BackgroundThreadHandoffProducer");
                interfaceC4414d0Mo19658x1.mo9228j(context, "BackgroundThreadHandoffProducer", null);
                this.f17930a.mo19467a(consumer, context);
            } else {
                c cVar2 = new c(consumer, interfaceC4414d0Mo19658x1, context, this);
                context.mo19654i(new b(cVar2, this));
                this.f17931b.mo19471b(C2302a.m9013a(cVar2, aVar2.m19719c(context)));
                Unit unit = Unit.f30640a;
            }
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC4408a0 m19715c() {
        return this.f17930a;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC4432m0 m19716d() {
        return this.f17931b;
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC4426j0 {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC4433n f17934f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ InterfaceC4414d0 f17935i;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC4410b0 f17936n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C4430l0 f17937o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC4433n interfaceC4433n, InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, C4430l0 c4430l0) {
            super(interfaceC4433n, interfaceC4414d0, interfaceC4410b0, "BackgroundThreadHandoffProducer");
            this.f17934f = interfaceC4433n;
            this.f17935i = interfaceC4414d0;
            this.f17936n = interfaceC4410b0;
            this.f17937o = c4430l0;
        }

        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: c */
        protected Object mo3099c() {
            return null;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4426j0, p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: f */
        protected void mo3102f(Object obj) {
            this.f17935i.mo9228j(this.f17936n, "BackgroundThreadHandoffProducer", null);
            this.f17937o.m19715c().mo19467a(this.f17934f, this.f17936n);
        }

        @Override // p074G1.AbstractRunnableC0778h
        /* JADX INFO: renamed from: b */
        protected void mo3098b(Object obj) {
        }
    }
}
