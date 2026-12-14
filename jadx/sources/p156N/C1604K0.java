package p156N;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.collection.C3503q;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: N.K0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1604K0 {

    /* JADX INFO: renamed from: a */
    private final g f5338a;

    /* JADX INFO: renamed from: N.K0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends g {

        /* JADX INFO: renamed from: a */
        protected final Window f5339a;

        /* JADX INFO: renamed from: b */
        private final C1605L f5340b;

        a(Window window, C1605L c1605l) {
            this.f5339a = window;
            this.f5340b = c1605l;
        }

        /* JADX INFO: renamed from: h */
        private void m6017h(int i10) {
            if (i10 == 1) {
                m6022i(4);
            } else if (i10 == 2) {
                m6022i(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f5340b.m6032a();
            }
        }

        /* JADX INFO: renamed from: k */
        private void m6018k(int i10) {
            if (i10 == 1) {
                m6024l(4);
                m6025m(UserVerificationMethods.USER_VERIFY_ALL);
            } else if (i10 == 2) {
                m6024l(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f5340b.m6033b();
            }
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: a */
        void mo6019a(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m6017h(i11);
                }
            }
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: f */
        void mo6020f(int i10) {
            this.f5339a.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                m6024l(6144);
                return;
            }
            if (i10 == 1) {
                m6024l(4096);
                m6022i(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                m6024l(2048);
                m6022i(4096);
            }
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: g */
        void mo6021g(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m6018k(i11);
                }
            }
        }

        /* JADX INFO: renamed from: i */
        protected void m6022i(int i10) {
            View decorView = this.f5339a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: j */
        protected void m6023j(int i10) {
            this.f5339a.addFlags(i10);
        }

        /* JADX INFO: renamed from: l */
        protected void m6024l(int i10) {
            View decorView = this.f5339a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: m */
        protected void m6025m(int i10) {
            this.f5339a.clearFlags(i10);
        }
    }

    /* JADX INFO: renamed from: N.K0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends a {
        b(Window window, C1605L c1605l) {
            super(window, c1605l);
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: c */
        public boolean mo6026c() {
            return (this.f5339a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: e */
        public void mo6027e(boolean z10) {
            if (!z10) {
                m6024l(8192);
                return;
            }
            m6025m(67108864);
            m6023j(Integer.MIN_VALUE);
            m6022i(8192);
        }
    }

    /* JADX INFO: renamed from: N.K0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends b {
        c(Window window, C1605L c1605l) {
            super(window, c1605l);
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: b */
        public boolean mo6028b() {
            return (this.f5339a.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: d */
        public void mo6029d(boolean z10) {
            if (!z10) {
                m6024l(16);
                return;
            }
            m6025m(134217728);
            m6023j(Integer.MIN_VALUE);
            m6022i(16);
        }
    }

    /* JADX INFO: renamed from: N.K0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e extends d {
        e(Window window, C1604K0 c1604k0, C1605L c1605l) {
            super(window, c1604k0, c1605l);
        }

        @Override // p156N.C1604K0.d, p156N.C1604K0.g
        /* JADX INFO: renamed from: f */
        void mo6020f(int i10) {
            this.f5342b.setSystemBarsBehavior(i10);
        }

        e(WindowInsetsController windowInsetsController, C1604K0 c1604k0, C1605L c1605l) {
            super(windowInsetsController, c1604k0, c1605l);
        }
    }

    /* JADX INFO: renamed from: N.K0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class f extends e {
        f(Window window, C1604K0 c1604k0, C1605L c1605l) {
            super(window, c1604k0, c1605l);
        }

        @Override // p156N.C1604K0.d, p156N.C1604K0.g
        /* JADX INFO: renamed from: b */
        public boolean mo6028b() {
            return (this.f5342b.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // p156N.C1604K0.d, p156N.C1604K0.g
        /* JADX INFO: renamed from: c */
        public boolean mo6026c() {
            return (this.f5342b.getSystemBarsAppearance() & 8) != 0;
        }

        f(WindowInsetsController windowInsetsController, C1604K0 c1604k0, C1605L c1605l) {
            super(windowInsetsController, c1604k0, c1605l);
        }
    }

    /* JADX INFO: renamed from: N.K0$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g {
        g() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo6019a(int i10);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo6028b();

        /* JADX INFO: renamed from: c */
        public abstract boolean mo6026c();

        /* JADX INFO: renamed from: d */
        public abstract void mo6029d(boolean z10);

        /* JADX INFO: renamed from: e */
        public abstract void mo6027e(boolean z10);

        /* JADX INFO: renamed from: f */
        abstract void mo6020f(int i10);

        /* JADX INFO: renamed from: g */
        abstract void mo6021g(int i10);
    }

    private C1604K0(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f5338a = new f(windowInsetsController, this, new C1605L(windowInsetsController));
        } else {
            this.f5338a = new d(windowInsetsController, this, new C1605L(windowInsetsController));
        }
    }

    /* JADX INFO: renamed from: h */
    public static C1604K0 m6009h(WindowInsetsController windowInsetsController) {
        return new C1604K0(windowInsetsController);
    }

    /* JADX INFO: renamed from: a */
    public void m6010a(int i10) {
        this.f5338a.mo6019a(i10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m6011b() {
        return this.f5338a.mo6028b();
    }

    /* JADX INFO: renamed from: c */
    public boolean m6012c() {
        return this.f5338a.mo6026c();
    }

    /* JADX INFO: renamed from: d */
    public void m6013d(boolean z10) {
        this.f5338a.mo6029d(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m6014e(boolean z10) {
        this.f5338a.mo6027e(z10);
    }

    /* JADX INFO: renamed from: f */
    public void m6015f(int i10) {
        this.f5338a.mo6020f(i10);
    }

    /* JADX INFO: renamed from: g */
    public void m6016g(int i10) {
        this.f5338a.mo6021g(i10);
    }

    /* JADX INFO: renamed from: N.K0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends g {

        /* JADX INFO: renamed from: a */
        final C1604K0 f5341a;

        /* JADX INFO: renamed from: b */
        final WindowInsetsController f5342b;

        /* JADX INFO: renamed from: c */
        final C1605L f5343c;

        /* JADX INFO: renamed from: d */
        private final C3503q f5344d;

        /* JADX INFO: renamed from: e */
        protected Window f5345e;

        d(Window window, C1604K0 c1604k0, C1605L c1605l) {
            this(window.getInsetsController(), c1604k0, c1605l);
            this.f5345e = window;
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: a */
        void mo6019a(int i10) {
            if ((i10 & 8) != 0) {
                this.f5343c.m6032a();
            }
            this.f5342b.hide(i10 & (-9));
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: b */
        public boolean mo6028b() {
            this.f5342b.setSystemBarsAppearance(0, 0);
            return (this.f5342b.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: c */
        public boolean mo6026c() {
            this.f5342b.setSystemBarsAppearance(0, 0);
            return (this.f5342b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: d */
        public void mo6029d(boolean z10) {
            if (z10) {
                if (this.f5345e != null) {
                    m6030h(16);
                }
                this.f5342b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f5345e != null) {
                    m6031i(16);
                }
                this.f5342b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: e */
        public void mo6027e(boolean z10) {
            if (z10) {
                if (this.f5345e != null) {
                    m6030h(8192);
                }
                this.f5342b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f5345e != null) {
                    m6031i(8192);
                }
                this.f5342b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: f */
        void mo6020f(int i10) {
            Window window = this.f5345e;
            if (window == null) {
                this.f5342b.setSystemBarsBehavior(i10);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                m6031i(6144);
                return;
            }
            if (i10 == 1) {
                m6031i(4096);
                m6030h(2048);
            } else {
                if (i10 != 2) {
                    return;
                }
                m6031i(2048);
                m6030h(4096);
            }
        }

        @Override // p156N.C1604K0.g
        /* JADX INFO: renamed from: g */
        void mo6021g(int i10) {
            if ((i10 & 8) != 0) {
                this.f5343c.m6033b();
            }
            this.f5342b.show(i10 & (-9));
        }

        /* JADX INFO: renamed from: h */
        protected void m6030h(int i10) {
            View decorView = this.f5345e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: i */
        protected void m6031i(int i10) {
            View decorView = this.f5345e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, C1604K0 c1604k0, C1605L c1605l) {
            this.f5344d = new C3503q();
            this.f5342b = windowInsetsController;
            this.f5341a = c1604k0;
            this.f5343c = c1605l;
        }
    }

    public C1604K0(Window window, View view) {
        C1605L c1605l = new C1605L(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f5338a = new f(window, this, c1605l);
        } else if (i10 >= 30) {
            this.f5338a = new d(window, this, c1605l);
        } else {
            this.f5338a = new c(window, c1605l);
        }
    }
}
