package com.facebook.imagepipeline.producers;

import android.util.Pair;
import p123K2.InterfaceC1195k;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4421h extends AbstractC4398Q {

    /* JADX INFO: renamed from: f */
    private final InterfaceC1195k f17878f;

    public C4421h(InterfaceC1195k interfaceC1195k, InterfaceC4408a0 interfaceC4408a0) {
        super(interfaceC4408a0, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt");
        this.f17878f = interfaceC1195k;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4398Q
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC1460a mo19564g(AbstractC1460a abstractC1460a) {
        return AbstractC1460a.m5388o(abstractC1460a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.AbstractC4398Q
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair mo19566j(InterfaceC4410b0 interfaceC4410b0) {
        return Pair.create(this.f17878f.mo4464d(interfaceC4410b0.mo19653h(), interfaceC4410b0.mo19651c()), interfaceC4410b0.mo19650Y0());
    }
}
