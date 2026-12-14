package com.facebook.imagepipeline.producers;

import kotlin.jvm.internal.Intrinsics;
import p231T2.InterfaceC2360d;
import p231T2.InterfaceC2361e;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4385F extends AbstractC4384E implements InterfaceC2360d {

    /* JADX INFO: renamed from: c */
    private final InterfaceC2361e f17726c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2360d f17727d;

    public C4385F(InterfaceC2361e interfaceC2361e, InterfaceC2360d interfaceC2360d) {
        super(interfaceC2361e, interfaceC2360d);
        this.f17726c = interfaceC2361e;
        this.f17727d = interfaceC2360d;
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: b */
    public void mo9220b(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        InterfaceC2361e interfaceC2361e = this.f17726c;
        if (interfaceC2361e != null) {
            interfaceC2361e.mo9232e(producerContext.mo19653h(), producerContext.mo19651c(), producerContext.getId(), producerContext.mo19657v());
        }
        InterfaceC2360d interfaceC2360d = this.f17727d;
        if (interfaceC2360d != null) {
            interfaceC2360d.mo9220b(producerContext);
        }
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: f */
    public void mo9224f(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        InterfaceC2361e interfaceC2361e = this.f17726c;
        if (interfaceC2361e != null) {
            interfaceC2361e.mo9231a(producerContext.mo19653h(), producerContext.getId(), producerContext.mo19657v());
        }
        InterfaceC2360d interfaceC2360d = this.f17727d;
        if (interfaceC2360d != null) {
            interfaceC2360d.mo9224f(producerContext);
        }
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: h */
    public void mo9226h(InterfaceC4410b0 producerContext, Throwable th) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        InterfaceC2361e interfaceC2361e = this.f17726c;
        if (interfaceC2361e != null) {
            interfaceC2361e.mo9233g(producerContext.mo19653h(), producerContext.getId(), th, producerContext.mo19657v());
        }
        InterfaceC2360d interfaceC2360d = this.f17727d;
        if (interfaceC2360d != null) {
            interfaceC2360d.mo9226h(producerContext, th);
        }
    }

    @Override // p231T2.InterfaceC2360d
    /* JADX INFO: renamed from: i */
    public void mo9227i(InterfaceC4410b0 producerContext) {
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        InterfaceC2361e interfaceC2361e = this.f17726c;
        if (interfaceC2361e != null) {
            interfaceC2361e.mo9234k(producerContext.getId());
        }
        InterfaceC2360d interfaceC2360d = this.f17727d;
        if (interfaceC2360d != null) {
            interfaceC2360d.mo9227i(producerContext);
        }
    }
}
