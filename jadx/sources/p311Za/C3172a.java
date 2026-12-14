package p311Za;

import android.support.v4.media.session.AbstractC3267b;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Za.a */
/* JADX INFO: loaded from: classes.dex */
public class C3172a extends Provider {

    /* JADX INFO: renamed from: a */
    private static String f11300a = "BouncyCastle Post-Quantum Security Provider v1.81";

    /* JADX INFO: renamed from: b */
    public static String f11301b = "BCPQC";

    /* JADX INFO: renamed from: c */
    private static final Map f11302c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static final String[] f11303d = {"SPHINCS", "LMS", "NH", "XMSS", "SPHINCSPlus", "CMCE", "Frodo", "SABER", "Picnic", "NTRU", "Falcon", "Kyber", "Dilithium", "NTRUPrime", "BIKE", "HQC", "Rainbow", "Mayo", "Snova"};

    /* JADX INFO: renamed from: Za.a$a */
    class a implements PrivilegedAction {
        a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            C3172a.this.m12344e();
            return null;
        }
    }

    /* JADX INFO: renamed from: Za.a$b */
    static class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f11305a;

        b(String str) {
            this.f11305a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f11305a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public C3172a() {
        super(f11301b, 1.81d, f11300a);
        AccessController.doPrivileged(new a());
    }

    /* JADX INFO: renamed from: c */
    private void m12342c(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class clsM12343d = m12343d(C3172a.class, str + strArr[i10] + "$Mappings");
            if (clsM12343d != null) {
                try {
                    AbstractC3267b.m12643a(clsM12343d.newInstance());
                    throw null;
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    static Class m12343d(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new b(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m12344e() {
        m12342c("org.bouncycastle.pqc.jcajce.provider.", f11303d);
    }
}
