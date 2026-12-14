package com.facebook.imagepipeline.producers;

import android.util.Pair;
import p123K2.InterfaceC1195k;
import p207R2.C2141k;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4450y extends AbstractC4398Q {

    /* JADX INFO: renamed from: f */
    private final InterfaceC1195k f18007f;

    public C4450y(InterfaceC1195k interfaceC1195k, boolean z10, InterfaceC4408a0 interfaceC4408a0) {
        super(interfaceC4408a0, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", z10);
        this.f18007f = interfaceC1195k;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4398Q
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C2141k mo19564g(C2141k c2141k) {
        return C2141k.m8188g(c2141k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.AbstractC4398Q
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair mo19566j(InterfaceC4410b0 interfaceC4410b0) {
        return Pair.create(this.f18007f.mo4461a(interfaceC4410b0.mo19653h(), interfaceC4410b0.mo19651c()), interfaceC4410b0.mo19650Y0());
    }
}
