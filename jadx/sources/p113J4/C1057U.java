package p113J4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: J4.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C1057U extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c */
    private static final String f3431c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: d */
    static int f3432d = 5;

    /* JADX INFO: renamed from: e */
    private static final a f3433e;

    /* JADX INFO: renamed from: f */
    private static final a f3434f;

    /* JADX INFO: renamed from: i */
    private static final a f3435i;

    /* JADX INFO: renamed from: n */
    private static final a f3436n;

    /* JADX INFO: renamed from: o */
    private static final a f3437o;

    /* JADX INFO: renamed from: p */
    private static final List f3438p;

    /* JADX INFO: renamed from: a */
    private final int f3439a;

    /* JADX INFO: renamed from: b */
    private boolean f3440b;

    /* JADX INFO: renamed from: J4.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4073a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: J4.O
            @Override // p113J4.C1057U.a
            /* JADX INFO: renamed from: a */
            public final void mo4073a(SQLiteDatabase sQLiteDatabase) {
                C1057U.m4074c(sQLiteDatabase);
            }
        };
        f3433e = aVar;
        a aVar2 = new a() { // from class: J4.P
            @Override // p113J4.C1057U.a
            /* JADX INFO: renamed from: a */
            public final void mo4073a(SQLiteDatabase sQLiteDatabase) {
                C1057U.m4077i(sQLiteDatabase);
            }
        };
        f3434f = aVar2;
        a aVar3 = new a() { // from class: J4.Q
            @Override // p113J4.C1057U.a
            /* JADX INFO: renamed from: a */
            public final void mo4073a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f3435i = aVar3;
        a aVar4 = new a() { // from class: J4.S
            @Override // p113J4.C1057U.a
            /* JADX INFO: renamed from: a */
            public final void mo4073a(SQLiteDatabase sQLiteDatabase) {
                C1057U.m4078j(sQLiteDatabase);
            }
        };
        f3436n = aVar4;
        a aVar5 = new a() { // from class: J4.T
            @Override // p113J4.C1057U.a
            /* JADX INFO: renamed from: a */
            public final void mo4073a(SQLiteDatabase sQLiteDatabase) {
                C1057U.m4076h(sQLiteDatabase);
            }
        };
        f3437o = aVar5;
        f3438p = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    C1057U(Context context, String str, int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f3440b = false;
        this.f3439a = i10;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m4074c(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m4076h(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f3431c);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m4077i(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m4078j(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    /* JADX INFO: renamed from: o */
    private void m4079o(SQLiteDatabase sQLiteDatabase) {
        if (this.f3440b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* JADX INFO: renamed from: p */
    private void m4080p(SQLiteDatabase sQLiteDatabase, int i10) {
        m4079o(sQLiteDatabase);
        m4081v(sQLiteDatabase, 0, i10);
    }

    /* JADX INFO: renamed from: v */
    private void m4081v(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        List list = f3438p;
        if (i11 <= list.size()) {
            while (i10 < i11) {
                ((a) f3438p.get(i10)).mo4073a(sQLiteDatabase);
                i10++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i10 + " to " + i11 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f3440b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m4080p(sQLiteDatabase, this.f3439a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        m4080p(sQLiteDatabase, i11);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m4079o(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        m4079o(sQLiteDatabase);
        m4081v(sQLiteDatabase, i10, i11);
    }
}
