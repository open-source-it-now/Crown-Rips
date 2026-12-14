package p279X2;

import android.net.Uri;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p098I1.AbstractC0924k;
import p135L2.C1302b;
import p135L2.C1303c;
import p135L2.C1306f;
import p135L2.C1307g;
import p135L2.EnumC1305e;
import p147M2.C1511u;
import p147M2.EnumC1504n;
import p194Q1.AbstractC2064f;
import p231T2.InterfaceC2361e;

/* JADX INFO: renamed from: X2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2808c {

    /* JADX INFO: renamed from: t */
    private static final Set f10055t = new HashSet();

    /* JADX INFO: renamed from: n */
    private InterfaceC2361e f10069n;

    /* JADX INFO: renamed from: r */
    private int f10073r;

    /* JADX INFO: renamed from: a */
    private Uri f10056a = null;

    /* JADX INFO: renamed from: b */
    private C2807b.c f10057b = C2807b.c.FULL_FETCH;

    /* JADX INFO: renamed from: c */
    private int f10058c = 0;

    /* JADX INFO: renamed from: d */
    private C1306f f10059d = null;

    /* JADX INFO: renamed from: e */
    private C1307g f10060e = null;

    /* JADX INFO: renamed from: f */
    private C1303c f10061f = C1303c.m4879a();

    /* JADX INFO: renamed from: g */
    private C2807b.b f10062g = C2807b.b.DEFAULT;

    /* JADX INFO: renamed from: h */
    private boolean f10063h = C1511u.m5597J().m5689a();

    /* JADX INFO: renamed from: i */
    private boolean f10064i = false;

    /* JADX INFO: renamed from: j */
    private boolean f10065j = false;

    /* JADX INFO: renamed from: k */
    private EnumC1305e f10066k = EnumC1305e.HIGH;

    /* JADX INFO: renamed from: l */
    private InterfaceC2809d f10067l = null;

    /* JADX INFO: renamed from: m */
    private Boolean f10068m = null;

    /* JADX INFO: renamed from: o */
    private C1302b f10070o = null;

    /* JADX INFO: renamed from: p */
    private Boolean f10071p = null;

    /* JADX INFO: renamed from: q */
    private EnumC1504n f10072q = null;

    /* JADX INFO: renamed from: s */
    private String f10074s = null;

    /* JADX INFO: renamed from: X2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends RuntimeException {
        public a(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private C2808c() {
    }

    /* JADX INFO: renamed from: B */
    private C2808c m10943B(int i10) {
        this.f10058c = i10;
        if (this.f10062g != C2807b.b.DYNAMIC) {
            this.f10074s = null;
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public static C2808c m10944b(C2807b c2807b) {
        return m10946x(c2807b.m10936v()).m10951F(c2807b.m10922h()).m10988z(c2807b.m10916b()).m10947A(c2807b.m10917c()).m10953H(c2807b.m10924j()).m10952G(c2807b.m10923i()).m10954I(c2807b.m10925k()).m10943B(c2807b.m10918d()).m10955J(c2807b.m10926l()).m10956K(c2807b.m10930p()).m10958M(c2807b.m10929o()).m10959N(c2807b.m10932r()).m10957L(c2807b.m10931q()).m10961P(c2807b.m10934t()).m10962Q(c2807b.m10939z()).m10948C(c2807b.m10919e()).m10949D(c2807b.m10920f()).m10950E(c2807b.m10921g()).m10960O(c2807b.m10933s());
    }

    /* JADX INFO: renamed from: s */
    public static boolean m10945s(Uri uri) {
        Set set = f10055t;
        if (set != null && uri != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static C2808c m10946x(Uri uri) {
        return new C2808c().m10963R(uri);
    }

    /* JADX INFO: renamed from: A */
    public C2808c m10947A(C2807b.b bVar) {
        this.f10062g = bVar;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public C2808c m10948C(int i10) {
        this.f10073r = i10;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public C2808c m10949D(String str) {
        this.f10074s = str;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public C2808c m10950E(EnumC1504n enumC1504n) {
        this.f10072q = enumC1504n;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public C2808c m10951F(C1303c c1303c) {
        this.f10061f = c1303c;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public C2808c m10952G(boolean z10) {
        this.f10065j = z10;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public C2808c m10953H(boolean z10) {
        this.f10064i = z10;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public C2808c m10954I(C2807b.c cVar) {
        this.f10057b = cVar;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public C2808c m10955J(InterfaceC2809d interfaceC2809d) {
        this.f10067l = interfaceC2809d;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public C2808c m10956K(boolean z10) {
        this.f10063h = z10;
        return this;
    }

    /* JADX INFO: renamed from: L */
    public C2808c m10957L(InterfaceC2361e interfaceC2361e) {
        this.f10069n = interfaceC2361e;
        return this;
    }

    /* JADX INFO: renamed from: M */
    public C2808c m10958M(EnumC1305e enumC1305e) {
        this.f10066k = enumC1305e;
        return this;
    }

    /* JADX INFO: renamed from: N */
    public C2808c m10959N(C1306f c1306f) {
        this.f10059d = c1306f;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public C2808c m10960O(Boolean bool) {
        this.f10071p = bool;
        return this;
    }

    /* JADX INFO: renamed from: P */
    public C2808c m10961P(C1307g c1307g) {
        this.f10060e = c1307g;
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public C2808c m10962Q(Boolean bool) {
        this.f10068m = bool;
        return this;
    }

    /* JADX INFO: renamed from: R */
    public C2808c m10963R(Uri uri) {
        AbstractC0924k.m3502g(uri);
        this.f10056a = uri;
        return this;
    }

    /* JADX INFO: renamed from: S */
    public Boolean m10964S() {
        return this.f10068m;
    }

    /* JADX INFO: renamed from: T */
    protected void m10965T() {
        Uri uri = this.f10056a;
        if (uri == null) {
            throw new a("Source must be set!");
        }
        if (AbstractC2064f.m7944m(uri)) {
            if (!this.f10056a.isAbsolute()) {
                throw new a("Resource URI path must be absolute.");
            }
            if (this.f10056a.getPath().isEmpty()) {
                throw new a("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f10056a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new a("Resource URI path must be a resource id.");
            }
        }
        if (AbstractC2064f.m7939h(this.f10056a) && !this.f10056a.isAbsolute()) {
            throw new a("Asset URI path must be absolute.");
        }
    }

    /* JADX INFO: renamed from: a */
    public C2807b m10966a() {
        m10965T();
        return new C2807b(this);
    }

    /* JADX INFO: renamed from: c */
    public C1302b m10967c() {
        return this.f10070o;
    }

    /* JADX INFO: renamed from: d */
    public C2807b.b m10968d() {
        return this.f10062g;
    }

    /* JADX INFO: renamed from: e */
    public int m10969e() {
        return this.f10058c;
    }

    /* JADX INFO: renamed from: f */
    public int m10970f() {
        return this.f10073r;
    }

    /* JADX INFO: renamed from: g */
    public String m10971g() {
        return this.f10074s;
    }

    /* JADX INFO: renamed from: h */
    public EnumC1504n m10972h() {
        return this.f10072q;
    }

    /* JADX INFO: renamed from: i */
    public C1303c m10973i() {
        return this.f10061f;
    }

    /* JADX INFO: renamed from: j */
    public boolean m10974j() {
        return this.f10065j;
    }

    /* JADX INFO: renamed from: k */
    public C2807b.c m10975k() {
        return this.f10057b;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC2809d m10976l() {
        return this.f10067l;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC2361e m10977m() {
        return this.f10069n;
    }

    /* JADX INFO: renamed from: n */
    public EnumC1305e m10978n() {
        return this.f10066k;
    }

    /* JADX INFO: renamed from: o */
    public C1306f m10979o() {
        return this.f10059d;
    }

    /* JADX INFO: renamed from: p */
    public Boolean m10980p() {
        return this.f10071p;
    }

    /* JADX INFO: renamed from: q */
    public C1307g m10981q() {
        return this.f10060e;
    }

    /* JADX INFO: renamed from: r */
    public Uri m10982r() {
        return this.f10056a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m10983t() {
        if ((this.f10058c & 48) == 0) {
            return AbstractC2064f.m7945n(this.f10056a) || m10945s(this.f10056a);
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean m10984u() {
        return this.f10064i;
    }

    /* JADX INFO: renamed from: v */
    public boolean m10985v() {
        return (this.f10058c & 15) == 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m10986w() {
        return this.f10063h;
    }

    /* JADX INFO: renamed from: y */
    public C2808c m10987y(boolean z10) {
        return z10 ? m10961P(C1307g.m4901c()) : m10961P(C1307g.m4902e());
    }

    /* JADX INFO: renamed from: z */
    public C2808c m10988z(C1302b c1302b) {
        this.f10070o = c1302b;
        return this;
    }
}
