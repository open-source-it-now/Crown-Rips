package androidx.work;

import android.util.Log;

/* JADX INFO: renamed from: androidx.work.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3953m {

    /* JADX INFO: renamed from: a */
    private static AbstractC3953m f16234a = null;

    /* JADX INFO: renamed from: b */
    private static final int f16235b = 20;

    /* JADX INFO: renamed from: androidx.work.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends AbstractC3953m {

        /* JADX INFO: renamed from: c */
        private int f16236c;

        public a(int i10) {
            super(i10);
            this.f16236c = i10;
        }

        @Override // androidx.work.AbstractC3953m
        /* JADX INFO: renamed from: a */
        public void mo17987a(String str, String str2, Throwable... thArr) {
            if (this.f16236c <= 3) {
                if (thArr == null || thArr.length < 1) {
                    Log.d(str, str2);
                } else {
                    Log.d(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.AbstractC3953m
        /* JADX INFO: renamed from: b */
        public void mo17988b(String str, String str2, Throwable... thArr) {
            if (this.f16236c <= 6) {
                if (thArr == null || thArr.length < 1) {
                    Log.e(str, str2);
                } else {
                    Log.e(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.AbstractC3953m
        /* JADX INFO: renamed from: d */
        public void mo17989d(String str, String str2, Throwable... thArr) {
            if (this.f16236c <= 4) {
                if (thArr == null || thArr.length < 1) {
                    Log.i(str, str2);
                } else {
                    Log.i(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.AbstractC3953m
        /* JADX INFO: renamed from: g */
        public void mo17990g(String str, String str2, Throwable... thArr) {
            if (this.f16236c <= 2) {
                if (thArr == null || thArr.length < 1) {
                    Log.v(str, str2);
                } else {
                    Log.v(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.AbstractC3953m
        /* JADX INFO: renamed from: h */
        public void mo17991h(String str, String str2, Throwable... thArr) {
            if (this.f16236c <= 5) {
                if (thArr == null || thArr.length < 1) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, thArr[0]);
                }
            }
        }
    }

    public AbstractC3953m(int i10) {
    }

    /* JADX INFO: renamed from: c */
    public static synchronized AbstractC3953m m17984c() {
        try {
            if (f16234a == null) {
                f16234a = new a(3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16234a;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m17985e(AbstractC3953m abstractC3953m) {
        f16234a = abstractC3953m;
    }

    /* JADX INFO: renamed from: f */
    public static String m17986f(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f16235b;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo17987a(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: b */
    public abstract void mo17988b(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: d */
    public abstract void mo17989d(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: g */
    public abstract void mo17990g(String str, String str2, Throwable... thArr);

    /* JADX INFO: renamed from: h */
    public abstract void mo17991h(String str, String str2, Throwable... thArr);
}
