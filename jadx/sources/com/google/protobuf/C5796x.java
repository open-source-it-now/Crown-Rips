package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.protobuf.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5796x extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    private static final C5796x f22413b;

    /* JADX INFO: renamed from: a */
    private boolean f22414a;

    static {
        C5796x c5796x = new C5796x();
        f22413b = c5796x;
        c5796x.m25005l();
    }

    private C5796x() {
        this.f22414a = true;
    }

    /* JADX INFO: renamed from: a */
    static int m24997a(Map map) {
        int iM24998c = 0;
        for (Map.Entry entry : map.entrySet()) {
            iM24998c += m24998c(entry.getValue()) ^ m24998c(entry.getKey());
        }
        return iM24998c;
    }

    /* JADX INFO: renamed from: c */
    private static int m24998c(Object obj) {
        return obj instanceof byte[] ? AbstractC5789q.m24957d((byte[]) obj) : obj.hashCode();
    }

    /* JADX INFO: renamed from: d */
    private static void m24999d(Map map) {
        for (Object obj : map.keySet()) {
            AbstractC5789q.m24954a(obj);
            AbstractC5789q.m24954a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: e */
    public static C5796x m25000e() {
        return f22413b;
    }

    /* JADX INFO: renamed from: f */
    private void m25001f() {
        if (!m25004k()) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m25002h(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: j */
    static boolean m25003j(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m25002h(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m25001f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m25003j(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m24997a(this);
    }

    /* JADX INFO: renamed from: k */
    public boolean m25004k() {
        return this.f22414a;
    }

    /* JADX INFO: renamed from: l */
    public void m25005l() {
        this.f22414a = false;
    }

    /* JADX INFO: renamed from: m */
    public void m25006m(C5796x c5796x) {
        m25001f();
        if (c5796x.isEmpty()) {
            return;
        }
        putAll(c5796x);
    }

    /* JADX INFO: renamed from: n */
    public C5796x m25007n() {
        return isEmpty() ? new C5796x() : new C5796x(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        m25001f();
        AbstractC5789q.m24954a(obj);
        AbstractC5789q.m24954a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        m25001f();
        m24999d(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m25001f();
        return super.remove(obj);
    }

    private C5796x(Map map) {
        super(map);
        this.f22414a = true;
    }
}
