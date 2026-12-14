package p299Ya;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ya.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3075e implements InterfaceC3093w {

    /* JADX INFO: renamed from: c */
    private static final Map f10991c;

    /* JADX INFO: renamed from: a */
    private final int f10992a;

    /* JADX INFO: renamed from: b */
    private final String f10993b;

    static {
        HashMap map = new HashMap();
        map.put(m11932b("SHA-256", 32, 16, 67, 10), new C3075e(1, "XMSS_SHA2_10_256"));
        map.put(m11932b("SHA-256", 32, 16, 67, 16), new C3075e(2, "XMSS_SHA2_16_256"));
        map.put(m11932b("SHA-256", 32, 16, 67, 20), new C3075e(3, "XMSS_SHA2_20_256"));
        map.put(m11932b("SHA-512", 64, 16, 131, 10), new C3075e(4, "XMSS_SHA2_10_512"));
        map.put(m11932b("SHA-512", 64, 16, 131, 16), new C3075e(5, "XMSS_SHA2_16_512"));
        map.put(m11932b("SHA-512", 64, 16, 131, 20), new C3075e(6, "XMSS_SHA2_20_512"));
        map.put(m11932b("SHAKE128", 32, 16, 67, 10), new C3075e(7, "XMSS_SHAKE_10_256"));
        map.put(m11932b("SHAKE128", 32, 16, 67, 16), new C3075e(8, "XMSS_SHAKE_16_256"));
        map.put(m11932b("SHAKE128", 32, 16, 67, 20), new C3075e(9, "XMSS_SHAKE_20_256"));
        map.put(m11932b("SHAKE256", 64, 16, 131, 10), new C3075e(10, "XMSS_SHAKE_10_512"));
        map.put(m11932b("SHAKE256", 64, 16, 131, 16), new C3075e(11, "XMSS_SHAKE_16_512"));
        map.put(m11932b("SHAKE256", 64, 16, 131, 20), new C3075e(12, "XMSS_SHAKE_20_512"));
        f10991c = Collections.unmodifiableMap(map);
    }

    private C3075e(int i10, String str) {
        this.f10992a = i10;
        this.f10993b = str;
    }

    /* JADX INFO: renamed from: b */
    private static String m11932b(String str, int i10, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13;
    }

    /* JADX INFO: renamed from: c */
    public static C3075e m11933c(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return (C3075e) f10991c.get(m11932b(str, i10, i11, i12, i13));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // p299Ya.InterfaceC3093w
    /* JADX INFO: renamed from: a */
    public int mo11931a() {
        return this.f10992a;
    }

    public String toString() {
        return this.f10993b;
    }
}
