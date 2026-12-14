package p104I7;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: renamed from: I7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0973k implements Map {

    /* JADX INFO: renamed from: b */
    public static final C0973k f3035b = new C0973k(Collections.EMPTY_MAP);

    /* JADX INFO: renamed from: a */
    private final Map f3036a;

    private C0973k(Map map) {
        this.f3036a = Collections.unmodifiableMap(m3621c(map));
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC0969g m3620a(String str, Object obj) {
        if (obj instanceof InterfaceC0969g) {
            return (InterfaceC0969g) obj;
        }
        if (obj instanceof Integer) {
            return C0968f.m3614e(((Integer) obj).longValue());
        }
        if (obj instanceof Long) {
            return C0968f.m3614e(((Long) obj).longValue());
        }
        if (obj instanceof String) {
            return C0977o.m3669f((String) obj);
        }
        if (obj instanceof Boolean) {
            return C0963a.m3595e(((Boolean) obj).booleanValue());
        }
        if (obj instanceof byte[]) {
            return C0964b.m3601e((byte[]) obj);
        }
        if (obj instanceof BigDecimal) {
            return C0965c.m3605f((BigDecimal) obj);
        }
        throw new IllegalArgumentException("Can't map value for parameter '" + str + "': " + obj.getClass());
    }

    /* JADX INFO: renamed from: c */
    private static Map m3621c(Map map) {
        Objects.requireNonNull(map, "Map must not be null");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String strM3676a = AbstractC0980r.m3676a((String) entry.getKey());
            InterfaceC0969g interfaceC0969gM3620a = m3620a(strM3676a, entry.getValue());
            if (!interfaceC0969gM3620a.mo3596a().isEmpty()) {
                throw new IllegalArgumentException("Parameter value for '" + strM3676a + "' must be bare item (no parameters)");
            }
            linkedHashMap.put((String) entry.getKey(), interfaceC0969gM3620a);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: p */
    public static C0973k m3622p(Map map) {
        return new C0973k(map);
    }

    @Override // java.util.Map
    public void clear() {
        this.f3036a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f3036a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f3036a.containsValue(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g compute(String str, BiFunction biFunction) {
        return (InterfaceC0969g) this.f3036a.compute(str, biFunction);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g computeIfAbsent(String str, Function function) {
        return (InterfaceC0969g) this.f3036a.computeIfAbsent(str, function);
    }

    @Override // java.util.Map
    public Set entrySet() {
        return this.f3036a.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return this.f3036a.equals(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g computeIfPresent(String str, BiFunction biFunction) {
        return (InterfaceC0969g) this.f3036a.computeIfPresent(str, biFunction);
    }

    @Override // java.util.Map
    public void forEach(BiConsumer biConsumer) {
        this.f3036a.forEach(biConsumer);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g get(Object obj) {
        return (InterfaceC0969g) this.f3036a.get(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g getOrDefault(Object obj, InterfaceC0969g interfaceC0969g) {
        return (InterfaceC0969g) this.f3036a.getOrDefault(obj, interfaceC0969g);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f3036a.hashCode();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g merge(String str, InterfaceC0969g interfaceC0969g, BiFunction biFunction) {
        return (InterfaceC0969g) this.f3036a.merge(str, interfaceC0969g, biFunction);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f3036a.isEmpty();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g put(String str, InterfaceC0969g interfaceC0969g) {
        return (InterfaceC0969g) this.f3036a.put(str, interfaceC0969g);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g putIfAbsent(String str, InterfaceC0969g interfaceC0969g) {
        return (InterfaceC0969g) this.f3036a.putIfAbsent(str, interfaceC0969g);
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.f3036a.keySet();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g remove(Object obj) {
        return (InterfaceC0969g) this.f3036a.remove(obj);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public InterfaceC0969g replace(String str, InterfaceC0969g interfaceC0969g) {
        return (InterfaceC0969g) this.f3036a.replace(str, interfaceC0969g);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public boolean replace(String str, InterfaceC0969g interfaceC0969g, InterfaceC0969g interfaceC0969g2) {
        return this.f3036a.replace(str, interfaceC0969g, interfaceC0969g2);
    }

    /* JADX INFO: renamed from: o */
    public StringBuilder m3634o(StringBuilder sb2) {
        for (Map.Entry entry : this.f3036a.entrySet()) {
            sb2.append(';');
            sb2.append((String) entry.getKey());
            if (!((InterfaceC0969g) entry.getValue()).get().equals(Boolean.TRUE)) {
                sb2.append('=');
                ((InterfaceC0969g) entry.getValue()).mo3598c(sb2);
            }
        }
        return sb2;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        this.f3036a.putAll(map);
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction biFunction) {
        this.f3036a.replaceAll(biFunction);
    }

    @Override // java.util.Map
    public int size() {
        return this.f3036a.size();
    }

    @Override // java.util.Map
    public Collection values() {
        return this.f3036a.values();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        return this.f3036a.remove(obj, obj2);
    }
}
