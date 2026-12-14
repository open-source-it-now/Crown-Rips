package p030C5;

import android.support.v4.media.session.AbstractC3267b;
import com.google.gson.C5675h;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import p054E5.AbstractC0525b;
import p066F5.C0617a;

/* JADX INFO: renamed from: C5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0314c {

    /* JADX INFO: renamed from: a */
    private final Map f1210a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0525b f1211b = AbstractC0525b.m2115a();

    /* JADX INFO: renamed from: C5.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0319h {
        a() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: renamed from: C5.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC0319h {
        b() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: renamed from: C5.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements InterfaceC0319h {
        c() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: renamed from: C5.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d implements InterfaceC0319h {
        d() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new C0318g();
        }
    }

    /* JADX INFO: renamed from: C5.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements InterfaceC0319h {

        /* JADX INFO: renamed from: a */
        private final AbstractC0323l f1216a = AbstractC0323l.m1226b();

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Class f1217b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Type f1218c;

        e(Class cls, Type type) {
            this.f1217b = cls;
            this.f1218c = type;
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            try {
                return this.f1216a.mo1227c(this.f1217b);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f1218c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: C5.c$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f implements InterfaceC0319h {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Constructor f1220a;

        f(Constructor constructor) {
            this.f1220a = constructor;
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            try {
                return this.f1220a.newInstance(null);
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Failed to invoke " + this.f1220a + " with no args", e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke " + this.f1220a + " with no args", e12.getTargetException());
            }
        }
    }

    /* JADX INFO: renamed from: C5.c$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g implements InterfaceC0319h {
        g() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: renamed from: C5.c$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h implements InterfaceC0319h {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Type f1223a;

        h(Type type) {
            this.f1223a = type;
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            Type type = this.f1223a;
            if (!(type instanceof ParameterizedType)) {
                throw new C5675h("Invalid EnumSet type: " + this.f1223a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new C5675h("Invalid EnumSet type: " + this.f1223a.toString());
        }
    }

    /* JADX INFO: renamed from: C5.c$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i implements InterfaceC0319h {
        i() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: renamed from: C5.c$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class j implements InterfaceC0319h {
        j() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: renamed from: C5.c$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class k implements InterfaceC0319h {
        k() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: C5.c$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class l implements InterfaceC0319h {
        l() {
        }

        @Override // p030C5.InterfaceC0319h
        /* JADX INFO: renamed from: a */
        public Object mo1195a() {
            return new ConcurrentSkipListMap();
        }
    }

    public C0314c(Map map) {
        this.f1210a = map;
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC0319h m1191b(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!declaredConstructor.isAccessible()) {
                this.f1211b.mo2114b(declaredConstructor);
            }
            return new f(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC0319h m1192c(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new g();
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new h(type);
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new i();
            }
            return Queue.class.isAssignableFrom(cls) ? new j() : new k();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new l();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new a();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new b();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(C0617a.m2535b(((ParameterizedType) type).getActualTypeArguments()[0]).m2536c())) ? new d() : new c();
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC0319h m1193d(Type type, Class cls) {
        return new e(cls, type);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC0319h m1194a(C0617a c0617a) {
        Type typeM2537d = c0617a.m2537d();
        Class clsM2536c = c0617a.m2536c();
        AbstractC3267b.m12643a(this.f1210a.get(typeM2537d));
        AbstractC3267b.m12643a(this.f1210a.get(clsM2536c));
        InterfaceC0319h interfaceC0319hM1191b = m1191b(clsM2536c);
        if (interfaceC0319hM1191b != null) {
            return interfaceC0319hM1191b;
        }
        InterfaceC0319h interfaceC0319hM1192c = m1192c(typeM2537d, clsM2536c);
        return interfaceC0319hM1192c != null ? interfaceC0319hM1192c : m1193d(typeM2537d, clsM2536c);
    }

    public String toString() {
        return this.f1210a.toString();
    }
}
