package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.imageutils.BitmapUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p039D2.C0433b;
import p039D2.C0434c;
import p098I1.C0920g;
import p098I1.InterfaceC0927n;
import p110J1.AbstractC1026a;
import p134L1.InterfaceC1289a;
import p135L2.C1303c;
import p135L2.C1306f;
import p135L2.C1307g;
import p146M1.AbstractC1460a;
import p147M2.C1491a;
import p147M2.EnumC1504n;
import p183P2.C1900a;
import p183P2.C1905f;
import p183P2.InterfaceC1902c;
import p183P2.InterfaceC1904e;
import p194Q1.AbstractC2064f;
import p194Q1.C2059a;
import p207R2.C2141k;
import p207R2.C2145o;
import p207R2.InterfaceC2134d;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2136f;
import p207R2.InterfaceC2146p;
import p279X2.C2807b;
import p279X2.C2808c;
import p291Y2.C2918b;
import p303Z2.C3118a;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4437p implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: m */
    public static final a f17949m = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC1289a f17950a;

    /* JADX INFO: renamed from: b */
    private final Executor f17951b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1902c f17952c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1904e f17953d;

    /* JADX INFO: renamed from: e */
    private final EnumC1504n f17954e;

    /* JADX INFO: renamed from: f */
    private final boolean f17955f;

    /* JADX INFO: renamed from: g */
    private final boolean f17956g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC4408a0 f17957h;

    /* JADX INFO: renamed from: i */
    private final int f17958i;

    /* JADX INFO: renamed from: j */
    private final C1491a f17959j;

    /* JADX INFO: renamed from: k */
    private final Runnable f17960k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0927n f17961l;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final boolean m19737b(C2141k c2141k, C1303c c1303c) {
            return (((long) c2141k.getWidth()) * ((long) c2141k.getHeight())) * ((long) BitmapUtil.getPixelSizeForBitmapConfig(c1303c.f4302h)) > 104857600;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends d {

        /* JADX INFO: renamed from: k */
        final /* synthetic */ C4437p f17962k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4437p c4437p, InterfaceC4433n consumer, InterfaceC4410b0 producerContext, boolean z10, int i10) {
            super(c4437p, consumer, producerContext, z10, i10);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.f17962k = c4437p;
        }

        @Override // com.facebook.imagepipeline.producers.C4437p.d
        /* JADX INFO: renamed from: I */
        protected synchronized boolean mo19738I(C2141k c2141k, int i10) {
            return AbstractC4411c.m19660e(i10) ? false : super.mo19738I(c2141k, i10);
        }

        @Override // com.facebook.imagepipeline.producers.C4437p.d
        /* JADX INFO: renamed from: w */
        protected int mo19739w(C2141k encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return encodedImage.m8217x0();
        }

        @Override // com.facebook.imagepipeline.producers.C4437p.d
        /* JADX INFO: renamed from: y */
        protected InterfaceC2146p mo19740y() {
            InterfaceC2146p interfaceC2146pM8218d = C2145o.m8218d(0, false, false);
            Intrinsics.checkNotNullExpressionValue(interfaceC2146pM8218d, "of(...)");
            return interfaceC2146pM8218d;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class c extends d {

        /* JADX INFO: renamed from: k */
        private final C1905f f17963k;

        /* JADX INFO: renamed from: l */
        private final InterfaceC1904e f17964l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ C4437p f17965m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4437p c4437p, InterfaceC4433n consumer, InterfaceC4410b0 producerContext, C1905f progressiveJpegParser, InterfaceC1904e progressiveJpegConfig, boolean z10, int i10) {
            super(c4437p, consumer, producerContext, z10, i10);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            Intrinsics.checkNotNullParameter(progressiveJpegParser, "progressiveJpegParser");
            Intrinsics.checkNotNullParameter(progressiveJpegConfig, "progressiveJpegConfig");
            this.f17965m = c4437p;
            this.f17963k = progressiveJpegParser;
            this.f17964l = progressiveJpegConfig;
            m19756H(0);
        }

        @Override // com.facebook.imagepipeline.producers.C4437p.d
        /* JADX INFO: renamed from: I */
        protected synchronized boolean mo19738I(C2141k c2141k, int i10) {
            if (c2141k == null) {
                return false;
            }
            try {
                boolean zMo19738I = super.mo19738I(c2141k, i10);
                if (AbstractC4411c.m19660e(i10) || AbstractC4411c.m19663m(i10, 8)) {
                    if (!AbstractC4411c.m19663m(i10, 4) && C2141k.m8191q1(c2141k) && c2141k.m8192A() == C0433b.f1495b) {
                        if (!this.f17963k.m7381g(c2141k)) {
                            return false;
                        }
                        int iM7379d = this.f17963k.m7379d();
                        if (iM7379d <= m19757x()) {
                            return false;
                        }
                        if (iM7379d < this.f17964l.mo7373b(m19757x()) && !this.f17963k.m7380e()) {
                            return false;
                        }
                        m19756H(iM7379d);
                    }
                }
                return zMo19738I;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.facebook.imagepipeline.producers.C4437p.d
        /* JADX INFO: renamed from: w */
        protected int mo19739w(C2141k encodedImage) {
            Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
            return this.f17963k.m7378c();
        }

        @Override // com.facebook.imagepipeline.producers.C4437p.d
        /* JADX INFO: renamed from: y */
        protected InterfaceC2146p mo19740y() {
            InterfaceC2146p interfaceC2146pMo7372a = this.f17964l.mo7372a(this.f17963k.m7379d());
            Intrinsics.checkNotNullExpressionValue(interfaceC2146pMo7372a, "getQualityInfo(...)");
            return interfaceC2146pMo7372a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    abstract class d extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC4410b0 f17966c;

        /* JADX INFO: renamed from: d */
        private final String f17967d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC4414d0 f17968e;

        /* JADX INFO: renamed from: f */
        private final C1303c f17969f;

        /* JADX INFO: renamed from: g */
        private boolean f17970g;

        /* JADX INFO: renamed from: h */
        private final C4386G f17971h;

        /* JADX INFO: renamed from: i */
        private int f17972i;

        /* JADX INFO: renamed from: j */
        final /* synthetic */ C4437p f17973j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends AbstractC4417f {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ boolean f17975b;

            a(boolean z10) {
                this.f17975b = z10;
            }

            @Override // com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: a */
            public void mo3534a() {
                if (this.f17975b) {
                    d.this.m19754z();
                }
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC4417f, com.facebook.imagepipeline.producers.InterfaceC4412c0
            /* JADX INFO: renamed from: b */
            public void mo19588b() {
                if (d.this.f17966c.mo19648C0()) {
                    d.this.f17971h.m19507h();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final C4437p c4437p, InterfaceC4433n consumer, InterfaceC4410b0 producerContext, boolean z10, final int i10) {
            super(consumer);
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            Intrinsics.checkNotNullParameter(producerContext, "producerContext");
            this.f17973j = c4437p;
            this.f17966c = producerContext;
            this.f17967d = "ProgressiveDecoder";
            this.f17968e = producerContext.mo19658x0();
            C1303c c1303cM10922h = producerContext.mo19653h().m10922h();
            Intrinsics.checkNotNullExpressionValue(c1303cM10922h, "getImageDecodeOptions(...)");
            this.f17969f = c1303cM10922h;
            this.f17971h = new C4386G(c4437p.m19732f(), new C4386G.d() { // from class: com.facebook.imagepipeline.producers.q
                @Override // com.facebook.imagepipeline.producers.C4386G.d
                /* JADX INFO: renamed from: a */
                public final void mo19509a(C2141k c2141k, int i11) {
                    C4437p.d.m19748q(this.f17976a, c4437p, i10, c2141k, i11);
                }
            }, c1303cM10922h.f4295a);
            producerContext.mo19654i(new a(z10));
        }

        /* JADX INFO: renamed from: A */
        private final void m19741A(Throwable th) {
            m19744D(true);
            m19767o().onFailure(th);
        }

        /* JADX INFO: renamed from: B */
        private final void m19742B(InterfaceC2135e interfaceC2135e, int i10) {
            AbstractC1460a abstractC1460aM5523b = this.f17973j.m19729c().m5523b(interfaceC2135e);
            try {
                m19744D(AbstractC4411c.m19659d(i10));
                m19767o().mo19667c(abstractC1460aM5523b, i10);
            } finally {
                AbstractC1460a.m5390v(abstractC1460aM5523b);
            }
        }

        /* JADX INFO: renamed from: C */
        private final InterfaceC2135e m19743C(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p) {
            boolean z10 = this.f17973j.m19734h() != null && ((Boolean) this.f17973j.m19735i().get()).booleanValue();
            try {
                return this.f17973j.m19733g().mo7367a(c2141k, i10, interfaceC2146p, this.f17969f);
            } catch (OutOfMemoryError e10) {
                if (!z10) {
                    throw e10;
                }
                Runnable runnableM19734h = this.f17973j.m19734h();
                if (runnableM19734h != null) {
                    runnableM19734h.run();
                }
                System.gc();
                return this.f17973j.m19733g().mo7367a(c2141k, i10, interfaceC2146p, this.f17969f);
            }
        }

        /* JADX INFO: renamed from: D */
        private final void m19744D(boolean z10) {
            synchronized (this) {
                if (z10) {
                    if (!this.f17970g) {
                        m19767o().mo19666b(1.0f);
                        this.f17970g = true;
                        Unit unit = Unit.f30640a;
                        this.f17971h.m19505c();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: E */
        private final void m19745E(C2141k c2141k) {
            if (c2141k.m8192A() != C0433b.f1495b) {
                return;
            }
            c2141k.m8202P1(C3118a.m12157c(c2141k, BitmapUtil.getPixelSizeForBitmapConfig(this.f17969f.f4302h), 104857600));
        }

        /* JADX INFO: renamed from: G */
        private final void m19746G(C2141k c2141k, InterfaceC2135e interfaceC2135e, int i10) {
            this.f17966c.mo8164F("encoded_width", Integer.valueOf(c2141k.getWidth()));
            this.f17966c.mo8164F("encoded_height", Integer.valueOf(c2141k.getHeight()));
            this.f17966c.mo8164F("encoded_size", Integer.valueOf(c2141k.m8217x0()));
            this.f17966c.mo8164F("image_color_space", c2141k.m8214p());
            if (interfaceC2135e instanceof InterfaceC2134d) {
                this.f17966c.mo8164F("bitmap_config", String.valueOf(((InterfaceC2134d) interfaceC2135e).mo8174Z0().getConfig()));
            }
            if (interfaceC2135e != null) {
                interfaceC2135e.mo8167p(this.f17966c.getExtras());
            }
            this.f17966c.mo8164F("last_scan_num", Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final void m19748q(d this$0, C4437p this$1, int i10, C2141k c2141k, int i11) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            if (c2141k != null) {
                C2807b c2807bMo19653h = this$0.f17966c.mo19653h();
                this$0.f17966c.mo8164F("image_format", c2141k.m8192A().m1682a());
                Uri uriM10936v = c2807bMo19653h.m10936v();
                c2141k.m8203Q1(uriM10936v != null ? uriM10936v.toString() : null);
                EnumC1504n enumC1504nM10921g = c2807bMo19653h.m10921g();
                if (enumC1504nM10921g == null) {
                    enumC1504nM10921g = this$1.m19731e();
                }
                boolean zM19663m = AbstractC4411c.m19663m(i11, 16);
                if ((enumC1504nM10921g == EnumC1504n.ALWAYS || (enumC1504nM10921g == EnumC1504n.AUTO && !zM19663m)) && (this$1.m19730d() || !AbstractC2064f.m7945n(c2807bMo19653h.m10936v()))) {
                    C1307g c1307gM10934t = c2807bMo19653h.m10934t();
                    Intrinsics.checkNotNullExpressionValue(c1307gM10934t, "getRotationOptions(...)");
                    c2141k.m8202P1(C3118a.m12156b(c1307gM10934t, c2807bMo19653h.m10932r(), c2141k, i10));
                }
                if (this$0.f17966c.mo19655j().mo5604F().m5710i()) {
                    this$0.m19745E(c2141k);
                }
                this$0.m19752u(c2141k, i11, this$0.f17972i);
            }
        }

        /* JADX INFO: renamed from: u */
        private final void m19752u(C2141k c2141k, int i10, int i11) {
            InterfaceC2135e interfaceC2135eM19743C;
            int i12 = i10;
            if ((c2141k.m8192A() == C0433b.f1495b || !AbstractC4411c.m19660e(i12)) && !this.f17970g && C2141k.m8191q1(c2141k)) {
                if (Intrinsics.m34617b(c2141k.m8192A(), C0433b.f1497d) && C4437p.f17949m.m19737b(c2141k, this.f17969f)) {
                    IllegalStateException illegalStateException = new IllegalStateException("Image is too big to attempt decoding: w = " + c2141k.getWidth() + ", h = " + c2141k.getHeight() + ", pixel config = " + this.f17969f.f4302h + ", max bitmap size = 104857600");
                    this.f17968e.mo9229k(this.f17966c, "DecodeProducer", illegalStateException, null);
                    m19741A(illegalStateException);
                    return;
                }
                C0434c c0434cM8192A = c2141k.m8192A();
                Intrinsics.checkNotNullExpressionValue(c0434cM8192A, "getImageFormat(...)");
                String strM1682a = c0434cM8192A.m1682a();
                String str = "unknown";
                String str2 = strM1682a == null ? "unknown" : strM1682a;
                String str3 = c2141k.getWidth() + "x" + c2141k.getHeight();
                String strValueOf = String.valueOf(c2141k.m8205U());
                boolean zM19659d = AbstractC4411c.m19659d(i12);
                boolean z10 = zM19659d && !AbstractC4411c.m19663m(i12, 8);
                boolean zM19663m = AbstractC4411c.m19663m(i12, 4);
                C1306f c1306fM10932r = this.f17966c.mo19653h().m10932r();
                if (c1306fM10932r != null) {
                    str = c1306fM10932r.f4326a + "x" + c1306fM10932r.f4327b;
                }
                try {
                    long jM19506f = this.f17971h.m19506f();
                    String string = this.f17966c.mo19653h().m10936v().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    int iM8217x0 = (z10 || zM19663m) ? c2141k.m8217x0() : mo19739w(c2141k);
                    InterfaceC2146p interfaceC2146pMo19740y = (z10 || zM19663m) ? C2145o.f7309d : mo19740y();
                    this.f17968e.mo9223e(this.f17966c, "DecodeProducer");
                    try {
                        Intrinsics.m34619d(interfaceC2146pMo19740y);
                        interfaceC2135eM19743C = m19743C(c2141k, iM8217x0, interfaceC2146pMo19740y);
                        try {
                            if (c2141k.m8205U() != 1) {
                                i12 |= 16;
                            }
                            this.f17968e.mo9228j(this.f17966c, "DecodeProducer", m19753v(interfaceC2135eM19743C, jM19506f, interfaceC2146pMo19740y, zM19659d, str2, str3, str, strValueOf));
                            m19746G(c2141k, interfaceC2135eM19743C, i11);
                            m19742B(interfaceC2135eM19743C, i12);
                        } catch (Exception e10) {
                            e = e10;
                            interfaceC2146pMo19740y = interfaceC2146pMo19740y;
                            str = str;
                            jM19506f = jM19506f;
                            Intrinsics.m34619d(interfaceC2146pMo19740y);
                            this.f17968e.mo9229k(this.f17966c, "DecodeProducer", e, m19753v(interfaceC2135eM19743C, jM19506f, interfaceC2146pMo19740y, zM19659d, str2, str3, str, strValueOf));
                            m19741A(e);
                        }
                    } catch (C1900a e11) {
                        try {
                            C2141k c2141kM7363a = e11.m7363a();
                            AbstractC1026a.m3946H(this.f17967d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e11.getMessage(), string, c2141kM7363a.m8215v(10), Integer.valueOf(c2141kM7363a.m8217x0()));
                            throw e11;
                        } catch (Exception e12) {
                            e = e12;
                            interfaceC2135eM19743C = null;
                            Intrinsics.m34619d(interfaceC2146pMo19740y);
                            this.f17968e.mo9229k(this.f17966c, "DecodeProducer", e, m19753v(interfaceC2135eM19743C, jM19506f, interfaceC2146pMo19740y, zM19659d, str2, str3, str, strValueOf));
                            m19741A(e);
                        }
                    } catch (Exception e13) {
                        e = e13;
                        interfaceC2135eM19743C = null;
                        Intrinsics.m34619d(interfaceC2146pMo19740y);
                        this.f17968e.mo9229k(this.f17966c, "DecodeProducer", e, m19753v(interfaceC2135eM19743C, jM19506f, interfaceC2146pMo19740y, zM19659d, str2, str3, str, strValueOf));
                        m19741A(e);
                    }
                } finally {
                    C2141k.m8189h(c2141k);
                }
            }
        }

        /* JADX INFO: renamed from: v */
        private final Map m19753v(InterfaceC2135e interfaceC2135e, long j10, InterfaceC2146p interfaceC2146p, boolean z10, String str, String str2, String str3, String str4) {
            Map extras;
            Object obj;
            String string = null;
            if (!this.f17968e.mo9225g(this.f17966c, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(j10);
            String strValueOf2 = String.valueOf(interfaceC2146p.mo8220b());
            String strValueOf3 = String.valueOf(z10);
            if (interfaceC2135e != null && (extras = interfaceC2135e.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            if (!(interfaceC2135e instanceof InterfaceC2136f)) {
                String str5 = string;
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                if (str5 != null) {
                    map.put("non_fatal_decode_error", str5);
                }
                return C0920g.m3485a(map);
            }
            String str6 = string;
            Bitmap bitmapMo8174Z0 = ((InterfaceC2136f) interfaceC2135e).mo8174Z0();
            Intrinsics.checkNotNullExpressionValue(bitmapMo8174Z0, "getUnderlyingBitmap(...)");
            String str7 = bitmapMo8174Z0.getWidth() + "x" + bitmapMo8174Z0.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            int byteCount = bitmapMo8174Z0.getByteCount();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(byteCount);
            map2.put("byteCount", sb2.toString());
            if (str6 != null) {
                map2.put("non_fatal_decode_error", str6);
            }
            return C0920g.m3485a(map2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public final void m19754z() {
            m19744D(true);
            m19767o().mo19665a();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            if (!C2918b.m11442d()) {
                boolean zM19659d = AbstractC4411c.m19659d(i10);
                if (zM19659d) {
                    if (c2141k == null) {
                        boolean zM34617b = Intrinsics.m34617b(this.f17966c.mo19673A("cached_value_found"), Boolean.TRUE);
                        if (!this.f17966c.mo19655j().mo5604F().m5709h() || this.f17966c.mo19650Y0() == C2807b.c.FULL_FETCH || zM34617b) {
                            m19741A(new C2059a("Encoded image is null."));
                            return;
                        }
                    } else if (!c2141k.m8212m1()) {
                        m19741A(new C2059a("Encoded image is not valid."));
                        return;
                    }
                }
                if (mo19738I(c2141k, i10)) {
                    boolean zM19663m = AbstractC4411c.m19663m(i10, 4);
                    if (zM19659d || zM19663m || this.f17966c.mo19648C0()) {
                        this.f17971h.m19507h();
                        return;
                    }
                    return;
                }
                return;
            }
            C2918b.m11439a("DecodeProducer#onNewResultImpl");
            try {
                boolean zM19659d2 = AbstractC4411c.m19659d(i10);
                if (zM19659d2) {
                    if (c2141k == null) {
                        boolean zM34617b2 = Intrinsics.m34617b(this.f17966c.mo19673A("cached_value_found"), Boolean.TRUE);
                        if (!this.f17966c.mo19655j().mo5604F().m5709h() || this.f17966c.mo19650Y0() == C2807b.c.FULL_FETCH || zM34617b2) {
                            m19741A(new C2059a("Encoded image is null."));
                            return;
                        }
                    } else if (!c2141k.m8212m1()) {
                        m19741A(new C2059a("Encoded image is not valid."));
                        return;
                    }
                }
                if (mo19738I(c2141k, i10)) {
                    boolean zM19663m2 = AbstractC4411c.m19663m(i10, 4);
                    if (zM19659d2 || zM19663m2 || this.f17966c.mo19648C0()) {
                        this.f17971h.m19507h();
                    }
                    Unit unit = Unit.f30640a;
                }
            } finally {
                C2918b.m11440b();
            }
        }

        /* JADX INFO: renamed from: H */
        protected final void m19756H(int i10) {
            this.f17972i = i10;
        }

        /* JADX INFO: renamed from: I */
        protected boolean mo19738I(C2141k c2141k, int i10) {
            return this.f17971h.m19508k(c2141k, i10);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: f */
        public void mo6565f() {
            m19754z();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: g */
        public void mo6566g(Throwable t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            m19741A(t10);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: i */
        protected void mo6568i(float f10) {
            super.mo6568i(f10 * 0.99f);
        }

        /* JADX INFO: renamed from: w */
        protected abstract int mo19739w(C2141k c2141k);

        /* JADX INFO: renamed from: x */
        protected final int m19757x() {
            return this.f17972i;
        }

        /* JADX INFO: renamed from: y */
        protected abstract InterfaceC2146p mo19740y();
    }

    public C4437p(InterfaceC1289a byteArrayPool, Executor executor, InterfaceC1902c imageDecoder, InterfaceC1904e progressiveJpegConfig, EnumC1504n downsampleMode, boolean z10, boolean z11, InterfaceC4408a0 inputProducer, int i10, C1491a closeableReferenceFactory, Runnable runnable, InterfaceC0927n recoverFromDecoderOOM) {
        Intrinsics.checkNotNullParameter(byteArrayPool, "byteArrayPool");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(imageDecoder, "imageDecoder");
        Intrinsics.checkNotNullParameter(progressiveJpegConfig, "progressiveJpegConfig");
        Intrinsics.checkNotNullParameter(downsampleMode, "downsampleMode");
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
        Intrinsics.checkNotNullParameter(closeableReferenceFactory, "closeableReferenceFactory");
        Intrinsics.checkNotNullParameter(recoverFromDecoderOOM, "recoverFromDecoderOOM");
        this.f17950a = byteArrayPool;
        this.f17951b = executor;
        this.f17952c = imageDecoder;
        this.f17953d = progressiveJpegConfig;
        this.f17954e = downsampleMode;
        this.f17955f = z10;
        this.f17956g = z11;
        this.f17957h = inputProducer;
        this.f17958i = i10;
        this.f17959j = closeableReferenceFactory;
        this.f17960k = runnable;
        this.f17961l = recoverFromDecoderOOM;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n consumer, InterfaceC4410b0 context) {
        C4437p c4437p;
        InterfaceC4410b0 interfaceC4410b0;
        InterfaceC4433n cVar;
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C2918b.m11442d()) {
            C2918b.m11439a("DecodeProducer#produceResults");
            try {
                C2807b c2807bMo19653h = context.mo19653h();
                this.f17957h.mo19467a((AbstractC2064f.m7945n(c2807bMo19653h.m10936v()) || C2808c.m10945s(c2807bMo19653h.m10936v())) ? new c(this, consumer, context, new C1905f(this.f17950a), this.f17953d, this.f17956g, this.f17958i) : new b(this, consumer, context, this.f17956g, this.f17958i), context);
                Unit unit = Unit.f30640a;
                return;
            } finally {
                C2918b.m11440b();
            }
        }
        C2807b c2807bMo19653h2 = context.mo19653h();
        if (AbstractC2064f.m7945n(c2807bMo19653h2.m10936v()) || C2808c.m10945s(c2807bMo19653h2.m10936v())) {
            c4437p = this;
            interfaceC4410b0 = context;
            cVar = new c(c4437p, consumer, interfaceC4410b0, new C1905f(c4437p.f17950a), c4437p.f17953d, c4437p.f17956g, c4437p.f17958i);
        } else {
            cVar = new b(this, consumer, context, this.f17956g, this.f17958i);
            c4437p = this;
            interfaceC4410b0 = context;
        }
        c4437p.f17957h.mo19467a(cVar, interfaceC4410b0);
    }

    /* JADX INFO: renamed from: c */
    public final C1491a m19729c() {
        return this.f17959j;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19730d() {
        return this.f17955f;
    }

    /* JADX INFO: renamed from: e */
    public final EnumC1504n m19731e() {
        return this.f17954e;
    }

    /* JADX INFO: renamed from: f */
    public final Executor m19732f() {
        return this.f17951b;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC1902c m19733g() {
        return this.f17952c;
    }

    /* JADX INFO: renamed from: h */
    public final Runnable m19734h() {
        return this.f17960k;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC0927n m19735i() {
        return this.f17961l;
    }
}
