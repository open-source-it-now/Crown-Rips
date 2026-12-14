package p565u0;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: u0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9094h extends Closeable {

    /* JADX INFO: renamed from: u0.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: b */
        public static final C9643a f34202b = new C9643a(null);

        /* JADX INFO: renamed from: a */
        public final int f34203a;

        /* JADX INFO: renamed from: u0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9643a {
            public /* synthetic */ C9643a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C9643a() {
            }
        }

        public a(int i10) {
            this.f34203a = i10;
        }

        /* JADX INFO: renamed from: a */
        private final void m39121a(String str) {
            if (StringsKt.m35022w(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.m34621f(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                C9088b.m39111a(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo37346b(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* JADX INFO: renamed from: c */
        public void m39122c(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + db2 + ".path");
            if (!db2.isOpen()) {
                String strMo37259t = db2.mo37259t();
                if (strMo37259t != null) {
                    m39121a(strMo37259t);
                    return;
                }
                return;
            }
            List listMo37249H = null;
            try {
                try {
                    listMo37249H = db2.mo37249H();
                } catch (SQLiteException unused) {
                }
                try {
                    db2.close();
                } catch (IOException unused2) {
                }
                if (listMo37249H != null) {
                    return;
                }
            } finally {
                if (listMo37249H != null) {
                    Iterator it = listMo37249H.iterator();
                    while (it.hasNext()) {
                        Object obj = ((Pair) it.next()).second;
                        Intrinsics.checkNotNullExpressionValue(obj, "p.second");
                        m39121a((String) obj);
                    }
                } else {
                    String strMo37259t2 = db2.mo37259t();
                    if (strMo37259t2 != null) {
                        m39121a(strMo37259t2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo37347d(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: e */
        public abstract void mo37348e(InterfaceC9093g interfaceC9093g, int i10, int i11);

        /* JADX INFO: renamed from: f */
        public void mo37349f(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo37350g(InterfaceC9093g interfaceC9093g, int i10, int i11);
    }

    /* JADX INFO: renamed from: u0.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: f */
        public static final C9644b f34204f = new C9644b(null);

        /* JADX INFO: renamed from: a */
        public final Context f34205a;

        /* JADX INFO: renamed from: b */
        public final String f34206b;

        /* JADX INFO: renamed from: c */
        public final a f34207c;

        /* JADX INFO: renamed from: d */
        public final boolean f34208d;

        /* JADX INFO: renamed from: e */
        public final boolean f34209e;

        /* JADX INFO: renamed from: u0.h$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private final Context f34210a;

            /* JADX INFO: renamed from: b */
            private String f34211b;

            /* JADX INFO: renamed from: c */
            private a f34212c;

            /* JADX INFO: renamed from: d */
            private boolean f34213d;

            /* JADX INFO: renamed from: e */
            private boolean f34214e;

            public a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.f34210a = context;
            }

            /* JADX INFO: renamed from: a */
            public b m39124a() {
                String str;
                a aVar = this.f34212c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f34213d && ((str = this.f34211b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f34210a, this.f34211b, aVar, this.f34213d, this.f34214e);
            }

            /* JADX INFO: renamed from: b */
            public a m39125b(a callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                this.f34212c = callback;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m39126c(String str) {
                this.f34211b = str;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m39127d(boolean z10) {
                this.f34213d = z10;
                return this;
            }
        }

        /* JADX INFO: renamed from: u0.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9644b {
            public /* synthetic */ C9644b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m39128a(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new a(context);
            }

            private C9644b() {
            }
        }

        public b(Context context, String str, a callback, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f34205a = context;
            this.f34206b = str;
            this.f34207c = callback;
            this.f34208d = z10;
            this.f34209e = z11;
        }

        /* JADX INFO: renamed from: a */
        public static final a m39123a(Context context) {
            return f34204f.m39128a(context);
        }
    }

    /* JADX INFO: renamed from: u0.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC9094h mo17863a(b bVar);
    }

    /* JADX INFO: renamed from: D0 */
    InterfaceC9093g mo37245D0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
