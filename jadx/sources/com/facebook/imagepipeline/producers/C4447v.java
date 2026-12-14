package com.facebook.imagepipeline.producers;

import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p014B1.InterfaceC0123d;
import p098I1.C0920g;
import p098I1.InterfaceC0927n;
import p123K2.C1194j;
import p123K2.InterfaceC1195k;
import p147M2.InterfaceC1493c;
import p193Q0.C2056f;
import p193Q0.InterfaceC2054d;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4447v implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0927n f17992a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f17993b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4408a0 f17994c;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC2054d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4414d0 f17995a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4410b0 f17996b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC4433n f17997c;

        a(InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, InterfaceC4433n interfaceC4433n) {
            this.f17995a = interfaceC4414d0;
            this.f17996b = interfaceC4410b0;
            this.f17997c = interfaceC4433n;
        }

        @Override // p193Q0.InterfaceC2054d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void mo7897a(C2056f c2056f) {
            if (C4447v.m19772f(c2056f)) {
                this.f17995a.mo9222d(this.f17996b, "DiskCacheProducer", null);
                this.f17997c.mo19665a();
            } else if (c2056f.m7912n()) {
                this.f17995a.mo9229k(this.f17996b, "DiskCacheProducer", c2056f.m7908i(), null);
                C4447v.this.f17994c.mo19467a(this.f17997c, this.f17996b);
            } else {
                C2141k c2141k = (C2141k) c2056f.m7909j();
                if (c2141k != null) {
                    InterfaceC4414d0 interfaceC4414d0 = this.f17995a;
                    InterfaceC4410b0 interfaceC4410b0 = this.f17996b;
                    interfaceC4414d0.mo9228j(interfaceC4410b0, "DiskCacheProducer", C4447v.m19771e(interfaceC4414d0, interfaceC4410b0, true, c2141k.m8217x0()));
                    this.f17995a.mo9221c(this.f17996b, "DiskCacheProducer", true);
                    this.f17996b.mo19649U("disk");
                    this.f17997c.mo19666b(1.0f);
                    this.f17997c.mo19667c(c2141k, 1);
                    c2141k.close();
                } else {
                    InterfaceC4414d0 interfaceC4414d1 = this.f17995a;
                    InterfaceC4410b0 interfaceC4410b1 = this.f17996b;
                    interfaceC4414d1.mo9228j(interfaceC4410b1, "DiskCacheProducer", C4447v.m19771e(interfaceC4414d1, interfaceC4410b1, false, 0));
                    C4447v.this.f17994c.mo19467a(this.f17997c, this.f17996b);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AtomicBoolean f17999a;

        b(AtomicBoolean atomicBoolean) {
            this.f17999a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17999a.set(true);
        }
    }

    public C4447v(InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, InterfaceC4408a0 interfaceC4408a0) {
        this.f17992a = interfaceC0927n;
        this.f17993b = interfaceC1195k;
        this.f17994c = interfaceC4408a0;
    }

    /* JADX INFO: renamed from: e */
    static Map m19771e(InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, boolean z10, int i10) {
        if (interfaceC4414d0.mo9225g(interfaceC4410b0, "DiskCacheProducer")) {
            return z10 ? C0920g.m3487of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : C0920g.m3486of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static boolean m19772f(C2056f c2056f) {
        if (c2056f.m7910l()) {
            return true;
        }
        return c2056f.m7912n() && (c2056f.m7908i() instanceof CancellationException);
    }

    /* JADX INFO: renamed from: g */
    private void m19773g(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        if (interfaceC4410b0.mo19650Y0().m10942b() < C2807b.c.DISK_CACHE.m10942b()) {
            this.f17994c.mo19467a(interfaceC4433n, interfaceC4410b0);
        } else {
            interfaceC4410b0.mo19656o("disk", "nil-result_read");
            interfaceC4433n.mo19667c(null, 1);
        }
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC2054d m19774h(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        return new a(interfaceC4410b0.mo19658x0(), interfaceC4410b0, interfaceC4433n);
    }

    /* JADX INFO: renamed from: i */
    private void m19775i(AtomicBoolean atomicBoolean, InterfaceC4410b0 interfaceC4410b0) {
        interfaceC4410b0.mo19654i(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        if (!interfaceC4410b0.mo19653h().m10938y(16)) {
            m19773g(interfaceC4433n, interfaceC4410b0);
            return;
        }
        interfaceC4410b0.mo19658x0().mo9223e(interfaceC4410b0, "DiskCacheProducer");
        InterfaceC0123d interfaceC0123dMo4461a = this.f17993b.mo4461a(c2807bMo19653h, interfaceC4410b0.mo19651c());
        InterfaceC1493c interfaceC1493c = (InterfaceC1493c) this.f17992a.get();
        C1194j c1194jM19768a = C4446u.m19768a(c2807bMo19653h, interfaceC1493c.mo5533b(), interfaceC1493c.mo5534c(), interfaceC1493c.mo5532a());
        if (c1194jM19768a != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c1194jM19768a.m4458m(interfaceC0123dMo4461a, atomicBoolean).m7906e(m19774h(interfaceC4433n, interfaceC4410b0));
            m19775i(atomicBoolean, interfaceC4410b0);
        } else {
            interfaceC4410b0.mo19658x0().mo9229k(interfaceC4410b0, "DiskCacheProducer", new C4446u.a("Got no disk cache for CacheChoice: " + Integer.valueOf(c2807bMo19653h.m10917c().ordinal()).toString()), null);
            m19773g(interfaceC4433n, interfaceC4410b0);
        }
    }
}
