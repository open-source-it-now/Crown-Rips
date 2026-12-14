package p555t3;

import java.util.HashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: t3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9037c {

    /* JADX INFO: renamed from: a */
    public static final C9037c f33894a = new C9037c();

    /* JADX INFO: renamed from: t3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Map f33895a = C9037c.m38745b();

        /* JADX INFO: renamed from: b */
        private boolean f33896b = true;

        /* JADX INFO: renamed from: a */
        public final Map m38749a() {
            if (!this.f33896b) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.f33896b = false;
            return this.f33895a;
        }

        /* JADX INFO: renamed from: b */
        public final a m38750b(Object obj, Object obj2) {
            if (!this.f33896b) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.f33895a.put(obj, obj2);
            return this;
        }
    }

    private C9037c() {
    }

    /* JADX INFO: renamed from: a */
    public static final a m38744a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public static final HashMap m38745b() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: c */
    public static final Map m38746c(Object obj, Object obj2) {
        return AbstractC7944L.m34335k(AbstractC8213r.m35247a(obj, obj2));
    }

    /* JADX INFO: renamed from: d */
    public static final Map m38747d(Object obj, Object obj2, Object obj3, Object obj4) {
        return AbstractC7944L.m34335k(AbstractC8213r.m35247a(obj, obj2), AbstractC8213r.m35247a(obj3, obj4));
    }

    /* JADX INFO: renamed from: e */
    public static final Map m38748e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return AbstractC7944L.m34335k(AbstractC8213r.m35247a(obj, obj2), AbstractC8213r.m35247a(obj3, obj4), AbstractC8213r.m35247a(obj5, obj6));
    }
}
