package com.facebook.imagepipeline.producers;

import p014B1.InterfaceC0123d;
import p098I1.InterfaceC0927n;
import p123K2.C1188d;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;
import p146M1.AbstractC1460a;
import p147M2.InterfaceC1493c;
import p279X2.C2807b;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4427k implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1208x f17911a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0927n f17912b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1195k f17913c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4408a0 f17914d;

    /* JADX INFO: renamed from: e */
    private final C1188d f17915e;

    /* JADX INFO: renamed from: f */
    private final C1188d f17916f;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC4410b0 f17917c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC1208x f17918d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC0927n f17919e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC1195k f17920f;

        /* JADX INFO: renamed from: g */
        private final C1188d f17921g;

        /* JADX INFO: renamed from: h */
        private final C1188d f17922h;

        public a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, InterfaceC1208x interfaceC1208x, InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, C1188d c1188d, C1188d c1188d2) {
            super(interfaceC4433n);
            this.f17917c = interfaceC4410b0;
            this.f17918d = interfaceC1208x;
            this.f17919e = interfaceC0927n;
            this.f17920f = interfaceC1195k;
            this.f17921g = c1188d;
            this.f17922h = c1188d2;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(AbstractC1460a abstractC1460a, int i10) {
            boolean zM11442d;
            try {
                if (C2918b.m11442d()) {
                    C2918b.m11439a("BitmapProbeProducer#onNewResultImpl");
                }
                if (!AbstractC4411c.m19660e(i10) && abstractC1460a != null && !AbstractC4411c.m19662l(i10, 8)) {
                    C2807b c2807bMo19653h = this.f17917c.mo19653h();
                    InterfaceC0123d interfaceC0123dMo4461a = this.f17920f.mo4461a(c2807bMo19653h, this.f17917c.mo19651c());
                    String str = (String) this.f17917c.mo19673A("origin");
                    if (str != null && str.equals("memory_bitmap")) {
                        if (this.f17917c.mo19655j().mo5604F().m5694E() && !this.f17921g.m4438b(interfaceC0123dMo4461a)) {
                            this.f17918d.mo4496b(interfaceC0123dMo4461a);
                            this.f17921g.m4437a(interfaceC0123dMo4461a);
                        }
                        if (this.f17917c.mo19655j().mo5604F().m5692C() && !this.f17922h.m4438b(interfaceC0123dMo4461a)) {
                            boolean z10 = c2807bMo19653h.m10917c() == C2807b.b.SMALL;
                            InterfaceC1493c interfaceC1493c = (InterfaceC1493c) this.f17919e.get();
                            (z10 ? interfaceC1493c.mo5533b() : interfaceC1493c.mo5534c()).m4454f(interfaceC0123dMo4461a);
                            this.f17922h.m4437a(interfaceC0123dMo4461a);
                        }
                    }
                    m19767o().mo19667c(abstractC1460a, i10);
                    if (zM11442d) {
                        return;
                    } else {
                        return;
                    }
                }
                m19767o().mo19667c(abstractC1460a, i10);
            } finally {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            }
        }
    }

    public C4427k(InterfaceC1208x interfaceC1208x, InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, C1188d c1188d, C1188d c1188d2, InterfaceC4408a0 interfaceC4408a0) {
        this.f17911a = interfaceC1208x;
        this.f17912b = interfaceC0927n;
        this.f17913c = interfaceC1195k;
        this.f17915e = c1188d;
        this.f17916f = c1188d2;
        this.f17914d = interfaceC4408a0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("BitmapProbeProducer#produceResults");
            }
            InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
            interfaceC4414d0Mo19658x0.mo9223e(interfaceC4410b0, m19711c());
            a aVar = new a(interfaceC4433n, interfaceC4410b0, this.f17911a, this.f17912b, this.f17913c, this.f17915e, this.f17916f);
            interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, "BitmapProbeProducer", null);
            if (C2918b.m11442d()) {
                C2918b.m11439a("mInputProducer.produceResult");
            }
            this.f17914d.mo19467a(aVar, interfaceC4410b0);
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
    protected String m19711c() {
        return "BitmapProbeProducer";
    }
}
