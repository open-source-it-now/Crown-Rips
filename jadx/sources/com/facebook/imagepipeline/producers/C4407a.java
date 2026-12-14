package com.facebook.imagepipeline.producers;

import p207R2.C2141k;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4407a implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17856a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AbstractC4445t {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            if (c2141k == null) {
                m19767o().mo19667c(null, i10);
                return;
            }
            if (!C2141k.m8190k1(c2141k)) {
                c2141k.m8216v1();
            }
            m19767o().mo19667c(c2141k, i10);
        }

        private a(InterfaceC4433n interfaceC4433n) {
            super(interfaceC4433n);
        }
    }

    public C4407a(InterfaceC4408a0 interfaceC4408a0) {
        this.f17856a = interfaceC4408a0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        this.f17856a.mo19467a(new a(interfaceC4433n), interfaceC4410b0);
    }
}
