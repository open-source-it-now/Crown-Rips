package com.facebook.imagepipeline.producers;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p074G1.AbstractRunnableC0778h;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4426j0 extends AbstractRunnableC0778h {

    /* JADX INFO: renamed from: b */
    private final InterfaceC4433n f17907b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4414d0 f17908c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4410b0 f17909d;

    /* JADX INFO: renamed from: e */
    private final String f17910e;

    public AbstractC4426j0(InterfaceC4433n consumer, InterfaceC4414d0 producerListener, InterfaceC4410b0 producerContext, String producerName) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(producerListener, "producerListener");
        Intrinsics.checkNotNullParameter(producerContext, "producerContext");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        this.f17907b = consumer;
        this.f17908c = producerListener;
        this.f17909d = producerContext;
        this.f17910e = producerName;
        producerListener.mo9223e(producerContext, producerName);
    }

    @Override // p074G1.AbstractRunnableC0778h
    /* JADX INFO: renamed from: d */
    protected void mo3100d() {
        InterfaceC4414d0 interfaceC4414d0 = this.f17908c;
        InterfaceC4410b0 interfaceC4410b0 = this.f17909d;
        String str = this.f17910e;
        interfaceC4414d0.mo9222d(interfaceC4410b0, str, interfaceC4414d0.mo9225g(interfaceC4410b0, str) ? m19709g() : null);
        this.f17907b.mo19665a();
    }

    @Override // p074G1.AbstractRunnableC0778h
    /* JADX INFO: renamed from: e */
    protected void mo3101e(Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        InterfaceC4414d0 interfaceC4414d0 = this.f17908c;
        InterfaceC4410b0 interfaceC4410b0 = this.f17909d;
        String str = this.f17910e;
        interfaceC4414d0.mo9229k(interfaceC4410b0, str, e10, interfaceC4414d0.mo9225g(interfaceC4410b0, str) ? m19710h(e10) : null);
        this.f17907b.onFailure(e10);
    }

    @Override // p074G1.AbstractRunnableC0778h
    /* JADX INFO: renamed from: f */
    protected void mo3102f(Object obj) {
        InterfaceC4414d0 interfaceC4414d0 = this.f17908c;
        InterfaceC4410b0 interfaceC4410b0 = this.f17909d;
        String str = this.f17910e;
        interfaceC4414d0.mo9228j(interfaceC4410b0, str, interfaceC4414d0.mo9225g(interfaceC4410b0, str) ? mo19534i(obj) : null);
        this.f17907b.mo19667c(obj, 1);
    }

    /* JADX INFO: renamed from: g */
    protected Map m19709g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    protected Map m19710h(Exception exc) {
        return null;
    }

    /* JADX INFO: renamed from: i */
    protected Map mo19534i(Object obj) {
        return null;
    }
}
