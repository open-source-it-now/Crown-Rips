package com.facebook.imagepipeline.producers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4443s implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17987a;

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f17988b;

    public C4443s(InterfaceC4408a0 inputProducer, ScheduledExecutorService scheduledExecutorService) {
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
        this.f17987a = inputProducer;
        this.f17988b = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m19763d(C4443s this$0, InterfaceC4433n consumer, InterfaceC4410b0 context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(consumer, "$consumer");
        Intrinsics.checkNotNullParameter(context, "$context");
        this$0.f17987a.mo19467a(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(final InterfaceC4433n consumer, final InterfaceC4410b0 context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        C2807b c2807bMo19653h = context.mo19653h();
        ScheduledExecutorService scheduledExecutorService = this.f17988b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.schedule(new Runnable() { // from class: com.facebook.imagepipeline.producers.r
                @Override // java.lang.Runnable
                public final void run() {
                    C4443s.m19763d(this.f17984a, consumer, context);
                }
            }, c2807bMo19653h.m10919e(), TimeUnit.MILLISECONDS);
        } else {
            this.f17987a.mo19467a(consumer, context);
        }
    }
}
