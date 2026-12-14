package p516q0;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p565u0.C9089c;
import p565u0.C9091e;
import p565u0.C9092f;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;
import p565u0.InterfaceC9096j;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: q0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8662d implements InterfaceC9094h, InterfaceC8665g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC9094h f32531a;

    /* JADX INFO: renamed from: b */
    public final C8661c f32532b;

    /* JADX INFO: renamed from: c */
    private final a f32533c;

    /* JADX INFO: renamed from: q0.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC9093g {

        /* JADX INFO: renamed from: a */
        private final C8661c f32534a;

        /* JADX INFO: renamed from: q0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9633a extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final C9633a f32535a = new C9633a();

            C9633a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List invoke(InterfaceC9093g obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mo37249H();
            }
        }

        /* JADX INFO: renamed from: q0.d$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f32536a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str) {
                super(1);
                this.f32536a = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC9093g db2) {
                Intrinsics.checkNotNullParameter(db2, "db");
                db2.mo37251L(this.f32536a);
                return null;
            }
        }

        /* JADX INFO: renamed from: q0.d$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f32537a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object[] f32538b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr) {
                super(1);
                this.f32537a = str;
                this.f32538b = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC9093g db2) {
                Intrinsics.checkNotNullParameter(db2, "db");
                db2.mo37260t0(this.f32537a, this.f32538b);
                return null;
            }
        }

        /* JADX INFO: renamed from: q0.d$a$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        /* synthetic */ class d extends AbstractC8029k implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final d f32539a = new d();

            d() {
                super(1, InterfaceC9093g.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(InterfaceC9093g p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                return Boolean.valueOf(p10.mo37256j1());
            }
        }

        /* JADX INFO: renamed from: q0.d$a$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class e extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final e f32540a = new e();

            e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(InterfaceC9093g db2) {
                Intrinsics.checkNotNullParameter(db2, "db");
                return Boolean.valueOf(db2.mo37257r1());
            }
        }

        /* JADX INFO: renamed from: q0.d$a$f */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class f extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final f f32541a = new f();

            f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(InterfaceC9093g obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.mo37259t();
            }
        }

        /* JADX INFO: renamed from: q0.d$a$g */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class g extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final g f32542a = new g();

            g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC9093g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        }

        public a(C8661c autoCloser) {
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f32534a = autoCloser;
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: D */
        public void mo37247D() {
            try {
                this.f32534a.m37241j().mo37247D();
            } catch (Throwable th) {
                this.f32534a.m37237e();
                throw th;
            }
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: F0 */
        public Cursor mo37248F0(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.f32534a.m37241j().mo37248F0(query), this.f32534a);
            } catch (Throwable th) {
                this.f32534a.m37237e();
                throw th;
            }
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: H */
        public List mo37249H() {
            return (List) this.f32534a.m37238g(C9633a.f32535a);
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: J0 */
        public void mo37250J0() {
            if (this.f32534a.m37239h() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                InterfaceC9093g interfaceC9093gM37239h = this.f32534a.m37239h();
                Intrinsics.m34619d(interfaceC9093gM37239h);
                interfaceC9093gM37239h.mo37250J0();
            } finally {
                this.f32534a.m37237e();
            }
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: L */
        public void mo37251L(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            this.f32534a.m37238g(new b(sql));
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: S */
        public InterfaceC9097k mo37252S(String sql) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            return new b(sql, this.f32534a);
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: V0 */
        public Cursor mo37253V0(InterfaceC9096j query) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.f32534a.m37241j().mo37253V0(query), this.f32534a);
            } catch (Throwable th) {
                this.f32534a.m37237e();
                throw th;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m37254c() {
            this.f32534a.m37238g(g.f32542a);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f32534a.m37236d();
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: e0 */
        public Cursor mo37255e0(InterfaceC9096j query, CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new c(this.f32534a.m37241j().mo37255e0(query, cancellationSignal), this.f32534a);
            } catch (Throwable th) {
                this.f32534a.m37237e();
                throw th;
            }
        }

        @Override // p565u0.InterfaceC9093g
        public boolean isOpen() {
            InterfaceC9093g interfaceC9093gM37239h = this.f32534a.m37239h();
            if (interfaceC9093gM37239h == null) {
                return false;
            }
            return interfaceC9093gM37239h.isOpen();
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: j1 */
        public boolean mo37256j1() {
            if (this.f32534a.m37239h() == null) {
                return false;
            }
            return ((Boolean) this.f32534a.m37238g(d.f32539a)).booleanValue();
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: r1 */
        public boolean mo37257r1() {
            return ((Boolean) this.f32534a.m37238g(e.f32540a)).booleanValue();
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: s0 */
        public void mo37258s0() {
            Unit unit;
            InterfaceC9093g interfaceC9093gM37239h = this.f32534a.m37239h();
            if (interfaceC9093gM37239h != null) {
                interfaceC9093gM37239h.mo37258s0();
                unit = Unit.f30640a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: t */
        public String mo37259t() {
            return (String) this.f32534a.m37238g(f.f32541a);
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: t0 */
        public void mo37260t0(String sql, Object[] bindArgs) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
            this.f32534a.m37238g(new c(sql, bindArgs));
        }

        @Override // p565u0.InterfaceC9093g
        /* JADX INFO: renamed from: u0 */
        public void mo37261u0() {
            try {
                this.f32534a.m37241j().mo37261u0();
            } catch (Throwable th) {
                this.f32534a.m37237e();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q0.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements Cursor {

        /* JADX INFO: renamed from: a */
        private final Cursor f32550a;

        /* JADX INFO: renamed from: b */
        private final C8661c f32551b;

        public c(Cursor delegate, C8661c autoCloser) {
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f32550a = delegate;
            this.f32551b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f32550a.close();
            this.f32551b.m37237e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f32550a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f32550a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.f32550a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f32550a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f32550a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f32550a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.f32550a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f32550a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f32550a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.f32550a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f32550a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.f32550a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.f32550a.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.f32550a.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return C9089c.m39115a(this.f32550a);
        }

        @Override // android.database.Cursor
        public List getNotificationUris() {
            return C9092f.m39119a(this.f32550a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f32550a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.f32550a.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.f32550a.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.f32550a.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f32550a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f32550a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f32550a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f32550a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f32550a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f32550a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.f32550a.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.f32550a.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f32550a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f32550a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f32550a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.f32550a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f32550a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f32550a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f32550a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f32550a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f32550a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle extras) {
            Intrinsics.checkNotNullParameter(extras, "extras");
            C9091e.m39118a(this.f32550a, extras);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f32550a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(ContentResolver cr, List uris) {
            Intrinsics.checkNotNullParameter(cr, "cr");
            Intrinsics.checkNotNullParameter(uris, "uris");
            C9092f.m39120b(this.f32550a, cr, uris);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f32550a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f32550a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public C8662d(InterfaceC9094h delegate, C8661c autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f32531a = delegate;
        this.f32532b = autoCloser;
        autoCloser.m37242k(mo37246c());
        this.f32533c = new a(autoCloser);
    }

    @Override // p565u0.InterfaceC9094h
    /* JADX INFO: renamed from: D0 */
    public InterfaceC9093g mo37245D0() {
        this.f32533c.m37254c();
        return this.f32533c;
    }

    @Override // p516q0.InterfaceC8665g
    /* JADX INFO: renamed from: c */
    public InterfaceC9094h mo37246c() {
        return this.f32531a;
    }

    @Override // p565u0.InterfaceC9094h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32533c.close();
    }

    @Override // p565u0.InterfaceC9094h
    public String getDatabaseName() {
        return this.f32531a.getDatabaseName();
    }

    @Override // p565u0.InterfaceC9094h
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f32531a.setWriteAheadLoggingEnabled(z10);
    }

    /* JADX INFO: renamed from: q0.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements InterfaceC9097k {

        /* JADX INFO: renamed from: a */
        private final String f32543a;

        /* JADX INFO: renamed from: b */
        private final C8661c f32544b;

        /* JADX INFO: renamed from: c */
        private final ArrayList f32545c;

        /* JADX INFO: renamed from: q0.d$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final a f32546a = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Long invoke(InterfaceC9097k obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Long.valueOf(obj.mo37274B1());
            }
        }

        /* JADX INFO: renamed from: q0.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9634b extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Function1 f32548b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9634b(Function1 function1) {
                super(1);
                this.f32548b = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC9093g db2) {
                Intrinsics.checkNotNullParameter(db2, "db");
                InterfaceC9097k interfaceC9097kMo37252S = db2.mo37252S(b.this.f32543a);
                b.this.m37271h(interfaceC9097kMo37252S);
                return this.f32548b.invoke(interfaceC9097kMo37252S);
            }
        }

        /* JADX INFO: renamed from: q0.d$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            public static final c f32549a = new c();

            c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(InterfaceC9097k obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                return Integer.valueOf(obj.mo37276R());
            }
        }

        public b(String sql, C8661c autoCloser) {
            Intrinsics.checkNotNullParameter(sql, "sql");
            Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f32543a = sql;
            this.f32544b = autoCloser;
            this.f32545c = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m37271h(InterfaceC9097k interfaceC9097k) {
            Iterator it = this.f32545c.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                Object obj = this.f32545c.get(i10);
                if (obj == null) {
                    interfaceC9097k.mo37278c1(i11);
                } else if (obj instanceof Long) {
                    interfaceC9097k.mo37279q0(i11, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    interfaceC9097k.mo37277X(i11, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    interfaceC9097k.mo37275M(i11, (String) obj);
                } else if (obj instanceof byte[]) {
                    interfaceC9097k.mo37280w0(i11, (byte[]) obj);
                }
                i10 = i11;
            }
        }

        /* JADX INFO: renamed from: i */
        private final Object m37272i(Function1 function1) {
            return this.f32544b.m37238g(new C9634b(function1));
        }

        /* JADX INFO: renamed from: j */
        private final void m37273j(int i10, Object obj) {
            int size;
            int i11 = i10 - 1;
            if (i11 >= this.f32545c.size() && (size = this.f32545c.size()) <= i11) {
                while (true) {
                    this.f32545c.add(null);
                    if (size == i11) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.f32545c.set(i11, obj);
        }

        @Override // p565u0.InterfaceC9097k
        /* JADX INFO: renamed from: B1 */
        public long mo37274B1() {
            return ((Number) m37272i(a.f32546a)).longValue();
        }

        @Override // p565u0.InterfaceC9095i
        /* JADX INFO: renamed from: M */
        public void mo37275M(int i10, String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m37273j(i10, value);
        }

        @Override // p565u0.InterfaceC9097k
        /* JADX INFO: renamed from: R */
        public int mo37276R() {
            return ((Number) m37272i(c.f32549a)).intValue();
        }

        @Override // p565u0.InterfaceC9095i
        /* JADX INFO: renamed from: X */
        public void mo37277X(int i10, double d10) {
            m37273j(i10, Double.valueOf(d10));
        }

        @Override // p565u0.InterfaceC9095i
        /* JADX INFO: renamed from: c1 */
        public void mo37278c1(int i10) {
            m37273j(i10, null);
        }

        @Override // p565u0.InterfaceC9095i
        /* JADX INFO: renamed from: q0 */
        public void mo37279q0(int i10, long j10) {
            m37273j(i10, Long.valueOf(j10));
        }

        @Override // p565u0.InterfaceC9095i
        /* JADX INFO: renamed from: w0 */
        public void mo37280w0(int i10, byte[] value) {
            Intrinsics.checkNotNullParameter(value, "value");
            m37273j(i10, value);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
