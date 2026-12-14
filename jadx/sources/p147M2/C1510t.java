package p147M2;

import android.net.Uri;
import android.os.StrictMode;
import com.facebook.imagepipeline.producers.C4385F;
import com.facebook.imagepipeline.producers.C4424i0;
import com.facebook.imagepipeline.producers.InterfaceC4408a0;
import com.facebook.imagepipeline.producers.InterfaceC4432m0;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p014B1.InterfaceC0123d;
import p038D1.InterfaceC0431a;
import p098I1.InterfaceC0925l;
import p098I1.InterfaceC0927n;
import p123K2.C1194j;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1208x;
import p135L2.EnumC1305e;
import p159N2.C1698b;
import p159N2.C1699c;
import p194Q1.AbstractC2064f;
import p218S1.AbstractC2296d;
import p218S1.InterfaceC2295c;
import p231T2.C2358b;
import p231T2.C2359c;
import p231T2.InterfaceC2360d;
import p231T2.InterfaceC2361e;
import p279X2.C2807b;
import p279X2.C2808c;
import p291Y2.C2918b;
import p462l8.C8206k;
import p591w2.C9292b;

/* JADX INFO: renamed from: M2.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1510t {

    /* JADX INFO: renamed from: n */
    public static final a f4852n = new a(null);

    /* JADX INFO: renamed from: o */
    private static final CancellationException f4853o = new CancellationException("Prefetching is not enabled");

    /* JADX INFO: renamed from: p */
    private static final CancellationException f4854p = new CancellationException("ImageRequest is null");

    /* JADX INFO: renamed from: q */
    private static final CancellationException f4855q = new CancellationException("Modified URL is null");

    /* JADX INFO: renamed from: a */
    private final C1490W f4856a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0927n f4857b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0927n f4858c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2361e f4859d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2360d f4860e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1208x f4861f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1208x f4862g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC1195k f4863h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC4432m0 f4864i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0927n f4865j;

    /* JADX INFO: renamed from: k */
    private final AtomicLong f4866k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0927n f4867l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC1512v f4868m;

    /* JADX INFO: renamed from: M2.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: M2.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4869a;

        static {
            int[] iArr = new int[C2807b.b.values().length];
            try {
                iArr[C2807b.b.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2807b.b.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C2807b.b.DYNAMIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4869a = iArr;
        }
    }

    public C1510t(C1490W producerSequenceFactory, Set requestListeners, Set requestListener2s, InterfaceC0927n isPrefetchEnabledSupplier, InterfaceC1208x bitmapMemoryCache, InterfaceC1208x encodedMemoryCache, InterfaceC0927n diskCachesStoreSupplier, InterfaceC1195k cacheKeyFactory, InterfaceC4432m0 threadHandoffProducerQueue, InterfaceC0927n suppressBitmapPrefetchingSupplier, InterfaceC0927n lazyDataSource, InterfaceC0431a interfaceC0431a, InterfaceC1512v config) {
        Intrinsics.checkNotNullParameter(producerSequenceFactory, "producerSequenceFactory");
        Intrinsics.checkNotNullParameter(requestListeners, "requestListeners");
        Intrinsics.checkNotNullParameter(requestListener2s, "requestListener2s");
        Intrinsics.checkNotNullParameter(isPrefetchEnabledSupplier, "isPrefetchEnabledSupplier");
        Intrinsics.checkNotNullParameter(bitmapMemoryCache, "bitmapMemoryCache");
        Intrinsics.checkNotNullParameter(encodedMemoryCache, "encodedMemoryCache");
        Intrinsics.checkNotNullParameter(diskCachesStoreSupplier, "diskCachesStoreSupplier");
        Intrinsics.checkNotNullParameter(cacheKeyFactory, "cacheKeyFactory");
        Intrinsics.checkNotNullParameter(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        Intrinsics.checkNotNullParameter(suppressBitmapPrefetchingSupplier, "suppressBitmapPrefetchingSupplier");
        Intrinsics.checkNotNullParameter(lazyDataSource, "lazyDataSource");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f4856a = producerSequenceFactory;
        this.f4857b = isPrefetchEnabledSupplier;
        this.f4858c = diskCachesStoreSupplier;
        this.f4859d = new C2359c(requestListeners);
        this.f4860e = new C2358b(requestListener2s);
        this.f4866k = new AtomicLong();
        this.f4861f = bitmapMemoryCache;
        this.f4862g = encodedMemoryCache;
        this.f4863h = cacheKeyFactory;
        this.f4864i = threadHandoffProducerQueue;
        this.f4865j = suppressBitmapPrefetchingSupplier;
        this.f4867l = lazyDataSource;
        this.f4868m = config;
    }

    /* JADX INFO: renamed from: A */
    private final InterfaceC2295c m5567A(InterfaceC4408a0 interfaceC4408a0, C2807b c2807b, C2807b.c cVar, Object obj, InterfaceC2361e interfaceC2361e, String str) {
        return m5568B(interfaceC4408a0, c2807b, cVar, obj, interfaceC2361e, str, null);
    }

    /* JADX INFO: renamed from: B */
    private final InterfaceC2295c m5568B(InterfaceC4408a0 interfaceC4408a0, C2807b c2807b, C2807b.c cVar, Object obj, InterfaceC2361e interfaceC2361e, String str, Map map) {
        InterfaceC2295c interfaceC2295cM8980b;
        if (!C2918b.m11442d()) {
            C4385F c4385f = new C4385F(m5589q(c2807b, interfaceC2361e), this.f4860e);
            try {
                C2807b.c cVarM10941a = C2807b.c.m10941a(c2807b.m10925k(), cVar);
                Intrinsics.checkNotNullExpressionValue(cVarM10941a, "getMax(...)");
                C4424i0 c4424i0 = new C4424i0(c2807b, m5586n(), str, c4385f, obj, cVarM10941a, false, c2807b.m10930p() || !AbstractC2064f.m7945n(c2807b.m10936v()), c2807b.m10929o(), this.f4868m);
                c4424i0.mo8167p(map);
                return C1698b.m6569G(interfaceC4408a0, c4424i0, c4385f);
            } catch (Exception e10) {
                return AbstractC2296d.m8980b(e10);
            }
        }
        C2918b.m11439a("ImagePipeline#submitFetchRequest");
        try {
            C4385F c4385f2 = new C4385F(m5589q(c2807b, interfaceC2361e), this.f4860e);
            try {
                C2807b.c cVarM10941a2 = C2807b.c.m10941a(c2807b.m10925k(), cVar);
                Intrinsics.checkNotNullExpressionValue(cVarM10941a2, "getMax(...)");
                C4424i0 c4424i1 = new C4424i0(c2807b, m5586n(), str, c4385f2, obj, cVarM10941a2, false, c2807b.m10930p() || !AbstractC2064f.m7945n(c2807b.m10936v()), c2807b.m10929o(), this.f4868m);
                c4424i1.mo8167p(map);
                interfaceC2295cM8980b = C1698b.m6569G(interfaceC4408a0, c4424i1, c4385f2);
            } catch (Exception e11) {
                interfaceC2295cM8980b = AbstractC2296d.m8980b(e11);
            }
            C2918b.m11440b();
            return interfaceC2295cM8980b;
        } catch (Throwable th) {
            C2918b.m11440b();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0069  */
    /* JADX INFO: renamed from: C */
    private final InterfaceC2295c m5569C(InterfaceC4408a0 interfaceC4408a0, C2807b c2807b, C2807b.c cVar, Object obj, EnumC1305e enumC1305e, InterfaceC2361e interfaceC2361e) {
        boolean z10;
        C4385F c4385f = new C4385F(m5589q(c2807b, interfaceC2361e), this.f4860e);
        Uri uriM10936v = c2807b.m10936v();
        Intrinsics.checkNotNullExpressionValue(uriM10936v, "getSourceUri(...)");
        Uri uriMo39801a = C9292b.f34887b.mo39801a(uriM10936v, obj);
        if (uriMo39801a == null) {
            InterfaceC2295c interfaceC2295cM8980b = AbstractC2296d.m8980b(f4855q);
            Intrinsics.checkNotNullExpressionValue(interfaceC2295cM8980b, "immediateFailedDataSource(...)");
            return interfaceC2295cM8980b;
        }
        if (!Intrinsics.m34617b(uriM10936v, uriMo39801a)) {
            c2807b = C2808c.m10944b(c2807b).m10963R(uriMo39801a).m10966a();
        }
        C2807b c2807b2 = c2807b;
        try {
            C2807b.c cVarM10941a = C2807b.c.m10941a(c2807b2.m10925k(), cVar);
            Intrinsics.checkNotNullExpressionValue(cVarM10941a, "getMax(...)");
            String strM5586n = m5586n();
            C1514x c1514xMo5604F = this.f4868m.mo5604F();
            if (c1514xMo5604F != null) {
                z10 = c1514xMo5604F.m5703b() && c2807b2.m10930p();
            }
            return C1699c.f5582j.m6574a(interfaceC4408a0, new C4424i0(c2807b2, strM5586n, c4385f, obj, cVarM10941a, true, z10, enumC1305e, this.f4868m), c4385f);
        } catch (Exception e10) {
            return AbstractC2296d.m8980b(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m5572f(InterfaceC0123d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    private final boolean m5573v(C2807b c2807b) {
        Object obj = this.f4858c.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        InterfaceC1493c interfaceC1493c = (InterfaceC1493c) obj;
        InterfaceC0123d interfaceC0123dMo4461a = this.f4863h.mo4461a(c2807b, null);
        String strM10920f = c2807b.m10920f();
        if (strM10920f != null) {
            C1194j c1194j = (C1194j) interfaceC1493c.mo5532a().get(strM10920f);
            if (c1194j == null) {
                return false;
            }
            Intrinsics.m34619d(interfaceC0123dMo4461a);
            return c1194j.m4457k(interfaceC0123dMo4461a);
        }
        Iterator it = interfaceC1493c.mo5532a().entrySet().iterator();
        while (it.hasNext()) {
            C1194j c1194j2 = (C1194j) ((Map.Entry) it.next()).getValue();
            Intrinsics.m34619d(interfaceC0123dMo4461a);
            if (c1194j2.m4457k(interfaceC0123dMo4461a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    private final InterfaceC0925l m5574w(final Uri uri) {
        return new InterfaceC0925l() { // from class: M2.r
            @Override // p098I1.InterfaceC0925l
            public final boolean apply(Object obj) {
                return C1510t.m5575x(uri, (InterfaceC0123d) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m5575x(Uri uri, InterfaceC0123d key) {
        Intrinsics.checkNotNullParameter(uri, "$uri");
        Intrinsics.checkNotNullParameter(key, "key");
        return key.mo514a(uri);
    }

    /* JADX INFO: renamed from: c */
    public final void m5576c() {
        m5578e();
        m5577d();
    }

    /* JADX INFO: renamed from: d */
    public final void m5577d() {
        Object obj = this.f4858c.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        InterfaceC1493c interfaceC1493c = (InterfaceC1493c) obj;
        interfaceC1493c.mo5534c().m4455h();
        interfaceC1493c.mo5533b().m4455h();
        Iterator it = interfaceC1493c.mo5532a().entrySet().iterator();
        while (it.hasNext()) {
            ((C1194j) ((Map.Entry) it.next()).getValue()).m4455h();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5578e() {
        InterfaceC0925l interfaceC0925l = new InterfaceC0925l() { // from class: M2.s
            @Override // p098I1.InterfaceC0925l
            public final boolean apply(Object obj) {
                return C1510t.m5572f((InterfaceC0123d) obj);
            }
        };
        this.f4861f.mo4499g(interfaceC0925l);
        this.f4862g.mo4499g(interfaceC0925l);
    }

    /* JADX INFO: renamed from: g */
    public final void m5579g(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        m5582j(uri);
        m5581i(uri);
    }

    /* JADX INFO: renamed from: h */
    public final void m5580h(C2807b c2807b) {
        if (c2807b == null) {
            return;
        }
        InterfaceC0123d interfaceC0123dMo4461a = this.f4863h.mo4461a(c2807b, null);
        Object obj = this.f4858c.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        InterfaceC1493c interfaceC1493c = (InterfaceC1493c) obj;
        C1194j c1194jMo5534c = interfaceC1493c.mo5534c();
        Intrinsics.m34619d(interfaceC0123dMo4461a);
        c1194jMo5534c.m4460s(interfaceC0123dMo4461a);
        interfaceC1493c.mo5533b().m4460s(interfaceC0123dMo4461a);
        Iterator it = interfaceC1493c.mo5532a().entrySet().iterator();
        while (it.hasNext()) {
            ((C1194j) ((Map.Entry) it.next()).getValue()).m4460s(interfaceC0123dMo4461a);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m5581i(Uri uri) {
        C2807b c2807bM10914a = C2807b.m10914a(uri);
        if (c2807bM10914a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        m5580h(c2807bM10914a);
    }

    /* JADX INFO: renamed from: j */
    public final void m5582j(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        InterfaceC0925l interfaceC0925lM5574w = m5574w(uri);
        this.f4861f.mo4499g(interfaceC0925lM5574w);
        this.f4862g.mo4499g(interfaceC0925lM5574w);
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC2295c m5583k(C2807b c2807b, Object obj, C2807b.c cVar, InterfaceC2361e interfaceC2361e, String str) {
        if (c2807b == null) {
            InterfaceC2295c interfaceC2295cM8980b = AbstractC2296d.m8980b(new NullPointerException());
            Intrinsics.checkNotNullExpressionValue(interfaceC2295cM8980b, "immediateFailedDataSource(...)");
            return interfaceC2295cM8980b;
        }
        try {
            InterfaceC4408a0 interfaceC4408a0M5496E = this.f4856a.m5496E(c2807b);
            if (cVar == null) {
                cVar = C2807b.c.FULL_FETCH;
            }
            return m5567A(interfaceC4408a0M5496E, c2807b, cVar, obj, interfaceC2361e, str);
        } catch (Exception e10) {
            return AbstractC2296d.m8980b(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC2295c m5584l(C2807b imageRequest, Object obj) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        return m5585m(imageRequest, obj, null);
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC2295c m5585m(C2807b imageRequest, Object obj, InterfaceC2361e interfaceC2361e) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        if (imageRequest.m10936v() == null) {
            throw new IllegalStateException("Required value was null.");
        }
        try {
            InterfaceC4408a0 interfaceC4408a0M5498H = this.f4856a.m5498H(imageRequest);
            if (imageRequest.m10932r() != null) {
                imageRequest = C2808c.m10944b(imageRequest).m10959N(null).m10966a();
            }
            return m5568B(interfaceC4408a0M5498H, imageRequest, C2807b.c.FULL_FETCH, obj, interfaceC2361e, null, null);
        } catch (Exception e10) {
            return AbstractC2296d.m8980b(e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final String m5586n() {
        return String.valueOf(this.f4866k.getAndIncrement());
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC1208x m5587o() {
        return this.f4861f;
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC1195k m5588p() {
        return this.f4863h;
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC2361e m5589q(C2807b c2807b, InterfaceC2361e interfaceC2361e) {
        if (c2807b == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (interfaceC2361e == null) {
            return c2807b.m10931q() == null ? this.f4859d : new C2359c(this.f4859d, c2807b.m10931q());
        }
        return c2807b.m10931q() == null ? new C2359c(this.f4859d, interfaceC2361e) : new C2359c(this.f4859d, interfaceC2361e, c2807b.m10931q());
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5590r(Uri uri) {
        if (uri == null) {
            return false;
        }
        return this.f4861f.mo4497c(m5574w(uri));
    }

    /* JADX INFO: renamed from: s */
    public final boolean m5591s(C2807b imageRequest) {
        boolean zM4457k;
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Object obj = this.f4858c.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        InterfaceC1493c interfaceC1493c = (InterfaceC1493c) obj;
        InterfaceC0123d interfaceC0123dMo4461a = this.f4863h.mo4461a(imageRequest, null);
        C2807b.b bVarM10917c = imageRequest.m10917c();
        Intrinsics.checkNotNullExpressionValue(bVarM10917c, "getCacheChoice(...)");
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i10 = b.f4869a[bVarM10917c.ordinal()];
            if (i10 == 1) {
                C1194j c1194jMo5534c = interfaceC1493c.mo5534c();
                Intrinsics.m34619d(interfaceC0123dMo4461a);
                zM4457k = c1194jMo5534c.m4457k(interfaceC0123dMo4461a);
            } else if (i10 == 2) {
                C1194j c1194jMo5533b = interfaceC1493c.mo5533b();
                Intrinsics.m34619d(interfaceC0123dMo4461a);
                zM4457k = c1194jMo5533b.m4457k(interfaceC0123dMo4461a);
            } else {
                if (i10 != 3) {
                    throw new C8206k();
                }
                zM4457k = m5573v(imageRequest);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zM4457k;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m5592t(Uri uri) {
        return m5593u(uri, C2807b.b.SMALL) || m5593u(uri, C2807b.b.DEFAULT) || m5593u(uri, C2807b.b.DYNAMIC);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m5593u(Uri uri, C2807b.b bVar) {
        C2807b c2807bM10966a = C2808c.m10946x(uri).m10947A(bVar).m10966a();
        Intrinsics.m34619d(c2807bM10966a);
        return m5591s(c2807bM10966a);
    }

    /* JADX INFO: renamed from: y */
    public final InterfaceC2295c m5594y(C2807b c2807b, Object obj) {
        return m5595z(c2807b, obj, EnumC1305e.MEDIUM, null);
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceC2295c m5595z(C2807b c2807b, Object obj, EnumC1305e priority, InterfaceC2361e interfaceC2361e) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (!((Boolean) this.f4857b.get()).booleanValue()) {
            InterfaceC2295c interfaceC2295cM8980b = AbstractC2296d.m8980b(f4853o);
            Intrinsics.checkNotNullExpressionValue(interfaceC2295cM8980b, "immediateFailedDataSource(...)");
            return interfaceC2295cM8980b;
        }
        if (c2807b == null) {
            InterfaceC2295c interfaceC2295cM8980b2 = AbstractC2296d.m8980b(new NullPointerException("imageRequest is null"));
            Intrinsics.m34619d(interfaceC2295cM8980b2);
            return interfaceC2295cM8980b2;
        }
        try {
            return m5569C(this.f4856a.m5497G(c2807b), c2807b, C2807b.c.FULL_FETCH, obj, priority, interfaceC2361e);
        } catch (Exception e10) {
            return AbstractC2296d.m8980b(e10);
        }
    }
}
