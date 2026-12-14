package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.Intrinsics;
import p146M1.AbstractC1460a;
import p207R2.C2141k;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4420g0 implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17876a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.g0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4420g0 f17877c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4420g0 c4420g0, InterfaceC4433n consumer) {
            super(consumer);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            this.f17877c = c4420g0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            AbstractC1460a abstractC1460aM8211j = null;
            try {
                if (C2141k.m8191q1(c2141k) && c2141k != null) {
                    abstractC1460aM8211j = c2141k.m8211j();
                }
                m19767o().mo19667c(abstractC1460aM8211j, i10);
            } finally {
                AbstractC1460a.m5390v(abstractC1460aM8211j);
            }
        }
    }

    public C4420g0(InterfaceC4408a0 inputProducer) {
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
        this.f17876a = inputProducer;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n consumer, InterfaceC4410b0 context) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17876a.mo19467a(new a(this, consumer), context);
    }
}
