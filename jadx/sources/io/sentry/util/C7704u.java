package io.sentry.util;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7583r0;
import io.sentry.vendor.gson.stream.EnumC7718b;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.util.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7704u implements InterfaceC7478j1 {

    /* JADX INFO: renamed from: a */
    private final Deque f29851a;

    public C7704u(Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f29851a = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    /* JADX INFO: renamed from: g */
    private Object m33434g() throws IOException {
        try {
            return m33435h(null, null);
        } catch (Exception e10) {
            throw new IOException(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    private Object m33435h(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) {
        Map.Entry entry = (Map.Entry) this.f29851a.peekLast();
        if (entry == null) {
            return null;
        }
        Object value = entry.getValue();
        if (interfaceC7583r0 != null && iLogger != null) {
            return interfaceC7583r0.mo30240a(this, iLogger);
        }
        this.f29851a.removeLast();
        return value;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: I */
    public String mo32300I() throws IOException {
        String str = (String) m33434g();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: I0 */
    public Date mo32301I0(ILogger iLogger) {
        return InterfaceC7478j1.m32299t1(mo32309f0(), iLogger);
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: M0 */
    public Boolean mo32302M0() {
        return (Boolean) m33434g();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: Q */
    public Integer mo32304Q() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return Integer.valueOf(((Number) objM33434g).intValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: V */
    public Long mo32305V() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return Long.valueOf(((Number) objM33434g).longValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: a1 */
    public Float mo32306a1() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return Float.valueOf(((Number) objM33434g).floatValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m33436c() throws IOException {
        if (m33434g() == null) {
            return;
        }
        throw new IOException("Expected null but was " + peek());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29851a.clear();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: d0 */
    public TimeZone mo32307d0(ILogger iLogger) {
        String strMo32309f0 = mo32309f0();
        if (strMo32309f0 != null) {
            return TimeZone.getTimeZone(strMo32309f0);
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: d1 */
    public Object mo32308d1(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) {
        return m33435h(iLogger, interfaceC7583r0);
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: f0 */
    public String mo32309f0() {
        return (String) m33434g();
    }

    @Override // io.sentry.InterfaceC7478j1
    public boolean hasNext() {
        return !this.f29851a.isEmpty();
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: n0 */
    public Map mo32311n0(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) throws IOException {
        if (peek() == EnumC7718b.NULL) {
            m33436c();
            return null;
        }
        try {
            mo32315u();
            HashMap map = new HashMap();
            if (hasNext()) {
                while (true) {
                    try {
                        map.put(mo32320z0(), interfaceC7583r0.mo30240a(this, iLogger));
                    } catch (Exception e10) {
                        iLogger.mo30529b(EnumC7422f3.WARNING, "Failed to deserialize object in map.", e10);
                    }
                    if (peek() != EnumC7718b.BEGIN_OBJECT && peek() != EnumC7718b.NAME) {
                        break;
                    }
                }
            }
            mo32314q();
            return map;
        } catch (Exception e11) {
            throw new IOException(e11);
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: n1 */
    public Object mo32312n1() {
        return m33434g();
    }

    @Override // io.sentry.InterfaceC7478j1
    public double nextDouble() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return ((Number) objM33434g).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // io.sentry.InterfaceC7478j1
    public float nextFloat() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return ((Number) objM33434g).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // io.sentry.InterfaceC7478j1
    public int nextInt() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return ((Number) objM33434g).intValue();
        }
        throw new IOException("Expected int");
    }

    @Override // io.sentry.InterfaceC7478j1
    public long nextLong() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return ((Number) objM33434g).longValue();
        }
        throw new IOException("Expected long");
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: p0 */
    public void mo32313p0(ILogger iLogger, Map map, String str) {
        try {
            map.put(str, mo32312n1());
        } catch (Exception e10) {
            iLogger.mo30528a(EnumC7422f3.ERROR, e10, "Error deserializing unknown key: %s", str);
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    public EnumC7718b peek() {
        if (this.f29851a.isEmpty()) {
            return EnumC7718b.END_DOCUMENT;
        }
        Map.Entry entry = (Map.Entry) this.f29851a.peekLast();
        if (entry == null) {
            return EnumC7718b.END_DOCUMENT;
        }
        if (entry.getKey() != null) {
            return EnumC7718b.NAME;
        }
        Object value = entry.getValue();
        if (value instanceof Map) {
            return EnumC7718b.BEGIN_OBJECT;
        }
        if (value instanceof List) {
            return EnumC7718b.BEGIN_ARRAY;
        }
        if (value instanceof String) {
            return EnumC7718b.STRING;
        }
        if (value instanceof Number) {
            return EnumC7718b.NUMBER;
        }
        if (value instanceof Boolean) {
            return EnumC7718b.BOOLEAN;
        }
        return value instanceof EnumC7718b ? (EnumC7718b) value : EnumC7718b.END_DOCUMENT;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: q */
    public void mo32314q() {
        if (this.f29851a.size() > 1) {
            this.f29851a.removeLast();
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: u */
    public void mo32315u() throws IOException {
        Map.Entry entry = (Map.Entry) this.f29851a.removeLast();
        if (entry == null) {
            throw new IOException("No more entries");
        }
        Object value = entry.getValue();
        if (!(value instanceof Map)) {
            throw new IOException("Current token is not an object");
        }
        this.f29851a.addLast(new AbstractMap.SimpleEntry(null, EnumC7718b.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            this.f29851a.addLast((Map.Entry) it.next());
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: u1 */
    public List mo32316u1(ILogger iLogger, InterfaceC7583r0 interfaceC7583r0) throws IOException {
        if (peek() == EnumC7718b.NULL) {
            m33436c();
            return null;
        }
        try {
            mo32319z();
            ArrayList arrayList = new ArrayList();
            if (hasNext()) {
                do {
                    try {
                        arrayList.add(interfaceC7583r0.mo30240a(this, iLogger));
                    } catch (Exception e10) {
                        iLogger.mo30529b(EnumC7422f3.WARNING, "Failed to deserialize object in list.", e10);
                    }
                } while (peek() == EnumC7718b.BEGIN_OBJECT);
            }
            mo32318w();
            return arrayList;
        } catch (Exception e11) {
            throw new IOException(e11);
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: v0 */
    public Double mo32317v0() throws IOException {
        Object objM33434g = m33434g();
        if (objM33434g instanceof Number) {
            return Double.valueOf(((Number) objM33434g).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: w */
    public void mo32318w() {
        if (this.f29851a.size() > 1) {
            this.f29851a.removeLast();
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: z */
    public void mo32319z() throws IOException {
        Map.Entry entry = (Map.Entry) this.f29851a.removeLast();
        if (entry == null) {
            throw new IOException("No more entries");
        }
        Object value = entry.getValue();
        if (!(value instanceof List)) {
            throw new IOException("Current token is not an object");
        }
        this.f29851a.addLast(new AbstractMap.SimpleEntry(null, EnumC7718b.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            this.f29851a.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: z0 */
    public String mo32320z0() throws IOException {
        Map.Entry entry = (Map.Entry) this.f29851a.peekLast();
        if (entry != null && entry.getKey() != null) {
            return (String) entry.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: m */
    public void mo32310m(boolean z10) {
    }

    @Override // io.sentry.InterfaceC7478j1
    /* JADX INFO: renamed from: O */
    public void mo32303O() {
    }
}
