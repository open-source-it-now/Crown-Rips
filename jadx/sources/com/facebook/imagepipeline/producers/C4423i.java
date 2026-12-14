package com.facebook.imagepipeline.producers;

import p014B1.InterfaceC0123d;
import p098I1.C0920g;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;
import p146M1.AbstractC1460a;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2142l;
import p207R2.InterfaceC2146p;
import p279X2.C2807b;
import p291Y2.C2918b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4423i implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1208x f17895a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f17896b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f17897c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC0123d f17898c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f17899d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC4433n interfaceC4433n, InterfaceC0123d interfaceC0123d, boolean z10) {
            super(interfaceC4433n);
            this.f17898c = interfaceC0123d;
            this.f17899d = z10;
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(AbstractC1460a abstractC1460a, int i10) {
            AbstractC1460a abstractC1460a2;
            try {
                if (C2918b.m11442d()) {
                    C2918b.m11439a("BitmapMemoryCacheProducer#onNewResultImpl");
                }
                boolean zM19659d = AbstractC4411c.m19659d(i10);
                if (abstractC1460a == null) {
                    if (zM19659d) {
                        m19767o().mo19667c(null, i10);
                    }
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                        return;
                    }
                    return;
                }
                if (!((InterfaceC2135e) abstractC1460a.m5392B()).mo8163D1() && !AbstractC4411c.m19663m(i10, 8)) {
                    if (!zM19659d && (abstractC1460a2 = C4423i.this.f17895a.get(this.f17898c)) != null) {
                        try {
                            InterfaceC2146p interfaceC2146pMo8165K0 = ((InterfaceC2135e) abstractC1460a.m5392B()).mo8165K0();
                            InterfaceC2146p interfaceC2146pMo8165K1 = ((InterfaceC2135e) abstractC1460a2.m5392B()).mo8165K0();
                            if (interfaceC2146pMo8165K1.mo8219a() || interfaceC2146pMo8165K1.mo8221c() >= interfaceC2146pMo8165K0.mo8221c()) {
                                m19767o().mo19667c(abstractC1460a2, i10);
                                AbstractC1460a.m5390v(abstractC1460a2);
                                if (C2918b.m11442d()) {
                                    C2918b.m11440b();
                                    return;
                                }
                                return;
                            }
                            AbstractC1460a.m5390v(abstractC1460a2);
                        } catch (Throwable th) {
                            AbstractC1460a.m5390v(abstractC1460a2);
                            throw th;
                        }
                    }
                    AbstractC1460a abstractC1460aMo4498e = this.f17899d ? C4423i.this.f17895a.mo4498e(this.f17898c, abstractC1460a) : null;
                    if (zM19659d) {
                        try {
                            m19767o().mo19666b(1.0f);
                        } catch (Throwable th2) {
                            AbstractC1460a.m5390v(abstractC1460aMo4498e);
                            throw th2;
                        }
                    }
                    InterfaceC4433n interfaceC4433nM19767o = m19767o();
                    if (abstractC1460aMo4498e != null) {
                        abstractC1460a = abstractC1460aMo4498e;
                    }
                    interfaceC4433nM19767o.mo19667c(abstractC1460a, i10);
                    AbstractC1460a.m5390v(abstractC1460aMo4498e);
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                        return;
                    }
                    return;
                }
                m19767o().mo19667c(abstractC1460a, i10);
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            } catch (Throwable th3) {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                throw th3;
            }
        }
    }

    public C4423i(InterfaceC1208x interfaceC1208x, InterfaceC1195k interfaceC1195k, InterfaceC4408a0 interfaceC4408a0) {
        this.f17895a = interfaceC1208x;
        this.f17896b = interfaceC1195k;
        this.f17897c = interfaceC4408a0;
    }

    /* JADX INFO: renamed from: f */
    private static void m19705f(InterfaceC2142l interfaceC2142l, InterfaceC4410b0 interfaceC4410b0) {
        interfaceC4410b0.mo8167p(interfaceC2142l.getExtras());
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        boolean zM11442d;
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("BitmapMemoryCacheProducer#produceResults");
            }
            InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
            interfaceC4414d0Mo19658x0.mo9223e(interfaceC4410b0, mo19680e());
            InterfaceC0123d interfaceC0123dMo4464d = this.f17896b.mo4464d(interfaceC4410b0.mo19653h(), interfaceC4410b0.mo19651c());
            AbstractC1460a abstractC1460a = interfaceC4410b0.mo19653h().m10938y(1) ? this.f17895a.get(interfaceC0123dMo4464d) : null;
            if (abstractC1460a != null) {
                m19705f((InterfaceC2142l) abstractC1460a.m5392B(), interfaceC4410b0);
                boolean zMo8219a = ((InterfaceC2135e) abstractC1460a.m5392B()).mo8165K0().mo8219a();
                if (zMo8219a) {
                    interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, mo19680e(), interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, mo19680e()) ? C0920g.m3486of("cached_value_found", "true") : null);
                    interfaceC4414d0Mo19658x0.mo9221c(interfaceC4410b0, mo19680e(), true);
                    interfaceC4410b0.mo19656o("memory_bitmap", mo19679d());
                    interfaceC4433n.mo19666b(1.0f);
                }
                interfaceC4433n.mo19667c(abstractC1460a, AbstractC4411c.m19661k(zMo8219a));
                abstractC1460a.close();
                if (zMo8219a) {
                    if (zM11442d) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (interfaceC4410b0.mo19650Y0().m10942b() >= C2807b.c.BITMAP_MEMORY_CACHE.m10942b()) {
                interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, mo19680e(), interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, mo19680e()) ? C0920g.m3486of("cached_value_found", "false") : null);
                interfaceC4414d0Mo19658x0.mo9221c(interfaceC4410b0, mo19680e(), false);
                interfaceC4410b0.mo19656o("memory_bitmap", mo19679d());
                interfaceC4433n.mo19667c(null, 1);
                if (zM11442d) {
                    return;
                } else {
                    return;
                }
            }
            InterfaceC4433n interfaceC4433nMo19681g = mo19681g(interfaceC4433n, interfaceC0123dMo4464d, interfaceC4410b0.mo19653h().m10938y(2));
            interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, mo19680e(), interfaceC4414d0Mo19658x0.mo9225g(interfaceC4410b0, mo19680e()) ? C0920g.m3486of("cached_value_found", "false") : null);
            if (C2918b.m11442d()) {
                C2918b.m11439a("mInputProducer.produceResult");
            }
            this.f17897c.mo19467a(interfaceC4433nMo19681g, interfaceC4410b0);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected String mo19679d() {
        return "pipe_bg";
    }

    /* JADX INFO: renamed from: e */
    protected String mo19680e() {
        return "BitmapMemoryCacheProducer";
    }

    /* JADX INFO: renamed from: g */
    protected InterfaceC4433n mo19681g(InterfaceC4433n interfaceC4433n, InterfaceC0123d interfaceC0123d, boolean z10) {
        return new a(interfaceC4433n, interfaceC0123d, z10);
    }
}
