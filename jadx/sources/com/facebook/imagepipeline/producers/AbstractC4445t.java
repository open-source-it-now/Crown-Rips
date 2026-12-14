package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4445t extends AbstractC4411c {

    /* JADX INFO: renamed from: b */
    private final InterfaceC4433n f17990b;

    public AbstractC4445t(InterfaceC4433n consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.f17990b = consumer;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4411c
    /* JADX INFO: renamed from: f */
    protected void mo6565f() {
        this.f17990b.mo19665a();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4411c
    /* JADX INFO: renamed from: g */
    protected void mo6566g(Throwable t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        this.f17990b.onFailure(t10);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4411c
    /* JADX INFO: renamed from: i */
    protected void mo6568i(float f10) {
        this.f17990b.mo19666b(f10);
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC4433n m19767o() {
        return this.f17990b;
    }
}
