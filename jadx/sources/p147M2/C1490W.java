package p147M2;

import android.content.ContentResolver;
import android.net.Uri;
import android.support.v4.media.session.AbstractC3267b;
import com.facebook.imagepipeline.producers.C4380A;
import com.facebook.imagepipeline.producers.C4387H;
import com.facebook.imagepipeline.producers.C4388I;
import com.facebook.imagepipeline.producers.C4394M;
import com.facebook.imagepipeline.producers.C4395N;
import com.facebook.imagepipeline.producers.C4396O;
import com.facebook.imagepipeline.producers.C4397P;
import com.facebook.imagepipeline.producers.C4402V;
import com.facebook.imagepipeline.producers.C4405Y;
import com.facebook.imagepipeline.producers.C4407a;
import com.facebook.imagepipeline.producers.C4418f0;
import com.facebook.imagepipeline.producers.C4419g;
import com.facebook.imagepipeline.producers.C4420g0;
import com.facebook.imagepipeline.producers.C4421h;
import com.facebook.imagepipeline.producers.C4422h0;
import com.facebook.imagepipeline.producers.C4423i;
import com.facebook.imagepipeline.producers.C4427k;
import com.facebook.imagepipeline.producers.C4428k0;
import com.facebook.imagepipeline.producers.C4429l;
import com.facebook.imagepipeline.producers.C4435o;
import com.facebook.imagepipeline.producers.C4436o0;
import com.facebook.imagepipeline.producers.C4437p;
import com.facebook.imagepipeline.producers.C4440q0;
import com.facebook.imagepipeline.producers.C4443s;
import com.facebook.imagepipeline.producers.C4447v;
import com.facebook.imagepipeline.producers.C4448w;
import com.facebook.imagepipeline.producers.C4450y;
import com.facebook.imagepipeline.producers.InterfaceC4401U;
import com.facebook.imagepipeline.producers.InterfaceC4408a0;
import com.facebook.imagepipeline.producers.InterfaceC4432m0;
import com.facebook.imagepipeline.producers.InterfaceC4442r0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p098I1.AbstractC0924k;
import p122K1.C1179a;
import p279X2.C2807b;
import p291Y2.C2918b;
import p303Z2.InterfaceC3121d;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: M2.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1490W {

    /* JADX INFO: renamed from: K */
    public static final a f4773K = new a(null);

    /* JADX INFO: renamed from: A */
    private final Lazy f4774A;

    /* JADX INFO: renamed from: B */
    private final Lazy f4775B;

    /* JADX INFO: renamed from: C */
    private final Lazy f4776C;

    /* JADX INFO: renamed from: D */
    private final Lazy f4777D;

    /* JADX INFO: renamed from: E */
    private final Lazy f4778E;

    /* JADX INFO: renamed from: F */
    private final Lazy f4779F;

    /* JADX INFO: renamed from: G */
    private final Lazy f4780G;

    /* JADX INFO: renamed from: H */
    private final Lazy f4781H;

    /* JADX INFO: renamed from: I */
    private final Lazy f4782I;

    /* JADX INFO: renamed from: J */
    private final Lazy f4783J;

    /* JADX INFO: renamed from: a */
    private final ContentResolver f4784a;

    /* JADX INFO: renamed from: b */
    private final C1471C f4785b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4401U f4786c;

    /* JADX INFO: renamed from: d */
    private final boolean f4787d;

    /* JADX INFO: renamed from: e */
    private final boolean f4788e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC4432m0 f4789f;

    /* JADX INFO: renamed from: g */
    private final EnumC1504n f4790g;

    /* JADX INFO: renamed from: h */
    private final boolean f4791h;

    /* JADX INFO: renamed from: i */
    private final boolean f4792i;

    /* JADX INFO: renamed from: j */
    private final boolean f4793j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC3121d f4794k;

    /* JADX INFO: renamed from: l */
    private final boolean f4795l;

    /* JADX INFO: renamed from: m */
    private final boolean f4796m;

    /* JADX INFO: renamed from: n */
    private final boolean f4797n;

    /* JADX INFO: renamed from: o */
    private final Set f4798o;

    /* JADX INFO: renamed from: p */
    private Map f4799p;

    /* JADX INFO: renamed from: q */
    private Map f4800q;

    /* JADX INFO: renamed from: r */
    private Map f4801r;

    /* JADX INFO: renamed from: s */
    private final Lazy f4802s;

    /* JADX INFO: renamed from: t */
    private final Lazy f4803t;

    /* JADX INFO: renamed from: u */
    private final Lazy f4804u;

    /* JADX INFO: renamed from: v */
    private final Lazy f4805v;

    /* JADX INFO: renamed from: w */
    private final Lazy f4806w;

    /* JADX INFO: renamed from: x */
    private final Lazy f4807x;

    /* JADX INFO: renamed from: y */
    private final Lazy f4808y;

    /* JADX INFO: renamed from: z */
    private final Lazy f4809z;

    /* JADX INFO: renamed from: M2.W$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final String m5519c(Uri uri) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string.length() <= 30) {
                return string;
            }
            String strSubstring = string.substring(0, 30);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + "...";
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final void m5520d(C2807b c2807b) {
            AbstractC0924k.m3497b(Boolean.valueOf(c2807b.m10925k().m10942b() <= C2807b.c.ENCODED_MEMORY_CACHE.m10942b()));
        }

        private a() {
        }
    }

    public C1490W(ContentResolver contentResolver, C1471C producerFactory, InterfaceC4401U networkFetcher, boolean z10, boolean z11, InterfaceC4432m0 threadHandoffProducerQueue, EnumC1504n downsampleMode, boolean z12, boolean z13, boolean z14, InterfaceC3121d imageTranscoderFactory, boolean z15, boolean z16, boolean z17, Set set) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        Intrinsics.checkNotNullParameter(producerFactory, "producerFactory");
        Intrinsics.checkNotNullParameter(networkFetcher, "networkFetcher");
        Intrinsics.checkNotNullParameter(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        Intrinsics.checkNotNullParameter(downsampleMode, "downsampleMode");
        Intrinsics.checkNotNullParameter(imageTranscoderFactory, "imageTranscoderFactory");
        this.f4784a = contentResolver;
        this.f4785b = producerFactory;
        this.f4786c = networkFetcher;
        this.f4787d = z10;
        this.f4788e = z11;
        this.f4789f = threadHandoffProducerQueue;
        this.f4790g = downsampleMode;
        this.f4791h = z12;
        this.f4792i = z13;
        this.f4793j = z14;
        this.f4794k = imageTranscoderFactory;
        this.f4795l = z15;
        this.f4796m = z16;
        this.f4797n = z17;
        this.f4798o = set;
        this.f4799p = new LinkedHashMap();
        this.f4800q = new LinkedHashMap();
        this.f4801r = new LinkedHashMap();
        this.f4802s = AbstractC8202g.m35228a(new Function0() { // from class: M2.D
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5466f0(this.f4755a);
            }
        });
        this.f4803t = AbstractC8202g.m35228a(new Function0() { // from class: M2.V
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5454Z(this.f4772a);
            }
        });
        this.f4804u = AbstractC8202g.m35228a(new Function0() { // from class: M2.E
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5452X(this.f4756a);
            }
        });
        this.f4805v = AbstractC8202g.m35228a(new Function0() { // from class: M2.F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5468g0(this.f4757a);
            }
        });
        this.f4806w = AbstractC8202g.m35228a(new Function0() { // from class: M2.G
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5491u(this.f4758a);
            }
        });
        this.f4807x = AbstractC8202g.m35228a(new Function0() { // from class: M2.H
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5470h0(this.f4759a);
            }
        });
        this.f4808y = AbstractC8202g.m35228a(new Function0() { // from class: M2.I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5492v(this.f4760a);
            }
        });
        this.f4809z = AbstractC8202g.m35228a(new Function0() { // from class: M2.J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5456a0(this.f4761a);
            }
        });
        this.f4774A = AbstractC8202g.m35228a(new Function0() { // from class: M2.K
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5490t(this.f4762a);
            }
        });
        this.f4775B = AbstractC8202g.m35228a(new Function0() { // from class: M2.L
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5489s(this.f4763a);
            }
        });
        this.f4776C = AbstractC8202g.m35228a(new Function0() { // from class: M2.M
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5458b0(this.f4764a);
            }
        });
        this.f4777D = AbstractC8202g.m35228a(new Function0() { // from class: M2.N
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5464e0(this.f4765a);
            }
        });
        this.f4778E = AbstractC8202g.m35228a(new Function0() { // from class: M2.O
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5453Y(this.f4766a);
            }
        });
        this.f4779F = AbstractC8202g.m35228a(new Function0() { // from class: M2.P
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5462d0(this.f4767a);
            }
        });
        this.f4780G = AbstractC8202g.m35228a(new Function0() { // from class: M2.Q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5488r0(this.f4768a);
            }
        });
        this.f4781H = AbstractC8202g.m35228a(new Function0() { // from class: M2.S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5460c0(this.f4769a);
            }
        });
        this.f4782I = AbstractC8202g.m35228a(new Function0() { // from class: M2.T
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5451W(this.f4770a);
            }
        });
        this.f4783J = AbstractC8202g.m35228a(new Function0() { // from class: M2.U
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1490W.m5493w(this.f4771a);
            }
        });
    }

    /* JADX INFO: renamed from: A */
    private final InterfaceC4408a0 m5447A(C2807b c2807b) {
        InterfaceC4408a0 interfaceC4408a0M5509S;
        if (!C2918b.m11442d()) {
            Uri uriM10936v = c2807b.m10936v();
            Intrinsics.checkNotNullExpressionValue(uriM10936v, "getSourceUri(...)");
            if (uriM10936v == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iM10937w = c2807b.m10937w();
            if (iM10937w == 0) {
                return m5509S();
            }
            switch (iM10937w) {
                case 2:
                    return c2807b.m10923i() ? m5506P() : m5507Q();
                case 3:
                    return c2807b.m10923i() ? m5506P() : m5504N();
                case 4:
                    if (c2807b.m10923i()) {
                        return m5506P();
                    }
                    return C1179a.m4409c(this.f4784a.getType(uriM10936v)) ? m5507Q() : m5501K();
                case 5:
                    return m5499I();
                case 6:
                    return m5505O();
                case 7:
                    return m5495D();
                case 8:
                    return m5511V();
                default:
                    Set set = this.f4798o;
                    if (set != null) {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            AbstractC3267b.m12643a(it.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f4773K.m5519c(uriM10936v));
            }
        }
        C2918b.m11439a("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri uriM10936v2 = c2807b.m10936v();
            Intrinsics.checkNotNullExpressionValue(uriM10936v2, "getSourceUri(...)");
            if (uriM10936v2 == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iM10937w2 = c2807b.m10937w();
            if (iM10937w2 != 0) {
                switch (iM10937w2) {
                    case 2:
                        if (c2807b.m10923i()) {
                            InterfaceC4408a0 interfaceC4408a0M5506P = m5506P();
                            C2918b.m11440b();
                            return interfaceC4408a0M5506P;
                        }
                        interfaceC4408a0M5509S = m5507Q();
                        break;
                    case 3:
                        if (c2807b.m10923i()) {
                            InterfaceC4408a0 interfaceC4408a0M5506P2 = m5506P();
                            C2918b.m11440b();
                            return interfaceC4408a0M5506P2;
                        }
                        interfaceC4408a0M5509S = m5504N();
                        break;
                    case 4:
                        if (c2807b.m10923i()) {
                            InterfaceC4408a0 interfaceC4408a0M5506P3 = m5506P();
                            C2918b.m11440b();
                            return interfaceC4408a0M5506P3;
                        }
                        if (C1179a.m4409c(this.f4784a.getType(uriM10936v2))) {
                            InterfaceC4408a0 interfaceC4408a0M5507Q = m5507Q();
                            C2918b.m11440b();
                            return interfaceC4408a0M5507Q;
                        }
                        interfaceC4408a0M5509S = m5501K();
                        break;
                    case 5:
                        interfaceC4408a0M5509S = m5499I();
                        break;
                    case 6:
                        interfaceC4408a0M5509S = m5505O();
                        break;
                    case 7:
                        interfaceC4408a0M5509S = m5495D();
                        break;
                    case 8:
                        interfaceC4408a0M5509S = m5511V();
                        break;
                    default:
                        Set set2 = this.f4798o;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            if (it2.hasNext()) {
                                AbstractC3267b.m12643a(it2.next());
                                throw null;
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f4773K.m5519c(uriM10936v2));
                }
            } else {
                interfaceC4408a0M5509S = m5509S();
            }
            C2918b.m11440b();
            return interfaceC4408a0M5509S;
        } catch (Throwable th) {
            C2918b.m11440b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: B */
    private final synchronized InterfaceC4408a0 m5448B(InterfaceC4408a0 interfaceC4408a0) {
        InterfaceC4408a0 interfaceC4408a0M5427f;
        interfaceC4408a0M5427f = (InterfaceC4408a0) this.f4801r.get(interfaceC4408a0);
        if (interfaceC4408a0M5427f == null) {
            interfaceC4408a0M5427f = this.f4785b.m5427f(interfaceC4408a0);
            this.f4801r.put(interfaceC4408a0, interfaceC4408a0M5427f);
        }
        return interfaceC4408a0M5427f;
    }

    /* JADX INFO: renamed from: F */
    private final synchronized InterfaceC4408a0 m5449F(InterfaceC4408a0 interfaceC4408a0) {
        C4443s c4443sM5431k;
        c4443sM5431k = this.f4785b.m5431k(interfaceC4408a0);
        Intrinsics.checkNotNullExpressionValue(c4443sM5431k, "newDelayProducer(...)");
        return c4443sM5431k;
    }

    /* JADX INFO: renamed from: U */
    private final synchronized InterfaceC4408a0 m5450U(InterfaceC4408a0 interfaceC4408a0) {
        InterfaceC4408a0 interfaceC4408a0M5416A;
        interfaceC4408a0M5416A = (InterfaceC4408a0) this.f4799p.get(interfaceC4408a0);
        if (interfaceC4408a0M5416A == null) {
            C4405Y c4405yM5417B = this.f4785b.m5417B(interfaceC4408a0);
            Intrinsics.checkNotNullExpressionValue(c4405yM5417B, "newPostprocessorProducer(...)");
            interfaceC4408a0M5416A = this.f4785b.m5416A(c4405yM5417B);
            this.f4799p.put(interfaceC4408a0, interfaceC4408a0M5416A);
        }
        return interfaceC4408a0M5416A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final InterfaceC4408a0 m5451W(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4387H c4387hM5437q = this$0.f4785b.m5437q();
        Intrinsics.checkNotNullExpressionValue(c4387hM5437q, "newLocalAssetFetchProducer(...)");
        return this$0.m5475k0(c4387hM5437q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final C4420g0 m5452X(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return new C4420g0(this$0.m5514x());
        }
        C2918b.m11439a("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init");
        try {
            return new C4420g0(this$0.m5514x());
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final InterfaceC4408a0 m5453Y(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4388I c4388iM5438r = this$0.f4785b.m5438r();
        Intrinsics.checkNotNullExpressionValue(c4388iM5438r, "newLocalContentUriFetchProducer(...)");
        return this$0.m5477l0(c4388iM5438r, new InterfaceC4442r0[]{this$0.f4785b.m5439s(), this$0.f4785b.m5440t()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final C4420g0 m5454Z(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return new C4420g0(this$0.m5515y());
        }
        C2918b.m11439a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
        try {
            return new C4420g0(this$0.m5515y());
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final C4428k0 m5456a0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return this$0.f4785b.m5420E(this$0.m5515y());
        }
        C2918b.m11439a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
        try {
            return this$0.f4785b.m5420E(this$0.m5515y());
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC4408a0 m5458b0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4394M c4394mM5441u = this$0.f4785b.m5441u();
        Intrinsics.checkNotNullExpressionValue(c4394mM5441u, "newLocalFileFetchProducer(...)");
        return this$0.m5475k0(c4394mM5441u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final InterfaceC4408a0 m5460c0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4395N c4395nM5442v = this$0.f4785b.m5442v();
        Intrinsics.checkNotNullExpressionValue(c4395nM5442v, "newLocalResourceFetchProducer(...)");
        return this$0.m5475k0(c4395nM5442v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public static final InterfaceC4408a0 m5462d0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4396O c4396oM5443w = this$0.f4785b.m5443w();
        Intrinsics.checkNotNullExpressionValue(c4396oM5443w, "newLocalThumbnailBitmapSdk29Producer(...)");
        return this$0.m5472i0(c4396oM5443w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final InterfaceC4408a0 m5464e0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4397P c4397pM5444x = this$0.f4785b.m5444x();
        Intrinsics.checkNotNullExpressionValue(c4397pM5444x, "newLocalVideoThumbnailProducer(...)");
        return this$0.m5472i0(c4397pM5444x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final C4420g0 m5466f0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return new C4420g0(this$0.m5516z());
        }
        C2918b.m11439a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
        try {
            return new C4420g0(this$0.m5516z());
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final InterfaceC4408a0 m5468g0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return this$0.m5512j0(this$0.m5494C());
        }
        C2918b.m11439a("ProducerSequenceFactory#getNetworkFetchSequence:init");
        try {
            return this$0.m5512j0(this$0.m5494C());
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final C4428k0 m5470h0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return this$0.f4785b.m5420E(this$0.m5516z());
        }
        C2918b.m11439a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        try {
            return this$0.f4785b.m5420E(this$0.m5516z());
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: i0 */
    private final InterfaceC4408a0 m5472i0(InterfaceC4408a0 interfaceC4408a0) {
        C4423i c4423iM5426e = this.f4785b.m5426e(interfaceC4408a0);
        Intrinsics.checkNotNullExpressionValue(c4423iM5426e, "newBitmapMemoryCacheProducer(...)");
        C4421h c4421hM5425d = this.f4785b.m5425d(c4423iM5426e);
        Intrinsics.checkNotNullExpressionValue(c4421hM5425d, "newBitmapMemoryCacheKeyMultiplexProducer(...)");
        InterfaceC4408a0 interfaceC4408a0M5423b = this.f4785b.m5423b(c4421hM5425d, this.f4789f);
        Intrinsics.checkNotNullExpressionValue(interfaceC4408a0M5423b, "newBackgroundThreadHandoffProducer(...)");
        if (!this.f4795l && !this.f4796m) {
            C4419g c4419gM5424c = this.f4785b.m5424c(interfaceC4408a0M5423b);
            Intrinsics.checkNotNullExpressionValue(c4419gM5424c, "newBitmapMemoryCacheGetProducer(...)");
            return c4419gM5424c;
        }
        C4419g c4419gM5424c2 = this.f4785b.m5424c(interfaceC4408a0M5423b);
        Intrinsics.checkNotNullExpressionValue(c4419gM5424c2, "newBitmapMemoryCacheGetProducer(...)");
        C4427k c4427kM5428g = this.f4785b.m5428g(c4419gM5424c2);
        Intrinsics.checkNotNullExpressionValue(c4427kM5428g, "newBitmapProbeProducer(...)");
        return c4427kM5428g;
    }

    /* JADX INFO: renamed from: k0 */
    private final InterfaceC4408a0 m5475k0(InterfaceC4408a0 interfaceC4408a0) {
        return m5477l0(interfaceC4408a0, new InterfaceC4442r0[]{this.f4785b.m5440t()});
    }

    /* JADX INFO: renamed from: l0 */
    private final InterfaceC4408a0 m5477l0(InterfaceC4408a0 interfaceC4408a0, InterfaceC4442r0[] interfaceC4442r0Arr) {
        return m5512j0(m5486q0(m5482o0(interfaceC4408a0), interfaceC4442r0Arr));
    }

    /* JADX INFO: renamed from: n0 */
    private final InterfaceC4408a0 m5480n0(InterfaceC4408a0 interfaceC4408a0) {
        C4448w c4448wM5433m;
        C4448w c4448wM5433m2;
        if (!C2918b.m11442d()) {
            if (this.f4792i) {
                C4402V c4402vM5446z = this.f4785b.m5446z(interfaceC4408a0);
                Intrinsics.checkNotNullExpressionValue(c4402vM5446z, "newPartialDiskCacheProducer(...)");
                c4448wM5433m2 = this.f4785b.m5433m(c4402vM5446z);
            } else {
                c4448wM5433m2 = this.f4785b.m5433m(interfaceC4408a0);
            }
            Intrinsics.m34619d(c4448wM5433m2);
            C4447v c4447vM5432l = this.f4785b.m5432l(c4448wM5433m2);
            Intrinsics.checkNotNullExpressionValue(c4447vM5432l, "newDiskCacheReadProducer(...)");
            return c4447vM5432l;
        }
        C2918b.m11439a("ProducerSequenceFactory#newDiskCacheSequence");
        try {
            if (this.f4792i) {
                C4402V c4402vM5446z2 = this.f4785b.m5446z(interfaceC4408a0);
                Intrinsics.checkNotNullExpressionValue(c4402vM5446z2, "newPartialDiskCacheProducer(...)");
                c4448wM5433m = this.f4785b.m5433m(c4402vM5446z2);
            } else {
                c4448wM5433m = this.f4785b.m5433m(interfaceC4408a0);
            }
            Intrinsics.m34619d(c4448wM5433m);
            C4447v c4447vM5432l2 = this.f4785b.m5432l(c4448wM5433m);
            Intrinsics.checkNotNullExpressionValue(c4447vM5432l2, "newDiskCacheReadProducer(...)");
            return c4447vM5432l2;
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: o0 */
    private final InterfaceC4408a0 m5482o0(InterfaceC4408a0 interfaceC4408a0) {
        if (this.f4793j) {
            interfaceC4408a0 = m5480n0(interfaceC4408a0);
        }
        InterfaceC4408a0 interfaceC4408a0M5435o = this.f4785b.m5435o(interfaceC4408a0);
        Intrinsics.checkNotNullExpressionValue(interfaceC4408a0M5435o, "newEncodedMemoryCacheProducer(...)");
        if (!this.f4796m) {
            C4450y c4450yM5434n = this.f4785b.m5434n(interfaceC4408a0M5435o);
            Intrinsics.checkNotNullExpressionValue(c4450yM5434n, "newEncodedCacheKeyMultiplexProducer(...)");
            return c4450yM5434n;
        }
        C4380A c4380aM5436p = this.f4785b.m5436p(interfaceC4408a0M5435o);
        Intrinsics.checkNotNullExpressionValue(c4380aM5436p, "newEncodedProbeProducer(...)");
        C4450y c4450yM5434n2 = this.f4785b.m5434n(c4380aM5436p);
        Intrinsics.checkNotNullExpressionValue(c4450yM5434n2, "newEncodedCacheKeyMultiplexProducer(...)");
        return c4450yM5434n2;
    }

    /* JADX INFO: renamed from: p0 */
    private final InterfaceC4408a0 m5484p0(InterfaceC4442r0[] interfaceC4442r0Arr) {
        C4440q0 c4440q0M5422G = this.f4785b.m5422G(interfaceC4442r0Arr);
        Intrinsics.checkNotNullExpressionValue(c4440q0M5422G, "newThumbnailBranchProducer(...)");
        C4422h0 c4422h0M5419D = this.f4785b.m5419D(c4440q0M5422G, true, this.f4794k);
        Intrinsics.checkNotNullExpressionValue(c4422h0M5419D, "newResizeAndRotateProducer(...)");
        return c4422h0M5419D;
    }

    /* JADX INFO: renamed from: q0 */
    private final InterfaceC4408a0 m5486q0(InterfaceC4408a0 interfaceC4408a0, InterfaceC4442r0[] interfaceC4442r0Arr) {
        C4407a c4407aM5414a = C1471C.m5414a(interfaceC4408a0);
        Intrinsics.checkNotNullExpressionValue(c4407aM5414a, "newAddImageTransformMetaDataProducer(...)");
        C4436o0 c4436o0M5421F = this.f4785b.m5421F(this.f4785b.m5419D(c4407aM5414a, true, this.f4794k));
        Intrinsics.checkNotNullExpressionValue(c4436o0M5421F, "newThrottlingProducer(...)");
        C4429l c4429lM5415h = C1471C.m5415h(m5484p0(interfaceC4442r0Arr), c4436o0M5421F);
        Intrinsics.checkNotNullExpressionValue(c4429lM5415h, "newBranchOnSeparateImagesProducer(...)");
        return c4429lM5415h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final InterfaceC4408a0 m5488r0(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4418f0 c4418f0M5418C = this$0.f4785b.m5418C();
        Intrinsics.checkNotNullExpressionValue(c4418f0M5418C, "newQualifiedResourceFetchProducer(...)");
        return this$0.m5475k0(c4418f0M5418C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final InterfaceC4408a0 m5489s(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            C4388I c4388iM5438r = this$0.f4785b.m5438r();
            Intrinsics.checkNotNullExpressionValue(c4388iM5438r, "newLocalContentUriFetchProducer(...)");
            return this$0.f4785b.m5423b(this$0.m5482o0(c4388iM5438r), this$0.f4789f);
        }
        C2918b.m11439a("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init");
        try {
            C4388I c4388iM5438r2 = this$0.f4785b.m5438r();
            Intrinsics.checkNotNullExpressionValue(c4388iM5438r2, "newLocalContentUriFetchProducer(...)");
            return this$0.f4785b.m5423b(this$0.m5482o0(c4388iM5438r2), this$0.f4789f);
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final InterfaceC4408a0 m5490t(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            C4394M c4394mM5441u = this$0.f4785b.m5441u();
            Intrinsics.checkNotNullExpressionValue(c4394mM5441u, "newLocalFileFetchProducer(...)");
            return this$0.f4785b.m5423b(this$0.m5482o0(c4394mM5441u), this$0.f4789f);
        }
        C2918b.m11439a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        try {
            C4394M c4394mM5441u2 = this$0.f4785b.m5441u();
            Intrinsics.checkNotNullExpressionValue(c4394mM5441u2, "newLocalFileFetchProducer(...)");
            return this$0.f4785b.m5423b(this$0.m5482o0(c4394mM5441u2), this$0.f4789f);
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final InterfaceC4408a0 m5491u(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return this$0.f4785b.m5423b(this$0.m5494C(), this$0.f4789f);
        }
        C2918b.m11439a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
        try {
            return this$0.f4785b.m5423b(this$0.m5494C(), this$0.f4789f);
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final InterfaceC4408a0 m5492v(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!C2918b.m11442d()) {
            return this$0.m5513m0(this$0.f4786c);
        }
        C2918b.m11439a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        try {
            return this$0.m5513m0(this$0.f4786c);
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final InterfaceC4408a0 m5493w(C1490W this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        C4435o c4435oM5429i = this$0.f4785b.m5429i();
        Intrinsics.checkNotNullExpressionValue(c4435oM5429i, "newDataFetchProducer(...)");
        return this$0.m5512j0(this$0.f4785b.m5419D(C1471C.m5414a(c4435oM5429i), true, this$0.f4794k));
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC4408a0 m5494C() {
        return (InterfaceC4408a0) this.f4808y.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC4408a0 m5495D() {
        return (InterfaceC4408a0) this.f4783J.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final InterfaceC4408a0 m5496E(C2807b imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!C2918b.m11442d()) {
            InterfaceC4408a0 interfaceC4408a0M5447A = m5447A(imageRequest);
            if (imageRequest.m10926l() != null) {
                interfaceC4408a0M5447A = m5450U(interfaceC4408a0M5447A);
            }
            if (this.f4791h) {
                interfaceC4408a0M5447A = m5448B(interfaceC4408a0M5447A);
            }
            return (!this.f4797n || imageRequest.m10919e() <= 0) ? interfaceC4408a0M5447A : m5449F(interfaceC4408a0M5447A);
        }
        C2918b.m11439a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            InterfaceC4408a0 interfaceC4408a0M5447A2 = m5447A(imageRequest);
            if (imageRequest.m10926l() != null) {
                interfaceC4408a0M5447A2 = m5450U(interfaceC4408a0M5447A2);
            }
            if (this.f4791h) {
                interfaceC4408a0M5447A2 = m5448B(interfaceC4408a0M5447A2);
            }
            if (this.f4797n && imageRequest.m10919e() > 0) {
                interfaceC4408a0M5447A2 = m5449F(interfaceC4408a0M5447A2);
            }
            return interfaceC4408a0M5447A2;
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceC4408a0 m5497G(C2807b imageRequest) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        a aVar = f4773K;
        aVar.m5520d(imageRequest);
        int iM10937w = imageRequest.m10937w();
        if (iM10937w == 0) {
            return m5510T();
        }
        if (iM10937w == 2 || iM10937w == 3) {
            return m5503M();
        }
        Uri uriM10936v = imageRequest.m10936v();
        Intrinsics.checkNotNullExpressionValue(uriM10936v, "getSourceUri(...)");
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + aVar.m5519c(uriM10936v));
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC4408a0 m5498H(C2807b imageRequest) {
        InterfaceC4408a0 interfaceC4408a0M5508R;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (!C2918b.m11442d()) {
            a aVar = f4773K;
            aVar.m5520d(imageRequest);
            Uri uriM10936v = imageRequest.m10936v();
            Intrinsics.checkNotNullExpressionValue(uriM10936v, "getSourceUri(...)");
            int iM10937w = imageRequest.m10937w();
            if (iM10937w == 0) {
                return m5508R();
            }
            if (iM10937w == 2 || iM10937w == 3) {
                return m5502L();
            }
            if (iM10937w == 4) {
                return m5500J();
            }
            Set set = this.f4798o;
            if (set != null) {
                Iterator it = set.iterator();
                if (it.hasNext()) {
                    AbstractC3267b.m12643a(it.next());
                    throw null;
                }
            }
            throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + aVar.m5519c(uriM10936v));
        }
        C2918b.m11439a("ProducerSequenceFactory#getEncodedImageProducerSequence");
        try {
            a aVar2 = f4773K;
            aVar2.m5520d(imageRequest);
            Uri uriM10936v2 = imageRequest.m10936v();
            Intrinsics.checkNotNullExpressionValue(uriM10936v2, "getSourceUri(...)");
            int iM10937w2 = imageRequest.m10937w();
            if (iM10937w2 == 0) {
                interfaceC4408a0M5508R = m5508R();
            } else if (iM10937w2 == 2 || iM10937w2 == 3) {
                interfaceC4408a0M5508R = m5502L();
            } else {
                if (iM10937w2 != 4) {
                    Set set2 = this.f4798o;
                    if (set2 != null) {
                        Iterator it2 = set2.iterator();
                        if (it2.hasNext()) {
                            AbstractC3267b.m12643a(it2.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + aVar2.m5519c(uriM10936v2));
                }
                interfaceC4408a0M5508R = m5500J();
            }
            C2918b.m11440b();
            return interfaceC4408a0M5508R;
        } catch (Throwable th) {
            C2918b.m11440b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: I */
    public final InterfaceC4408a0 m5499I() {
        return (InterfaceC4408a0) this.f4782I.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final InterfaceC4408a0 m5500J() {
        return (InterfaceC4408a0) this.f4804u.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final InterfaceC4408a0 m5501K() {
        return (InterfaceC4408a0) this.f4778E.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC4408a0 m5502L() {
        return (InterfaceC4408a0) this.f4803t.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final InterfaceC4408a0 m5503M() {
        Object value = this.f4809z.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC4408a0) value;
    }

    /* JADX INFO: renamed from: N */
    public final InterfaceC4408a0 m5504N() {
        return (InterfaceC4408a0) this.f4776C.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC4408a0 m5505O() {
        return (InterfaceC4408a0) this.f4781H.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final InterfaceC4408a0 m5506P() {
        return (InterfaceC4408a0) this.f4779F.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final InterfaceC4408a0 m5507Q() {
        return (InterfaceC4408a0) this.f4777D.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final InterfaceC4408a0 m5508R() {
        return (InterfaceC4408a0) this.f4802s.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC4408a0 m5509S() {
        return (InterfaceC4408a0) this.f4805v.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC4408a0 m5510T() {
        Object value = this.f4807x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC4408a0) value;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC4408a0 m5511V() {
        return (InterfaceC4408a0) this.f4780G.getValue();
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC4408a0 m5512j0(InterfaceC4408a0 inputProducer) {
        Intrinsics.checkNotNullParameter(inputProducer, "inputProducer");
        if (!C2918b.m11442d()) {
            C4437p c4437pM5430j = this.f4785b.m5430j(inputProducer);
            Intrinsics.checkNotNullExpressionValue(c4437pM5430j, "newDecodeProducer(...)");
            return m5472i0(c4437pM5430j);
        }
        C2918b.m11439a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            C4437p c4437pM5430j2 = this.f4785b.m5430j(inputProducer);
            Intrinsics.checkNotNullExpressionValue(c4437pM5430j2, "newDecodeProducer(...)");
            return m5472i0(c4437pM5430j2);
        } finally {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final synchronized InterfaceC4408a0 m5513m0(InterfaceC4401U networkFetcher) {
        try {
            Intrinsics.checkNotNullParameter(networkFetcher, "networkFetcher");
            boolean z10 = false;
            if (!C2918b.m11442d()) {
                InterfaceC4408a0 interfaceC4408a0M5445y = this.f4785b.m5445y(networkFetcher);
                Intrinsics.checkNotNullExpressionValue(interfaceC4408a0M5445y, "newNetworkFetchProducer(...)");
                C4407a c4407aM5414a = C1471C.m5414a(m5482o0(interfaceC4408a0M5445y));
                Intrinsics.checkNotNullExpressionValue(c4407aM5414a, "newAddImageTransformMetaDataProducer(...)");
                C1471C c1471c = this.f4785b;
                if (this.f4787d && this.f4790g != EnumC1504n.NEVER) {
                    z10 = true;
                }
                return c1471c.m5419D(c4407aM5414a, z10, this.f4794k);
            }
            C2918b.m11439a("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
            try {
                InterfaceC4408a0 interfaceC4408a0M5445y2 = this.f4785b.m5445y(networkFetcher);
                Intrinsics.checkNotNullExpressionValue(interfaceC4408a0M5445y2, "newNetworkFetchProducer(...)");
                C4407a c4407aM5414a2 = C1471C.m5414a(m5482o0(interfaceC4408a0M5445y2));
                Intrinsics.checkNotNullExpressionValue(c4407aM5414a2, "newAddImageTransformMetaDataProducer(...)");
                C1471C c1471c2 = this.f4785b;
                if (this.f4787d && this.f4790g != EnumC1504n.NEVER) {
                    z10 = true;
                }
                C4422h0 c4422h0M5419D = c1471c2.m5419D(c4407aM5414a2, z10, this.f4794k);
                C2918b.m11440b();
                return c4422h0M5419D;
            } catch (Throwable th) {
                C2918b.m11440b();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC4408a0 m5514x() {
        Object value = this.f4775B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC4408a0) value;
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC4408a0 m5515y() {
        Object value = this.f4774A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC4408a0) value;
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceC4408a0 m5516z() {
        Object value = this.f4806w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC4408a0) value;
    }
}
