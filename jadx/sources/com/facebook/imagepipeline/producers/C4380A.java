package com.facebook.imagepipeline.producers;

import p014B1.InterfaceC0123d;
import p039D2.C0434c;
import p098I1.InterfaceC0927n;
import p123K2.C1188d;
import p123K2.InterfaceC1195k;
import p147M2.InterfaceC1493c;
import p207R2.C2141k;
import p279X2.C2807b;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4380A implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0927n f17694a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f17695b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f17696c;

    /* JADX INFO: renamed from: d */
    private final C1188d f17697d;

    /* JADX INFO: renamed from: e */
    private final C1188d f17698e;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC4410b0 f17699c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0927n f17700d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC1195k f17701e;

        /* JADX INFO: renamed from: f */
        private final C1188d f17702f;

        /* JADX INFO: renamed from: g */
        private final C1188d f17703g;

        public a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, C1188d c1188d, C1188d c1188d2) {
            super(interfaceC4433n);
            this.f17699c = interfaceC4410b0;
            this.f17700d = interfaceC0927n;
            this.f17701e = interfaceC1195k;
            this.f17702f = c1188d;
            this.f17703g = c1188d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            boolean zM11442d;
            try {
                if (C2918b.m11442d()) {
                    C2918b.m11439a("EncodedProbeProducer#onNewResultImpl");
                }
                if (!AbstractC4411c.m19660e(i10) && c2141k != null && !AbstractC4411c.m19662l(i10, 10) && c2141k.m8192A() != C0434c.f1511d) {
                    C2807b c2807bMo19653h = this.f17699c.mo19653h();
                    InterfaceC0123d interfaceC0123dMo4461a = this.f17701e.mo4461a(c2807bMo19653h, this.f17699c.mo19651c());
                    this.f17702f.m4437a(interfaceC0123dMo4461a);
                    if ("memory_encoded".equals(this.f17699c.mo19673A("origin"))) {
                        if (!this.f17703g.m4438b(interfaceC0123dMo4461a)) {
                            boolean z10 = c2807bMo19653h.m10917c() == C2807b.b.SMALL;
                            InterfaceC1493c interfaceC1493c = (InterfaceC1493c) this.f17700d.get();
                            (z10 ? interfaceC1493c.mo5533b() : interfaceC1493c.mo5534c()).m4454f(interfaceC0123dMo4461a);
                            this.f17703g.m4437a(interfaceC0123dMo4461a);
                        }
                    } else if ("disk".equals(this.f17699c.mo19673A("origin"))) {
                        this.f17703g.m4437a(interfaceC0123dMo4461a);
                    }
                    m19767o().mo19667c(c2141k, i10);
                    if (zM11442d) {
                        return;
                    } else {
                        return;
                    }
                }
                m19767o().mo19667c(c2141k, i10);
            } finally {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            }
        }
    }

    public C4380A(InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, C1188d c1188d, C1188d c1188d2, InterfaceC4408a0 interfaceC4408a0) {
        this.f17694a = interfaceC0927n;
        this.f17695b = interfaceC1195k;
        this.f17697d = c1188d;
        this.f17698e = c1188d2;
        this.f17696c = interfaceC4408a0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("EncodedProbeProducer#produceResults");
            }
            InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
            interfaceC4414d0Mo19658x0.mo9223e(interfaceC4410b0, m19468c());
            a aVar = new a(interfaceC4433n, interfaceC4410b0, this.f17694a, this.f17695b, this.f17697d, this.f17698e);
            interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, "EncodedProbeProducer", null);
            if (C2918b.m11442d()) {
                C2918b.m11439a("mInputProducer.produceResult");
            }
            this.f17696c.mo19467a(aVar, interfaceC4410b0);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected String m19468c() {
        return "EncodedProbeProducer";
    }
}
