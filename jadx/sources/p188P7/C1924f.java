package p188P7;

import android.database.Cursor;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p176O7.C1822b;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p212R7.EnumC2168b;
import p516q0.AbstractC8666h;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.AbstractC8682x;
import p516q0.C8679u;
import p541s0.AbstractC8901a;
import p541s0.AbstractC8902b;
import p541s0.AbstractC8904d;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: P7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1924f extends AbstractC1923e {

    /* JADX INFO: renamed from: l */
    public static final j f6866l = new j(null);

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f6867a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f6868b;

    /* JADX INFO: renamed from: c */
    private final C1822b f6869c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8666h f6870d;

    /* JADX INFO: renamed from: e */
    private final AbstractC8682x f6871e;

    /* JADX INFO: renamed from: f */
    private final AbstractC8682x f6872f;

    /* JADX INFO: renamed from: g */
    private final AbstractC8682x f6873g;

    /* JADX INFO: renamed from: h */
    private final AbstractC8682x f6874h;

    /* JADX INFO: renamed from: i */
    private final AbstractC8682x f6875i;

    /* JADX INFO: renamed from: j */
    private final AbstractC8682x f6876j;

    /* JADX INFO: renamed from: k */
    private final AbstractC8682x f6877k;

    /* JADX INFO: renamed from: P7.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8667i {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1924f f6878d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC8675q abstractC8675q, C1924f c1924f) {
            super(abstractC8675q);
            this.f6878d = c1924f;
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        protected String mo6490e() {
            return "INSERT OR ABORT INTO `updates` (`id`,`commit_time`,`runtime_version`,`scope_key`,`manifest`,`url`,`headers`,`launch_asset_id`,`status`,`keep`,`last_accessed`,`successful_launch_count`,`failed_launch_count`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k statement, C2079d entity) throws JSONException {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo37280w0(1, this.f6878d.f6869c.m7085n(entity.m8044d()));
            Long lM7073b = this.f6878d.f6869c.m7073b(entity.m8042b());
            if (lM7073b == null) {
                statement.mo37278c1(2);
            } else {
                statement.mo37279q0(2, lM7073b.longValue());
            }
            statement.mo37275M(3, entity.m8051k());
            statement.mo37275M(4, entity.m8052l());
            String strM7077f = this.f6878d.f6869c.m7077f(entity.m8049i());
            if (strM7077f == null) {
                statement.mo37278c1(5);
            } else {
                statement.mo37275M(5, strM7077f);
            }
            String strM7084m = this.f6878d.f6869c.m7084m(entity.m8055o());
            if (strM7084m == null) {
                statement.mo37278c1(6);
            } else {
                statement.mo37275M(6, strM7084m);
            }
            String strM7080i = this.f6878d.f6869c.m7080i(entity.m8050j());
            if (strM7080i == null) {
                statement.mo37278c1(7);
            } else {
                statement.mo37275M(7, strM7080i);
            }
            Long lM8047g = entity.m8047g();
            if (lM8047g == null) {
                statement.mo37278c1(8);
            } else {
                statement.mo37279q0(8, lM8047g.longValue());
            }
            statement.mo37279q0(9, this.f6878d.f6869c.m7079h(entity.m8053m()));
            statement.mo37279q0(10, entity.m8045e() ? 1L : 0L);
            Long lM7073b2 = this.f6878d.f6869c.m7073b(entity.m8046f());
            if (lM7073b2 == null) {
                statement.mo37278c1(11);
            } else {
                statement.mo37279q0(11, lM7073b2.longValue());
            }
            statement.mo37279q0(12, entity.m8054n());
            statement.mo37279q0(13, entity.m8043c());
        }
    }

    /* JADX INFO: renamed from: P7.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8666h {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1924f f6879d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC8675q abstractC8675q, C1924f c1924f) {
            super(abstractC8675q);
            this.f6879d = c1924f;
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        protected String mo6490e() {
            return "DELETE FROM `updates` WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.AbstractC8666h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo7436i(InterfaceC9097k statement, C2079d entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo37280w0(1, this.f6879d.f6869c.m7085n(entity.m8044d()));
        }
    }

    /* JADX INFO: renamed from: P7.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8682x {
        c(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET keep = 1 WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC8682x {
        d(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET status = ? WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC8682x {
        e(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET scope_key = ? WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends AbstractC8682x {
        f(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET commit_time = ? WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AbstractC8682x {
        g(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET last_accessed = ? WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h extends AbstractC8682x {
        h(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET successful_launch_count = successful_launch_count + 1 WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i extends AbstractC8682x {
        i(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET failed_launch_count = failed_launch_count + 1 WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.f$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j {
        public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m7480a() {
            return CollectionsKt.m34527m();
        }

        private j() {
        }
    }

    public C1924f(AbstractC8675q __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f6869c = new C1822b();
        this.f6867a = __db;
        this.f6868b = new a(__db, this);
        this.f6870d = new b(__db, this);
        this.f6871e = new c(__db);
        this.f6872f = new d(__db);
        this.f6873g = new e(__db);
        this.f6874h = new f(__db);
        this.f6875i = new g(__db);
        this.f6876j = new h(__db);
        this.f6877k = new i(__db);
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: a */
    public void mo7453a(UUID id, String newScopeKey) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newScopeKey, "newScopeKey");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6873g.m37368b();
        interfaceC9097kM37368b.mo37275M(1, newScopeKey);
        interfaceC9097kM37368b.mo37280w0(2, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6873g.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6873g.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: b */
    public void mo7454b(List updates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        this.f6867a.m37302d();
        this.f6867a.m37303e();
        try {
            this.f6870d.m37287k(updates);
            this.f6867a.m37300B();
        } finally {
            this.f6867a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: d */
    public void mo7456d(UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6877k.m37368b();
        interfaceC9097kM37368b.mo37280w0(1, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6877k.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6877k.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: f */
    protected void mo7458f(UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6876j.m37368b();
        interfaceC9097kM37368b.mo37280w0(1, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6876j.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6876j.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: g */
    public void mo7459g(C2079d update) {
        Intrinsics.checkNotNullParameter(update, "update");
        this.f6867a.m37302d();
        this.f6867a.m37303e();
        try {
            this.f6868b.m37288j(update);
            this.f6867a.m37300B();
        } finally {
            this.f6867a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: h */
    protected void mo7460h(UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6871e.m37368b();
        interfaceC9097kM37368b.mo37280w0(1, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6871e.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6871e.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: i */
    public List mo7461i() throws Throwable {
        C8679u c8679u;
        String str = "getString(...)";
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT * FROM updates;", 0);
        this.f6867a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6867a, c8679uM37358a, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "commit_time");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "runtime_version");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "scope_key");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "manifest");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, ImagesContract.URL);
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "headers");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "launch_asset_id");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "status");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "keep");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "last_accessed");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "successful_launch_count");
            c8679u = c8679uM37358a;
            try {
                int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "failed_launch_count");
                int i10 = iM38039d12;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    byte[] blob = cursorM38041b.getBlob(iM38039d);
                    int i11 = iM38039d;
                    Intrinsics.checkNotNullExpressionValue(blob, "getBlob(...)");
                    UUID uuidM7072a = this.f6869c.m7072a(blob);
                    Date dateM7078g = this.f6869c.m7078g(cursorM38041b.isNull(iM38039d2) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d2)));
                    if (dateM7078g == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    String string = cursorM38041b.getString(iM38039d3);
                    Intrinsics.checkNotNullExpressionValue(string, str);
                    String string2 = cursorM38041b.getString(iM38039d4);
                    Intrinsics.checkNotNullExpressionValue(string2, str);
                    JSONObject jSONObjectM7081j = this.f6869c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5));
                    if (jSONObjectM7081j == null) {
                        throw new IllegalStateException("Expected NON-NULL 'org.json.JSONObject', but it was NULL.");
                    }
                    C2079d c2079d = new C2079d(uuidM7072a, dateM7078g, string, string2, jSONObjectM7081j, this.f6869c.m7083l(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)), this.f6869c.m7082k(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    if (cursorM38041b.isNull(iM38039d8)) {
                        c2079d.m8060t(null);
                    } else {
                        c2079d.m8060t(Long.valueOf(cursorM38041b.getLong(iM38039d8)));
                    }
                    int i12 = iM38039d2;
                    c2079d.m8062v(this.f6869c.m7076e(cursorM38041b.getInt(iM38039d9)));
                    c2079d.m8058r(cursorM38041b.getInt(iM38039d10) != 0);
                    Date dateM7078g2 = this.f6869c.m7078g(cursorM38041b.isNull(iM38039d11) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d11)));
                    if (dateM7078g2 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    c2079d.m8059s(dateM7078g2);
                    int i13 = i10;
                    c2079d.m8063w(cursorM38041b.getInt(i13));
                    int i14 = iM38039d13;
                    c2079d.m8057q(cursorM38041b.getInt(i14));
                    arrayList.add(c2079d);
                    i10 = i13;
                    iM38039d13 = i14;
                    iM38039d = i11;
                    iM38039d2 = i12;
                    str = str;
                }
                cursorM38041b.close();
                c8679u.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM38041b.close();
                c8679u.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c8679u = c8679uM37358a;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: k */
    protected C2076a mo7463k(UUID updateId) throws Throwable {
        C8679u c8679u;
        C2076a c2076a;
        Intrinsics.checkNotNullParameter(updateId, "updateId");
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT assets.* FROM assets INNER JOIN updates ON updates.launch_asset_id = assets.id WHERE updates.id = ?;", 1);
        c8679uM37358a.mo37280w0(1, this.f6869c.m7085n(updateId));
        this.f6867a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6867a, c8679uM37358a, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "key");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "type");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, ImagesContract.URL);
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "headers");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "extra_request_headers");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "metadata");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "download_time");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "relative_path");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "hash");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "hash_type");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "expected_hash");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "marked_for_deletion");
            if (cursorM38041b.moveToFirst()) {
                c8679u = c8679uM37358a;
                try {
                    C2076a c2076a2 = new C2076a(cursorM38041b.isNull(iM38039d) ? null : cursorM38041b.getString(iM38039d), cursorM38041b.isNull(iM38039d2) ? null : cursorM38041b.getString(iM38039d2));
                    c2076a2.m7997B(cursorM38041b.getLong(iM38039d3));
                    c2076a2.m8006K(this.f6869c.m7083l(cursorM38041b.isNull(iM38039d4) ? null : cursorM38041b.getString(iM38039d4)));
                    c2076a2.m7996A(this.f6869c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5)));
                    c2076a2.m8030x(this.f6869c.m7081j(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)));
                    c2076a2.m8000E(this.f6869c.m7081j(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    c2076a2.m8027u(this.f6869c.m7078g(cursorM38041b.isNull(iM38039d8) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d8))));
                    if (cursorM38041b.isNull(iM38039d9)) {
                        c2076a2.m8001F(null);
                    } else {
                        c2076a2.m8001F(cursorM38041b.getString(iM38039d9));
                    }
                    if (cursorM38041b.isNull(iM38039d10)) {
                        c2076a2.m8031y(null);
                    } else {
                        c2076a2.m8031y(cursorM38041b.getBlob(iM38039d10));
                    }
                    c2076a2.m8032z(this.f6869c.m7075d(cursorM38041b.getInt(iM38039d11)));
                    if (cursorM38041b.isNull(iM38039d12)) {
                        c2076a2.m8029w(null);
                    } else {
                        c2076a2.m8029w(cursorM38041b.getString(iM38039d12));
                    }
                    c2076a2.m7999D(cursorM38041b.getInt(iM38039d13) != 0);
                    c2076a = c2076a2;
                } catch (Throwable th) {
                    th = th;
                    cursorM38041b.close();
                    c8679u.release();
                    throw th;
                }
            } else {
                c8679u = c8679uM37358a;
                c2076a = null;
            }
            cursorM38041b.close();
            c8679u.release();
            return c2076a;
        } catch (Throwable th2) {
            th = th2;
            c8679u = c8679uM37358a;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: l */
    protected List mo7464l(String scopeKey, List statuses) throws Throwable {
        C8679u c8679u;
        String str = "getString(...)";
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(statuses, "statuses");
        StringBuilder sbM38045b = AbstractC8904d.m38045b();
        sbM38045b.append("SELECT * FROM updates WHERE scope_key = ");
        sbM38045b.append("?");
        sbM38045b.append(" AND (successful_launch_count > 0 OR failed_launch_count < 1) AND status IN (");
        int size = statuses.size();
        AbstractC8904d.m38044a(sbM38045b, size);
        sbM38045b.append(");");
        String string = sbM38045b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C8679u c8679uM37358a = C8679u.f32650o.m37358a(string, size + 1);
        c8679uM37358a.mo37275M(1, scopeKey);
        Iterator it = statuses.iterator();
        int i10 = 2;
        while (it.hasNext()) {
            c8679uM37358a.mo37279q0(i10, this.f6869c.m7079h((EnumC2168b) it.next()));
            i10++;
        }
        this.f6867a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6867a, c8679uM37358a, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "commit_time");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "runtime_version");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "scope_key");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "manifest");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, ImagesContract.URL);
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "headers");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "launch_asset_id");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "status");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "keep");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "last_accessed");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "successful_launch_count");
            c8679u = c8679uM37358a;
            try {
                int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "failed_launch_count");
                int i11 = iM38039d12;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    byte[] blob = cursorM38041b.getBlob(iM38039d);
                    int i12 = iM38039d;
                    Intrinsics.checkNotNullExpressionValue(blob, "getBlob(...)");
                    UUID uuidM7072a = this.f6869c.m7072a(blob);
                    Date dateM7078g = this.f6869c.m7078g(cursorM38041b.isNull(iM38039d2) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d2)));
                    if (dateM7078g == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    String string2 = cursorM38041b.getString(iM38039d3);
                    Intrinsics.checkNotNullExpressionValue(string2, str);
                    String string3 = cursorM38041b.getString(iM38039d4);
                    Intrinsics.checkNotNullExpressionValue(string3, str);
                    JSONObject jSONObjectM7081j = this.f6869c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5));
                    if (jSONObjectM7081j == null) {
                        throw new IllegalStateException("Expected NON-NULL 'org.json.JSONObject', but it was NULL.");
                    }
                    C2079d c2079d = new C2079d(uuidM7072a, dateM7078g, string2, string3, jSONObjectM7081j, this.f6869c.m7083l(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)), this.f6869c.m7082k(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    if (cursorM38041b.isNull(iM38039d8)) {
                        c2079d.m8060t(null);
                    } else {
                        c2079d.m8060t(Long.valueOf(cursorM38041b.getLong(iM38039d8)));
                    }
                    int i13 = iM38039d2;
                    c2079d.m8062v(this.f6869c.m7076e(cursorM38041b.getInt(iM38039d9)));
                    c2079d.m8058r(cursorM38041b.getInt(iM38039d10) != 0);
                    Date dateM7078g2 = this.f6869c.m7078g(cursorM38041b.isNull(iM38039d11) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d11)));
                    if (dateM7078g2 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    c2079d.m8059s(dateM7078g2);
                    int i14 = i11;
                    c2079d.m8063w(cursorM38041b.getInt(i14));
                    int i15 = iM38039d13;
                    c2079d.m8057q(cursorM38041b.getInt(i15));
                    arrayList.add(c2079d);
                    i11 = i14;
                    iM38039d13 = i15;
                    iM38039d = i12;
                    iM38039d2 = i13;
                    str = str;
                }
                cursorM38041b.close();
                c8679u.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM38041b.close();
                c8679u.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c8679u = c8679uM37358a;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: n */
    public List mo7466n() {
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT id FROM updates WHERE failed_launch_count > 0 ORDER BY commit_time DESC LIMIT 5;", 0);
        this.f6867a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6867a, c8679uM37358a, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
            while (cursorM38041b.moveToNext()) {
                byte[] blob = cursorM38041b.getBlob(0);
                Intrinsics.checkNotNullExpressionValue(blob, "getBlob(...)");
                arrayList.add(this.f6869c.m7072a(blob));
            }
            cursorM38041b.close();
            c8679uM37358a.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM38041b.close();
            c8679uM37358a.release();
            throw th;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: p */
    protected List mo7468p(UUID id) throws Throwable {
        C8679u c8679u;
        String str = "getString(...)";
        Intrinsics.checkNotNullParameter(id, "id");
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT * FROM updates WHERE id = ?;", 1);
        c8679uM37358a.mo37280w0(1, this.f6869c.m7085n(id));
        this.f6867a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6867a, c8679uM37358a, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "commit_time");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "runtime_version");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "scope_key");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "manifest");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, ImagesContract.URL);
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "headers");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "launch_asset_id");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "status");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "keep");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "last_accessed");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "successful_launch_count");
            c8679u = c8679uM37358a;
            try {
                int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "failed_launch_count");
                int i10 = iM38039d12;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    byte[] blob = cursorM38041b.getBlob(iM38039d);
                    int i11 = iM38039d;
                    Intrinsics.checkNotNullExpressionValue(blob, "getBlob(...)");
                    UUID uuidM7072a = this.f6869c.m7072a(blob);
                    Date dateM7078g = this.f6869c.m7078g(cursorM38041b.isNull(iM38039d2) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d2)));
                    if (dateM7078g == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    String string = cursorM38041b.getString(iM38039d3);
                    Intrinsics.checkNotNullExpressionValue(string, str);
                    String string2 = cursorM38041b.getString(iM38039d4);
                    Intrinsics.checkNotNullExpressionValue(string2, str);
                    JSONObject jSONObjectM7081j = this.f6869c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5));
                    if (jSONObjectM7081j == null) {
                        throw new IllegalStateException("Expected NON-NULL 'org.json.JSONObject', but it was NULL.");
                    }
                    C2079d c2079d = new C2079d(uuidM7072a, dateM7078g, string, string2, jSONObjectM7081j, this.f6869c.m7083l(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)), this.f6869c.m7082k(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    if (cursorM38041b.isNull(iM38039d8)) {
                        c2079d.m8060t(null);
                    } else {
                        c2079d.m8060t(Long.valueOf(cursorM38041b.getLong(iM38039d8)));
                    }
                    int i12 = iM38039d2;
                    c2079d.m8062v(this.f6869c.m7076e(cursorM38041b.getInt(iM38039d9)));
                    c2079d.m8058r(cursorM38041b.getInt(iM38039d10) != 0);
                    Date dateM7078g2 = this.f6869c.m7078g(cursorM38041b.isNull(iM38039d11) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d11)));
                    if (dateM7078g2 == null) {
                        throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                    }
                    c2079d.m8059s(dateM7078g2);
                    int i13 = i10;
                    c2079d.m8063w(cursorM38041b.getInt(i13));
                    int i14 = iM38039d13;
                    c2079d.m8057q(cursorM38041b.getInt(i14));
                    arrayList.add(c2079d);
                    i10 = i13;
                    iM38039d13 = i14;
                    iM38039d = i11;
                    iM38039d2 = i12;
                    str = str;
                }
                cursorM38041b.close();
                c8679u.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorM38041b.close();
                c8679u.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c8679u = c8679uM37358a;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: r */
    protected void mo7470r(UUID id, Date lastAccessed) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(lastAccessed, "lastAccessed");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6875i.m37368b();
        Long lM7073b = this.f6869c.m7073b(lastAccessed);
        if (lM7073b == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37279q0(1, lM7073b.longValue());
        }
        interfaceC9097kM37368b.mo37280w0(2, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6875i.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6875i.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: t */
    public void mo7472t(C2079d update, boolean z10) {
        Intrinsics.checkNotNullParameter(update, "update");
        this.f6867a.m37303e();
        try {
            super.mo7472t(update, z10);
            this.f6867a.m37300B();
        } finally {
            this.f6867a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: u */
    protected void mo7473u(EnumC2168b status, UUID id) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(id, "id");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6872f.m37368b();
        interfaceC9097kM37368b.mo37279q0(1, this.f6869c.m7079h(status));
        interfaceC9097kM37368b.mo37280w0(2, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6872f.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6872f.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1923e
    /* JADX INFO: renamed from: w */
    public void mo7475w(UUID id, Date commitTime) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(commitTime, "commitTime");
        this.f6867a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6874h.m37368b();
        Long lM7073b = this.f6869c.m7073b(commitTime);
        if (lM7073b == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37279q0(1, lM7073b.longValue());
        }
        interfaceC9097kM37368b.mo37280w0(2, this.f6869c.m7085n(id));
        try {
            this.f6867a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6867a.m37300B();
                this.f6867a.m37305i();
                this.f6874h.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6867a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6874h.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }
}
