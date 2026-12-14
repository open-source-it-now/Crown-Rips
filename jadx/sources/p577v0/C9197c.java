package p577v0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import java.util.List;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p565u0.C9087a;
import p565u0.C9088b;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9096j;
import p565u0.InterfaceC9097k;
import p610x8.InterfaceC9351o;

/* JADX INFO: renamed from: v0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9197c implements InterfaceC9093g {

    /* JADX INFO: renamed from: b */
    public static final a f34524b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final String[] f34525c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: d */
    private static final String[] f34526d = new String[0];

    /* JADX INFO: renamed from: a */
    private final SQLiteDatabase f34527a;

    /* JADX INFO: renamed from: v0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: v0.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements InterfaceC9351o {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC9096j f34528a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC9096j interfaceC9096j) {
            super(4);
            this.f34528a = interfaceC9096j;
        }

        @Override // p610x8.InterfaceC9351o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteCursor mo2884n(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            InterfaceC9096j interfaceC9096j = this.f34528a;
            Intrinsics.m34619d(sQLiteQuery);
            interfaceC9096j.mo37354c(new C9201g(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public C9197c(SQLiteDatabase delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f34527a = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Cursor m39492i(InterfaceC9351o tmp0, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (Cursor) tmp0.mo2884n(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Cursor m39493j(InterfaceC9096j query, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(query, "$query");
        Intrinsics.m34619d(sQLiteQuery);
        query.mo37354c(new C9201g(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: D */
    public void mo37247D() {
        this.f34527a.beginTransaction();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: F0 */
    public Cursor mo37248F0(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return mo37253V0(new C9087a(query));
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: H */
    public List mo37249H() {
        return this.f34527a.getAttachedDbs();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: J0 */
    public void mo37250J0() {
        this.f34527a.endTransaction();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: L */
    public void mo37251L(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        this.f34527a.execSQL(sql);
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: S */
    public InterfaceC9097k mo37252S(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f34527a.compileStatement(sql);
        Intrinsics.checkNotNullExpressionValue(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new C9202h(sQLiteStatementCompileStatement);
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: V0 */
    public Cursor mo37253V0(InterfaceC9096j query) {
        Intrinsics.checkNotNullParameter(query, "query");
        final b bVar = new b(query);
        Cursor cursorRawQueryWithFactory = this.f34527a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: v0.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C9197c.m39492i(bVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, query.mo37355g(), f34526d, null);
        Intrinsics.checkNotNullExpressionValue(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34527a.close();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: e0 */
    public Cursor mo37255e0(final InterfaceC9096j query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        SQLiteDatabase sQLiteDatabase = this.f34527a;
        String strMo37355g = query.mo37355g();
        String[] strArr = f34526d;
        Intrinsics.m34619d(cancellationSignal);
        return C9088b.m39113c(sQLiteDatabase, strMo37355g, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: v0.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C9197c.m39493j(query, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final boolean m39494h(SQLiteDatabase sqLiteDatabase) {
        Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        return Intrinsics.m34617b(this.f34527a, sqLiteDatabase);
    }

    @Override // p565u0.InterfaceC9093g
    public boolean isOpen() {
        return this.f34527a.isOpen();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: j1 */
    public boolean mo37256j1() {
        return this.f34527a.inTransaction();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: r1 */
    public boolean mo37257r1() {
        return C9088b.m39112b(this.f34527a);
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: s0 */
    public void mo37258s0() {
        this.f34527a.setTransactionSuccessful();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: t */
    public String mo37259t() {
        return this.f34527a.getPath();
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: t0 */
    public void mo37260t0(String sql, Object[] bindArgs) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        this.f34527a.execSQL(sql, bindArgs);
    }

    @Override // p565u0.InterfaceC9093g
    /* JADX INFO: renamed from: u0 */
    public void mo37261u0() {
        this.f34527a.beginTransactionNonExclusive();
    }
}
