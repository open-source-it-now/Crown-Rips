package p625ya;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: ya.a */
/* JADX INFO: loaded from: classes3.dex */
public class C9466a implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: b */
    public static final C9466a f35435b;

    /* JADX INFO: renamed from: c */
    public static final C9466a f35436c;

    /* JADX INFO: renamed from: d */
    public static final C9466a f35437d;

    /* JADX INFO: renamed from: e */
    private static Map f35438e;

    /* JADX INFO: renamed from: a */
    private final String f35439a;

    static {
        C9466a c9466a = new C9466a("ML-KEM-512");
        f35435b = c9466a;
        C9466a c9466a2 = new C9466a("ML-KEM-768");
        f35436c = c9466a2;
        C9466a c9466a3 = new C9466a("ML-KEM-1024");
        f35437d = c9466a3;
        HashMap map = new HashMap();
        f35438e = map;
        map.put("ml-kem-512", c9466a);
        f35438e.put("ml-kem-768", c9466a2);
        f35438e.put("ml-kem-1024", c9466a3);
        f35438e.put("kyber512", c9466a);
        f35438e.put("kyber768", c9466a2);
        f35438e.put("kyber1024", c9466a3);
    }

    private C9466a(String str) {
        this.f35439a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C9466a m40236a(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        C9466a c9466a = (C9466a) f35438e.get(AbstractC9178i.m39414f(str));
        if (c9466a != null) {
            return c9466a;
        }
        throw new IllegalArgumentException("unknown parameter name: " + str);
    }

    /* JADX INFO: renamed from: b */
    public String m40237b() {
        return this.f35439a;
    }
}
