package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p464m.C8244b;
import p516q0.AbstractC8675q;
import p516q0.C8661c;
import p516q0.C8669k;
import p565u0.C9087a;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9097k;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: androidx.room.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3870c {

    /* JADX INFO: renamed from: q */
    public static final a f15589q = new a(null);

    /* JADX INFO: renamed from: r */
    private static final String[] f15590r = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f15591a;

    /* JADX INFO: renamed from: b */
    private final Map f15592b;

    /* JADX INFO: renamed from: c */
    private final Map f15593c;

    /* JADX INFO: renamed from: d */
    private final Map f15594d;

    /* JADX INFO: renamed from: e */
    private final String[] f15595e;

    /* JADX INFO: renamed from: f */
    private C8661c f15596f;

    /* JADX INFO: renamed from: g */
    private final AtomicBoolean f15597g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f15598h;

    /* JADX INFO: renamed from: i */
    private volatile InterfaceC9097k f15599i;

    /* JADX INFO: renamed from: j */
    private final b f15600j;

    /* JADX INFO: renamed from: k */
    private final C8669k f15601k;

    /* JADX INFO: renamed from: l */
    private final C8244b f15602l;

    /* JADX INFO: renamed from: m */
    private C3871d f15603m;

    /* JADX INFO: renamed from: n */
    private final Object f15604n;

    /* JADX INFO: renamed from: o */
    private final Object f15605o;

    /* JADX INFO: renamed from: p */
    public final Runnable f15606p;

    /* JADX INFO: renamed from: androidx.room.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m17416a(InterfaceC9093g database) {
            Intrinsics.checkNotNullParameter(database, "database");
            if (database.mo37257r1()) {
                database.mo37261u0();
            } else {
                database.mo37247D();
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m17417b(String tableName, String triggerType) {
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static final a f15607e = new a(null);

        /* JADX INFO: renamed from: a */
        private final long[] f15608a;

        /* JADX INFO: renamed from: b */
        private final boolean[] f15609b;

        /* JADX INFO: renamed from: c */
        private final int[] f15610c;

        /* JADX INFO: renamed from: d */
        private boolean f15611d;

        /* JADX INFO: renamed from: androidx.room.c$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(int i10) {
            this.f15608a = new long[i10];
            this.f15609b = new boolean[i10];
            this.f15610c = new int[i10];
        }

        /* JADX INFO: renamed from: a */
        public final int[] m17418a() {
            synchronized (this) {
                try {
                    if (!this.f15611d) {
                        return null;
                    }
                    long[] jArr = this.f15608a;
                    int length = jArr.length;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < length) {
                        int i12 = i11 + 1;
                        int i13 = 1;
                        boolean z10 = jArr[i10] > 0;
                        boolean[] zArr = this.f15609b;
                        if (z10 != zArr[i11]) {
                            int[] iArr = this.f15610c;
                            if (!z10) {
                                i13 = 2;
                            }
                            iArr[i11] = i13;
                        } else {
                            this.f15610c[i11] = 0;
                        }
                        zArr[i11] = z10;
                        i10++;
                        i11 = i12;
                    }
                    this.f15611d = false;
                    return (int[]) this.f15610c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m17419b(int... tableIds) {
            boolean z10;
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = this.f15608a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            z10 = true;
                            this.f15611d = true;
                        }
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m17420c(int... tableIds) {
            boolean z10;
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = this.f15608a;
                        long j10 = jArr[i10];
                        jArr[i10] = j10 - 1;
                        if (j10 == 1) {
                            z10 = true;
                            this.f15611d = true;
                        }
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z10;
        }

        /* JADX INFO: renamed from: d */
        public final void m17421d() {
            synchronized (this) {
                Arrays.fill(this.f15609b, false);
                this.f15611d = true;
                Unit unit = Unit.f30640a;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        private final String[] f15612a;

        public c(String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.f15612a = tables;
        }

        /* JADX INFO: renamed from: a */
        public final String[] m17422a() {
            return this.f15612a;
        }

        /* JADX INFO: renamed from: b */
        public abstract boolean mo17423b();

        /* JADX INFO: renamed from: c */
        public abstract void mo17424c(Set set);
    }

    /* JADX INFO: renamed from: androidx.room.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final c f15613a;

        /* JADX INFO: renamed from: b */
        private final int[] f15614b;

        /* JADX INFO: renamed from: c */
        private final String[] f15615c;

        /* JADX INFO: renamed from: d */
        private final Set f15616d;

        public d(c observer, int[] tableIds, String[] tableNames) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            this.f15613a = observer;
            this.f15614b = tableIds;
            this.f15615c = tableNames;
            this.f15616d = !(tableNames.length == 0) ? AbstractC7953V.m34363d(tableNames[0]) : AbstractC7953V.m34364e();
            if (tableIds.length != tableNames.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        /* JADX INFO: renamed from: a */
        public final int[] m17425a() {
            return this.f15614b;
        }

        /* JADX INFO: renamed from: b */
        public final void m17426b(Set invalidatedTablesIds) {
            Set setE;
            Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.f15614b;
            int length = iArr.length;
            if (length != 0) {
                int i10 = 0;
                if (length != 1) {
                    Set setB = AbstractC7953V.m34361b();
                    int[] iArr2 = this.f15614b;
                    int length2 = iArr2.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr2[i10]))) {
                            setB.add(this.f15615c[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    setE = AbstractC7953V.m34360a(setB);
                } else {
                    setE = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f15616d : AbstractC7953V.m34364e();
                }
            } else {
                setE = AbstractC7953V.m34364e();
            }
            if (setE.isEmpty()) {
                return;
            }
            this.f15613a.mo17424c(setE);
        }

        /* JADX INFO: renamed from: c */
        public final void m17427c(String[] tables) {
            Set setE;
            Intrinsics.checkNotNullParameter(tables, "tables");
            int length = this.f15615c.length;
            if (length == 0) {
                setE = AbstractC7953V.m34364e();
            } else if (length == 1) {
                int length2 = tables.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        setE = AbstractC7953V.m34364e();
                        break;
                    } else {
                        if (StringsKt.m35022w(tables[i10], this.f15615c[0], true)) {
                            setE = this.f15616d;
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                Set setB = AbstractC7953V.m34361b();
                for (String str : tables) {
                    for (String str2 : this.f15615c) {
                        if (StringsKt.m35022w(str2, str, true)) {
                            setB.add(str2);
                        }
                    }
                }
                setE = AbstractC7953V.m34360a(setB);
            }
            if (setE.isEmpty()) {
                return;
            }
            this.f15613a.mo17424c(setE);
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Runnable {
        e() {
        }

        /* JADX INFO: renamed from: a */
        private final Set m17428a() throws IOException {
            C3870c c3870c = C3870c.this;
            Set setB = AbstractC7953V.m34361b();
            Cursor cursorM37294A = AbstractC8675q.m37294A(c3870c.m17404f(), new C9087a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (cursorM37294A.moveToNext()) {
                try {
                    setB.add(Integer.valueOf(cursorM37294A.getInt(0)));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(cursorM37294A, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.f30640a;
            AbstractC9148c.m39313a(cursorM37294A, null);
            Set setA = AbstractC7953V.m34360a(setB);
            if (setA.isEmpty()) {
                return setA;
            }
            if (C3870c.this.m17403e() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC9097k interfaceC9097kM17403e = C3870c.this.m17403e();
            if (interfaceC9097kM17403e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            interfaceC9097kM17403e.mo37276R();
            return setA;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set setE;
            C8661c c8661c;
            Lock lockM37306k = C3870c.this.m17404f().m37306k();
            lockM37306k.lock();
            try {
                try {
                    if (!C3870c.this.m17402d()) {
                        lockM37306k.unlock();
                        C8661c c8661c2 = C3870c.this.f15596f;
                        if (c8661c2 != null) {
                            c8661c2.m37237e();
                            return;
                        }
                        return;
                    }
                    if (!C3870c.this.m17406h().compareAndSet(true, false)) {
                        lockM37306k.unlock();
                        C8661c c8661c3 = C3870c.this.f15596f;
                        if (c8661c3 != null) {
                            c8661c3.m37237e();
                            return;
                        }
                        return;
                    }
                    if (C3870c.this.m17404f().m37312s()) {
                        lockM37306k.unlock();
                        C8661c c8661c4 = C3870c.this.f15596f;
                        if (c8661c4 != null) {
                            c8661c4.m37237e();
                            return;
                        }
                        return;
                    }
                    InterfaceC9093g interfaceC9093gMo37245D0 = C3870c.this.m17404f().m37308m().mo37245D0();
                    interfaceC9093gMo37245D0.mo37261u0();
                    try {
                        setE = m17428a();
                        interfaceC9093gMo37245D0.mo37258s0();
                        interfaceC9093gMo37245D0.mo37250J0();
                        lockM37306k.unlock();
                        c8661c = C3870c.this.f15596f;
                        if (c8661c != null) {
                            c8661c.m37237e();
                        }
                        if (setE.isEmpty()) {
                            return;
                        }
                        C8244b c8244bM17405g = C3870c.this.m17405g();
                        C3870c c3870c = C3870c.this;
                        synchronized (c8244bM17405g) {
                            try {
                                Iterator it = c3870c.m17405g().iterator();
                                while (it.hasNext()) {
                                    ((d) ((Map.Entry) it.next()).getValue()).m17426b(setE);
                                }
                                Unit unit = Unit.f30640a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        interfaceC9093gMo37245D0.mo37250J0();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    lockM37306k.unlock();
                    C8661c c8661c5 = C3870c.this.f15596f;
                    if (c8661c5 != null) {
                        c8661c5.m37237e();
                    }
                    throw th3;
                }
            } catch (SQLiteException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                setE = AbstractC7953V.m34364e();
                lockM37306k.unlock();
                c8661c = C3870c.this.f15596f;
                if (c8661c != null) {
                }
            } catch (IllegalStateException e11) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
                setE = AbstractC7953V.m34364e();
                lockM37306k.unlock();
                c8661c = C3870c.this.f15596f;
                if (c8661c != null) {
                }
            }
        }
    }

    public C3870c(AbstractC8675q database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f15591a = database;
        this.f15592b = shadowTablesMap;
        this.f15593c = viewTables;
        this.f15597g = new AtomicBoolean(false);
        this.f15600j = new b(tableNames.length);
        this.f15601k = new C8669k(database);
        this.f15602l = new C8244b();
        this.f15604n = new Object();
        this.f15605o = new Object();
        this.f15594d = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase2 = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.f15594d.put(lowerCase2, Integer.valueOf(i10));
            String str2 = (String) this.f15592b.get(tableNames[i10]);
            if (str2 != null) {
                Intrinsics.checkNotNullExpressionValue(US, "US");
                lowerCase = str2.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr[i10] = lowerCase2;
        }
        this.f15595e = strArr;
        for (Map.Entry entry : this.f15592b.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale US2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US2, "US");
            String lowerCase3 = str3.toLowerCase(US2);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.f15594d.containsKey(lowerCase3)) {
                String str4 = (String) entry.getKey();
                Intrinsics.checkNotNullExpressionValue(US2, "US");
                String lowerCase4 = str4.toLowerCase(US2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                Map map = this.f15594d;
                map.put(lowerCase4, AbstractC7944L.m34334j(map, lowerCase3));
            }
        }
        this.f15606p = new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m17397l() {
        synchronized (this.f15605o) {
            this.f15598h = false;
            this.f15600j.m17421d();
            InterfaceC9097k interfaceC9097k = this.f15599i;
            if (interfaceC9097k != null) {
                interfaceC9097k.close();
                Unit unit = Unit.f30640a;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private final String[] m17398o(String[] strArr) {
        Set setB = AbstractC7953V.m34361b();
        for (String str : strArr) {
            Map map = this.f15593c;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map map2 = this.f15593c;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String lowerCase2 = str.toLowerCase(US);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Object obj = map2.get(lowerCase2);
                Intrinsics.m34619d(obj);
                setB.addAll((Collection) obj);
            } else {
                setB.add(str);
            }
        }
        return (String[]) AbstractC7953V.m34360a(setB).toArray(new String[0]);
    }

    /* JADX INFO: renamed from: r */
    private final void m17399r(InterfaceC9093g interfaceC9093g, int i10) {
        interfaceC9093g.mo37251L("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f15595e[i10];
        for (String str2 : f15590r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + f15589q.m17417b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i10 + " AND invalidated = 0; END";
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            interfaceC9093g.mo37251L(str3);
        }
    }

    /* JADX INFO: renamed from: s */
    private final void m17400s(InterfaceC9093g interfaceC9093g, int i10) {
        String str = this.f15595e[i10];
        for (String str2 : f15590r) {
            String str3 = "DROP TRIGGER IF EXISTS " + f15589q.m17417b(str, str2);
            Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            interfaceC9093g.mo37251L(str3);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m17401c(c observer) {
        d dVar;
        Intrinsics.checkNotNullParameter(observer, "observer");
        String[] strArrM17398o = m17398o(observer.m17422a());
        ArrayList arrayList = new ArrayList(strArrM17398o.length);
        for (String str : strArrM17398o) {
            Map map = this.f15594d;
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = (Integer) map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] iArrS0 = CollectionsKt.m34261S0(arrayList);
        d dVar2 = new d(observer, iArrS0, strArrM17398o);
        synchronized (this.f15602l) {
            dVar = (d) this.f15602l.mo35287g(observer, dVar2);
        }
        if (dVar == null && this.f15600j.m17419b(Arrays.copyOf(iArrS0, iArrS0.length))) {
            m17414t();
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m17402d() {
        if (!this.f15591a.m37316y()) {
            return false;
        }
        if (!this.f15598h) {
            this.f15591a.m37308m().mo37245D0();
        }
        if (this.f15598h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC9097k m17403e() {
        return this.f15599i;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC8675q m17404f() {
        return this.f15591a;
    }

    /* JADX INFO: renamed from: g */
    public final C8244b m17405g() {
        return this.f15602l;
    }

    /* JADX INFO: renamed from: h */
    public final AtomicBoolean m17406h() {
        return this.f15597g;
    }

    /* JADX INFO: renamed from: i */
    public final Map m17407i() {
        return this.f15594d;
    }

    /* JADX INFO: renamed from: j */
    public final void m17408j(InterfaceC9093g database) {
        Intrinsics.checkNotNullParameter(database, "database");
        synchronized (this.f15605o) {
            if (this.f15598h) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.mo37251L("PRAGMA temp_store = MEMORY;");
            database.mo37251L("PRAGMA recursive_triggers='ON';");
            database.mo37251L("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            m17415u(database);
            this.f15599i = database.mo37252S("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.f15598h = true;
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m17409k(String... tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        synchronized (this.f15602l) {
            try {
                for (Map.Entry entry : this.f15602l) {
                    Intrinsics.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    d dVar = (d) entry.getValue();
                    if (!cVar.mo17423b()) {
                        dVar.m17427c(tables);
                    }
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m17410m() {
        if (this.f15597g.compareAndSet(false, true)) {
            C8661c c8661c = this.f15596f;
            if (c8661c != null) {
                c8661c.m37241j();
            }
            this.f15591a.m37309n().execute(this.f15606p);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m17411n(c observer) {
        d dVar;
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.f15602l) {
            dVar = (d) this.f15602l.mo35288i(observer);
        }
        if (dVar != null) {
            b bVar = this.f15600j;
            int[] iArrM17425a = dVar.m17425a();
            if (bVar.m17420c(Arrays.copyOf(iArrM17425a, iArrM17425a.length))) {
                m17414t();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m17412p(C8661c autoCloser) {
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f15596f = autoCloser;
        autoCloser.m37243l(new Runnable() { // from class: q0.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f32578a.m17397l();
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public final void m17413q(Context context, String name, Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        this.f15603m = new C3871d(context, name, serviceIntent, this, this.f15591a.m37309n());
    }

    /* JADX INFO: renamed from: t */
    public final void m17414t() {
        if (this.f15591a.m37316y()) {
            m17415u(this.f15591a.m37308m().mo37245D0());
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m17415u(InterfaceC9093g database) {
        Intrinsics.checkNotNullParameter(database, "database");
        if (database.mo37256j1()) {
            return;
        }
        try {
            Lock lockM37306k = this.f15591a.m37306k();
            lockM37306k.lock();
            try {
                synchronized (this.f15604n) {
                    try {
                        int[] iArrM17418a = this.f15600j.m17418a();
                        if (iArrM17418a != null) {
                            f15589q.m17416a(database);
                            try {
                                int length = iArrM17418a.length;
                                int i10 = 0;
                                int i11 = 0;
                                while (i10 < length) {
                                    int i12 = iArrM17418a[i10];
                                    int i13 = i11 + 1;
                                    if (i12 == 1) {
                                        m17399r(database, i11);
                                    } else if (i12 == 2) {
                                        m17400s(database, i11);
                                    }
                                    i10++;
                                    i11 = i13;
                                }
                                database.mo37258s0();
                                database.mo37250J0();
                                Unit unit = Unit.f30640a;
                            } catch (Throwable th) {
                                database.mo37250J0();
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                lockM37306k.unlock();
            } catch (Throwable th3) {
                lockM37306k.unlock();
                throw th3;
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        }
    }
}
