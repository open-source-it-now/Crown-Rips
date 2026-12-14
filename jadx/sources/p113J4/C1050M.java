package p113J4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;
import p017B4.AbstractC0159i;
import p017B4.AbstractC0165o;
import p017B4.C0158h;
import p053E4.C0518a;
import p053E4.C0519b;
import p053E4.C0520c;
import p053E4.C0521d;
import p053E4.C0522e;
import p053E4.C0523f;
import p065F4.AbstractC0616a;
import p125K4.C1221a;
import p125K4.InterfaceC1222b;
import p137L4.InterfaceC1310a;
import p149M4.AbstractC1525a;
import p632z4.C9486c;
import p632z4.EnumC9488e;

/* JADX INFO: renamed from: J4.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1050M implements InterfaceC1062d, InterfaceC1222b, InterfaceC1061c {

    /* JADX INFO: renamed from: f */
    private static final C9486c f3418f = C9486c.m40342b("proto");

    /* JADX INFO: renamed from: a */
    private final C1057U f3419a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1310a f3420b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1310a f3421c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1063e f3422d;

    /* JADX INFO: renamed from: e */
    private final Provider f3423e;

    /* JADX INFO: renamed from: J4.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J4.M$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {

        /* JADX INFO: renamed from: a */
        final String f3424a;

        /* JADX INFO: renamed from: b */
        final String f3425b;

        private c(String str, String str2) {
            this.f3424a = str;
            this.f3425b = str2;
        }
    }

    /* JADX INFO: renamed from: J4.M$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface d {
        /* JADX INFO: renamed from: a */
        Object mo4009a();
    }

    C1050M(InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, AbstractC1063e abstractC1063e, C1057U c1057u, Provider provider) {
        this.f3419a = c1057u;
        this.f3420b = interfaceC1310a;
        this.f3421c = interfaceC1310a2;
        this.f3422d = abstractC1063e;
        this.f3423e = provider;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ SQLiteDatabase m4010A(Throwable th) {
        throw new C1221a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ Object m4011B(C1050M c1050m, Cursor cursor) {
        c1050m.getClass();
        while (cursor.moveToNext()) {
            c1050m.mo4065h(cursor.getInt(0), C0520c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ byte[] m4012C0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            byte[] bArr2 = (byte[]) arrayList.get(i10);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ Object m4013F(final C1050M c1050m, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c1050m.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        m4046k2(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: J4.u
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4051v(this.f3479a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: renamed from: H1 */
    public static /* synthetic */ Object m4014H1(String str, C0520c.b bVar, long j10, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) m4046k2(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: J4.y
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j10));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    /* JADX INFO: renamed from: I1 */
    public static /* synthetic */ Object m4015I1(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: renamed from: J1 */
    public static /* synthetic */ Integer m4016J1(final C1050M c1050m, long j10, SQLiteDatabase sQLiteDatabase) {
        c1050m.getClass();
        String[] strArr = {String.valueOf(j10)};
        m4046k2(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: J4.r
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4011B(this.f3474a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: renamed from: K1 */
    public static /* synthetic */ Object m4017K1(C1050M c1050m, List list, AbstractC0165o abstractC0165o, Cursor cursor) {
        c1050m.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            boolean z10 = cursor.getInt(7) != 0;
            AbstractC0159i.a aVarMo638k = AbstractC0159i.m666a().mo637j(cursor.getString(1)).mo636i(cursor.getLong(2)).mo638k(cursor.getLong(3));
            if (z10) {
                aVarMo638k.mo635h(new C0158h(m4042i2(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarMo638k.mo635h(new C0158h(m4042i2(cursor.getString(4)), c1050m.m4040g2(j10)));
            }
            if (!cursor.isNull(6)) {
                aVarMo638k.mo634g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(AbstractC1069k.m4119a(j10, abstractC0165o, aVarMo638k.mo631d()));
        }
        return null;
    }

    /* JADX INFO: renamed from: L1 */
    public static /* synthetic */ Object m4018L1(C1050M c1050m, SQLiteDatabase sQLiteDatabase) {
        c1050m.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c1050m.f3420b.mo4911a()).execute();
        return null;
    }

    /* JADX INFO: renamed from: M1 */
    public static /* synthetic */ C0518a m4019M1(final C1050M c1050m, String str, final Map map, final C0518a.a aVar, SQLiteDatabase sQLiteDatabase) {
        c1050m.getClass();
        return (C0518a) m4046k2(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: J4.A
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4037f1(this.f3405a, map, aVar, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: N1 */
    public static /* synthetic */ Long m4020N1(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: renamed from: O1 */
    public static /* synthetic */ C0523f m4021O1(final long j10, SQLiteDatabase sQLiteDatabase) {
        return (C0523f) m4046k2(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: J4.D
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4043j(j10, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: P1 */
    private C0520c.b m4022P1(int i10) {
        C0520c.b bVar = C0520c.b.REASON_UNKNOWN;
        if (i10 == bVar.getNumber()) {
            return bVar;
        }
        C0520c.b bVar2 = C0520c.b.MESSAGE_TOO_OLD;
        if (i10 == bVar2.getNumber()) {
            return bVar2;
        }
        C0520c.b bVar3 = C0520c.b.CACHE_FULL;
        if (i10 == bVar3.getNumber()) {
            return bVar3;
        }
        C0520c.b bVar4 = C0520c.b.PAYLOAD_TOO_BIG;
        if (i10 == bVar4.getNumber()) {
            return bVar4;
        }
        C0520c.b bVar5 = C0520c.b.MAX_RETRIES_REACHED;
        if (i10 == bVar5.getNumber()) {
            return bVar5;
        }
        C0520c.b bVar6 = C0520c.b.INVALID_PAYLOD;
        if (i10 == bVar6.getNumber()) {
            return bVar6;
        }
        C0520c.b bVar7 = C0520c.b.SERVER_ERROR;
        if (i10 == bVar7.getNumber()) {
            return bVar7;
        }
        AbstractC0616a.m2528a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return bVar;
    }

    /* JADX INFO: renamed from: Q1 */
    private void m4023Q1(final SQLiteDatabase sQLiteDatabase) {
        m4041h2(new d() { // from class: J4.l
            @Override // p113J4.C1050M.d
            /* JADX INFO: renamed from: a */
            public final Object mo4009a() {
                return C1050M.m4047m1(sQLiteDatabase);
            }
        }, new b() { // from class: J4.w
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4052v1((Throwable) obj);
            }
        });
    }

    /* JADX INFO: renamed from: R1 */
    private long m4024R1(SQLiteDatabase sQLiteDatabase, AbstractC0165o abstractC0165o) {
        Long lM4031Y1 = m4031Y1(sQLiteDatabase, abstractC0165o);
        if (lM4031Y1 != null) {
            return lM4031Y1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", abstractC0165o.mo650b());
        contentValues.put("priority", Integer.valueOf(AbstractC1525a.m5784a(abstractC0165o.mo652d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (abstractC0165o.mo651c() != null) {
            contentValues.put("extras", Base64.encodeToString(abstractC0165o.mo651c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ Boolean m4025U(C1050M c1050m, AbstractC0165o abstractC0165o, SQLiteDatabase sQLiteDatabase) {
        Long lM4031Y1 = c1050m.m4031Y1(sQLiteDatabase, abstractC0165o);
        return lM4031Y1 == null ? Boolean.FALSE : (Boolean) m4046k2(c1050m.m4056T1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM4031Y1.toString()}), new b() { // from class: J4.t
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: renamed from: U1 */
    private C0519b m4026U1() {
        return C0519b.m2086b().m2089b(C0522e.m2102c().m2106b(m4055S1()).m2107c(AbstractC1063e.f3457a.mo4089f()).m2105a()).m2088a();
    }

    /* JADX INFO: renamed from: V1 */
    private long m4027V1() {
        return m4056T1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* JADX INFO: renamed from: W1 */
    private long m4028W1() {
        return m4056T1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* JADX INFO: renamed from: X1 */
    private C0523f m4029X1() {
        final long jMo4911a = this.f3420b.mo4911a();
        return (C0523f) m4058Z1(new b() { // from class: J4.C
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4021O1(jMo4911a, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ List m4030Y0(SQLiteDatabase sQLiteDatabase) {
        return (List) m4046k2(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: J4.J
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4049p((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: Y1 */
    private Long m4031Y1(SQLiteDatabase sQLiteDatabase, AbstractC0165o abstractC0165o) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(abstractC0165o.mo650b(), String.valueOf(AbstractC1525a.m5784a(abstractC0165o.mo652d()))));
        if (abstractC0165o.mo651c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(abstractC0165o.mo651c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) m4046k2(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: J4.x
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4050q1((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a2 */
    private boolean m4032a2() {
        return m4027V1() * m4028W1() >= this.f3422d.mo4089f();
    }

    /* JADX INFO: renamed from: b2 */
    private List m4033b2(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC1069k abstractC1069k = (AbstractC1069k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC1069k.mo4097c()))) {
                AbstractC0159i.a aVarM671l = abstractC1069k.mo4096b().m671l();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC1069k.mo4097c()))) {
                    aVarM671l.m674c(cVar.f3424a, cVar.f3425b);
                }
                listIterator.set(AbstractC1069k.m4119a(abstractC1069k.mo4097c(), abstractC1069k.mo4098d(), aVarM671l.mo631d()));
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: c2 */
    private List m4034c2(SQLiteDatabase sQLiteDatabase, final AbstractC0165o abstractC0165o, int i10) {
        final ArrayList arrayList = new ArrayList();
        Long lM4031Y1 = m4031Y1(sQLiteDatabase, abstractC0165o);
        if (lM4031Y1 == null) {
            return arrayList;
        }
        m4046k2(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lM4031Y1.toString()}, null, null, null, String.valueOf(i10)), new b() { // from class: J4.v
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4017K1(this.f3480a, arrayList, abstractC0165o, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: d2 */
    private Map m4035d2(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(((AbstractC1069k) list.get(i10)).mo4097c());
            if (i10 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        m4046k2(sQLiteDatabase.query("event_metadata", new String[]{"event_id", AppMeasurementSdk.ConditionalUserProperty.NAME, "value"}, sb2.toString(), null, null, null, null), new b() { // from class: J4.z
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4015I1(map, (Cursor) obj);
            }
        });
        return map;
    }

    /* JADX INFO: renamed from: e2 */
    private static byte[] m4036e2(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* JADX INFO: renamed from: f1 */
    public static /* synthetic */ C0518a m4037f1(C1050M c1050m, Map map, C0518a.a aVar, Cursor cursor) {
        c1050m.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            C0520c.b bVarM4022P1 = c1050m.m4022P1(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(C0520c.m2090c().m2095c(bVarM4022P1).m2094b(j10).m2093a());
        }
        c1050m.m4038f2(aVar, map);
        aVar.m2085e(c1050m.m4029X1());
        aVar.m2084d(c1050m.m4026U1());
        aVar.m2083c((String) c1050m.f3423e.get());
        return aVar.m2082b();
    }

    /* JADX INFO: renamed from: f2 */
    private void m4038f2(C0518a.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.m2081a(C0521d.m2096c().m2101c((String) entry.getKey()).m2100b((List) entry.getValue()).m2099a());
        }
    }

    /* JADX INFO: renamed from: g2 */
    private byte[] m4040g2(long j10) {
        return (byte[]) m4046k2(m4056T1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new b() { // from class: J4.B
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4012C0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: h2 */
    private Object m4041h2(d dVar, b bVar) {
        long jMo4911a = this.f3421c.mo4911a();
        while (true) {
            try {
                return dVar.mo4009a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f3421c.mo4911a() >= ((long) this.f3422d.mo4085b()) + jMo4911a) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: i2 */
    private static C9486c m4042i2(String str) {
        return str == null ? f3418f : C9486c.m40342b(str);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ C0523f m4043j(long j10, Cursor cursor) {
        cursor.moveToNext();
        return C0523f.m2108c().m2113c(cursor.getLong(0)).m2112b(j10).m2111a();
    }

    /* JADX INFO: renamed from: j2 */
    private static String m4044j2(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((AbstractC1069k) it.next()).mo4097c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ Long m4045k1(C1050M c1050m, AbstractC0159i abstractC0159i, AbstractC0165o abstractC0165o, SQLiteDatabase sQLiteDatabase) {
        if (c1050m.m4032a2()) {
            c1050m.mo4065h(1L, C0520c.b.CACHE_FULL, abstractC0159i.mo629j());
            return -1L;
        }
        long jM4024R1 = c1050m.m4024R1(sQLiteDatabase, abstractC0165o);
        int iMo4088e = c1050m.f3422d.mo4088e();
        byte[] bArrM664a = abstractC0159i.mo627e().m664a();
        boolean z10 = bArrM664a.length <= iMo4088e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM4024R1));
        contentValues.put("transport_name", abstractC0159i.mo629j());
        contentValues.put("timestamp_ms", Long.valueOf(abstractC0159i.mo628f()));
        contentValues.put("uptime_ms", Long.valueOf(abstractC0159i.mo630k()));
        contentValues.put("payload_encoding", abstractC0159i.mo627e().m665b().m40343a());
        contentValues.put("code", abstractC0159i.mo626d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? bArrM664a : new byte[0]);
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z10) {
            int iCeil = (int) Math.ceil(((double) bArrM664a.length) / ((double) iMo4088e));
            for (int i10 = 1; i10 <= iCeil; i10++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM664a, (i10 - 1) * iMo4088e, Math.min(i10 * iMo4088e, bArrM664a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : abstractC0159i.m670i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: renamed from: k2 */
    static Object m4046k2(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: m1 */
    public static /* synthetic */ Object m4047m1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ List m4048o(C1050M c1050m, AbstractC0165o abstractC0165o, SQLiteDatabase sQLiteDatabase) {
        List listM4034c2 = c1050m.m4034c2(sQLiteDatabase, abstractC0165o, c1050m.f3422d.mo4087d());
        for (EnumC9488e enumC9488e : EnumC9488e.values()) {
            if (enumC9488e != abstractC0165o.mo652d()) {
                int iMo4087d = c1050m.f3422d.mo4087d() - listM4034c2.size();
                if (iMo4087d <= 0) {
                    break;
                }
                listM4034c2.addAll(c1050m.m4034c2(sQLiteDatabase, abstractC0165o.m685f(enumC9488e), iMo4087d));
            }
        }
        return c1050m.m4033b2(listM4034c2, c1050m.m4035d2(sQLiteDatabase, listM4034c2));
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ List m4049p(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(AbstractC0165o.m683a().mo654b(cursor.getString(1)).mo656d(AbstractC1525a.m5785b(cursor.getInt(2))).mo655c(m4036e2(cursor.getString(3))).mo653a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q1 */
    public static /* synthetic */ Long m4050q1(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Object m4051v(C1050M c1050m, Cursor cursor) {
        c1050m.getClass();
        while (cursor.moveToNext()) {
            c1050m.mo4065h(cursor.getInt(0), C0520c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: v1 */
    public static /* synthetic */ Object m4052v1(Throwable th) {
        throw new C1221a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: renamed from: x0 */
    public static /* synthetic */ Object m4053x0(long j10, AbstractC0165o abstractC0165o, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{abstractC0165o.mo650b(), String.valueOf(AbstractC1525a.m5784a(abstractC0165o.mo652d()))}) < 1) {
            contentValues.put("backend_name", abstractC0165o.mo650b());
            contentValues.put("priority", Integer.valueOf(AbstractC1525a.m5784a(abstractC0165o.mo652d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: G */
    public void mo4054G(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            m4056T1().compileStatement("DELETE FROM events WHERE _id in " + m4044j2(iterable)).execute();
        }
    }

    /* JADX INFO: renamed from: S1 */
    long m4055S1() {
        return m4027V1() * m4028W1();
    }

    /* JADX INFO: renamed from: T1 */
    SQLiteDatabase m4056T1() {
        final C1057U c1057u = this.f3419a;
        Objects.requireNonNull(c1057u);
        return (SQLiteDatabase) m4041h2(new d() { // from class: J4.E
            @Override // p113J4.C1050M.d
            /* JADX INFO: renamed from: a */
            public final Object mo4009a() {
                return c1057u.getWritableDatabase();
            }
        }, new b() { // from class: J4.F
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4010A((Throwable) obj);
            }
        });
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: W */
    public AbstractC1069k mo4057W(final AbstractC0165o abstractC0165o, final AbstractC0159i abstractC0159i) {
        AbstractC0616a.m2529b("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", abstractC0165o.mo652d(), abstractC0159i.mo629j(), abstractC0165o.mo650b());
        long jLongValue = ((Long) m4058Z1(new b() { // from class: J4.m
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4045k1(this.f3463a, abstractC0159i, abstractC0165o, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC1069k.m4119a(jLongValue, abstractC0165o, abstractC0159i);
    }

    /* JADX INFO: renamed from: Z1 */
    Object m4058Z1(b bVar) {
        SQLiteDatabase sQLiteDatabaseM4056T1 = m4056T1();
        sQLiteDatabaseM4056T1.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseM4056T1);
            sQLiteDatabaseM4056T1.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM4056T1.endTransaction();
        }
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: a0 */
    public void mo4059a0(final AbstractC0165o abstractC0165o, final long j10) {
        m4058Z1(new b() { // from class: J4.o
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4053x0(j10, abstractC0165o, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: b1 */
    public long mo4060b1(AbstractC0165o abstractC0165o) {
        return ((Long) m4046k2(m4056T1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC0165o.mo650b(), String.valueOf(AbstractC1525a.m5784a(abstractC0165o.mo652d()))}), new b() { // from class: J4.H
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4020N1((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p125K4.InterfaceC1222b
    /* JADX INFO: renamed from: c */
    public Object mo4061c(InterfaceC1222b.a aVar) {
        SQLiteDatabase sQLiteDatabaseM4056T1 = m4056T1();
        m4023Q1(sQLiteDatabaseM4056T1);
        try {
            Object objExecute = aVar.execute();
            sQLiteDatabaseM4056T1.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseM4056T1.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3419a.close();
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: f */
    public int mo4062f() {
        final long jMo4911a = this.f3420b.mo4911a() - this.f3422d.mo4086c();
        return ((Integer) m4058Z1(new b() { // from class: J4.I
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4016J1(this.f3411a, jMo4911a, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p113J4.InterfaceC1061c
    /* JADX INFO: renamed from: g */
    public void mo4063g() {
        m4058Z1(new b() { // from class: J4.p
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4018L1(this.f3470a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: g0 */
    public Iterable mo4064g0() {
        return (Iterable) m4058Z1(new b() { // from class: J4.G
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4030Y0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p113J4.InterfaceC1061c
    /* JADX INFO: renamed from: h */
    public void mo4065h(final long j10, final C0520c.b bVar, final String str) {
        m4058Z1(new b() { // from class: J4.q
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4014H1(str, bVar, j10, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p113J4.InterfaceC1061c
    /* JADX INFO: renamed from: i */
    public C0518a mo4066i() {
        final C0518a.a aVarM2075e = C0518a.m2075e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C0518a) m4058Z1(new b() { // from class: J4.s
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4019M1(this.f3475a, str, map, aVarM2075e, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: j0 */
    public boolean mo4067j0(final AbstractC0165o abstractC0165o) {
        return ((Boolean) m4058Z1(new b() { // from class: J4.n
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4025U(this.f3466a, abstractC0165o, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: w1 */
    public void mo4068w1(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m4044j2(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m4058Z1(new b() { // from class: J4.K
                @Override // p113J4.C1050M.b
                public final Object apply(Object obj) {
                    return C1050M.m4013F(this.f3413a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p113J4.InterfaceC1062d
    /* JADX INFO: renamed from: z1 */
    public Iterable mo4069z1(final AbstractC0165o abstractC0165o) {
        return (Iterable) m4058Z1(new b() { // from class: J4.L
            @Override // p113J4.C1050M.b
            public final Object apply(Object obj) {
                return C1050M.m4048o(this.f3416a, abstractC0165o, (SQLiteDatabase) obj);
            }
        });
    }
}
