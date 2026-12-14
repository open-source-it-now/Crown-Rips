package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p048E.C0499a;

/* JADX INFO: renamed from: androidx.biometric.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3461e {

    /* JADX INFO: renamed from: a */
    private final d f12867a;

    /* JADX INFO: renamed from: b */
    private final BiometricManager f12868b;

    /* JADX INFO: renamed from: c */
    private final C0499a f12869c;

    /* JADX INFO: renamed from: androidx.biometric.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static int m13939a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        /* JADX INFO: renamed from: b */
        static BiometricManager m13940b(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        /* JADX INFO: renamed from: c */
        static Method m13941c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", android.hardware.biometrics.BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        static int m13942a(BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements d {

        /* JADX INFO: renamed from: a */
        private final Context f12870a;

        c(Context context) {
            this.f12870a = context.getApplicationContext();
        }

        @Override // androidx.biometric.C3461e.d
        /* JADX INFO: renamed from: a */
        public BiometricManager mo13943a() {
            return a.m13940b(this.f12870a);
        }

        @Override // androidx.biometric.C3461e.d
        /* JADX INFO: renamed from: b */
        public boolean mo13944b() {
            return AbstractC3468l.m14045a(this.f12870a) != null;
        }

        @Override // androidx.biometric.C3461e.d
        /* JADX INFO: renamed from: c */
        public boolean mo13945c() {
            return AbstractC3468l.m14046b(this.f12870a);
        }

        @Override // androidx.biometric.C3461e.d
        /* JADX INFO: renamed from: d */
        public boolean mo13946d() {
            return AbstractC3465i.m14025a(this.f12870a, Build.MODEL);
        }

        @Override // androidx.biometric.C3461e.d
        /* JADX INFO: renamed from: e */
        public C0499a mo13947e() {
            return C0499a.m2005c(this.f12870a);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface d {
        /* JADX INFO: renamed from: a */
        BiometricManager mo13943a();

        /* JADX INFO: renamed from: b */
        boolean mo13944b();

        /* JADX INFO: renamed from: c */
        boolean mo13945c();

        /* JADX INFO: renamed from: d */
        boolean mo13946d();

        /* JADX INFO: renamed from: e */
        C0499a mo13947e();
    }

    C3461e(d dVar) {
        this.f12867a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        this.f12868b = dVar.mo13943a();
        this.f12869c = i10 <= 29 ? dVar.mo13947e() : null;
    }

    /* JADX INFO: renamed from: b */
    private int m13932b(int i10) {
        if (!AbstractC3458b.m13877e(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.f12867a.mo13944b()) {
            return 12;
        }
        if (AbstractC3458b.m13875c(i10)) {
            return this.f12867a.mo13945c() ? 0 : 11;
        }
        if (Build.VERSION.SDK_INT == 29) {
            return AbstractC3458b.m13878f(i10) ? m13936f() : m13935e();
        }
        return m13933c();
    }

    /* JADX INFO: renamed from: c */
    private int m13933c() {
        C0499a c0499a = this.f12869c;
        if (c0499a == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if (c0499a.m2013f()) {
            return !this.f12869c.m2012e() ? 11 : 0;
        }
        return 12;
    }

    /* JADX INFO: renamed from: d */
    private int m13934d() {
        if (this.f12867a.mo13945c()) {
            return m13933c() == 0 ? 0 : -1;
        }
        return m13933c();
    }

    /* JADX INFO: renamed from: e */
    private int m13935e() {
        android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObjectM14010d;
        Method methodM13941c = a.m13941c();
        if (methodM13941c != null && (cryptoObjectM14010d = AbstractC3464h.m14010d(AbstractC3464h.m14007a())) != null) {
            try {
                Object objInvoke = methodM13941c.invoke(this.f12868b, cryptoObjectM14010d);
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e10);
            }
        }
        int iM13936f = m13936f();
        return (this.f12867a.mo13946d() || iM13936f != 0) ? iM13936f : m13934d();
    }

    /* JADX INFO: renamed from: f */
    private int m13936f() {
        BiometricManager biometricManager = this.f12868b;
        if (biometricManager != null) {
            return a.m13939a(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    /* JADX INFO: renamed from: g */
    public static C3461e m13937g(Context context) {
        return new C3461e(new c(context));
    }

    /* JADX INFO: renamed from: a */
    public int m13938a(int i10) {
        if (Build.VERSION.SDK_INT < 30) {
            return m13932b(i10);
        }
        BiometricManager biometricManager = this.f12868b;
        if (biometricManager != null) {
            return b.m13942a(biometricManager, i10);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
