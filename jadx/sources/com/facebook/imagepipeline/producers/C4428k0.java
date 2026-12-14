package com.facebook.imagepipeline.producers;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4428k0 implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17923a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC4445t {
        a(InterfaceC4433n interfaceC4433n) {
            super(interfaceC4433n);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: h */
        protected void mo6567h(Object obj, int i10) {
            if (AbstractC4411c.m19659d(i10)) {
                m19767o().mo19667c(null, i10);
            }
        }
    }

    public C4428k0(InterfaceC4408a0 interfaceC4408a0) {
        this.f17923a = interfaceC4408a0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        this.f17923a.mo19467a(new a(interfaceC4433n), interfaceC4410b0);
    }
}
