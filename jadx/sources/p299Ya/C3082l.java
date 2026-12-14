package p299Ya;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: Ya.l */
/* JADX INFO: loaded from: classes.dex */
final class C3082l implements InterfaceC3093w {

    /* JADX INFO: renamed from: c */
    private static final Map f11019c;

    /* JADX INFO: renamed from: a */
    private final int f11020a;

    /* JADX INFO: renamed from: b */
    private final String f11021b;

    static {
        HashMap map = new HashMap();
        map.put(m11981b("SHA-256", 32, 16, 67), new C3082l(16777217, "WOTSP_SHA2-256_W16"));
        map.put(m11981b("SHA-512", 64, 16, 131), new C3082l(33554434, "WOTSP_SHA2-512_W16"));
        map.put(m11981b("SHAKE128", 32, 16, 67), new C3082l(50331651, "WOTSP_SHAKE128_W16"));
        map.put(m11981b("SHAKE256", 64, 16, 131), new C3082l(67108868, "WOTSP_SHAKE256_W16"));
        f11019c = Collections.unmodifiableMap(map);
    }

    private C3082l(int i10, String str) {
        this.f11020a = i10;
        this.f11021b = str;
    }

    /* JADX INFO: renamed from: b */
    private static String m11981b(String str, int i10, int i11, int i12) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + "-" + i10 + "-" + i11 + "-" + i12;
    }

    /* JADX INFO: renamed from: c */
    protected static C3082l m11982c(String str, int i10, int i11, int i12) {
        if (str != null) {
            return (C3082l) f11019c.get(m11981b(str, i10, i11, i12));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // p299Ya.InterfaceC3093w
    /* JADX INFO: renamed from: a */
    public int mo11931a() {
        return this.f11020a;
    }

    public String toString() {
        return this.f11021b;
    }
}
