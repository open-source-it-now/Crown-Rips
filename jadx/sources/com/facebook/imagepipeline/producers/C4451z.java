package com.facebook.imagepipeline.producers;

import p014B1.InterfaceC0123d;
import p039D2.C0434c;
import p098I1.C0920g;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;
import p146M1.AbstractC1460a;
import p207R2.C2141k;
import p279X2.C2807b;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4451z implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1208x f18008a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f18009b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f18010c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC1208x f18011c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0123d f18012d;

        /* JADX INFO: renamed from: e */
        private final boolean f18013e;

        /* JADX INFO: renamed from: f */
        private final boolean f18014f;

        public a(InterfaceC4433n interfaceC4433n, InterfaceC1208x interfaceC1208x, InterfaceC0123d interfaceC0123d, boolean z10, boolean z11) {
            super(interfaceC4433n);
            this.f18011c = interfaceC1208x;
            this.f18012d = interfaceC0123d;
            this.f18013e = z10;
            this.f18014f = z11;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            try {
                if (C2918b.m11442d()) {
                    C2918b.m11439a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!AbstractC4411c.m19660e(i10) && c2141k != null && !AbstractC4411c.m19662l(i10, 10) && c2141k.m8192A() != C0434c.f1511d) {
                    AbstractC1460a abstractC1460aM8211j = c2141k.m8211j();
                    if (abstractC1460aM8211j != null) {
                        try {
                            AbstractC1460a abstractC1460aMo4498e = (this.f18014f && this.f18013e) ? this.f18011c.mo4498e(this.f18012d, abstractC1460aM8211j) : null;
                            AbstractC1460a.m5390v(abstractC1460aM8211j);
                            if (abstractC1460aMo4498e != null) {
                                try {
                                    C2141k c2141k2 = new C2141k(abstractC1460aMo4498e);
                                    c2141k2.m8210i(c2141k);
                                    AbstractC1460a.m5390v(abstractC1460aMo4498e);
                                    try {
                                        m19767o().mo19666b(1.0f);
                                        m19767o().mo19667c(c2141k2, i10);
                                        C2141k.m8189h(c2141k2);
                                        if (C2918b.m11442d()) {
                                            C2918b.m11440b();
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        C2141k.m8189h(c2141k2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    AbstractC1460a.m5390v(abstractC1460aMo4498e);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            AbstractC1460a.m5390v(abstractC1460aM8211j);
                            throw th3;
                        }
                    }
                    m19767o().mo19667c(c2141k, i10);
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                        return;
                    }
                    return;
                }
                m19767o().mo19667c(c2141k, i10);
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            } catch (Throwable th4) {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                throw th4;
            }
        }
    }

    public C4451z(InterfaceC1208x interfaceC1208x, InterfaceC1195k interfaceC1195k, InterfaceC4408a0 interfaceC4408a0) {
        this.f18008a = interfaceC1208x;
        this.f18009b = interfaceC1195k;
        this.f18010c = interfaceC4408a0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("EncodedMemoryCacheProducer#produceResults");
            }
            InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
            interfaceC4414d0Mo19658x0.mo9223e(interfaceC4410b0, "EncodedMemoryCacheProducer");
            InterfaceC0123d interfaceC0123dMo4461a = this.f18009b.mo4461a(interfaceC4410b0.mo19653h(), interfaceC4410b0.mo19651c());
            AbstractC1460a abstractC1460a = interfaceC4410b0.mo19653h().m10938y(4) ? this.f18008a.get(interfaceC0123dMo4461a) : null;
            try {
                if (abstractC1460a != null) {
                    C2141k c2141k = new C2141k(abstractC1460a);
                    try {
                        interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, "EncodedMemoryCacheProducer", interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, "EncodedMemoryCacheProducer") ? C0920g.m3486of("cached_value_found", "true") : null);
                        interfaceC4414d0Mo19658x0.mo9221c(interfaceC4410b0, "EncodedMemoryCacheProducer", true);
                        interfaceC4410b0.mo19649U("memory_encoded");
                        interfaceC4433n.mo19666b(1.0f);
                        interfaceC4433n.mo19667c(c2141k, 1);
                        C2141k.m8189h(c2141k);
                        AbstractC1460a.m5390v(abstractC1460a);
                        if (C2918b.m11442d()) {
                            C2918b.m11440b();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        C2141k.m8189h(c2141k);
                        throw th;
                    }
                }
                if (interfaceC4410b0.mo19650Y0().m10942b() < C2807b.c.ENCODED_MEMORY_CACHE.m10942b()) {
                    a aVar = new a(interfaceC4433n, this.f18008a, interfaceC0123dMo4461a, interfaceC4410b0.mo19653h().m10938y(8), interfaceC4410b0.mo19655j().mo5604F().m5693D());
                    interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, "EncodedMemoryCacheProducer", interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, "EncodedMemoryCacheProducer") ? C0920g.m3486of("cached_value_found", "false") : null);
                    this.f18010c.mo19467a(aVar, interfaceC4410b0);
                    AbstractC1460a.m5390v(abstractC1460a);
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                        return;
                    }
                    return;
                }
                interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, "EncodedMemoryCacheProducer", interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, "EncodedMemoryCacheProducer") ? C0920g.m3486of("cached_value_found", "false") : null);
                interfaceC4414d0Mo19658x0.mo9221c(interfaceC4410b0, "EncodedMemoryCacheProducer", false);
                interfaceC4410b0.mo19656o("memory_encoded", "nil-result");
                interfaceC4433n.mo19667c(null, 1);
                AbstractC1460a.m5390v(abstractC1460a);
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            } catch (Throwable th2) {
                AbstractC1460a.m5390v(abstractC1460a);
                throw th2;
            }
        } catch (Throwable th3) {
            if (!C2918b.m11442d()) {
                throw th3;
            }
            C2918b.m11440b();
            throw th3;
        }
    }
}
