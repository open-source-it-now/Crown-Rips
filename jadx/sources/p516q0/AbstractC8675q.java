package p516q0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.room.C3870c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p453l.C8140c;
import p528r0.AbstractC8853a;
import p565u0.C9089c;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;
import p565u0.InterfaceC9096j;
import p565u0.InterfaceC9097k;
import p577v0.C9200f;

/* JADX INFO: renamed from: q0.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8675q {

    /* JADX INFO: renamed from: o */
    public static final c f32584o = new c(null);

    /* JADX INFO: renamed from: a */
    protected volatile InterfaceC9093g f32585a;

    /* JADX INFO: renamed from: b */
    private Executor f32586b;

    /* JADX INFO: renamed from: c */
    private Executor f32587c;

    /* JADX INFO: renamed from: d */
    private InterfaceC9094h f32588d;

    /* JADX INFO: renamed from: f */
    private boolean f32590f;

    /* JADX INFO: renamed from: g */
    private boolean f32591g;

    /* JADX INFO: renamed from: h */
    protected List f32592h;

    /* JADX INFO: renamed from: k */
    private C8661c f32595k;

    /* JADX INFO: renamed from: m */
    private final Map f32597m;

    /* JADX INFO: renamed from: n */
    private final Map f32598n;

    /* JADX INFO: renamed from: e */
    private final C3870c f32589e = mo17876g();

    /* JADX INFO: renamed from: i */
    private Map f32593i = new LinkedHashMap();

    /* JADX INFO: renamed from: j */
    private final ReentrantReadWriteLock f32594j = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: l */
    private final ThreadLocal f32596l = new ThreadLocal();

    /* JADX INFO: renamed from: q0.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final Context f32599a;

        /* JADX INFO: renamed from: b */
        private final Class f32600b;

        /* JADX INFO: renamed from: c */
        private final String f32601c;

        /* JADX INFO: renamed from: d */
        private final List f32602d;

        /* JADX INFO: renamed from: e */
        private final List f32603e;

        /* JADX INFO: renamed from: f */
        private List f32604f;

        /* JADX INFO: renamed from: g */
        private Executor f32605g;

        /* JADX INFO: renamed from: h */
        private Executor f32606h;

        /* JADX INFO: renamed from: i */
        private InterfaceC9094h.c f32607i;

        /* JADX INFO: renamed from: j */
        private boolean f32608j;

        /* JADX INFO: renamed from: k */
        private d f32609k;

        /* JADX INFO: renamed from: l */
        private Intent f32610l;

        /* JADX INFO: renamed from: m */
        private boolean f32611m;

        /* JADX INFO: renamed from: n */
        private boolean f32612n;

        /* JADX INFO: renamed from: o */
        private long f32613o;

        /* JADX INFO: renamed from: p */
        private TimeUnit f32614p;

        /* JADX INFO: renamed from: q */
        private final e f32615q;

        /* JADX INFO: renamed from: r */
        private Set f32616r;

        /* JADX INFO: renamed from: s */
        private Set f32617s;

        /* JADX INFO: renamed from: t */
        private String f32618t;

        /* JADX INFO: renamed from: u */
        private File f32619u;

        /* JADX INFO: renamed from: v */
        private Callable f32620v;

        public a(Context context, Class klass, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(klass, "klass");
            this.f32599a = context;
            this.f32600b = klass;
            this.f32601c = str;
            this.f32602d = new ArrayList();
            this.f32603e = new ArrayList();
            this.f32604f = new ArrayList();
            this.f32609k = d.AUTOMATIC;
            this.f32611m = true;
            this.f32613o = -1L;
            this.f32615q = new e();
            this.f32616r = new LinkedHashSet();
        }

        /* JADX INFO: renamed from: a */
        public a m37318a(b callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f32602d.add(callback);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m37319b(AbstractC8853a... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            if (this.f32617s == null) {
                this.f32617s = new HashSet();
            }
            for (AbstractC8853a abstractC8853a : migrations) {
                Set set = this.f32617s;
                Intrinsics.m34619d(set);
                set.add(Integer.valueOf(abstractC8853a.f33137a));
                Set set2 = this.f32617s;
                Intrinsics.m34619d(set2);
                set2.add(Integer.valueOf(abstractC8853a.f33138b));
            }
            this.f32615q.m37332b((AbstractC8853a[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m37320c() {
            this.f32608j = true;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC8675q m37321d() {
            Executor executor = this.f32605g;
            if (executor == null && this.f32606h == null) {
                Executor executorM35076f = C8140c.m35076f();
                this.f32606h = executorM35076f;
                this.f32605g = executorM35076f;
            } else if (executor != null && this.f32606h == null) {
                this.f32606h = executor;
            } else if (executor == null) {
                this.f32605g = this.f32606h;
            }
            Set set = this.f32617s;
            if (set != null) {
                Intrinsics.m34619d(set);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (this.f32616r.contains(Integer.valueOf(iIntValue))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + iIntValue).toString());
                    }
                }
            }
            InterfaceC9094h.c c8681w = this.f32607i;
            if (c8681w == null) {
                c8681w = new C9200f();
            }
            if (c8681w != null) {
                if (this.f32613o > 0) {
                    if (this.f32601c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.f32613o;
                    TimeUnit timeUnit = this.f32614p;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    Executor executor2 = this.f32605g;
                    if (executor2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    c8681w = new C8663e(c8681w, new C8661c(j10, timeUnit, executor2));
                }
                String str = this.f32618t;
                if (str != null || this.f32619u != null || this.f32620v != null) {
                    if (this.f32601c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i10 = str == null ? 0 : 1;
                    File file = this.f32619u;
                    int i11 = file == null ? 0 : 1;
                    Callable callable = this.f32620v;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    c8681w = new C8681w(str, file, callable, c8681w);
                }
            } else {
                c8681w = null;
            }
            InterfaceC9094h.c cVar = c8681w;
            if (cVar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context = this.f32599a;
            String str2 = this.f32601c;
            e eVar = this.f32615q;
            List list = this.f32602d;
            boolean z10 = this.f32608j;
            d dVarM37329c = this.f32609k.m37329c(context);
            Executor executor3 = this.f32605g;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor4 = this.f32606h;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C8664f c8664f = new C8664f(context, str2, cVar, eVar, list, z10, dVarM37329c, executor3, executor4, this.f32610l, this.f32611m, this.f32612n, this.f32616r, this.f32618t, this.f32619u, this.f32620v, null, this.f32603e, this.f32604f);
            AbstractC8675q abstractC8675q = (AbstractC8675q) C8674p.m37292b(this.f32600b, "_Impl");
            abstractC8675q.m37313t(c8664f);
            return abstractC8675q;
        }

        /* JADX INFO: renamed from: e */
        public a m37322e() {
            this.f32611m = false;
            this.f32612n = true;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m37323f(InterfaceC9094h.c cVar) {
            this.f32607i = cVar;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m37324g(Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            this.f32605g = executor;
            return this;
        }
    }

    /* JADX INFO: renamed from: q0.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public void m37325a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* JADX INFO: renamed from: b */
        public void m37326b(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* JADX INFO: renamed from: c */
        public void mo17864c(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }
    }

    /* JADX INFO: renamed from: q0.q$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: q0.q$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        /* JADX INFO: renamed from: b */
        private final boolean m37328b(ActivityManager activityManager) {
            return C9089c.m39116b(activityManager);
        }

        /* JADX INFO: renamed from: c */
        public final d m37329c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || m37328b(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: renamed from: q0.q$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class e {

        /* JADX INFO: renamed from: a */
        private final Map f32625a = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        private final void m37330a(AbstractC8853a abstractC8853a) {
            int i10 = abstractC8853a.f33137a;
            int i11 = abstractC8853a.f33138b;
            Map map = this.f32625a;
            Integer numValueOf = Integer.valueOf(i10);
            Object treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + abstractC8853a);
            }
            treeMap2.put(Integer.valueOf(i11), abstractC8853a);
        }

        /* JADX INFO: renamed from: e */
        private final List m37331e(List list, boolean z10, int i10, int i11) {
            boolean z11;
            do {
                if (z10) {
                    if (i10 >= i11) {
                        return list;
                    }
                } else if (i10 <= i11) {
                    return list;
                }
                TreeMap treeMap = (TreeMap) this.f32625a.get(Integer.valueOf(i10));
                if (treeMap != null) {
                    Iterator it = (z10 ? treeMap.descendingKeySet() : treeMap.keySet()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        }
                        Integer targetVersion = (Integer) it.next();
                        if (!z10) {
                            Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                            int iIntValue = targetVersion.intValue();
                            if (i11 <= iIntValue && iIntValue < i10) {
                                Object obj = treeMap.get(targetVersion);
                                Intrinsics.m34619d(obj);
                                list.add(obj);
                                i10 = targetVersion.intValue();
                                z11 = true;
                                break;
                                break;
                            }
                        } else {
                            int i12 = i10 + 1;
                            Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                            int iIntValue2 = targetVersion.intValue();
                            if (i12 <= iIntValue2 && iIntValue2 <= i11) {
                                Object obj2 = treeMap.get(targetVersion);
                                Intrinsics.m34619d(obj2);
                                list.add(obj2);
                                i10 = targetVersion.intValue();
                                z11 = true;
                                break;
                            }
                        }
                    }
                } else {
                    return null;
                }
            } while (z11);
            return null;
        }

        /* JADX INFO: renamed from: b */
        public void m37332b(AbstractC8853a... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (AbstractC8853a abstractC8853a : migrations) {
                m37330a(abstractC8853a);
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m37333c(int i10, int i11) {
            Map mapM37335f = m37335f();
            if (!mapM37335f.containsKey(Integer.valueOf(i10))) {
                return false;
            }
            Map mapI = (Map) mapM37335f.get(Integer.valueOf(i10));
            if (mapI == null) {
                mapI = AbstractC7944L.m34333i();
            }
            return mapI.containsKey(Integer.valueOf(i11));
        }

        /* JADX INFO: renamed from: d */
        public List m37334d(int i10, int i11) {
            if (i10 == i11) {
                return CollectionsKt.m34527m();
            }
            return m37331e(new ArrayList(), i11 > i10, i10, i11);
        }

        /* JADX INFO: renamed from: f */
        public Map m37335f() {
            return this.f32625a;
        }
    }

    /* JADX INFO: renamed from: q0.q$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class f {
    }

    /* JADX INFO: renamed from: q0.q$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC8033o implements Function1 {
        g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC9093g it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AbstractC8675q.this.m37298u();
            return null;
        }
    }

    /* JADX INFO: renamed from: q0.q$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h extends AbstractC8033o implements Function1 {
        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC9093g it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AbstractC8675q.this.m37299v();
            return null;
        }
    }

    public AbstractC8675q() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f32597m = mapSynchronizedMap;
        this.f32598n = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ Cursor m37294A(AbstractC8675q abstractC8675q, InterfaceC9096j interfaceC9096j, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return abstractC8675q.m37317z(interfaceC9096j, cancellationSignal);
    }

    /* JADX INFO: renamed from: C */
    private final Object m37295C(Class cls, InterfaceC9094h interfaceC9094h) {
        if (cls.isInstance(interfaceC9094h)) {
            return interfaceC9094h;
        }
        if (interfaceC9094h instanceof InterfaceC8665g) {
            return m37295C(cls, ((InterfaceC8665g) interfaceC9094h).mo37246c());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final void m37298u() {
        m37301c();
        InterfaceC9093g interfaceC9093gMo37245D0 = m37308m().mo37245D0();
        m37307l().m17415u(interfaceC9093gMo37245D0);
        if (interfaceC9093gMo37245D0.mo37257r1()) {
            interfaceC9093gMo37245D0.mo37261u0();
        } else {
            interfaceC9093gMo37245D0.mo37247D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m37299v() {
        m37308m().mo37245D0().mo37250J0();
        if (m37312s()) {
            return;
        }
        m37307l().m17410m();
    }

    /* JADX INFO: renamed from: B */
    public void m37300B() {
        m37308m().mo37245D0().mo37258s0();
    }

    /* JADX INFO: renamed from: c */
    public void m37301c() {
        if (!this.f32590f && m37315x()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* JADX INFO: renamed from: d */
    public void m37302d() {
        if (!m37312s() && this.f32596l.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    /* JADX INFO: renamed from: e */
    public void m37303e() {
        m37301c();
        C8661c c8661c = this.f32595k;
        if (c8661c == null) {
            m37298u();
        } else {
            c8661c.m37238g(new g());
        }
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC9097k m37304f(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        m37301c();
        m37302d();
        return m37308m().mo37245D0().mo37252S(sql);
    }

    /* JADX INFO: renamed from: g */
    protected abstract C3870c mo17876g();

    /* JADX INFO: renamed from: h */
    protected abstract InterfaceC9094h mo17877h(C8664f c8664f);

    /* JADX INFO: renamed from: i */
    public void m37305i() {
        C8661c c8661c = this.f32595k;
        if (c8661c == null) {
            m37299v();
        } else {
            c8661c.m37238g(new h());
        }
    }

    /* JADX INFO: renamed from: j */
    public List mo27243j(Map autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return CollectionsKt.m34527m();
    }

    /* JADX INFO: renamed from: k */
    public final Lock m37306k() {
        ReentrantReadWriteLock.ReadLock lock = this.f32594j.readLock();
        Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
        return lock;
    }

    /* JADX INFO: renamed from: l */
    public C3870c m37307l() {
        return this.f32589e;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC9094h m37308m() {
        InterfaceC9094h interfaceC9094h = this.f32588d;
        if (interfaceC9094h != null) {
            return interfaceC9094h;
        }
        Intrinsics.m34635t("internalOpenHelper");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public Executor m37309n() {
        Executor executor = this.f32586b;
        if (executor != null) {
            return executor;
        }
        Intrinsics.m34635t("internalQueryExecutor");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public Set mo27244o() {
        return AbstractC7953V.m34364e();
    }

    /* JADX INFO: renamed from: p */
    protected Map mo27245p() {
        return AbstractC7944L.m34333i();
    }

    /* JADX INFO: renamed from: q */
    public final ThreadLocal m37310q() {
        return this.f32596l;
    }

    /* JADX INFO: renamed from: r */
    public Executor m37311r() {
        Executor executor = this.f32587c;
        if (executor != null) {
            return executor;
        }
        Intrinsics.m34635t("internalTransactionExecutor");
        return null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m37312s() {
        return m37308m().mo37245D0().mo37256j1();
    }

    /* JADX INFO: renamed from: t */
    public void m37313t(C8664f configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f32588d = mo17877h(configuration);
        Set setMo27244o = mo27244o();
        BitSet bitSet = new BitSet();
        Iterator it = setMo27244o.iterator();
        while (true) {
            int i10 = -1;
            if (it.hasNext()) {
                Class cls = (Class) it.next();
                int size = configuration.f32571r.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (cls.isAssignableFrom(configuration.f32571r.get(size).getClass())) {
                            bitSet.set(size);
                            i10 = size;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.f32593i.put(cls, configuration.f32571r.get(i10));
            } else {
                int size2 = configuration.f32571r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (AbstractC8853a abstractC8853a : mo27243j(this.f32593i)) {
                    if (!configuration.f32557d.m37333c(abstractC8853a.f33137a, abstractC8853a.f33138b)) {
                        configuration.f32557d.m37332b(abstractC8853a);
                    }
                }
                C8680v c8680v = (C8680v) m37295C(C8680v.class, m37308m());
                if (c8680v != null) {
                    c8680v.m37363i(configuration);
                }
                C8662d c8662d = (C8662d) m37295C(C8662d.class, m37308m());
                if (c8662d != null) {
                    this.f32595k = c8662d.f32532b;
                    m37307l().m17412p(c8662d.f32532b);
                }
                boolean z10 = configuration.f32560g == d.WRITE_AHEAD_LOGGING;
                m37308m().setWriteAheadLoggingEnabled(z10);
                this.f32592h = configuration.f32558e;
                this.f32586b = configuration.f32561h;
                this.f32587c = new ExecutorC8658A(configuration.f32562i);
                this.f32590f = configuration.f32559f;
                this.f32591g = z10;
                if (configuration.f32563j != null) {
                    if (configuration.f32555b == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    m37307l().m17413q(configuration.f32554a, configuration.f32555b, configuration.f32563j);
                }
                Map mapMo27245p = mo27245p();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry entry : mapMo27245p.entrySet()) {
                    Class cls2 = (Class) entry.getKey();
                    for (Class cls3 : (List) entry.getValue()) {
                        int size3 = configuration.f32570q.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i13 = size3 - 1;
                            if (cls3.isAssignableFrom(configuration.f32570q.get(size3).getClass())) {
                                bitSet2.set(size3);
                                break;
                            } else {
                                if (i13 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i13;
                            }
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                        this.f32598n.put(cls3, configuration.f32570q.get(size3));
                    }
                }
                int size4 = configuration.f32570q.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i14 = size4 - 1;
                    if (!bitSet2.get(size4)) {
                        throw new IllegalArgumentException("Unexpected type converter " + configuration.f32570q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                    if (i14 < 0) {
                        return;
                    } else {
                        size4 = i14;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m37314w(InterfaceC9093g db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        m37307l().m17408j(db2);
    }

    /* JADX INFO: renamed from: x */
    public final boolean m37315x() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: y */
    public final boolean m37316y() {
        InterfaceC9093g interfaceC9093g = this.f32585a;
        return interfaceC9093g != null && interfaceC9093g.isOpen();
    }

    /* JADX INFO: renamed from: z */
    public Cursor m37317z(InterfaceC9096j query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        m37301c();
        m37302d();
        return cancellationSignal != null ? m37308m().mo37245D0().mo37255e0(query, cancellationSignal) : m37308m().mo37245D0().mo37253V0(query);
    }
}
