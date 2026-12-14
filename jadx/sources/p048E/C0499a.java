package p048E;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p096I.C0899d;

/* JADX INFO: renamed from: E.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0499a {

    /* JADX INFO: renamed from: a */
    private final Context f1628a;

    /* JADX INFO: renamed from: E.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends FingerprintManager.AuthenticationCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ c f1629a;

        a(c cVar) {
            this.f1629a = cVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i10, CharSequence charSequence) {
            this.f1629a.mo2021a(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f1629a.mo2022b();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i10, CharSequence charSequence) {
            this.f1629a.mo2023c(i10, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f1629a.mo2024d(new d(C0499a.m2007g(b.m2015b(authenticationResult))));
        }
    }

    /* JADX INFO: renamed from: E.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static void m2014a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        /* JADX INFO: renamed from: b */
        static FingerprintManager.CryptoObject m2015b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        /* JADX INFO: renamed from: c */
        public static FingerprintManager m2016c(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        static boolean m2017d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        /* JADX INFO: renamed from: e */
        static boolean m2018e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        /* JADX INFO: renamed from: f */
        public static e m2019f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public static FingerprintManager.CryptoObject m2020g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.m2026a() != null) {
                return new FingerprintManager.CryptoObject(eVar.m2026a());
            }
            if (eVar.m2028c() != null) {
                return new FingerprintManager.CryptoObject(eVar.m2028c());
            }
            if (eVar.m2027b() != null) {
                return new FingerprintManager.CryptoObject(eVar.m2027b());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: E.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract void mo2021a(int i10, CharSequence charSequence);

        /* JADX INFO: renamed from: b */
        public abstract void mo2022b();

        /* JADX INFO: renamed from: c */
        public abstract void mo2023c(int i10, CharSequence charSequence);

        /* JADX INFO: renamed from: d */
        public abstract void mo2024d(d dVar);
    }

    /* JADX INFO: renamed from: E.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final e f1630a;

        public d(e eVar) {
            this.f1630a = eVar;
        }

        /* JADX INFO: renamed from: a */
        public e m2025a() {
            return this.f1630a;
        }
    }

    private C0499a(Context context) {
        this.f1628a = context;
    }

    /* JADX INFO: renamed from: c */
    public static C0499a m2005c(Context context) {
        return new C0499a(context);
    }

    /* JADX INFO: renamed from: d */
    private static FingerprintManager m2006d(Context context) {
        return b.m2016c(context);
    }

    /* JADX INFO: renamed from: g */
    static e m2007g(FingerprintManager.CryptoObject cryptoObject) {
        return b.m2019f(cryptoObject);
    }

    /* JADX INFO: renamed from: h */
    private static FingerprintManager.AuthenticationCallback m2008h(c cVar) {
        return new a(cVar);
    }

    /* JADX INFO: renamed from: i */
    private static FingerprintManager.CryptoObject m2009i(e eVar) {
        return b.m2020g(eVar);
    }

    /* JADX INFO: renamed from: a */
    public void m2010a(e eVar, int i10, C0899d c0899d, c cVar, Handler handler) {
        m2011b(eVar, i10, c0899d != null ? (CancellationSignal) c0899d.m3442b() : null, cVar, handler);
    }

    /* JADX INFO: renamed from: b */
    public void m2011b(e eVar, int i10, CancellationSignal cancellationSignal, c cVar, Handler handler) {
        FingerprintManager fingerprintManagerM2006d = m2006d(this.f1628a);
        if (fingerprintManagerM2006d != null) {
            b.m2014a(fingerprintManagerM2006d, m2009i(eVar), cancellationSignal, i10, m2008h(cVar), handler);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m2012e() {
        FingerprintManager fingerprintManagerM2006d = m2006d(this.f1628a);
        return fingerprintManagerM2006d != null && b.m2017d(fingerprintManagerM2006d);
    }

    /* JADX INFO: renamed from: f */
    public boolean m2013f() {
        FingerprintManager fingerprintManagerM2006d = m2006d(this.f1628a);
        return fingerprintManagerM2006d != null && b.m2018e(fingerprintManagerM2006d);
    }

    /* JADX INFO: renamed from: E.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class e {

        /* JADX INFO: renamed from: a */
        private final Signature f1631a;

        /* JADX INFO: renamed from: b */
        private final Cipher f1632b;

        /* JADX INFO: renamed from: c */
        private final Mac f1633c;

        public e(Signature signature) {
            this.f1631a = signature;
            this.f1632b = null;
            this.f1633c = null;
        }

        /* JADX INFO: renamed from: a */
        public Cipher m2026a() {
            return this.f1632b;
        }

        /* JADX INFO: renamed from: b */
        public Mac m2027b() {
            return this.f1633c;
        }

        /* JADX INFO: renamed from: c */
        public Signature m2028c() {
            return this.f1631a;
        }

        public e(Cipher cipher) {
            this.f1632b = cipher;
            this.f1631a = null;
            this.f1633c = null;
        }

        public e(Mac mac) {
            this.f1633c = mac;
            this.f1632b = null;
            this.f1631a = null;
        }
    }
}
