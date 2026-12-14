package com.facebook.imagepipeline.producers;

import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4429l implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17925a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4408a0 f17926b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private InterfaceC4410b0 f17927c;

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: g */
        protected void mo6566g(Throwable th) {
            C4429l.this.f17926b.mo19467a(m19767o(), this.f17927c);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            C2807b c2807bMo19653h = this.f17927c.mo19653h();
            boolean zM19659d = AbstractC4411c.m19659d(i10);
            boolean zM19766c = C4444s0.m19766c(c2141k, c2807bMo19653h.m10932r());
            if (c2141k != null && (zM19766c || c2807bMo19653h.m10924j())) {
                if (zM19659d && zM19766c) {
                    m19767o().mo19667c(c2141k, i10);
                } else {
                    m19767o().mo19667c(c2141k, AbstractC4411c.m19664n(i10, 1));
                }
            }
            if (!zM19659d || zM19766c || c2807bMo19653h.m10923i()) {
                return;
            }
            C2141k.m8189h(c2141k);
            C4429l.this.f17926b.mo19467a(m19767o(), this.f17927c);
        }

        private a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
            super(interfaceC4433n);
            this.f17927c = interfaceC4410b0;
        }
    }

    public C4429l(InterfaceC4408a0 interfaceC4408a0, InterfaceC4408a0 interfaceC4408a1) {
        this.f17925a = interfaceC4408a0;
        this.f17926b = interfaceC4408a1;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        this.f17925a.mo19467a(new a(interfaceC4433n, interfaceC4410b0), interfaceC4410b0);
    }
}
