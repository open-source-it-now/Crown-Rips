package com.facebook.imagepipeline.producers;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.http2.Http2;
import p014B1.InterfaceC0123d;
import p039D2.C0434c;
import p098I1.AbstractC0924k;
import p098I1.C0920g;
import p098I1.InterfaceC0927n;
import p110J1.AbstractC1026a;
import p123K2.InterfaceC1195k;
import p134L1.AbstractC1299k;
import p134L1.InterfaceC1289a;
import p134L1.InterfaceC1297i;
import p135L2.C1302b;
import p146M1.AbstractC1460a;
import p147M2.InterfaceC1493c;
import p193Q0.C2056f;
import p193Q0.InterfaceC2054d;
import p207R2.C2141k;
import p279X2.C2807b;
import p279X2.C2808c;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4402V implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0927n f17815a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1195k f17816b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1297i f17817c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1289a f17818d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC4408a0 f17819e;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC2054d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4414d0 f17820a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4410b0 f17821b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC4433n f17822c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC0123d f17823d;

        a(InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, InterfaceC4433n interfaceC4433n, InterfaceC0123d interfaceC0123d) {
            this.f17820a = interfaceC4414d0;
            this.f17821b = interfaceC4410b0;
            this.f17822c = interfaceC4433n;
            this.f17823d = interfaceC0123d;
        }

        @Override // p193Q0.InterfaceC2054d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void mo7897a(C2056f c2056f) {
            if (C4402V.m19611g(c2056f)) {
                this.f17820a.mo9222d(this.f17821b, "PartialDiskCacheProducer", null);
                this.f17822c.mo19665a();
            } else if (c2056f.m7912n()) {
                this.f17820a.mo9229k(this.f17821b, "PartialDiskCacheProducer", c2056f.m7908i(), null);
                C4402V.this.m19613i(this.f17822c, this.f17821b, this.f17823d, null);
            } else {
                C2141k c2141k = (C2141k) c2056f.m7909j();
                if (c2141k != null) {
                    InterfaceC4414d0 interfaceC4414d0 = this.f17820a;
                    InterfaceC4410b0 interfaceC4410b0 = this.f17821b;
                    interfaceC4414d0.mo9228j(interfaceC4410b0, "PartialDiskCacheProducer", C4402V.m19610f(interfaceC4414d0, interfaceC4410b0, true, c2141k.m8217x0()));
                    C1302b c1302bM4870g = C1302b.m4870g(c2141k.m8217x0() - 1);
                    c2141k.m8197K1(c1302bM4870g);
                    int iM8217x0 = c2141k.m8217x0();
                    C2807b c2807bMo19653h = this.f17821b.mo19653h();
                    if (c1302bM4870g.m4871c(c2807bMo19653h.m10916b())) {
                        this.f17821b.mo19656o("disk", "partial");
                        this.f17820a.mo9221c(this.f17821b, "PartialDiskCacheProducer", true);
                        this.f17822c.mo19667c(c2141k, 9);
                    } else {
                        this.f17822c.mo19667c(c2141k, 8);
                        C4402V.this.m19613i(this.f17822c, new C4424i0(C2808c.m10944b(c2807bMo19653h).m10988z(C1302b.m4868d(iM8217x0 - 1)).m10966a(), this.f17821b), this.f17823d, c2141k);
                    }
                } else {
                    InterfaceC4414d0 interfaceC4414d1 = this.f17820a;
                    InterfaceC4410b0 interfaceC4410b1 = this.f17821b;
                    interfaceC4414d1.mo9228j(interfaceC4410b1, "PartialDiskCacheProducer", C4402V.m19610f(interfaceC4414d1, interfaceC4410b1, false, 0));
                    C4402V.this.m19613i(this.f17822c, this.f17821b, this.f17823d, c2141k);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.V$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC4417f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AtomicBoolean f17825a;

        b(AtomicBoolean atomicBoolean) {
            this.f17825a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
        /* JADX INFO: renamed from: a */
        public void mo3534a() {
            this.f17825a.set(true);
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.V$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC0927n f17827c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0123d f17828d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC1297i f17829e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC1289a f17830f;

        /* JADX INFO: renamed from: g */
        private final C2141k f17831g;

        /* JADX INFO: renamed from: h */
        private final boolean f17832h;

        /* JADX INFO: renamed from: p */
        private void m19616p(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
            byte[] bArr = (byte[]) this.f17830f.get(Http2.INITIAL_MAX_FRAME_SIZE);
            int i11 = i10;
            while (i11 > 0) {
                try {
                    int i12 = inputStream.read(bArr, 0, Math.min(Http2.INITIAL_MAX_FRAME_SIZE, i11));
                    if (i12 < 0) {
                        break;
                    } else if (i12 > 0) {
                        outputStream.write(bArr, 0, i12);
                        i11 -= i12;
                    }
                } catch (Throwable th) {
                    this.f17830f.mo4003a(bArr);
                    throw th;
                }
            }
            this.f17830f.mo4003a(bArr);
            if (i11 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i10), Integer.valueOf(i11)));
            }
        }

        /* JADX INFO: renamed from: q */
        private AbstractC1299k m19617q(C2141k c2141k, C2141k c2141k2) throws IOException {
            int i10 = ((C1302b) AbstractC0924k.m3502g(c2141k2.m8213o())).f4292a;
            AbstractC1299k abstractC1299kMo4863e = this.f17829e.mo4863e(c2141k2.m8217x0() + i10);
            m19616p(c2141k.m8195F(), abstractC1299kMo4863e, i10);
            m19616p(c2141k2.m8195F(), abstractC1299kMo4863e, c2141k2.m8217x0());
            return abstractC1299kMo4863e;
        }

        /* JADX INFO: renamed from: s */
        private void m19618s(AbstractC1299k abstractC1299k) throws Throwable {
            AbstractC1460a abstractC1460aM5382C0 = AbstractC1460a.m5382C0(abstractC1299k.mo4864c());
            C2141k c2141k = null;
            try {
                C2141k c2141k2 = new C2141k(abstractC1460aM5382C0);
                try {
                    c2141k2.m8216v1();
                    m19767o().mo19667c(c2141k2, 1);
                    C2141k.m8189h(c2141k2);
                    AbstractC1460a.m5390v(abstractC1460aM5382C0);
                } catch (Throwable th) {
                    th = th;
                    c2141k = c2141k2;
                    C2141k.m8189h(c2141k);
                    AbstractC1460a.m5390v(abstractC1460aM5382C0);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            if (AbstractC4411c.m19660e(i10)) {
                return;
            }
            if (this.f17831g == null || c2141k == null || c2141k.m8213o() == null) {
                if (!this.f17832h || !AbstractC4411c.m19663m(i10, 8) || !AbstractC4411c.m19659d(i10) || c2141k == null || c2141k.m8192A() == C0434c.f1511d) {
                    m19767o().mo19667c(c2141k, i10);
                    return;
                } else {
                    ((InterfaceC1493c) this.f17827c.get()).mo5534c().m4459p(this.f17828d, c2141k);
                    m19767o().mo19667c(c2141k, i10);
                    return;
                }
            }
            try {
                try {
                    m19618s(m19617q(this.f17831g, c2141k));
                } catch (IOException e10) {
                    AbstractC1026a.m3960k("PartialDiskCacheProducer", "Error while merging image data", e10);
                    m19767o().onFailure(e10);
                }
                c2141k.close();
                this.f17831g.close();
                ((InterfaceC1493c) this.f17827c.get()).mo5534c().m4460s(this.f17828d);
            } catch (Throwable th) {
                c2141k.close();
                this.f17831g.close();
                throw th;
            }
        }

        private c(InterfaceC4433n interfaceC4433n, InterfaceC0927n interfaceC0927n, InterfaceC0123d interfaceC0123d, InterfaceC1297i interfaceC1297i, InterfaceC1289a interfaceC1289a, C2141k c2141k, boolean z10) {
            super(interfaceC4433n);
            this.f17827c = interfaceC0927n;
            this.f17828d = interfaceC0123d;
            this.f17829e = interfaceC1297i;
            this.f17830f = interfaceC1289a;
            this.f17831g = c2141k;
            this.f17832h = z10;
        }
    }

    public C4402V(InterfaceC0927n interfaceC0927n, InterfaceC1195k interfaceC1195k, InterfaceC1297i interfaceC1297i, InterfaceC1289a interfaceC1289a, InterfaceC4408a0 interfaceC4408a0) {
        this.f17815a = interfaceC0927n;
        this.f17816b = interfaceC1195k;
        this.f17817c = interfaceC1297i;
        this.f17818d = interfaceC1289a;
        this.f17819e = interfaceC4408a0;
    }

    /* JADX INFO: renamed from: e */
    private static Uri m19609e(C2807b c2807b) {
        return c2807b.m10936v().buildUpon().appendQueryParameter("fresco_partial", "true").build();
    }

    /* JADX INFO: renamed from: f */
    static Map m19610f(InterfaceC4414d0 interfaceC4414d0, InterfaceC4410b0 interfaceC4410b0, boolean z10, int i10) {
        if (interfaceC4414d0.mo9225g(interfaceC4410b0, "PartialDiskCacheProducer")) {
            return z10 ? C0920g.m3487of("cached_value_found", String.valueOf(z10), "encodedImageSize", String.valueOf(i10)) : C0920g.m3486of("cached_value_found", String.valueOf(z10));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static boolean m19611g(C2056f c2056f) {
        if (c2056f.m7910l()) {
            return true;
        }
        return c2056f.m7912n() && (c2056f.m7908i() instanceof CancellationException);
    }

    /* JADX INFO: renamed from: h */
    private InterfaceC2054d m19612h(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, InterfaceC0123d interfaceC0123d) {
        return new a(interfaceC4410b0.mo19658x0(), interfaceC4410b0, interfaceC4433n, interfaceC0123d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m19613i(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, InterfaceC0123d interfaceC0123d, C2141k c2141k) {
        this.f17819e.mo19467a(new c(interfaceC4433n, this.f17815a, interfaceC0123d, this.f17817c, this.f17818d, c2141k, interfaceC4410b0.mo19653h().m10938y(32)), interfaceC4410b0);
    }

    /* JADX INFO: renamed from: j */
    private void m19614j(AtomicBoolean atomicBoolean, InterfaceC4410b0 interfaceC4410b0) {
        interfaceC4410b0.mo19654i(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        C2807b c2807bMo19653h = interfaceC4410b0.mo19653h();
        boolean zM10938y = interfaceC4410b0.mo19653h().m10938y(16);
        boolean zM10938y2 = interfaceC4410b0.mo19653h().m10938y(32);
        if (!zM10938y && !zM10938y2) {
            this.f17819e.mo19467a(interfaceC4433n, interfaceC4410b0);
            return;
        }
        InterfaceC4414d0 interfaceC4414d0Mo19658x0 = interfaceC4410b0.mo19658x0();
        interfaceC4414d0Mo19658x0.mo9223e(interfaceC4410b0, "PartialDiskCacheProducer");
        InterfaceC0123d interfaceC0123dMo4462b = this.f17816b.mo4462b(c2807bMo19653h, m19609e(c2807bMo19653h), interfaceC4410b0.mo19651c());
        if (!zM10938y) {
            interfaceC4414d0Mo19658x0.mo9228j(interfaceC4410b0, "PartialDiskCacheProducer", m19610f(interfaceC4414d0Mo19658x0, interfaceC4410b0, false, 0));
            m19613i(interfaceC4433n, interfaceC4410b0, interfaceC0123dMo4462b, null);
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ((InterfaceC1493c) this.f17815a.get()).mo5534c().m4458m(interfaceC0123dMo4462b, atomicBoolean).m7906e(m19612h(interfaceC4433n, interfaceC4410b0, interfaceC0123dMo4462b));
            m19614j(atomicBoolean, interfaceC4410b0);
        }
    }
}
