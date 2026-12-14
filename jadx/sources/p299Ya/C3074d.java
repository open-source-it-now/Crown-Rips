package p299Ya;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ya.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3074d implements InterfaceC3093w {

    /* JADX INFO: renamed from: c */
    private static final Map f10988c;

    /* JADX INFO: renamed from: a */
    private final int f10989a;

    /* JADX INFO: renamed from: b */
    private final String f10990b;

    static {
        HashMap map = new HashMap();
        map.put(m11929b("SHA-256", 32, 16, 67, 20, 2), new C3074d(1, "XMSSMT_SHA2_20/2_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 20, 4), new C3074d(2, "XMSSMT_SHA2_20/4_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 40, 2), new C3074d(3, "XMSSMT_SHA2_40/2_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 40, 4), new C3074d(4, "XMSSMT_SHA2_40/4_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 40, 8), new C3074d(5, "XMSSMT_SHA2_40/8_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 60, 3), new C3074d(6, "XMSSMT_SHA2_60/3_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 60, 6), new C3074d(7, "XMSSMT_SHA2_60/6_256"));
        map.put(m11929b("SHA-256", 32, 16, 67, 60, 12), new C3074d(8, "XMSSMT_SHA2_60/12_256"));
        map.put(m11929b("SHA-512", 64, 16, 131, 20, 2), new C3074d(9, "XMSSMT_SHA2_20/2_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 20, 4), new C3074d(10, "XMSSMT_SHA2_20/4_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 40, 2), new C3074d(11, "XMSSMT_SHA2_40/2_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 40, 4), new C3074d(12, "XMSSMT_SHA2_40/4_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 40, 8), new C3074d(13, "XMSSMT_SHA2_40/8_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 60, 3), new C3074d(14, "XMSSMT_SHA2_60/3_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 60, 6), new C3074d(15, "XMSSMT_SHA2_60/6_512"));
        map.put(m11929b("SHA-512", 64, 16, 131, 60, 12), new C3074d(16, "XMSSMT_SHA2_60/12_512"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 20, 2), new C3074d(17, "XMSSMT_SHAKE_20/2_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 20, 4), new C3074d(18, "XMSSMT_SHAKE_20/4_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 40, 2), new C3074d(19, "XMSSMT_SHAKE_40/2_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 40, 4), new C3074d(20, "XMSSMT_SHAKE_40/4_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 40, 8), new C3074d(21, "XMSSMT_SHAKE_40/8_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 60, 3), new C3074d(22, "XMSSMT_SHAKE_60/3_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 60, 6), new C3074d(23, "XMSSMT_SHAKE_60/6_256"));
        map.put(m11929b("SHAKE128", 32, 16, 67, 60, 12), new C3074d(24, "XMSSMT_SHAKE_60/12_256"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 20, 2), new C3074d(25, "XMSSMT_SHAKE_20/2_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 20, 4), new C3074d(26, "XMSSMT_SHAKE_20/4_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 40, 2), new C3074d(27, "XMSSMT_SHAKE_40/2_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 40, 4), new C3074d(28, "XMSSMT_SHAKE_40/4_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 40, 8), new C3074d(29, "XMSSMT_SHAKE_40/8_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 60, 3), new C3074d(30, "XMSSMT_SHAKE_60/3_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 60, 6), new C3074d(31, "XMSSMT_SHAKE_60/6_512"));
        map.put(m11929b("SHAKE256", 64, 16, 131, 60, 12), new C3074d(32, "XMSSMT_SHAKE_60/12_512"));
        f10988c = Collections.unmodifiableMap(map);
    }

    private C3074d(int i10, String str) {
        this.f10989a = i10;
        this.f10990b = str;
    }

    /* JADX INFO: renamed from: b */
    private static String m11929b(String str, int i10, int i11, int i12, int i13, int i14) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13 + "-" + i14;
    }

    /* JADX INFO: renamed from: c */
    public static C3074d m11930c(String str, int i10, int i11, int i12, int i13, int i14) {
        if (str != null) {
            return (C3074d) f10988c.get(m11929b(str, i10, i11, i12, i13, i14));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // p299Ya.InterfaceC3093w
    /* JADX INFO: renamed from: a */
    public int mo11931a() {
        return this.f10989a;
    }

    public String toString() {
        return this.f10990b;
    }
}
