package com.facebook.imagepipeline.producers;

import p014B1.InterfaceC0123d;
import p098I1.C0920g;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;
import p146M1.AbstractC1460a;
import p279X2.C2807b;
import p279X2.InterfaceC2809d;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4404X implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1208x f17833a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f17834b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f17835c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.X$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC0123d f17836c;

        /* JADX INFO: renamed from: d */
        private final boolean f17837d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC1208x f17838e;

        /* JADX INFO: renamed from: f */
        private final boolean f17839f;

        public a(InterfaceC4433n interfaceC4433n, InterfaceC0123d interfaceC0123d, boolean z10, InterfaceC1208x interfaceC1208x, boolean z11) {
            super(interfaceC4433n);
            this.f17836c = interfaceC0123d;
            this.f17837d = z10;
            this.f17838e = interfaceC1208x;
            this.f17839f = z11;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(AbstractC1460a abstractC1460a, int i10) {
            if (abstractC1460a == null) {
                if (AbstractC4411c.m19659d(i10)) {
                    m19767o().mo19667c(null, i10);
                }
            } else if (!AbstractC4411c.m19660e(i10) || this.f17837d) {
                AbstractC1460a abstractC1460aMo4498e = this.f17839f ? this.f17838e.mo4498e(this.f17836c, abstractC1460a) : null;
                try {
                    m19767o().mo19666b(1.0f);
                    InterfaceC4433n interfaceC4433nM19767o = m19767o();
                    if (abstractC1460aMo4498e != null) {
                        abstractC1460a = abstractC1460aMo4498e;
                    }
                    interfaceC4433nM19767o.mo19667c(abstractC1460a, i10);
                } finally {
                    AbstractC1460a.m5390v(abstractC1460aMo4498e);
                }
            }
        }
    }

    public C4404X(InterfaceC1208x interfaceC1208x, InterfaceC1195k interfaceC1195k, InterfaceC4408a0 interfaceC4408a0) {
        this.f17833a = interfaceC1208x;
        this.f17834b = interfaceC1195k;
        this.f17835c = interfaceC4408a0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        Object objMo19651c = interfaceC4410b0.mo19651c();
        InterfaceC2809d interfaceC2809dM10926l = c2807bMo19653h.m10926l();
        if (interfaceC2809dM10926l == null || interfaceC2809dM10926l.mo10679b() == null) {
            this.f17835c.mo19467a(interfaceC4433n, interfaceC4410b0);
            return;
        }
        interfaceC4414d0Mo19658x0.mo9223e(interfaceC4410b0, m19620c());
        InterfaceC0123d interfaceC0123dMo4463c = this.f17834b.mo4463c(c2807bMo19653h, objMo19651c);
        AbstractC1460a abstractC1460a = interfaceC4410b0.mo19653h().m10938y(1) ? this.f17833a.get(interfaceC0123dMo4463c) : null;
        if (abstractC1460a == null) {
            a aVar = new a(interfaceC4433n, interfaceC0123dMo4463c, false, this.f17833a, interfaceC4410b0.mo19653h().m10938y(2));
            interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, m19620c(), interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, m19620c()) ? C0920g.m3486of("cached_value_found", "false") : null);
            this.f17835c.mo19467a(aVar, interfaceC4410b0);
        } else {
            interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, m19620c(), interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, m19620c()) ? C0920g.m3486of("cached_value_found", "true") : null);
            interfaceC4414d0Mo19658x0.mo9221c(interfaceC4410b0, "PostprocessedBitmapMemoryCacheProducer", true);
            interfaceC4410b0.mo19656o("memory_bitmap", "postprocessed");
            interfaceC4433n.mo19666b(1.0f);
            interfaceC4433n.mo19667c(abstractC1460a, 1);
            abstractC1460a.close();
        }
    }

    /* JADX INFO: renamed from: c */
    protected String m19620c() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }
}
