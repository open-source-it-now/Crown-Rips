package p279X2;

import android.net.Uri;
import java.io.File;
import p014B1.InterfaceC0123d;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0918e;
import p122K1.C1179a;
import p135L2.C1302b;
import p135L2.C1303c;
import p135L2.C1306f;
import p135L2.C1307g;
import p135L2.EnumC1305e;
import p147M2.EnumC1504n;
import p194Q1.AbstractC2064f;
import p231T2.InterfaceC2361e;
import p507p3.C8590a;

/* JADX INFO: renamed from: X2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2807b {

    /* JADX INFO: renamed from: A */
    public static final InterfaceC0918e f10018A = new a();

    /* JADX INFO: renamed from: y */
    private static boolean f10019y;

    /* JADX INFO: renamed from: z */
    private static boolean f10020z;

    /* JADX INFO: renamed from: a */
    private int f10021a;

    /* JADX INFO: renamed from: b */
    private final b f10022b;

    /* JADX INFO: renamed from: c */
    private final Uri f10023c;

    /* JADX INFO: renamed from: d */
    private final int f10024d;

    /* JADX INFO: renamed from: e */
    private File f10025e;

    /* JADX INFO: renamed from: f */
    private final boolean f10026f;

    /* JADX INFO: renamed from: g */
    private final boolean f10027g;

    /* JADX INFO: renamed from: h */
    private final boolean f10028h;

    /* JADX INFO: renamed from: i */
    private final C1303c f10029i;

    /* JADX INFO: renamed from: j */
    private final C1306f f10030j;

    /* JADX INFO: renamed from: k */
    private final C1307g f10031k;

    /* JADX INFO: renamed from: l */
    private final C1302b f10032l;

    /* JADX INFO: renamed from: m */
    private final EnumC1305e f10033m;

    /* JADX INFO: renamed from: n */
    private final c f10034n;

    /* JADX INFO: renamed from: o */
    protected int f10035o;

    /* JADX INFO: renamed from: p */
    private final boolean f10036p;

    /* JADX INFO: renamed from: q */
    private final boolean f10037q;

    /* JADX INFO: renamed from: r */
    private final Boolean f10038r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC2809d f10039s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC2361e f10040t;

    /* JADX INFO: renamed from: u */
    private final Boolean f10041u;

    /* JADX INFO: renamed from: v */
    private final EnumC1504n f10042v;

    /* JADX INFO: renamed from: w */
    private final String f10043w;

    /* JADX INFO: renamed from: x */
    private final int f10044x;

    /* JADX INFO: renamed from: X2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0918e {
        a() {
        }

        @Override // p098I1.InterfaceC0918e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Uri apply(C2807b c2807b) {
            if (c2807b != null) {
                return c2807b.m10936v();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: X2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        SMALL,
        DEFAULT,
        DYNAMIC
    }

    /* JADX INFO: renamed from: X2.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);


        /* JADX INFO: renamed from: a */
        private int f10054a;

        c(int i10) {
            this.f10054a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static c m10941a(c cVar, c cVar2) {
            return cVar.m10942b() > cVar2.m10942b() ? cVar : cVar2;
        }

        /* JADX INFO: renamed from: b */
        public int m10942b() {
            return this.f10054a;
        }
    }

    protected C2807b(C2808c c2808c) {
        this.f10022b = c2808c.m10968d();
        Uri uriM10982r = c2808c.m10982r();
        this.f10023c = uriM10982r;
        this.f10024d = m10915x(uriM10982r);
        this.f10026f = c2808c.m10986w();
        this.f10027g = c2808c.m10984u();
        this.f10028h = c2808c.m10974j();
        this.f10029i = c2808c.m10973i();
        this.f10030j = c2808c.m10979o();
        this.f10031k = c2808c.m10981q() == null ? C1307g.m4901c() : c2808c.m10981q();
        this.f10032l = c2808c.m10967c();
        this.f10033m = c2808c.m10978n();
        this.f10034n = c2808c.m10975k();
        boolean zM10983t = c2808c.m10983t();
        this.f10036p = zM10983t;
        int iM10969e = c2808c.m10969e();
        this.f10035o = zM10983t ? iM10969e : iM10969e | 48;
        this.f10037q = c2808c.m10985v();
        this.f10038r = c2808c.m10964S();
        this.f10039s = c2808c.m10976l();
        this.f10040t = c2808c.m10977m();
        this.f10041u = c2808c.m10980p();
        this.f10042v = c2808c.m10972h();
        this.f10044x = c2808c.m10970f();
        this.f10043w = c2808c.m10971g();
    }

    /* JADX INFO: renamed from: a */
    public static C2807b m10914a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return C2808c.m10946x(uri).m10966a();
    }

    /* JADX INFO: renamed from: x */
    private static int m10915x(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (AbstractC2064f.m7945n(uri)) {
            return 0;
        }
        if (uri.getPath() != null && AbstractC2064f.m7943l(uri)) {
            return C1179a.m4409c(C1179a.m4408b(uri.getPath())) ? 2 : 3;
        }
        if (AbstractC2064f.m7942k(uri)) {
            return 4;
        }
        if (AbstractC2064f.m7939h(uri)) {
            return 5;
        }
        if (AbstractC2064f.m7944m(uri)) {
            return 6;
        }
        if (AbstractC2064f.m7938g(uri)) {
            return 7;
        }
        return AbstractC2064f.m7946o(uri) ? 8 : -1;
    }

    /* JADX INFO: renamed from: b */
    public C1302b m10916b() {
        return this.f10032l;
    }

    /* JADX INFO: renamed from: c */
    public b m10917c() {
        return this.f10022b;
    }

    /* JADX INFO: renamed from: d */
    public int m10918d() {
        return this.f10035o;
    }

    /* JADX INFO: renamed from: e */
    public int m10919e() {
        return this.f10044x;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2807b)) {
            return false;
        }
        C2807b c2807b = (C2807b) obj;
        if (f10019y) {
            int i10 = this.f10021a;
            int i11 = c2807b.f10021a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
        }
        if (this.f10027g == c2807b.f10027g && this.f10036p == c2807b.f10036p && this.f10037q == c2807b.f10037q && AbstractC0922i.m3489a(this.f10023c, c2807b.f10023c) && AbstractC0922i.m3489a(this.f10022b, c2807b.f10022b) && AbstractC0922i.m3489a(this.f10043w, c2807b.f10043w) && AbstractC0922i.m3489a(this.f10025e, c2807b.f10025e) && AbstractC0922i.m3489a(this.f10032l, c2807b.f10032l) && AbstractC0922i.m3489a(this.f10029i, c2807b.f10029i) && AbstractC0922i.m3489a(this.f10030j, c2807b.f10030j) && AbstractC0922i.m3489a(this.f10033m, c2807b.f10033m) && AbstractC0922i.m3489a(this.f10034n, c2807b.f10034n) && AbstractC0922i.m3489a(Integer.valueOf(this.f10035o), Integer.valueOf(c2807b.f10035o)) && AbstractC0922i.m3489a(this.f10038r, c2807b.f10038r) && AbstractC0922i.m3489a(this.f10041u, c2807b.f10041u) && AbstractC0922i.m3489a(this.f10042v, c2807b.f10042v) && AbstractC0922i.m3489a(this.f10031k, c2807b.f10031k) && this.f10028h == c2807b.f10028h) {
            InterfaceC2809d interfaceC2809d = this.f10039s;
            InterfaceC0123d interfaceC0123dMo10679b = interfaceC2809d != null ? interfaceC2809d.mo10679b() : null;
            InterfaceC2809d interfaceC2809d2 = c2807b.f10039s;
            if (AbstractC0922i.m3489a(interfaceC0123dMo10679b, interfaceC2809d2 != null ? interfaceC2809d2.mo10679b() : null) && this.f10044x == c2807b.f10044x) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public String m10920f() {
        return this.f10043w;
    }

    /* JADX INFO: renamed from: g */
    public EnumC1504n m10921g() {
        return this.f10042v;
    }

    /* JADX INFO: renamed from: h */
    public C1303c m10922h() {
        return this.f10029i;
    }

    public int hashCode() {
        boolean z10 = f10020z;
        int i10 = z10 ? this.f10021a : 0;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC2809d interfaceC2809d = this.f10039s;
        int iM37133a = C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(C8590a.m37133a(0, this.f10022b), this.f10023c), Boolean.valueOf(this.f10027g)), this.f10032l), this.f10033m), this.f10034n), Integer.valueOf(this.f10035o)), Boolean.valueOf(this.f10036p)), Boolean.valueOf(this.f10037q)), this.f10029i), this.f10038r), this.f10030j), this.f10031k), interfaceC2809d != null ? interfaceC2809d.mo10679b() : null), this.f10041u), this.f10042v), Integer.valueOf(this.f10044x)), Boolean.valueOf(this.f10028h));
        if (z10) {
            this.f10021a = iM37133a;
        }
        return iM37133a;
    }

    /* JADX INFO: renamed from: i */
    public boolean m10923i() {
        return this.f10028h;
    }

    /* JADX INFO: renamed from: j */
    public boolean m10924j() {
        return this.f10027g;
    }

    /* JADX INFO: renamed from: k */
    public c m10925k() {
        return this.f10034n;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC2809d m10926l() {
        return this.f10039s;
    }

    /* JADX INFO: renamed from: m */
    public int m10927m() {
        C1306f c1306f = this.f10030j;
        if (c1306f != null) {
            return c1306f.f4327b;
        }
        return 2048;
    }

    /* JADX INFO: renamed from: n */
    public int m10928n() {
        C1306f c1306f = this.f10030j;
        if (c1306f != null) {
            return c1306f.f4326a;
        }
        return 2048;
    }

    /* JADX INFO: renamed from: o */
    public EnumC1305e m10929o() {
        return this.f10033m;
    }

    /* JADX INFO: renamed from: p */
    public boolean m10930p() {
        return this.f10026f;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC2361e m10931q() {
        return this.f10040t;
    }

    /* JADX INFO: renamed from: r */
    public C1306f m10932r() {
        return this.f10030j;
    }

    /* JADX INFO: renamed from: s */
    public Boolean m10933s() {
        return this.f10041u;
    }

    /* JADX INFO: renamed from: t */
    public C1307g m10934t() {
        return this.f10031k;
    }

    public String toString() {
        return AbstractC0922i.m3490b(this).m3494b("uri", this.f10023c).m3494b("cacheChoice", this.f10022b).m3494b("decodeOptions", this.f10029i).m3494b("postprocessor", this.f10039s).m3494b("priority", this.f10033m).m3494b("resizeOptions", this.f10030j).m3494b("rotationOptions", this.f10031k).m3494b("bytesRange", this.f10032l).m3494b("resizingAllowedOverride", this.f10041u).m3494b("downsampleOverride", this.f10042v).m3495c("progressiveRenderingEnabled", this.f10026f).m3495c("localThumbnailPreviewsEnabled", this.f10027g).m3495c("loadThumbnailOnly", this.f10028h).m3494b("lowestPermittedRequestLevel", this.f10034n).m3493a("cachesDisabled", this.f10035o).m3495c("isDiskCacheEnabled", this.f10036p).m3495c("isMemoryCacheEnabled", this.f10037q).m3494b("decodePrefetches", this.f10038r).m3493a("delayMs", this.f10044x).toString();
    }

    /* JADX INFO: renamed from: u */
    public synchronized File m10935u() {
        try {
            if (this.f10025e == null) {
                AbstractC0924k.m3502g(this.f10023c.getPath());
                this.f10025e = new File(this.f10023c.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10025e;
    }

    /* JADX INFO: renamed from: v */
    public Uri m10936v() {
        return this.f10023c;
    }

    /* JADX INFO: renamed from: w */
    public int m10937w() {
        return this.f10024d;
    }

    /* JADX INFO: renamed from: y */
    public boolean m10938y(int i10) {
        return (m10918d() & i10) == 0;
    }

    /* JADX INFO: renamed from: z */
    public Boolean m10939z() {
        return this.f10038r;
    }
}
