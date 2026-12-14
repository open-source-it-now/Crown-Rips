package p577v0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p565u0.C9088b;
import p565u0.C9090d;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;
import p589w0.C9285a;

/* JADX INFO: renamed from: v0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9198d implements InterfaceC9094h {

    /* JADX INFO: renamed from: n */
    public static final a f34529n = new a(null);

    /* JADX INFO: renamed from: a */
    private final Context f34530a;

    /* JADX INFO: renamed from: b */
    private final String f34531b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC9094h.a f34532c;

    /* JADX INFO: renamed from: d */
    private final boolean f34533d;

    /* JADX INFO: renamed from: e */
    private final boolean f34534e;

    /* JADX INFO: renamed from: f */
    private final Lazy f34535f;

    /* JADX INFO: renamed from: i */
    private boolean f34536i;

    /* JADX INFO: renamed from: v0.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private C9197c f34537a;

        public b(C9197c c9197c) {
            this.f34537a = c9197c;
        }

        /* JADX INFO: renamed from: a */
        public final C9197c m39503a() {
            return this.f34537a;
        }

        /* JADX INFO: renamed from: b */
        public final void m39504b(C9197c c9197c) {
            this.f34537a = c9197c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: n */
        public static final C9646c f34538n = new C9646c(null);

        /* JADX INFO: renamed from: a */
        private final Context f34539a;

        /* JADX INFO: renamed from: b */
        private final b f34540b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC9094h.a f34541c;

        /* JADX INFO: renamed from: d */
        private final boolean f34542d;

        /* JADX INFO: renamed from: e */
        private boolean f34543e;

        /* JADX INFO: renamed from: f */
        private final C9285a f34544f;

        /* JADX INFO: renamed from: i */
        private boolean f34545i;

        /* JADX INFO: renamed from: v0.d$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class a extends RuntimeException {

            /* JADX INFO: renamed from: a */
            private final b f34546a;

            /* JADX INFO: renamed from: b */
            private final Throwable f34547b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b callbackName, Throwable cause) {
                super(cause);
                Intrinsics.checkNotNullParameter(callbackName, "callbackName");
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.f34546a = callbackName;
                this.f34547b = cause;
            }

            /* JADX INFO: renamed from: a */
            public final b m39511a() {
                return this.f34546a;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.f34547b;
            }
        }

        /* JADX INFO: renamed from: v0.d$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* JADX INFO: renamed from: v0.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9646c {
            public /* synthetic */ C9646c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final C9197c m39513a(b refHolder, SQLiteDatabase sqLiteDatabase) {
                Intrinsics.checkNotNullParameter(refHolder, "refHolder");
                Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                C9197c c9197cM39503a = refHolder.m39503a();
                if (c9197cM39503a != null && c9197cM39503a.m39494h(sqLiteDatabase)) {
                    return c9197cM39503a;
                }
                C9197c c9197c = new C9197c(sqLiteDatabase);
                refHolder.m39504b(c9197c);
                return c9197c;
            }

            private C9646c() {
            }
        }

        /* JADX INFO: renamed from: v0.d$c$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f34554a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f34554a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b dbRef, final InterfaceC9094h.a callback, boolean z10) {
            String string;
            super(context, str, null, callback.f34203a, new DatabaseErrorHandler() { // from class: v0.e
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    C9198d.c.m39506g(callback, dbRef, sQLiteDatabase);
                }
            });
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dbRef, "dbRef");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f34539a = context;
            this.f34540b = dbRef;
            this.f34541c = callback;
            this.f34542d = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            } else {
                string = str;
            }
            this.f34544f = new C9285a(string, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final void m39506g(InterfaceC9094h.a callback, b dbRef, SQLiteDatabase dbObj) {
            Intrinsics.checkNotNullParameter(callback, "$callback");
            Intrinsics.checkNotNullParameter(dbRef, "$dbRef");
            C9646c c9646c = f34538n;
            Intrinsics.checkNotNullExpressionValue(dbObj, "dbObj");
            callback.m39122c(c9646c.m39513a(dbRef, dbObj));
        }

        /* JADX INFO: renamed from: j */
        private final SQLiteDatabase m39507j(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                Intrinsics.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            Intrinsics.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        /* JADX INFO: renamed from: o */
        private final SQLiteDatabase m39508o(boolean z10) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.f34545i;
            if (databaseName != null && !z11 && (parentFile = this.f34539a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return m39507j(z10);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return m39507j(z10);
                } catch (Throwable th) {
                    super.close();
                    if (th instanceof a) {
                        a aVar = th;
                        Throwable cause = aVar.getCause();
                        int i10 = d.f34554a[aVar.m39511a().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || !(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                    } else if (!(th instanceof SQLiteException) || databaseName == null || !this.f34542d) {
                        throw th;
                    }
                    this.f34539a.deleteDatabase(databaseName);
                    try {
                        return m39507j(z10);
                    } catch (a e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                C9285a.m39777c(this.f34544f, false, 1, null);
                super.close();
                this.f34540b.m39504b(null);
                this.f34545i = false;
            } finally {
                this.f34544f.m39779d();
            }
        }

        /* JADX INFO: renamed from: h */
        public final InterfaceC9093g m39509h(boolean z10) {
            InterfaceC9093g interfaceC9093gM39510i;
            try {
                this.f34544f.m39778b((this.f34545i || getDatabaseName() == null) ? false : true);
                this.f34543e = false;
                SQLiteDatabase sQLiteDatabaseM39508o = m39508o(z10);
                if (this.f34543e) {
                    close();
                    interfaceC9093gM39510i = m39509h(z10);
                } else {
                    interfaceC9093gM39510i = m39510i(sQLiteDatabaseM39508o);
                }
                return interfaceC9093gM39510i;
            } finally {
                this.f34544f.m39779d();
            }
        }

        /* JADX INFO: renamed from: i */
        public final C9197c m39510i(SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            return f34538n.m39513a(this.f34540b, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.f34543e && this.f34541c.f34203a != db2.getVersion()) {
                db2.setMaxSqlCacheSize(1);
            }
            try {
                this.f34541c.mo37346b(m39510i(db2));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f34541c.mo37347d(m39510i(sqLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            this.f34543e = true;
            try {
                this.f34541c.mo37348e(m39510i(db2), i10, i11);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            if (!this.f34543e) {
                try {
                    this.f34541c.mo37349f(m39510i(db2));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.f34545i = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            this.f34543e = true;
            try {
                this.f34541c.mo37350g(m39510i(sqLiteDatabase), i10, i11);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    /* JADX INFO: renamed from: v0.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8033o implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            c cVar;
            if (C9198d.this.f34531b == null || !C9198d.this.f34533d) {
                cVar = new c(C9198d.this.f34530a, C9198d.this.f34531b, new b(null), C9198d.this.f34532c, C9198d.this.f34534e);
            } else {
                cVar = new c(C9198d.this.f34530a, new File(C9090d.m39117a(C9198d.this.f34530a), C9198d.this.f34531b).getAbsolutePath(), new b(null), C9198d.this.f34532c, C9198d.this.f34534e);
            }
            C9088b.m39114d(cVar, C9198d.this.f34536i);
            return cVar;
        }
    }

    public C9198d(Context context, String str, InterfaceC9094h.a callback, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f34530a = context;
        this.f34531b = str;
        this.f34532c = callback;
        this.f34533d = z10;
        this.f34534e = z11;
        this.f34535f = AbstractC8202g.m35228a(new d());
    }

    /* JADX INFO: renamed from: p */
    private final c m39502p() {
        return (c) this.f34535f.getValue();
    }

    @Override // p565u0.InterfaceC9094h
    /* JADX INFO: renamed from: D0 */
    public InterfaceC9093g mo37245D0() {
        return m39502p().m39509h(true);
    }

    @Override // p565u0.InterfaceC9094h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f34535f.mo34228d()) {
            m39502p().close();
        }
    }

    @Override // p565u0.InterfaceC9094h
    public String getDatabaseName() {
        return this.f34531b;
    }

    @Override // p565u0.InterfaceC9094h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f34535f.mo34228d()) {
            C9088b.m39114d(m39502p(), z10);
        }
        this.f34536i = z10;
    }
}
