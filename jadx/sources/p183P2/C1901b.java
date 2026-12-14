package p183P2;

import android.graphics.ColorSpace;
import java.io.InputStream;
import java.util.Map;
import p039D2.C0433b;
import p039D2.C0434c;
import p039D2.C0436e;
import p098I1.AbstractC0924k;
import p098I1.AbstractC0928o;
import p098I1.InterfaceC0927n;
import p135L2.C1303c;
import p146M1.AbstractC1460a;
import p207R2.C2141k;
import p207R2.C2145o;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2136f;
import p207R2.InterfaceC2146p;
import p255V2.InterfaceC2640c;
import p316a3.C3203b;

/* JADX INFO: renamed from: P2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1901b implements InterfaceC1902c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1902c f6798a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1902c f6799b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1902c f6800c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2640c f6801d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0927n f6802e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1902c f6803f;

    /* JADX INFO: renamed from: g */
    private final Map f6804g;

    /* JADX INFO: renamed from: P2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1902c {
        a() {
        }

        @Override // p183P2.InterfaceC1902c
        /* JADX INFO: renamed from: a */
        public InterfaceC2135e mo7367a(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
            ColorSpace colorSpaceM8214p;
            C0434c c0434cM8192A = c2141k.m8192A();
            if (((Boolean) C1901b.this.f6802e.get()).booleanValue()) {
                colorSpaceM8214p = c1303c.f4305k;
                if (colorSpaceM8214p == null) {
                    colorSpaceM8214p = c2141k.m8214p();
                }
            } else {
                colorSpaceM8214p = c1303c.f4305k;
            }
            ColorSpace colorSpace = colorSpaceM8214p;
            if (c0434cM8192A == C0433b.f1495b) {
                return C1901b.this.m7370f(c2141k, i10, interfaceC2146p, c1303c, colorSpace);
            }
            if (c0434cM8192A == C0433b.f1497d) {
                return C1901b.this.m7369e(c2141k, i10, interfaceC2146p, c1303c);
            }
            if (c0434cM8192A == C0433b.f1504k) {
                return C1901b.this.m7368d(c2141k, i10, interfaceC2146p, c1303c);
            }
            if (c0434cM8192A == C0433b.f1507n) {
                return C1901b.this.m7366h(c2141k, i10, interfaceC2146p, c1303c);
            }
            if (c0434cM8192A != C0434c.f1511d) {
                return C1901b.this.m7371g(c2141k, c1303c);
            }
            throw new C1900a("unknown image format", c2141k);
        }
    }

    public C1901b(InterfaceC1902c interfaceC1902c, InterfaceC1902c interfaceC1902c2, InterfaceC1902c interfaceC1902c3, InterfaceC2640c interfaceC2640c) {
        this(interfaceC1902c, interfaceC1902c2, interfaceC1902c3, interfaceC2640c, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public InterfaceC2135e m7366h(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
        InterfaceC1902c interfaceC1902c = this.f6800c;
        if (interfaceC1902c != null) {
            return interfaceC1902c.mo7367a(c2141k, i10, interfaceC2146p, c1303c);
        }
        return null;
    }

    @Override // p183P2.InterfaceC1902c
    /* JADX INFO: renamed from: a */
    public InterfaceC2135e mo7367a(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
        InputStream inputStreamM8193B;
        InterfaceC1902c interfaceC1902c;
        InterfaceC1902c interfaceC1902c2 = c1303c.f4304j;
        if (interfaceC1902c2 != null) {
            return interfaceC1902c2.mo7367a(c2141k, i10, interfaceC2146p, c1303c);
        }
        C0434c c0434cM8192A = c2141k.m8192A();
        if ((c0434cM8192A == null || c0434cM8192A == C0434c.f1511d) && (inputStreamM8193B = c2141k.m8193B()) != null) {
            c0434cM8192A = C0436e.m1685d(inputStreamM8193B);
            c2141k.m8200N1(c0434cM8192A);
        }
        Map map = this.f6804g;
        return (map == null || (interfaceC1902c = (InterfaceC1902c) map.get(c0434cM8192A)) == null) ? this.f6803f.mo7367a(c2141k, i10, interfaceC2146p, c1303c) : interfaceC1902c.mo7367a(c2141k, i10, interfaceC2146p, c1303c);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC2135e m7368d(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
        InterfaceC1902c interfaceC1902c;
        return (c1303c.f4301g || (interfaceC1902c = this.f6799b) == null) ? m7371g(c2141k, c1303c) : interfaceC1902c.mo7367a(c2141k, i10, interfaceC2146p, c1303c);
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC2135e m7369e(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c) {
        InterfaceC1902c interfaceC1902c;
        if (c2141k.getWidth() == -1 || c2141k.getHeight() == -1) {
            throw new C1900a("image width or height is incorrect", c2141k);
        }
        return (c1303c.f4301g || (interfaceC1902c = this.f6798a) == null) ? m7371g(c2141k, c1303c) : interfaceC1902c.mo7367a(c2141k, i10, interfaceC2146p, c1303c);
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC2136f m7370f(C2141k c2141k, int i10, InterfaceC2146p interfaceC2146p, C1303c c1303c, ColorSpace colorSpace) {
        AbstractC1460a abstractC1460aMo10218a = this.f6801d.mo10218a(c2141k, c1303c.f4302h, null, i10, colorSpace);
        try {
            C3203b.m12475a(null, abstractC1460aMo10218a);
            AbstractC0924k.m3502g(abstractC1460aMo10218a);
            InterfaceC2136f interfaceC2136fM8181W0 = InterfaceC2136f.m8181W0(abstractC1460aMo10218a, interfaceC2146p, c2141k.m8208c0(), c2141k.m8196F1());
            interfaceC2136fM8181W0.mo8164F("is_rounded", false);
            return interfaceC2136fM8181W0;
        } finally {
            AbstractC1460a.m5390v(abstractC1460aMo10218a);
        }
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC2136f m7371g(C2141k c2141k, C1303c c1303c) {
        AbstractC1460a abstractC1460aMo10219b = this.f6801d.mo10219b(c2141k, c1303c.f4302h, null, c1303c.f4305k);
        try {
            C3203b.m12475a(null, abstractC1460aMo10219b);
            AbstractC0924k.m3502g(abstractC1460aMo10219b);
            InterfaceC2136f interfaceC2136fM8181W0 = InterfaceC2136f.m8181W0(abstractC1460aMo10219b, C2145o.f7309d, c2141k.m8208c0(), c2141k.m8196F1());
            interfaceC2136fM8181W0.mo8164F("is_rounded", false);
            return interfaceC2136fM8181W0;
        } finally {
            AbstractC1460a.m5390v(abstractC1460aMo10219b);
        }
    }

    public C1901b(InterfaceC1902c interfaceC1902c, InterfaceC1902c interfaceC1902c2, InterfaceC1902c interfaceC1902c3, InterfaceC2640c interfaceC2640c, Map map) {
        this(interfaceC1902c, interfaceC1902c2, interfaceC1902c3, interfaceC2640c, map, AbstractC0928o.f2926b);
    }

    public C1901b(InterfaceC1902c interfaceC1902c, InterfaceC1902c interfaceC1902c2, InterfaceC1902c interfaceC1902c3, InterfaceC2640c interfaceC2640c, Map map, InterfaceC0927n interfaceC0927n) {
        this.f6803f = new a();
        this.f6798a = interfaceC1902c;
        this.f6799b = interfaceC1902c2;
        this.f6800c = interfaceC1902c3;
        this.f6801d = interfaceC2640c;
        this.f6804g = map;
        this.f6802e = interfaceC0927n;
    }
}
