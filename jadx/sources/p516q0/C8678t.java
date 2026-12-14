package p516q0;

import android.database.Cursor;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p528r0.AbstractC8853a;
import p565u0.C9087a;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: q0.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8678t extends InterfaceC9094h.a {

    /* JADX INFO: renamed from: g */
    public static final a f32642g = new a(null);

    /* JADX INFO: renamed from: c */
    private C8664f f32643c;

    /* JADX INFO: renamed from: d */
    private final b f32644d;

    /* JADX INFO: renamed from: e */
    private final String f32645e;

    /* JADX INFO: renamed from: f */
    private final String f32646f;

    /* JADX INFO: renamed from: q0.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m37351a(InterfaceC9093g db2) throws IOException {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMo37248F0 = db2.mo37248F0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z10 = false;
                if (cursorMo37248F0.moveToFirst() && cursorMo37248F0.getInt(0) == 0) {
                    z10 = true;
                }
                AbstractC9148c.m39313a(cursorMo37248F0, null);
                return z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(cursorMo37248F0, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m37352b(InterfaceC9093g db2) throws IOException {
            Intrinsics.checkNotNullParameter(db2, "db");
            Cursor cursorMo37248F0 = db2.mo37248F0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z10 = false;
                if (cursorMo37248F0.moveToFirst() && cursorMo37248F0.getInt(0) != 0) {
                    z10 = true;
                }
                AbstractC9148c.m39313a(cursorMo37248F0, null);
                return z10;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(cursorMo37248F0, th);
                    throw th2;
                }
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: q0.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final int f32647a;

        public b(int i10) {
            this.f32647a = i10;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo17878a(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: b */
        public abstract void mo17879b(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: c */
        public abstract void mo17880c(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: d */
        public abstract void mo17881d(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: e */
        public abstract void mo17882e(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: f */
        public abstract void mo17883f(InterfaceC9093g interfaceC9093g);

        /* JADX INFO: renamed from: g */
        public abstract c mo17884g(InterfaceC9093g interfaceC9093g);
    }

    /* JADX INFO: renamed from: q0.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final boolean f32648a;

        /* JADX INFO: renamed from: b */
        public final String f32649b;

        public c(boolean z10, String str) {
            this.f32648a = z10;
            this.f32649b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8678t(C8664f configuration, b delegate, String identityHash, String legacyHash) {
        super(delegate.f32647a);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
        this.f32643c = configuration;
        this.f32644d = delegate;
        this.f32645e = identityHash;
        this.f32646f = legacyHash;
    }

    /* JADX INFO: renamed from: h */
    private final void m37343h(InterfaceC9093g interfaceC9093g) throws IOException {
        if (!f32642g.m37352b(interfaceC9093g)) {
            c cVarMo17884g = this.f32644d.mo17884g(interfaceC9093g);
            if (cVarMo17884g.f32648a) {
                this.f32644d.mo17882e(interfaceC9093g);
                m37345j(interfaceC9093g);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarMo17884g.f32649b);
            }
        }
        Cursor cursorMo37253V0 = interfaceC9093g.mo37253V0(new C9087a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorMo37253V0.moveToFirst() ? cursorMo37253V0.getString(0) : null;
            AbstractC9148c.m39313a(cursorMo37253V0, null);
            if (Intrinsics.m34617b(this.f32645e, string) || Intrinsics.m34617b(this.f32646f, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f32645e + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(cursorMo37253V0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m37344i(InterfaceC9093g interfaceC9093g) {
        interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* JADX INFO: renamed from: j */
    private final void m37345j(InterfaceC9093g interfaceC9093g) {
        m37344i(interfaceC9093g);
        interfaceC9093g.mo37251L(C8677s.m37342a(this.f32645e));
    }

    @Override // p565u0.InterfaceC9094h.a
    /* JADX INFO: renamed from: b */
    public void mo37346b(InterfaceC9093g db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.mo37346b(db2);
    }

    @Override // p565u0.InterfaceC9094h.a
    /* JADX INFO: renamed from: d */
    public void mo37347d(InterfaceC9093g db2) throws IOException {
        Intrinsics.checkNotNullParameter(db2, "db");
        boolean zM37351a = f32642g.m37351a(db2);
        this.f32644d.mo17878a(db2);
        if (!zM37351a) {
            c cVarMo17884g = this.f32644d.mo17884g(db2);
            if (!cVarMo17884g.f32648a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarMo17884g.f32649b);
            }
        }
        m37345j(db2);
        this.f32644d.mo17880c(db2);
    }

    @Override // p565u0.InterfaceC9094h.a
    /* JADX INFO: renamed from: e */
    public void mo37348e(InterfaceC9093g db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        mo37350g(db2, i10, i11);
    }

    @Override // p565u0.InterfaceC9094h.a
    /* JADX INFO: renamed from: f */
    public void mo37349f(InterfaceC9093g db2) throws IOException {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.mo37349f(db2);
        m37343h(db2);
        this.f32644d.mo17881d(db2);
        this.f32643c = null;
    }

    @Override // p565u0.InterfaceC9094h.a
    /* JADX INFO: renamed from: g */
    public void mo37350g(InterfaceC9093g db2, int i10, int i11) {
        List listM37334d;
        Intrinsics.checkNotNullParameter(db2, "db");
        C8664f c8664f = this.f32643c;
        if (c8664f == null || (listM37334d = c8664f.f32557d.m37334d(i10, i11)) == null) {
            C8664f c8664f2 = this.f32643c;
            if (c8664f2 != null && !c8664f2.m37285a(i10, i11)) {
                this.f32644d.mo17879b(db2);
                this.f32644d.mo17878a(db2);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f32644d.mo17883f(db2);
        Iterator it = listM37334d.iterator();
        while (it.hasNext()) {
            ((AbstractC8853a) it.next()).mo17885a(db2);
        }
        c cVarMo17884g = this.f32644d.mo17884g(db2);
        if (cVarMo17884g.f32648a) {
            this.f32644d.mo17882e(db2);
            m37345j(db2);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + cVarMo17884g.f32649b);
        }
    }
}
