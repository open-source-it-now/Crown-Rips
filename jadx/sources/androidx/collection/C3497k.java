package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p515q.C8656b;
import p515q.C8657c;

/* JADX INFO: renamed from: androidx.collection.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3497k {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final C8656b lock;
    private final C8657c map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public C3497k(int i10) {
        this.maxSize = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.map = new C8657c(0, 0.75f);
        this.lock = new C8656b();
    }

    /* JADX INFO: renamed from: a */
    private final int m14163a(Object obj, Object obj2) {
        int iSizeOf = sizeOf(obj, obj2);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    protected Object create(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public final int createCount() {
        int i10;
        synchronized (this.lock) {
            i10 = this.createCount;
        }
        return i10;
    }

    protected void entryRemoved(boolean z10, Object key, Object oldValue, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        int i10;
        synchronized (this.lock) {
            i10 = this.evictionCount;
        }
        return i10;
    }

    public final Object get(Object key) {
        Object objM37227d;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            Object objM37224a = this.map.m37224a(key);
            if (objM37224a != null) {
                this.hitCount++;
                return objM37224a;
            }
            this.missCount++;
            Object objCreate = create(key);
            if (objCreate == null) {
                return null;
            }
            synchronized (this.lock) {
                try {
                    this.createCount++;
                    objM37227d = this.map.m37227d(key, objCreate);
                    if (objM37227d != null) {
                        this.map.m37227d(key, objM37227d);
                    } else {
                        this.size += m14163a(key, objCreate);
                        Unit unit = Unit.f30640a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objM37227d != null) {
                entryRemoved(false, key, objCreate, objM37227d);
                return objM37227d;
            }
            trimToSize(this.maxSize);
            return objCreate;
        }
    }

    public final int hitCount() {
        int i10;
        synchronized (this.lock) {
            i10 = this.hitCount;
        }
        return i10;
    }

    public final int maxSize() {
        int i10;
        synchronized (this.lock) {
            i10 = this.maxSize;
        }
        return i10;
    }

    public final int missCount() {
        int i10;
        synchronized (this.lock) {
            i10 = this.missCount;
        }
        return i10;
    }

    public final Object put(Object key, Object value) {
        Object objM37227d;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.lock) {
            try {
                this.putCount++;
                this.size += m14163a(key, value);
                objM37227d = this.map.m37227d(key, value);
                if (objM37227d != null) {
                    this.size -= m14163a(key, objM37227d);
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objM37227d != null) {
            entryRemoved(false, key, objM37227d, value);
        }
        trimToSize(this.maxSize);
        return objM37227d;
    }

    public final int putCount() {
        int i10;
        synchronized (this.lock) {
            i10 = this.putCount;
        }
        return i10;
    }

    public final Object remove(Object key) {
        Object objM37228e;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.lock) {
            try {
                objM37228e = this.map.m37228e(key);
                if (objM37228e != null) {
                    this.size -= m14163a(key, objM37228e);
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objM37228e != null) {
            entryRemoved(false, key, objM37228e, null);
        }
        return objM37228e;
    }

    public void resize(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        synchronized (this.lock) {
            this.maxSize = i10;
            Unit unit = Unit.f30640a;
        }
        trimToSize(i10);
    }

    public final int size() {
        int i10;
        synchronized (this.lock) {
            i10 = this.size;
        }
        return i10;
    }

    protected int sizeOf(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 1;
    }

    public final Map<Object, Object> snapshot() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.lock) {
            try {
                for (Map.Entry entry : this.map.m37225b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashMap;
    }

    public String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i10 = this.hitCount;
                int i11 = this.missCount + i10;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public void trimToSize(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.lock) {
                try {
                    if (this.size < 0 || (this.map.m37226c() && this.size != 0)) {
                        break;
                    }
                    if (this.size > i10 && !this.map.m37226c()) {
                        Map.Entry entry = (Map.Entry) CollectionsKt.m34289k0(this.map.m37225b());
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        this.map.m37228e(key);
                        this.size -= m14163a(key, value);
                        this.evictionCount++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            entryRemoved(true, key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }
}
