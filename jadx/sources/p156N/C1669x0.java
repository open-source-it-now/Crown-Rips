package p156N;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p024C.C0226e;
import p144M.AbstractC1451b;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: N.x0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1669x0 {

    /* JADX INFO: renamed from: b */
    public static final C1669x0 f5461b;

    /* JADX INFO: renamed from: a */
    private final n f5462a;

    /* JADX INFO: renamed from: N.x0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends b {
        c() {
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: c */
        void mo6426c(int i10, C0226e c0226e) {
            this.f5464c.setInsets(p.m6465a(i10), c0226e.m892e());
        }

        c(C1669x0 c1669x0) {
            super(c1669x0);
        }
    }

    /* JADX INFO: renamed from: N.x0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends c {
        d() {
        }

        d(C1669x0 c1669x0) {
            super(c1669x0);
        }
    }

    /* JADX INFO: renamed from: N.x0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e extends d {
        e() {
        }

        @Override // p156N.C1669x0.c, p156N.C1669x0.f
        /* JADX INFO: renamed from: c */
        void mo6426c(int i10, C0226e c0226e) {
            this.f5464c.setInsets(q.m6466a(i10), c0226e.m892e());
        }

        e(C1669x0 c1669x0) {
            super(c1669x0);
        }
    }

    /* JADX INFO: renamed from: N.x0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class f {

        /* JADX INFO: renamed from: a */
        private final C1669x0 f5465a;

        /* JADX INFO: renamed from: b */
        C0226e[] f5466b;

        f() {
            this(new C1669x0((C1669x0) null));
        }

        /* JADX INFO: renamed from: a */
        protected final void m6427a() {
            C0226e[] c0226eArr = this.f5466b;
            if (c0226eArr != null) {
                C0226e c0226eM6400f = c0226eArr[o.m6458d(1)];
                C0226e c0226eM6400f2 = this.f5466b[o.m6458d(2)];
                if (c0226eM6400f2 == null) {
                    c0226eM6400f2 = this.f5465a.m6400f(2);
                }
                if (c0226eM6400f == null) {
                    c0226eM6400f = this.f5465a.m6400f(1);
                }
                mo6424g(C0226e.m888a(c0226eM6400f, c0226eM6400f2));
                C0226e c0226e = this.f5466b[o.m6458d(16)];
                if (c0226e != null) {
                    mo6423f(c0226e);
                }
                C0226e c0226e2 = this.f5466b[o.m6458d(32)];
                if (c0226e2 != null) {
                    mo6421d(c0226e2);
                }
                C0226e c0226e3 = this.f5466b[o.m6458d(64)];
                if (c0226e3 != null) {
                    mo6425h(c0226e3);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        abstract C1669x0 mo6420b();

        /* JADX INFO: renamed from: c */
        void mo6426c(int i10, C0226e c0226e) {
            if (this.f5466b == null) {
                this.f5466b = new C0226e[10];
            }
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f5466b[o.m6458d(i11)] = c0226e;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        abstract void mo6421d(C0226e c0226e);

        /* JADX INFO: renamed from: e */
        abstract void mo6422e(C0226e c0226e);

        /* JADX INFO: renamed from: f */
        abstract void mo6423f(C0226e c0226e);

        /* JADX INFO: renamed from: g */
        abstract void mo6424g(C0226e c0226e);

        /* JADX INFO: renamed from: h */
        abstract void mo6425h(C0226e c0226e);

        f(C1669x0 c1669x0) {
            this.f5465a = c1669x0;
        }
    }

    /* JADX INFO: renamed from: N.x0$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i extends h {
        i(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0, windowInsets);
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: a */
        C1669x0 mo6450a() {
            return C1669x0.m6393w(this.f5472c.consumeDisplayCutout());
        }

        @Override // p156N.C1669x0.g, p156N.C1669x0.n
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f5472c, iVar.f5472c) && Objects.equals(this.f5476g, iVar.f5476g) && g.m6428A(this.f5477h, iVar.f5477h);
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: f */
        C1654q mo6451f() {
            return C1654q.m6359e(this.f5472c.getDisplayCutout());
        }

        @Override // p156N.C1669x0.n
        public int hashCode() {
            return this.f5472c.hashCode();
        }

        i(C1669x0 c1669x0, i iVar) {
            super(c1669x0, iVar);
        }
    }

    /* JADX INFO: renamed from: N.x0$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class k extends j {

        /* JADX INFO: renamed from: r */
        static final C1669x0 f5482r = C1669x0.m6393w(WindowInsets.CONSUMED);

        k(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0, windowInsets);
        }

        @Override // p156N.C1669x0.g, p156N.C1669x0.n
        /* JADX INFO: renamed from: g */
        public C0226e mo6435g(int i10) {
            return C0226e.m891d(this.f5472c.getInsets(p.m6465a(i10)));
        }

        @Override // p156N.C1669x0.g, p156N.C1669x0.n
        /* JADX INFO: renamed from: p */
        public boolean mo6439p(int i10) {
            return this.f5472c.isVisible(p.m6465a(i10));
        }

        k(C1669x0 c1669x0, k kVar) {
            super(c1669x0, kVar);
        }

        @Override // p156N.C1669x0.g, p156N.C1669x0.n
        /* JADX INFO: renamed from: d */
        final void mo6433d(View view) {
        }
    }

    /* JADX INFO: renamed from: N.x0$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class l extends k {
        l(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0, windowInsets);
        }

        l(C1669x0 c1669x0, l lVar) {
            super(c1669x0, lVar);
        }
    }

    /* JADX INFO: renamed from: N.x0$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class m extends l {

        /* JADX INFO: renamed from: s */
        static final C1669x0 f5483s = C1669x0.m6393w(WindowInsets.CONSUMED);

        m(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0, windowInsets);
        }

        @Override // p156N.C1669x0.k, p156N.C1669x0.g, p156N.C1669x0.n
        /* JADX INFO: renamed from: g */
        public C0226e mo6435g(int i10) {
            return C0226e.m891d(this.f5472c.getInsets(q.m6466a(i10)));
        }

        @Override // p156N.C1669x0.k, p156N.C1669x0.g, p156N.C1669x0.n
        /* JADX INFO: renamed from: p */
        public boolean mo6439p(int i10) {
            return this.f5472c.isVisible(q.m6466a(i10));
        }

        m(C1669x0 c1669x0, m mVar) {
            super(c1669x0, mVar);
        }
    }

    /* JADX INFO: renamed from: N.x0$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o {
        /* JADX INFO: renamed from: a */
        public static int m6455a() {
            return 4;
        }

        /* JADX INFO: renamed from: b */
        public static int m6456b() {
            return 128;
        }

        /* JADX INFO: renamed from: c */
        public static int m6457c() {
            return 8;
        }

        /* JADX INFO: renamed from: d */
        static int m6458d(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            if (i10 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        /* JADX INFO: renamed from: e */
        public static int m6459e() {
            return 32;
        }

        /* JADX INFO: renamed from: f */
        public static int m6460f() {
            return 2;
        }

        /* JADX INFO: renamed from: g */
        public static int m6461g() {
            return 1;
        }

        /* JADX INFO: renamed from: h */
        public static int m6462h() {
            return 519;
        }

        /* JADX INFO: renamed from: i */
        public static int m6463i() {
            return 16;
        }

        /* JADX INFO: renamed from: j */
        public static int m6464j() {
            return 64;
        }
    }

    /* JADX INFO: renamed from: N.x0$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class p {
        /* JADX INFO: renamed from: a */
        static int m6465a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: renamed from: N.x0$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class q {
        /* JADX INFO: renamed from: a */
        static int m6466a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i12 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            f5461b = m.f5483s;
        } else if (i10 >= 30) {
            f5461b = k.f5482r;
        } else {
            f5461b = n.f5484b;
        }
    }

    private C1669x0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            this.f5462a = new m(this, windowInsets);
            return;
        }
        if (i10 >= 31) {
            this.f5462a = new l(this, windowInsets);
        } else if (i10 >= 30) {
            this.f5462a = new k(this, windowInsets);
        } else {
            this.f5462a = new j(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: n */
    static C0226e m6392n(C0226e c0226e, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, c0226e.f886a - i10);
        int iMax2 = Math.max(0, c0226e.f887b - i11);
        int iMax3 = Math.max(0, c0226e.f888c - i12);
        int iMax4 = Math.max(0, c0226e.f889d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? c0226e : C0226e.m889b(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: w */
    public static C1669x0 m6393w(WindowInsets windowInsets) {
        return m6394x(windowInsets, null);
    }

    /* JADX INFO: renamed from: x */
    public static C1669x0 m6394x(WindowInsets windowInsets, View view) {
        C1669x0 c1669x0 = new C1669x0((WindowInsets) AbstractC1455f.m5377g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c1669x0.m6413t(AbstractC1618W.m6064D(view));
            c1669x0.m6398d(view.getRootView());
            c1669x0.m6414u(view.getWindowSystemUiVisibility());
        }
        return c1669x0;
    }

    /* JADX INFO: renamed from: a */
    public C1669x0 m6395a() {
        return this.f5462a.mo6450a();
    }

    /* JADX INFO: renamed from: b */
    public C1669x0 m6396b() {
        return this.f5462a.mo6446b();
    }

    /* JADX INFO: renamed from: c */
    public C1669x0 m6397c() {
        return this.f5462a.mo6447c();
    }

    /* JADX INFO: renamed from: d */
    void m6398d(View view) {
        this.f5462a.mo6433d(view);
    }

    /* JADX INFO: renamed from: e */
    public C1654q m6399e() {
        return this.f5462a.mo6451f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1669x0) {
            return AbstractC1451b.m5365a(this.f5462a, ((C1669x0) obj).f5462a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C0226e m6400f(int i10) {
        return this.f5462a.mo6435g(i10);
    }

    /* JADX INFO: renamed from: g */
    public C0226e m6401g() {
        return this.f5462a.mo6448i();
    }

    /* JADX INFO: renamed from: h */
    public C0226e m6402h() {
        return this.f5462a.mo6453j();
    }

    public int hashCode() {
        n nVar = this.f5462a;
        if (nVar == null) {
            return 0;
        }
        return nVar.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public int m6403i() {
        return this.f5462a.mo6436k().f889d;
    }

    /* JADX INFO: renamed from: j */
    public int m6404j() {
        return this.f5462a.mo6436k().f886a;
    }

    /* JADX INFO: renamed from: k */
    public int m6405k() {
        return this.f5462a.mo6436k().f888c;
    }

    /* JADX INFO: renamed from: l */
    public int m6406l() {
        return this.f5462a.mo6436k().f887b;
    }

    /* JADX INFO: renamed from: m */
    public C1669x0 m6407m(int i10, int i11, int i12, int i13) {
        return this.f5462a.mo6437m(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: o */
    public boolean m6408o() {
        return this.f5462a.mo6449n();
    }

    /* JADX INFO: renamed from: p */
    public boolean m6409p(int i10) {
        return this.f5462a.mo6439p(i10);
    }

    /* JADX INFO: renamed from: q */
    public C1669x0 m6410q(int i10, int i11, int i12, int i13) {
        return new a(this).m6419d(C0226e.m889b(i10, i11, i12, i13)).m6416a();
    }

    /* JADX INFO: renamed from: r */
    void m6411r(C0226e[] c0226eArr) {
        this.f5462a.mo6440q(c0226eArr);
    }

    /* JADX INFO: renamed from: s */
    void m6412s(C0226e c0226e) {
        this.f5462a.mo6441r(c0226e);
    }

    /* JADX INFO: renamed from: t */
    void m6413t(C1669x0 c1669x0) {
        this.f5462a.mo6442s(c1669x0);
    }

    /* JADX INFO: renamed from: u */
    void m6414u(int i10) {
        this.f5462a.mo6443t(i10);
    }

    /* JADX INFO: renamed from: v */
    public WindowInsets m6415v() {
        n nVar = this.f5462a;
        if (nVar instanceof g) {
            return ((g) nVar).f5472c;
        }
        return null;
    }

    /* JADX INFO: renamed from: N.x0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends f {

        /* JADX INFO: renamed from: c */
        final WindowInsets.Builder f5464c;

        b() {
            this.f5464c = new WindowInsets.Builder();
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: b */
        C1669x0 mo6420b() {
            m6427a();
            C1669x0 c1669x0M6393w = C1669x0.m6393w(this.f5464c.build());
            c1669x0M6393w.m6411r(this.f5466b);
            return c1669x0M6393w;
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: d */
        void mo6421d(C0226e c0226e) {
            this.f5464c.setMandatorySystemGestureInsets(c0226e.m892e());
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: e */
        void mo6422e(C0226e c0226e) {
            this.f5464c.setStableInsets(c0226e.m892e());
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: f */
        void mo6423f(C0226e c0226e) {
            this.f5464c.setSystemGestureInsets(c0226e.m892e());
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: g */
        void mo6424g(C0226e c0226e) {
            this.f5464c.setSystemWindowInsets(c0226e.m892e());
        }

        @Override // p156N.C1669x0.f
        /* JADX INFO: renamed from: h */
        void mo6425h(C0226e c0226e) {
            this.f5464c.setTappableElementInsets(c0226e.m892e());
        }

        b(C1669x0 c1669x0) {
            WindowInsets.Builder builder;
            super(c1669x0);
            WindowInsets windowInsetsM6415v = c1669x0.m6415v();
            if (windowInsetsM6415v != null) {
                builder = new WindowInsets.Builder(windowInsetsM6415v);
            } else {
                builder = new WindowInsets.Builder();
            }
            this.f5464c = builder;
        }
    }

    /* JADX INFO: renamed from: N.x0$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class h extends g {

        /* JADX INFO: renamed from: n */
        private C0226e f5478n;

        h(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0, windowInsets);
            this.f5478n = null;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: b */
        C1669x0 mo6446b() {
            return C1669x0.m6393w(this.f5472c.consumeStableInsets());
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: c */
        C1669x0 mo6447c() {
            return C1669x0.m6393w(this.f5472c.consumeSystemWindowInsets());
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: i */
        final C0226e mo6448i() {
            if (this.f5478n == null) {
                this.f5478n = C0226e.m889b(this.f5472c.getStableInsetLeft(), this.f5472c.getStableInsetTop(), this.f5472c.getStableInsetRight(), this.f5472c.getStableInsetBottom());
            }
            return this.f5478n;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: n */
        boolean mo6449n() {
            return this.f5472c.isConsumed();
        }

        h(C1669x0 c1669x0, h hVar) {
            super(c1669x0, hVar);
            this.f5478n = null;
            this.f5478n = hVar.f5478n;
        }
    }

    /* JADX INFO: renamed from: N.x0$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g extends n {

        /* JADX INFO: renamed from: i */
        private static boolean f5467i = false;

        /* JADX INFO: renamed from: j */
        private static Method f5468j;

        /* JADX INFO: renamed from: k */
        private static Class f5469k;

        /* JADX INFO: renamed from: l */
        private static Field f5470l;

        /* JADX INFO: renamed from: m */
        private static Field f5471m;

        /* JADX INFO: renamed from: c */
        final WindowInsets f5472c;

        /* JADX INFO: renamed from: d */
        private C0226e[] f5473d;

        /* JADX INFO: renamed from: e */
        private C0226e f5474e;

        /* JADX INFO: renamed from: f */
        private C1669x0 f5475f;

        /* JADX INFO: renamed from: g */
        C0226e f5476g;

        /* JADX INFO: renamed from: h */
        int f5477h;

        g(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0);
            this.f5474e = null;
            this.f5472c = windowInsets;
        }

        /* JADX INFO: renamed from: A */
        static boolean m6428A(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        /* JADX INFO: renamed from: u */
        private C0226e m6429u(int i10, boolean z10) {
            C0226e c0226eM888a = C0226e.f885e;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    c0226eM888a = C0226e.m888a(c0226eM888a, m6444v(i11, z10));
                }
            }
            return c0226eM888a;
        }

        /* JADX INFO: renamed from: w */
        private C0226e m6430w() {
            C1669x0 c1669x0 = this.f5475f;
            return c1669x0 != null ? c1669x0.m6401g() : C0226e.f885e;
        }

        /* JADX INFO: renamed from: x */
        private C0226e m6431x(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f5467i) {
                m6432z();
            }
            Method method = f5468j;
            if (method != null && f5469k != null && f5470l != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f5470l.get(f5471m.get(objInvoke));
                    if (rect != null) {
                        return C0226e.m890c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: z */
        private static void m6432z() {
            try {
                f5468j = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f5469k = cls;
                f5470l = cls.getDeclaredField("mVisibleInsets");
                f5471m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f5470l.setAccessible(true);
                f5471m.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f5467i = true;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: d */
        void mo6433d(View view) {
            C0226e c0226eM6431x = m6431x(view);
            if (c0226eM6431x == null) {
                c0226eM6431x = C0226e.f885e;
            }
            mo6441r(c0226eM6431x);
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: e */
        void mo6434e(C1669x0 c1669x0) {
            c1669x0.m6413t(this.f5475f);
            c1669x0.m6412s(this.f5476g);
            c1669x0.m6414u(this.f5477h);
        }

        @Override // p156N.C1669x0.n
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f5476g, gVar.f5476g) && m6428A(this.f5477h, gVar.f5477h);
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: g */
        public C0226e mo6435g(int i10) {
            return m6429u(i10, false);
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: k */
        final C0226e mo6436k() {
            if (this.f5474e == null) {
                this.f5474e = C0226e.m889b(this.f5472c.getSystemWindowInsetLeft(), this.f5472c.getSystemWindowInsetTop(), this.f5472c.getSystemWindowInsetRight(), this.f5472c.getSystemWindowInsetBottom());
            }
            return this.f5474e;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: m */
        C1669x0 mo6437m(int i10, int i11, int i12, int i13) {
            a aVar = new a(C1669x0.m6393w(this.f5472c));
            aVar.m6419d(C1669x0.m6392n(mo6436k(), i10, i11, i12, i13));
            aVar.m6418c(C1669x0.m6392n(mo6448i(), i10, i11, i12, i13));
            return aVar.m6416a();
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: o */
        boolean mo6438o() {
            return this.f5472c.isRound();
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: p */
        boolean mo6439p(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !m6445y(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: q */
        public void mo6440q(C0226e[] c0226eArr) {
            this.f5473d = c0226eArr;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: r */
        void mo6441r(C0226e c0226e) {
            this.f5476g = c0226e;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: s */
        void mo6442s(C1669x0 c1669x0) {
            this.f5475f = c1669x0;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: t */
        void mo6443t(int i10) {
            this.f5477h = i10;
        }

        /* JADX INFO: renamed from: v */
        protected C0226e m6444v(int i10, boolean z10) {
            C0226e c0226eM6401g;
            int i11;
            if (i10 == 1) {
                if (z10) {
                    return C0226e.m889b(0, Math.max(m6430w().f887b, mo6436k().f887b), 0, 0);
                }
                return (this.f5477h & 4) != 0 ? C0226e.f885e : C0226e.m889b(0, mo6436k().f887b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    C0226e c0226eM6430w = m6430w();
                    C0226e c0226eMo6448i = mo6448i();
                    return C0226e.m889b(Math.max(c0226eM6430w.f886a, c0226eMo6448i.f886a), 0, Math.max(c0226eM6430w.f888c, c0226eMo6448i.f888c), Math.max(c0226eM6430w.f889d, c0226eMo6448i.f889d));
                }
                if ((this.f5477h & 2) != 0) {
                    return C0226e.f885e;
                }
                C0226e c0226eMo6436k = mo6436k();
                C1669x0 c1669x0 = this.f5475f;
                c0226eM6401g = c1669x0 != null ? c1669x0.m6401g() : null;
                int iMin = c0226eMo6436k.f889d;
                if (c0226eM6401g != null) {
                    iMin = Math.min(iMin, c0226eM6401g.f889d);
                }
                return C0226e.m889b(c0226eMo6436k.f886a, 0, c0226eMo6436k.f888c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return mo6453j();
                }
                if (i10 == 32) {
                    return mo6452h();
                }
                if (i10 == 64) {
                    return mo6454l();
                }
                if (i10 != 128) {
                    return C0226e.f885e;
                }
                C1669x0 c1669x1 = this.f5475f;
                C1654q c1654qM6399e = c1669x1 != null ? c1669x1.m6399e() : mo6451f();
                return c1654qM6399e != null ? C0226e.m889b(c1654qM6399e.m6361b(), c1654qM6399e.m6363d(), c1654qM6399e.m6362c(), c1654qM6399e.m6360a()) : C0226e.f885e;
            }
            C0226e[] c0226eArr = this.f5473d;
            c0226eM6401g = c0226eArr != null ? c0226eArr[o.m6458d(8)] : null;
            if (c0226eM6401g != null) {
                return c0226eM6401g;
            }
            C0226e c0226eMo6436k2 = mo6436k();
            C0226e c0226eM6430w2 = m6430w();
            int i12 = c0226eMo6436k2.f889d;
            if (i12 > c0226eM6430w2.f889d) {
                return C0226e.m889b(0, 0, 0, i12);
            }
            C0226e c0226e = this.f5476g;
            return (c0226e == null || c0226e.equals(C0226e.f885e) || (i11 = this.f5476g.f889d) <= c0226eM6430w2.f889d) ? C0226e.f885e : C0226e.m889b(0, 0, 0, i11);
        }

        /* JADX INFO: renamed from: y */
        protected boolean m6445y(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !m6444v(i10, false).equals(C0226e.f885e);
        }

        g(C1669x0 c1669x0, g gVar) {
            this(c1669x0, new WindowInsets(gVar.f5472c));
        }
    }

    /* JADX INFO: renamed from: N.x0$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class j extends i {

        /* JADX INFO: renamed from: o */
        private C0226e f5479o;

        /* JADX INFO: renamed from: p */
        private C0226e f5480p;

        /* JADX INFO: renamed from: q */
        private C0226e f5481q;

        j(C1669x0 c1669x0, WindowInsets windowInsets) {
            super(c1669x0, windowInsets);
            this.f5479o = null;
            this.f5480p = null;
            this.f5481q = null;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: h */
        C0226e mo6452h() {
            if (this.f5480p == null) {
                this.f5480p = C0226e.m891d(this.f5472c.getMandatorySystemGestureInsets());
            }
            return this.f5480p;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: j */
        C0226e mo6453j() {
            if (this.f5479o == null) {
                this.f5479o = C0226e.m891d(this.f5472c.getSystemGestureInsets());
            }
            return this.f5479o;
        }

        @Override // p156N.C1669x0.n
        /* JADX INFO: renamed from: l */
        C0226e mo6454l() {
            if (this.f5481q == null) {
                this.f5481q = C0226e.m891d(this.f5472c.getTappableElementInsets());
            }
            return this.f5481q;
        }

        @Override // p156N.C1669x0.g, p156N.C1669x0.n
        /* JADX INFO: renamed from: m */
        C1669x0 mo6437m(int i10, int i11, int i12, int i13) {
            return C1669x0.m6393w(this.f5472c.inset(i10, i11, i12, i13));
        }

        j(C1669x0 c1669x0, j jVar) {
            super(c1669x0, jVar);
            this.f5479o = null;
            this.f5480p = null;
            this.f5481q = null;
        }
    }

    /* JADX INFO: renamed from: N.x0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final f f5463a;

        public a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f5463a = new e();
                return;
            }
            if (i10 >= 31) {
                this.f5463a = new d();
            } else if (i10 >= 30) {
                this.f5463a = new c();
            } else {
                this.f5463a = new b();
            }
        }

        /* JADX INFO: renamed from: a */
        public C1669x0 m6416a() {
            return this.f5463a.mo6420b();
        }

        /* JADX INFO: renamed from: b */
        public a m6417b(int i10, C0226e c0226e) {
            this.f5463a.mo6426c(i10, c0226e);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m6418c(C0226e c0226e) {
            this.f5463a.mo6422e(c0226e);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m6419d(C0226e c0226e) {
            this.f5463a.mo6424g(c0226e);
            return this;
        }

        public a(C1669x0 c1669x0) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f5463a = new e(c1669x0);
                return;
            }
            if (i10 >= 31) {
                this.f5463a = new d(c1669x0);
            } else if (i10 >= 30) {
                this.f5463a = new c(c1669x0);
            } else {
                this.f5463a = new b(c1669x0);
            }
        }
    }

    public C1669x0(C1669x0 c1669x0) {
        if (c1669x0 != null) {
            n nVar = c1669x0.f5462a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (nVar instanceof m)) {
                this.f5462a = new m(this, (m) nVar);
            } else if (i10 >= 31 && (nVar instanceof l)) {
                this.f5462a = new l(this, (l) nVar);
            } else if (i10 >= 30 && (nVar instanceof k)) {
                this.f5462a = new k(this, (k) nVar);
            } else if (nVar instanceof j) {
                this.f5462a = new j(this, (j) nVar);
            } else if (nVar instanceof i) {
                this.f5462a = new i(this, (i) nVar);
            } else if (nVar instanceof h) {
                this.f5462a = new h(this, (h) nVar);
            } else if (nVar instanceof g) {
                this.f5462a = new g(this, (g) nVar);
            } else {
                this.f5462a = new n(this);
            }
            nVar.mo6434e(this);
            return;
        }
        this.f5462a = new n(this);
    }

    /* JADX INFO: renamed from: N.x0$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class n {

        /* JADX INFO: renamed from: b */
        static final C1669x0 f5484b = new a().m6416a().m6395a().m6396b().m6397c();

        /* JADX INFO: renamed from: a */
        final C1669x0 f5485a;

        n(C1669x0 c1669x0) {
            this.f5485a = c1669x0;
        }

        /* JADX INFO: renamed from: a */
        C1669x0 mo6450a() {
            return this.f5485a;
        }

        /* JADX INFO: renamed from: b */
        C1669x0 mo6446b() {
            return this.f5485a;
        }

        /* JADX INFO: renamed from: c */
        C1669x0 mo6447c() {
            return this.f5485a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return mo6438o() == nVar.mo6438o() && mo6449n() == nVar.mo6449n() && AbstractC1451b.m5365a(mo6436k(), nVar.mo6436k()) && AbstractC1451b.m5365a(mo6448i(), nVar.mo6448i()) && AbstractC1451b.m5365a(mo6451f(), nVar.mo6451f());
        }

        /* JADX INFO: renamed from: f */
        C1654q mo6451f() {
            return null;
        }

        /* JADX INFO: renamed from: g */
        C0226e mo6435g(int i10) {
            return C0226e.f885e;
        }

        /* JADX INFO: renamed from: h */
        C0226e mo6452h() {
            return mo6436k();
        }

        public int hashCode() {
            return AbstractC1451b.m5366b(Boolean.valueOf(mo6438o()), Boolean.valueOf(mo6449n()), mo6436k(), mo6448i(), mo6451f());
        }

        /* JADX INFO: renamed from: i */
        C0226e mo6448i() {
            return C0226e.f885e;
        }

        /* JADX INFO: renamed from: j */
        C0226e mo6453j() {
            return mo6436k();
        }

        /* JADX INFO: renamed from: k */
        C0226e mo6436k() {
            return C0226e.f885e;
        }

        /* JADX INFO: renamed from: l */
        C0226e mo6454l() {
            return mo6436k();
        }

        /* JADX INFO: renamed from: m */
        C1669x0 mo6437m(int i10, int i11, int i12, int i13) {
            return f5484b;
        }

        /* JADX INFO: renamed from: n */
        boolean mo6449n() {
            return false;
        }

        /* JADX INFO: renamed from: o */
        boolean mo6438o() {
            return false;
        }

        /* JADX INFO: renamed from: p */
        boolean mo6439p(int i10) {
            return true;
        }

        /* JADX INFO: renamed from: d */
        void mo6433d(View view) {
        }

        /* JADX INFO: renamed from: e */
        void mo6434e(C1669x0 c1669x0) {
        }

        /* JADX INFO: renamed from: q */
        public void mo6440q(C0226e[] c0226eArr) {
        }

        /* JADX INFO: renamed from: r */
        void mo6441r(C0226e c0226e) {
        }

        /* JADX INFO: renamed from: s */
        void mo6442s(C1669x0 c1669x0) {
        }

        /* JADX INFO: renamed from: t */
        void mo6443t(int i10) {
        }
    }
}
