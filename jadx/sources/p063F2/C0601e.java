package p063F2;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;
import p051E2.C0514e;
import p051E2.InterfaceC0510a;
import p051E2.InterfaceC0512c;
import p075G2.C0783d;
import p075G2.InterfaceC0781b;
import p098I1.AbstractC0924k;
import p111J2.AbstractC1032d;
import p134L1.InterfaceC1296h;
import p135L2.C1303c;
import p146M1.AbstractC1460a;
import p207R2.C2133c;
import p207R2.C2141k;
import p207R2.C2145o;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2136f;

/* JADX INFO: renamed from: F2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0601e implements InterfaceC0600d {

    /* JADX INFO: renamed from: e */
    static InterfaceC0599c f2026e = m2384g("com.facebook.animated.gif.GifImage");

    /* JADX INFO: renamed from: f */
    static InterfaceC0599c f2027f = m2384g("com.facebook.animated.webp.WebPImage");

    /* JADX INFO: renamed from: a */
    private final InterfaceC0781b f2028a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1032d f2029b;

    /* JADX INFO: renamed from: c */
    private final boolean f2030c;

    /* JADX INFO: renamed from: d */
    private final boolean f2031d;

    public C0601e(InterfaceC0781b interfaceC0781b, AbstractC1032d abstractC1032d, boolean z10) {
        this(interfaceC0781b, abstractC1032d, z10, true);
    }

    /* JADX INFO: renamed from: c */
    private AbstractC1460a m2380c(int i10, int i11, Bitmap.Config config) {
        AbstractC1460a abstractC1460aMo3993d = this.f2029b.mo3993d(i10, i11, config);
        ((Bitmap) abstractC1460aMo3993d.m5392B()).eraseColor(0);
        ((Bitmap) abstractC1460aMo3993d.m5392B()).setHasAlpha(true);
        return abstractC1460aMo3993d;
    }

    /* JADX INFO: renamed from: d */
    private AbstractC1460a m2381d(InterfaceC0512c interfaceC0512c, Bitmap.Config config, int i10) {
        AbstractC1460a abstractC1460aM2380c = m2380c(interfaceC0512c.getWidth(), interfaceC0512c.getHeight(), config);
        new C0783d(this.f2028a.mo3112a(C0514e.m2057b(interfaceC0512c), null), this.f2030c, new a()).m3129h(i10, (Bitmap) abstractC1460aM2380c.m5392B());
        return abstractC1460aM2380c;
    }

    /* JADX INFO: renamed from: e */
    private List m2382e(InterfaceC0512c interfaceC0512c, Bitmap.Config config) {
        InterfaceC0510a interfaceC0510aMo3112a = this.f2028a.mo3112a(C0514e.m2057b(interfaceC0512c), null);
        ArrayList arrayList = new ArrayList(interfaceC0510aMo3112a.mo2034a());
        C0783d c0783d = new C0783d(interfaceC0510aMo3112a, this.f2030c, new b(arrayList));
        for (int i10 = 0; i10 < interfaceC0510aMo3112a.mo2034a(); i10++) {
            AbstractC1460a abstractC1460aM2380c = m2380c(interfaceC0510aMo3112a.getWidth(), interfaceC0510aMo3112a.getHeight(), config);
            c0783d.m3129h(i10, (Bitmap) abstractC1460aM2380c.m5392B());
            arrayList.add(abstractC1460aM2380c);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC2135e m2383f(String str, C1303c c1303c, InterfaceC0512c interfaceC0512c, Bitmap.Config config) throws Throwable {
        List listM2382e;
        AbstractC1460a abstractC1460aM2381d;
        AbstractC1460a abstractC1460a = null;
        try {
            int iMo2048a = c1303c.f4298d ? interfaceC0512c.mo2048a() - 1 : 0;
            if (c1303c.f4301g) {
                InterfaceC2136f interfaceC2136fM8182x1 = InterfaceC2136f.m8182x1(m2381d(interfaceC0512c, config, iMo2048a), C2145o.f7309d, 0);
                AbstractC1460a.m5390v(null);
                AbstractC1460a.m5381A(null);
                return interfaceC2136fM8182x1;
            }
            if (c1303c.f4300f) {
                listM2382e = m2382e(interfaceC0512c, config);
                try {
                    abstractC1460aM2381d = AbstractC1460a.m5388o((AbstractC1460a) listM2382e.get(iMo2048a));
                } catch (Throwable th) {
                    th = th;
                    AbstractC1460a.m5390v(abstractC1460a);
                    AbstractC1460a.m5381A(listM2382e);
                    throw th;
                }
            } else {
                listM2382e = null;
                abstractC1460aM2381d = null;
            }
            try {
                if (c1303c.f4297c && abstractC1460aM2381d == null) {
                    abstractC1460aM2381d = m2381d(interfaceC0512c, config, iMo2048a);
                }
                C2133c c2133c = new C2133c(C0514e.m2058f(interfaceC0512c).m2073k(abstractC1460aM2381d).m2072j(iMo2048a).m2071i(listM2382e).m2070h(null).m2074l(str).m2063a(), this.f2031d);
                AbstractC1460a.m5390v(abstractC1460aM2381d);
                AbstractC1460a.m5381A(listM2382e);
                return c2133c;
            } catch (Throwable th2) {
                th = th2;
                abstractC1460a = abstractC1460aM2381d;
                AbstractC1460a.m5390v(abstractC1460a);
                AbstractC1460a.m5381A(listM2382e);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            listM2382e = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static InterfaceC0599c m2384g(String str) {
        try {
            return (InterfaceC0599c) Class.forName(str).newInstance();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p063F2.InterfaceC0600d
    /* JADX INFO: renamed from: a */
    public InterfaceC2135e mo2378a(C2141k c2141k, C1303c c1303c, Bitmap.Config config) {
        if (f2026e == null) {
            throw new UnsupportedOperationException("To encode animated gif please add the dependency to the animated-gif module");
        }
        AbstractC1460a abstractC1460aM8211j = c2141k.m8211j();
        AbstractC0924k.m3502g(abstractC1460aM8211j);
        try {
            InterfaceC1296h interfaceC1296h = (InterfaceC1296h) abstractC1460aM8211j.m5392B();
            return m2383f(c2141k.m8194C0(), c1303c, interfaceC1296h.mo4857s() != null ? f2026e.mo2376d(interfaceC1296h.mo4857s(), c1303c) : f2026e.mo2377e(interfaceC1296h.mo4858x(), interfaceC1296h.size(), c1303c), config);
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM8211j);
        }
    }

    @Override // p063F2.InterfaceC0600d
    /* JADX INFO: renamed from: b */
    public InterfaceC2135e mo2379b(C2141k c2141k, C1303c c1303c, Bitmap.Config config) {
        if (f2027f == null) {
            throw new UnsupportedOperationException("To encode animated webp please add the dependency to the animated-webp module");
        }
        AbstractC1460a abstractC1460aM8211j = c2141k.m8211j();
        AbstractC0924k.m3502g(abstractC1460aM8211j);
        try {
            InterfaceC1296h interfaceC1296h = (InterfaceC1296h) abstractC1460aM8211j.m5392B();
            return m2383f(c2141k.m8194C0(), c1303c, interfaceC1296h.mo4857s() != null ? f2027f.mo2376d(interfaceC1296h.mo4857s(), c1303c) : f2027f.mo2377e(interfaceC1296h.mo4858x(), interfaceC1296h.size(), c1303c), config);
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM8211j);
        }
    }

    public C0601e(InterfaceC0781b interfaceC0781b, AbstractC1032d abstractC1032d, boolean z10, boolean z11) {
        this.f2028a = interfaceC0781b;
        this.f2029b = abstractC1032d;
        this.f2030c = z10;
        this.f2031d = z11;
    }

    /* JADX INFO: renamed from: F2.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C0783d.b {
        a() {
        }

        @Override // p075G2.C0783d.b
        /* JADX INFO: renamed from: b */
        public AbstractC1460a mo2386b(int i10) {
            return null;
        }

        @Override // p075G2.C0783d.b
        /* JADX INFO: renamed from: a */
        public void mo2385a(int i10, Bitmap bitmap) {
        }
    }

    /* JADX INFO: renamed from: F2.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements C0783d.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f2033a;

        b(List list) {
            this.f2033a = list;
        }

        @Override // p075G2.C0783d.b
        /* JADX INFO: renamed from: b */
        public AbstractC1460a mo2386b(int i10) {
            return AbstractC1460a.m5388o((AbstractC1460a) this.f2033a.get(i10));
        }

        @Override // p075G2.C0783d.b
        /* JADX INFO: renamed from: a */
        public void mo2385a(int i10, Bitmap bitmap) {
        }
    }
}
