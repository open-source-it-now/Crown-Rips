package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3582D extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    private static final C3582D f14086b;

    /* JADX INFO: renamed from: a */
    private boolean f14087a;

    static {
        C3582D c3582d = new C3582D();
        f14086b = c3582d;
        c3582d.m14821l();
    }

    private C3582D() {
        this.f14087a = true;
    }

    /* JADX INFO: renamed from: a */
    static int m14813a(Map map) {
        int iM14814c = 0;
        for (Map.Entry entry : map.entrySet()) {
            iM14814c += m14814c(entry.getValue()) ^ m14814c(entry.getKey());
        }
        return iM14814c;
    }

    /* JADX INFO: renamed from: c */
    private static int m14814c(Object obj) {
        return obj instanceof byte[] ? AbstractC3636u.m15583d((byte[]) obj) : obj.hashCode();
    }

    /* JADX INFO: renamed from: d */
    private static void m14815d(Map map) {
        for (Object obj : map.keySet()) {
            AbstractC3636u.m15580a(obj);
            AbstractC3636u.m15580a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: e */
    public static C3582D m14816e() {
        return f14086b;
    }

    /* JADX INFO: renamed from: f */
    private void m14817f() {
        if (!m14820k()) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m14818h(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: j */
    static boolean m14819j(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m14818h(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m14817f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m14819j(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m14813a(this);
    }

    /* JADX INFO: renamed from: k */
    public boolean m14820k() {
        return this.f14087a;
    }

    /* JADX INFO: renamed from: l */
    public void m14821l() {
        this.f14087a = false;
    }

    /* JADX INFO: renamed from: m */
    public void m14822m(C3582D c3582d) {
        m14817f();
        if (c3582d.isEmpty()) {
            return;
        }
        putAll(c3582d);
    }

    /* JADX INFO: renamed from: n */
    public C3582D m14823n() {
        return isEmpty() ? new C3582D() : new C3582D(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        m14817f();
        AbstractC3636u.m15580a(obj);
        AbstractC3636u.m15580a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        m14817f();
        m14815d(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m14817f();
        return super.remove(obj);
    }

    private C3582D(Map map) {
        super(map);
        this.f14087a = true;
    }
}
