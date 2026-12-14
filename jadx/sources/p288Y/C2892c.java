package p288Y;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;

/* JADX INFO: renamed from: Y.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2892c extends AbstractC2895f {

    /* JADX INFO: renamed from: a */
    private final Map f10372a;

    /* JADX INFO: renamed from: b */
    private final C2891b f10373b;

    /* JADX INFO: renamed from: Y.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f10374a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object value = entry.getValue();
            return "  " + ((AbstractC2895f.a) entry.getKey()).m11328a() + " = " + (value instanceof byte[] ? AbstractC7967j.m34492h0((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ C2892c(Map map, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @Override // p288Y.AbstractC2895f
    /* JADX INFO: renamed from: a */
    public Map mo11312a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f10372a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.m34239c(), pair.m34240d());
        }
        return AbstractC2890a.m11309b(linkedHashMap);
    }

    @Override // p288Y.AbstractC2895f
    /* JADX INFO: renamed from: b */
    public boolean mo11313b(AbstractC2895f.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f10372a.containsKey(key);
    }

    @Override // p288Y.AbstractC2895f
    /* JADX INFO: renamed from: c */
    public Object mo11314c(AbstractC2895f.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f10372a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(Object obj) {
        boolean zM34617b;
        if (!(obj instanceof C2892c)) {
            return false;
        }
        C2892c c2892c = (C2892c) obj;
        Map map = c2892c.f10372a;
        if (map == this.f10372a) {
            return true;
        }
        if (map.size() != this.f10372a.size()) {
            return false;
        }
        Map map2 = c2892c.f10372a;
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object obj2 = this.f10372a.get(entry.getKey());
            if (obj2 != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zM34617b = Intrinsics.m34617b(value, obj2);
                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                    zM34617b = true;
                } else {
                    zM34617b = false;
                }
            } else {
                zM34617b = false;
            }
            if (!zM34617b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m11315f() {
        if (this.f10373b.m11310a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m11316g() {
        this.f10373b.m11311b(true);
    }

    /* JADX INFO: renamed from: h */
    public final void m11317h(AbstractC2895f.b... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        m11315f();
        if (pairs.length <= 0) {
            return;
        }
        AbstractC2895f.b bVar = pairs[0];
        throw null;
    }

    public int hashCode() {
        Iterator it = this.f10372a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m11318i(AbstractC2895f.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m11315f();
        return this.f10372a.remove(key);
    }

    /* JADX INFO: renamed from: j */
    public final void m11319j(AbstractC2895f.a key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        m11320k(key, obj);
    }

    /* JADX INFO: renamed from: k */
    public final void m11320k(AbstractC2895f.a key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        m11315f();
        if (obj == null) {
            m11318i(key);
            return;
        }
        if (obj instanceof Set) {
            this.f10372a.put(key, AbstractC2890a.m11308a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f10372a.put(key, obj);
            return;
        }
        Map map = this.f10372a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        map.put(key, bArrCopyOf);
    }

    public String toString() {
        return CollectionsKt.m34297s0(this.f10372a.entrySet(), ",\n", "{\n", "\n}", 0, null, a.f10374a, 24, null);
    }

    public C2892c(Map preferencesMap, boolean z10) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.f10372a = preferencesMap;
        this.f10373b = new C2891b(z10);
    }
}
