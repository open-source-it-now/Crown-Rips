package com.facebook.imagepipeline.producers;

import p014B1.InterfaceC0123d;
import p039D2.C0434c;
import p098I1.InterfaceC0927n;
import p123K2.C1194j;
import p123K2.InterfaceC1195k;
import p147M2.InterfaceC1493c;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4448w implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0927n f18001a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f18002b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f18003c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC4410b0 f18004c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0927n f18005d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC1195k f18006e;

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            this.f18004c.mo19658x0().mo9223e(this.f18004c, "DiskCacheWriteProducer");
            if (AbstractC4411c.m19660e(i10) || c2141k == null || AbstractC4411c.m19662l(i10, 10) || c2141k.m8192A() == C0434c.f1511d) {
                this.f18004c.mo19658x0().mo9228j(this.f18004c, "DiskCacheWriteProducer", null);
                m19767o().mo19667c(c2141k, i10);
                return;
            }
            C2807b c2807bMo19653h = this.f18004c.mo19653h();
            InterfaceC0123d interfaceC0123dMo4461a = this.f18006e.mo4461a(c2807bMo19653h, this.f18004c.mo19651c());
            InterfaceC1493c interfaceC1493c = (InterfaceC1493c) this.f18005d.get();
            C1194j c1194jM19768a = C4446u.m19768a(c2807bMo19653h, interfaceC1493c.mo5533b(), interfaceC1493c.mo5534c(), interfaceC1493c.mo5532a());
            if (c1194jM19768a != null) {
                c1194jM19768a.m4459p(interfaceC0123dMo4461a, c2141k);
                this.f18004c.mo19658x0().mo9228j(this.f18004c, "DiskCacheWriteProducer", null);
                m19767o().mo19667c(c2141k, i10);
                return;
            }
            this.f18004c.mo19658x0().mo9229k(this.f18004c, "DiskCacheWriteProducer", new C4446u.a("Got no disk cache for CacheChoice: " + Integer.valueOf(c2807bMo19653h.m10917c().ordinal()).toString()), null);
            m19767o().mo19667c(c2141k, i10);
        }

        private a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k) {
            super(interfaceC4433n);
            this.f18004c = interfaceC4410b0;
            this.f18005d = interfaceC0927n;
            this.f18006e = interfaceC1195k;
        }
    }

    public C4448w(InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, InterfaceC4408a0 interfaceC4408a0) {
        this.f18001a = interfaceC0927n;
        this.f18002b = interfaceC1195k;
        this.f18003c = interfaceC4408a0;
    }

    /* JADX INFO: renamed from: c */
    private void m19777c(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        InterfaceC4410b0 interfaceC4410b1;
        if (interfaceC4410b0.mo19650Y0().m10942b() >= C2807b.c.DISK_CACHE.m10942b()) {
            interfaceC4410b0.mo19656o("disk", "nil-result_write");
            interfaceC4433n.mo19667c(null, 1);
            return;
        }
        if (interfaceC4410b0.mo19653h().m10938y(32)) {
            interfaceC4410b1 = interfaceC4410b0;
            interfaceC4433n = new a(interfaceC4433n, interfaceC4410b1, this.f18001a, this.f18002b);
        } else {
            interfaceC4410b1 = interfaceC4410b0;
        }
        this.f18003c.mo19467a(interfaceC4433n, interfaceC4410b1);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        m19777c(interfaceC4433n, interfaceC4410b0);
    }
}
