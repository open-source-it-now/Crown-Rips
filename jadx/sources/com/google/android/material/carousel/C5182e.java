package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p185P4.AbstractC1910a;

/* JADX INFO: renamed from: com.google.android.material.carousel.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5182e {

    /* JADX INFO: renamed from: a */
    private final float f20662a;

    /* JADX INFO: renamed from: b */
    private int f20663b;

    /* JADX INFO: renamed from: c */
    private final List f20664c;

    /* JADX INFO: renamed from: d */
    private final int f20665d;

    /* JADX INFO: renamed from: e */
    private final int f20666e;

    /* JADX INFO: renamed from: f */
    private final int f20667f;

    /* JADX INFO: renamed from: com.google.android.material.carousel.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final float f20668a;

        /* JADX INFO: renamed from: b */
        private final int f20669b;

        /* JADX INFO: renamed from: d */
        private c f20671d;

        /* JADX INFO: renamed from: e */
        private c f20672e;

        /* JADX INFO: renamed from: c */
        private final List f20670c = new ArrayList();

        /* JADX INFO: renamed from: f */
        private int f20673f = -1;

        /* JADX INFO: renamed from: g */
        private int f20674g = -1;

        /* JADX INFO: renamed from: h */
        private float f20675h = 0.0f;

        /* JADX INFO: renamed from: i */
        private int f20676i = -1;

        public b(float f10, int i10) {
            this.f20668a = f10;
            this.f20669b = i10;
        }

        /* JADX INFO: renamed from: j */
        private static float m22771j(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        /* JADX INFO: renamed from: a */
        public b m22772a(float f10, float f11, float f12) {
            return m22775d(f10, f11, f12, false, true);
        }

        /* JADX INFO: renamed from: b */
        public b m22773b(float f10, float f11, float f12) {
            return m22774c(f10, f11, f12, false);
        }

        /* JADX INFO: renamed from: c */
        public b m22774c(float f10, float f11, float f12, boolean z10) {
            return m22775d(f10, f11, f12, z10, false);
        }

        /* JADX INFO: renamed from: d */
        public b m22775d(float f10, float f11, float f12, boolean z10, boolean z11) {
            float fAbs;
            float f13 = f12 / 2.0f;
            float f14 = f10 - f13;
            float f15 = f13 + f10;
            int i10 = this.f20669b;
            if (f15 > i10) {
                fAbs = Math.abs(f15 - Math.max(f15 - f12, i10));
            } else {
                fAbs = 0.0f;
                if (f14 < 0.0f) {
                    fAbs = Math.abs(f14 - Math.min(f14 + f12, 0.0f));
                }
            }
            return m22776e(f10, f11, f12, z10, z11, fAbs);
        }

        /* JADX INFO: renamed from: e */
        public b m22776e(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            return m22777f(f10, f11, f12, z10, z11, f13, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: f */
        public b m22777f(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14, float f15) {
            if (f12 <= 0.0f) {
                return this;
            }
            if (z11) {
                if (z10) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i10 = this.f20676i;
                if (i10 != -1 && i10 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f20676i = this.f20670c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f10, f11, f12, z11, f13, f14, f15);
            if (z10) {
                if (this.f20671d == null) {
                    this.f20671d = cVar;
                    this.f20673f = this.f20670c.size();
                }
                if (this.f20674g != -1 && this.f20670c.size() - this.f20674g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 != this.f20671d.f20680d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f20672e = cVar;
                this.f20674g = this.f20670c.size();
            } else {
                if (this.f20671d == null && cVar.f20680d < this.f20675h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f20672e != null && cVar.f20680d > this.f20675h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f20675h = cVar.f20680d;
            this.f20670c.add(cVar);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m22778g(float f10, float f11, float f12, int i10) {
            return m22779h(f10, f11, f12, i10, false);
        }

        /* JADX INFO: renamed from: h */
        public b m22779h(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    m22774c((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C5182e m22780i() {
            if (this.f20671d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f20670c.size(); i10++) {
                c cVar = (c) this.f20670c.get(i10);
                arrayList.add(new c(m22771j(this.f20671d.f20678b, this.f20668a, this.f20673f, i10), cVar.f20678b, cVar.f20679c, cVar.f20680d, cVar.f20681e, cVar.f20682f, cVar.f20683g, cVar.f20684h));
            }
            return new C5182e(this.f20668a, arrayList, this.f20673f, this.f20674g, this.f20669b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c {

        /* JADX INFO: renamed from: a */
        final float f20677a;

        /* JADX INFO: renamed from: b */
        final float f20678b;

        /* JADX INFO: renamed from: c */
        final float f20679c;

        /* JADX INFO: renamed from: d */
        final float f20680d;

        /* JADX INFO: renamed from: e */
        final boolean f20681e;

        /* JADX INFO: renamed from: f */
        final float f20682f;

        /* JADX INFO: renamed from: g */
        final float f20683g;

        /* JADX INFO: renamed from: h */
        final float f20684h;

        c(float f10, float f11, float f12, float f13) {
            this(f10, f11, f12, f13, false, 0.0f, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: a */
        static c m22781a(c cVar, c cVar2, float f10) {
            return new c(AbstractC1910a.m7384a(cVar.f20677a, cVar2.f20677a, f10), AbstractC1910a.m7384a(cVar.f20678b, cVar2.f20678b, f10), AbstractC1910a.m7384a(cVar.f20679c, cVar2.f20679c, f10), AbstractC1910a.m7384a(cVar.f20680d, cVar2.f20680d, f10));
        }

        c(float f10, float f11, float f12, float f13, boolean z10, float f14, float f15, float f16) {
            this.f20677a = f10;
            this.f20678b = f11;
            this.f20679c = f12;
            this.f20680d = f13;
            this.f20681e = z10;
            this.f20682f = f14;
            this.f20683g = f15;
            this.f20684h = f16;
        }
    }

    /* JADX INFO: renamed from: o */
    static C5182e m22755o(C5182e c5182e, C5182e c5182e2, float f10) {
        if (c5182e.m22763g() != c5182e2.m22763g()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listM22764h = c5182e.m22764h();
        List listM22764h2 = c5182e2.m22764h();
        if (listM22764h.size() != listM22764h2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c5182e.m22764h().size(); i10++) {
            arrayList.add(c.m22781a((c) listM22764h.get(i10), (c) listM22764h2.get(i10), f10));
        }
        return new C5182e(c5182e.m22763g(), arrayList, AbstractC1910a.m7386c(c5182e.m22759c(), c5182e2.m22759c(), f10), AbstractC1910a.m7386c(c5182e.m22766j(), c5182e2.m22766j(), f10), c5182e.f20667f);
    }

    /* JADX INFO: renamed from: p */
    static C5182e m22756p(C5182e c5182e, int i10) {
        b bVar = new b(c5182e.m22763g(), i10);
        float f10 = (i10 - c5182e.m22767k().f20678b) - (c5182e.m22767k().f20680d / 2.0f);
        int size = c5182e.m22764h().size() - 1;
        while (size >= 0) {
            c cVar = (c) c5182e.m22764h().get(size);
            bVar.m22775d((cVar.f20680d / 2.0f) + f10, cVar.f20679c, cVar.f20680d, size >= c5182e.m22759c() && size <= c5182e.m22766j(), cVar.f20681e);
            f10 += cVar.f20680d;
            size--;
        }
        return bVar.m22780i();
    }

    /* JADX INFO: renamed from: a */
    int m22757a() {
        return this.f20667f;
    }

    /* JADX INFO: renamed from: b */
    c m22758b() {
        return (c) this.f20664c.get(this.f20665d);
    }

    /* JADX INFO: renamed from: c */
    int m22759c() {
        return this.f20665d;
    }

    /* JADX INFO: renamed from: d */
    c m22760d() {
        return (c) this.f20664c.get(0);
    }

    /* JADX INFO: renamed from: e */
    c m22761e() {
        for (int i10 = 0; i10 < this.f20664c.size(); i10++) {
            c cVar = (c) this.f20664c.get(i10);
            if (!cVar.f20681e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    List m22762f() {
        return this.f20664c.subList(this.f20665d, this.f20666e + 1);
    }

    /* JADX INFO: renamed from: g */
    float m22763g() {
        return this.f20662a;
    }

    /* JADX INFO: renamed from: h */
    List m22764h() {
        return this.f20664c;
    }

    /* JADX INFO: renamed from: i */
    c m22765i() {
        return (c) this.f20664c.get(this.f20666e);
    }

    /* JADX INFO: renamed from: j */
    int m22766j() {
        return this.f20666e;
    }

    /* JADX INFO: renamed from: k */
    c m22767k() {
        List list = this.f20664c;
        return (c) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: l */
    c m22768l() {
        for (int size = this.f20664c.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f20664c.get(size);
            if (!cVar.f20681e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    int m22769m() {
        Iterator it = this.f20664c.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f20681e) {
                i10++;
            }
        }
        return this.f20664c.size() - i10;
    }

    /* JADX INFO: renamed from: n */
    int m22770n() {
        return this.f20663b;
    }

    private C5182e(float f10, List list, int i10, int i11, int i12) {
        this.f20662a = f10;
        this.f20664c = Collections.unmodifiableList(list);
        this.f20665d = i10;
        this.f20666e = i11;
        while (i10 <= i11) {
            if (((c) list.get(i10)).f20682f == 0.0f) {
                this.f20663b++;
            }
            i10++;
        }
        this.f20667f = i12;
    }
}
