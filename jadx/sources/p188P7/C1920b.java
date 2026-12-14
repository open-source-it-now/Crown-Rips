package p188P7;

import android.database.Cursor;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p176O7.C1822b;
import p200Q7.C2076a;
import p200Q7.C2078c;
import p200Q7.C2079d;
import p516q0.AbstractC8666h;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.AbstractC8682x;
import p516q0.C8679u;
import p541s0.AbstractC8901a;
import p541s0.AbstractC8902b;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: P7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1920b extends AbstractC1919a {

    /* JADX INFO: renamed from: l */
    public static final j f6838l = new j(null);

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f6839a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f6840b;

    /* JADX INFO: renamed from: c */
    private final C1822b f6841c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8667i f6842d;

    /* JADX INFO: renamed from: e */
    private final AbstractC8666h f6843e;

    /* JADX INFO: renamed from: f */
    private final AbstractC8682x f6844f;

    /* JADX INFO: renamed from: g */
    private final AbstractC8682x f6845g;

    /* JADX INFO: renamed from: h */
    private final AbstractC8682x f6846h;

    /* JADX INFO: renamed from: i */
    private final AbstractC8682x f6847i;

    /* JADX INFO: renamed from: j */
    private final AbstractC8682x f6848j;

    /* JADX INFO: renamed from: k */
    private final AbstractC8682x f6849k;

    /* JADX INFO: renamed from: P7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8667i {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1920b f6850d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC8675q abstractC8675q, C1920b c1920b) {
            super(abstractC8675q);
            this.f6850d = c1920b;
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        protected String mo6490e() {
            return "INSERT OR REPLACE INTO `assets` (`key`,`type`,`id`,`url`,`headers`,`extra_request_headers`,`metadata`,`download_time`,`relative_path`,`hash`,`hash_type`,`expected_hash`,`marked_for_deletion`) VALUES (?,?,nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k statement, C2076a entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strM8016j = entity.m8016j();
            if (strM8016j == null) {
                statement.mo37278c1(1);
            } else {
                statement.mo37275M(1, strM8016j);
            }
            String strM8024r = entity.m8024r();
            if (strM8024r == null) {
                statement.mo37278c1(2);
            } else {
                statement.mo37275M(2, strM8024r);
            }
            statement.mo37279q0(3, entity.m8015i());
            String strM7084m = this.f6850d.f6841c.m7084m(entity.m8025s());
            if (strM7084m == null) {
                statement.mo37278c1(4);
            } else {
                statement.mo37275M(4, strM7084m);
            }
            String strM7077f = this.f6850d.f6841c.m7077f(entity.m8014h());
            if (strM7077f == null) {
                statement.mo37278c1(5);
            } else {
                statement.mo37275M(5, strM7077f);
            }
            String strM7077f2 = this.f6850d.f6841c.m7077f(entity.m8010d());
            if (strM7077f2 == null) {
                statement.mo37278c1(6);
            } else {
                statement.mo37275M(6, strM7077f2);
            }
            String strM7077f3 = this.f6850d.f6841c.m7077f(entity.m8018l());
            if (strM7077f3 == null) {
                statement.mo37278c1(7);
            } else {
                statement.mo37275M(7, strM7077f3);
            }
            Long lM7073b = this.f6850d.f6841c.m7073b(entity.m8007a());
            if (lM7073b == null) {
                statement.mo37278c1(8);
            } else {
                statement.mo37279q0(8, lM7073b.longValue());
            }
            String strM8019m = entity.m8019m();
            if (strM8019m == null) {
                statement.mo37278c1(9);
            } else {
                statement.mo37275M(9, strM8019m);
            }
            byte[] bArrM8012f = entity.m8012f();
            if (bArrM8012f == null) {
                statement.mo37278c1(10);
            } else {
                statement.mo37280w0(10, bArrM8012f);
            }
            statement.mo37279q0(11, this.f6850d.f6841c.m7074c(entity.m8013g()));
            String strM8009c = entity.m8009c();
            if (strM8009c == null) {
                statement.mo37278c1(12);
            } else {
                statement.mo37275M(12, strM8009c);
            }
            statement.mo37279q0(13, entity.m8017k() ? 1L : 0L);
        }
    }

    /* JADX INFO: renamed from: P7.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8667i {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1920b f6851d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC8675q abstractC8675q, C1920b c1920b) {
            super(abstractC8675q);
            this.f6851d = c1920b;
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        protected String mo6490e() {
            return "INSERT OR REPLACE INTO `updates_assets` (`update_id`,`asset_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k statement, C2078c entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo37280w0(1, this.f6851d.f6841c.m7085n(entity.m8040b()));
            statement.mo37279q0(2, entity.m8039a());
        }
    }

    /* JADX INFO: renamed from: P7.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8666h {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1920b f6852d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(AbstractC8675q abstractC8675q, C1920b c1920b) {
            super(abstractC8675q);
            this.f6852d = c1920b;
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        protected String mo6490e() {
            return "UPDATE OR ABORT `assets` SET `key` = ?,`type` = ?,`id` = ?,`url` = ?,`headers` = ?,`extra_request_headers` = ?,`metadata` = ?,`download_time` = ?,`relative_path` = ?,`hash` = ?,`hash_type` = ?,`expected_hash` = ?,`marked_for_deletion` = ? WHERE `id` = ?";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.AbstractC8666h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo7436i(InterfaceC9097k statement, C2076a entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            String strM8016j = entity.m8016j();
            if (strM8016j == null) {
                statement.mo37278c1(1);
            } else {
                statement.mo37275M(1, strM8016j);
            }
            String strM8024r = entity.m8024r();
            if (strM8024r == null) {
                statement.mo37278c1(2);
            } else {
                statement.mo37275M(2, strM8024r);
            }
            statement.mo37279q0(3, entity.m8015i());
            String strM7084m = this.f6852d.f6841c.m7084m(entity.m8025s());
            if (strM7084m == null) {
                statement.mo37278c1(4);
            } else {
                statement.mo37275M(4, strM7084m);
            }
            String strM7077f = this.f6852d.f6841c.m7077f(entity.m8014h());
            if (strM7077f == null) {
                statement.mo37278c1(5);
            } else {
                statement.mo37275M(5, strM7077f);
            }
            String strM7077f2 = this.f6852d.f6841c.m7077f(entity.m8010d());
            if (strM7077f2 == null) {
                statement.mo37278c1(6);
            } else {
                statement.mo37275M(6, strM7077f2);
            }
            String strM7077f3 = this.f6852d.f6841c.m7077f(entity.m8018l());
            if (strM7077f3 == null) {
                statement.mo37278c1(7);
            } else {
                statement.mo37275M(7, strM7077f3);
            }
            Long lM7073b = this.f6852d.f6841c.m7073b(entity.m8007a());
            if (lM7073b == null) {
                statement.mo37278c1(8);
            } else {
                statement.mo37279q0(8, lM7073b.longValue());
            }
            String strM8019m = entity.m8019m();
            if (strM8019m == null) {
                statement.mo37278c1(9);
            } else {
                statement.mo37275M(9, strM8019m);
            }
            byte[] bArrM8012f = entity.m8012f();
            if (bArrM8012f == null) {
                statement.mo37278c1(10);
            } else {
                statement.mo37280w0(10, bArrM8012f);
            }
            statement.mo37279q0(11, this.f6852d.f6841c.m7074c(entity.m8013g()));
            String strM8009c = entity.m8009c();
            if (strM8009c == null) {
                statement.mo37278c1(12);
            } else {
                statement.mo37275M(12, strM8009c);
            }
            statement.mo37279q0(13, entity.m8017k() ? 1L : 0L);
            statement.mo37279q0(14, entity.m8015i());
        }
    }

    /* JADX INFO: renamed from: P7.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC8682x {
        d(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE updates SET launch_asset_id = ? WHERE id = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC8682x {
        e(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE assets SET marked_for_deletion = 1;";
        }
    }

    /* JADX INFO: renamed from: P7.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f extends AbstractC8682x {
        f(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE assets SET marked_for_deletion = 0 WHERE id IN ( SELECT asset_id FROM updates_assets INNER JOIN updates ON updates_assets.update_id = updates.id WHERE updates.keep);";
        }
    }

    /* JADX INFO: renamed from: P7.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g extends AbstractC8682x {
        g(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE assets SET marked_for_deletion = 0 WHERE id IN ( SELECT launch_asset_id FROM updates WHERE updates.keep);";
        }
    }

    /* JADX INFO: renamed from: P7.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h extends AbstractC8682x {
        h(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE assets SET marked_for_deletion = 0 WHERE relative_path IN ( SELECT relative_path FROM assets WHERE marked_for_deletion = 0);";
        }
    }

    /* JADX INFO: renamed from: P7.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i extends AbstractC8682x {
        i(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE FROM assets WHERE marked_for_deletion = 1;";
        }
    }

    /* JADX INFO: renamed from: P7.b$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j {
        public /* synthetic */ j(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m7438a() {
            return CollectionsKt.m34527m();
        }

        private j() {
        }
    }

    public C1920b(AbstractC8675q __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f6841c = new C1822b();
        this.f6839a = __db;
        this.f6840b = new a(__db, this);
        this.f6842d = new b(__db, this);
        this.f6843e = new c(__db, this);
        this.f6844f = new d(__db);
        this.f6845g = new e(__db);
        this.f6846h = new f(__db);
        this.f6847i = new g(__db);
        this.f6848j = new h(__db);
        this.f6849k = new i(__db);
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: a */
    public boolean mo7416a(C2079d update, C2076a asset, boolean z10) {
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.f6839a.m37303e();
        try {
            boolean zMo7416a = super.mo7416a(update, asset, z10);
            this.f6839a.m37300B();
            return zMo7416a;
        } finally {
            this.f6839a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: b */
    protected void mo7417b() {
        this.f6839a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6849k.m37368b();
        try {
            this.f6839a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6839a.m37300B();
                this.f6839a.m37305i();
                this.f6849k.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6839a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6849k.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: c */
    public List mo7418c() {
        this.f6839a.m37303e();
        try {
            List listMo7418c = super.mo7418c();
            this.f6839a.m37300B();
            return listMo7418c;
        } finally {
            this.f6839a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: d */
    protected long mo7419d(C2076a asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.f6839a.m37302d();
        this.f6839a.m37303e();
        try {
            long jM37289k = this.f6840b.m37289k(asset);
            this.f6839a.m37300B();
            return jM37289k;
        } finally {
            this.f6839a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: e */
    public void mo7420e(List assets, C2079d update) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(update, "update");
        this.f6839a.m37303e();
        try {
            super.mo7420e(assets, update);
            this.f6839a.m37300B();
        } finally {
            this.f6839a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: f */
    protected void mo7421f(C2078c updateAsset) {
        Intrinsics.checkNotNullParameter(updateAsset, "updateAsset");
        this.f6839a.m37302d();
        this.f6839a.m37303e();
        try {
            this.f6842d.m37288j(updateAsset);
            this.f6839a.m37300B();
        } finally {
            this.f6839a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: h */
    protected List mo7423h(String str) throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT * FROM assets WHERE `key` = ? LIMIT 1;", 1);
        if (str == null) {
            c8679uM37358a.mo37278c1(1);
        } else {
            c8679uM37358a.mo37275M(1, str);
        }
        this.f6839a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6839a, c8679uM37358a, false, null);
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
            c8679u = c8679uM37358a;
            try {
                int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "marked_for_deletion");
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    int i10 = iM38039d2;
                    C2076a c2076a = new C2076a(cursorM38041b.isNull(iM38039d) ? null : cursorM38041b.getString(iM38039d), cursorM38041b.isNull(iM38039d2) ? null : cursorM38041b.getString(iM38039d2));
                    c2076a.m7997B(cursorM38041b.getLong(iM38039d3));
                    c2076a.m8006K(this.f6841c.m7083l(cursorM38041b.isNull(iM38039d4) ? null : cursorM38041b.getString(iM38039d4)));
                    c2076a.m7996A(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5)));
                    c2076a.m8030x(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)));
                    c2076a.m8000E(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    c2076a.m8027u(this.f6841c.m7078g(cursorM38041b.isNull(iM38039d8) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d8))));
                    if (cursorM38041b.isNull(iM38039d9)) {
                        c2076a.m8001F(null);
                    } else {
                        c2076a.m8001F(cursorM38041b.getString(iM38039d9));
                    }
                    if (cursorM38041b.isNull(iM38039d10)) {
                        c2076a.m8031y(null);
                    } else {
                        c2076a.m8031y(cursorM38041b.getBlob(iM38039d10));
                    }
                    c2076a.m8032z(this.f6841c.m7075d(cursorM38041b.getInt(iM38039d11)));
                    if (cursorM38041b.isNull(iM38039d12)) {
                        c2076a.m8029w(null);
                    } else {
                        c2076a.m8029w(cursorM38041b.getString(iM38039d12));
                    }
                    int i11 = iM38039d13;
                    c2076a.m7999D(cursorM38041b.getInt(i11) != 0);
                    arrayList.add(c2076a);
                    iM38039d13 = i11;
                    iM38039d2 = i10;
                    iM38039d = iM38039d;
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

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: i */
    public List mo7424i(UUID id) throws Throwable {
        C8679u c8679u;
        Intrinsics.checkNotNullParameter(id, "id");
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT assets.* FROM assets INNER JOIN updates_assets ON updates_assets.asset_id = assets.id INNER JOIN updates ON updates_assets.update_id = updates.id WHERE updates.id = ?;", 1);
        c8679uM37358a.mo37280w0(1, this.f6841c.m7085n(id));
        this.f6839a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6839a, c8679uM37358a, false, null);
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
            c8679u = c8679uM37358a;
            try {
                int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "marked_for_deletion");
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    int i10 = iM38039d2;
                    C2076a c2076a = new C2076a(cursorM38041b.isNull(iM38039d) ? null : cursorM38041b.getString(iM38039d), cursorM38041b.isNull(iM38039d2) ? null : cursorM38041b.getString(iM38039d2));
                    c2076a.m7997B(cursorM38041b.getLong(iM38039d3));
                    c2076a.m8006K(this.f6841c.m7083l(cursorM38041b.isNull(iM38039d4) ? null : cursorM38041b.getString(iM38039d4)));
                    c2076a.m7996A(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5)));
                    c2076a.m8030x(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)));
                    c2076a.m8000E(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    c2076a.m8027u(this.f6841c.m7078g(cursorM38041b.isNull(iM38039d8) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d8))));
                    if (cursorM38041b.isNull(iM38039d9)) {
                        c2076a.m8001F(null);
                    } else {
                        c2076a.m8001F(cursorM38041b.getString(iM38039d9));
                    }
                    if (cursorM38041b.isNull(iM38039d10)) {
                        c2076a.m8031y(null);
                    } else {
                        c2076a.m8031y(cursorM38041b.getBlob(iM38039d10));
                    }
                    c2076a.m8032z(this.f6841c.m7075d(cursorM38041b.getInt(iM38039d11)));
                    if (cursorM38041b.isNull(iM38039d12)) {
                        c2076a.m8029w(null);
                    } else {
                        c2076a.m8029w(cursorM38041b.getString(iM38039d12));
                    }
                    int i11 = iM38039d13;
                    c2076a.m7999D(cursorM38041b.getInt(i11) != 0);
                    arrayList.add(c2076a);
                    iM38039d13 = i11;
                    iM38039d2 = i10;
                    iM38039d = iM38039d;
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

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: j */
    protected List mo7425j() throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT * FROM assets WHERE marked_for_deletion = 1;", 0);
        this.f6839a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6839a, c8679uM37358a, false, null);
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
            c8679u = c8679uM37358a;
            try {
                int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "marked_for_deletion");
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    int i10 = iM38039d2;
                    C2076a c2076a = new C2076a(cursorM38041b.isNull(iM38039d) ? null : cursorM38041b.getString(iM38039d), cursorM38041b.isNull(iM38039d2) ? null : cursorM38041b.getString(iM38039d2));
                    c2076a.m7997B(cursorM38041b.getLong(iM38039d3));
                    c2076a.m8006K(this.f6841c.m7083l(cursorM38041b.isNull(iM38039d4) ? null : cursorM38041b.getString(iM38039d4)));
                    c2076a.m7996A(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d5) ? null : cursorM38041b.getString(iM38039d5)));
                    c2076a.m8030x(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d6) ? null : cursorM38041b.getString(iM38039d6)));
                    c2076a.m8000E(this.f6841c.m7081j(cursorM38041b.isNull(iM38039d7) ? null : cursorM38041b.getString(iM38039d7)));
                    c2076a.m8027u(this.f6841c.m7078g(cursorM38041b.isNull(iM38039d8) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d8))));
                    if (cursorM38041b.isNull(iM38039d9)) {
                        c2076a.m8001F(null);
                    } else {
                        c2076a.m8001F(cursorM38041b.getString(iM38039d9));
                    }
                    if (cursorM38041b.isNull(iM38039d10)) {
                        c2076a.m8031y(null);
                    } else {
                        c2076a.m8031y(cursorM38041b.getBlob(iM38039d10));
                    }
                    c2076a.m8032z(this.f6841c.m7075d(cursorM38041b.getInt(iM38039d11)));
                    if (cursorM38041b.isNull(iM38039d12)) {
                        c2076a.m8029w(null);
                    } else {
                        c2076a.m8029w(cursorM38041b.getString(iM38039d12));
                    }
                    int i11 = iM38039d13;
                    c2076a.m7999D(cursorM38041b.getInt(i11) != 0);
                    arrayList.add(c2076a);
                    iM38039d13 = i11;
                    iM38039d2 = i10;
                    iM38039d = iM38039d;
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

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: k */
    protected void mo7426k() {
        this.f6839a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6845g.m37368b();
        try {
            this.f6839a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6839a.m37300B();
                this.f6839a.m37305i();
                this.f6845g.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6839a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6845g.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: m */
    protected void mo7428m(long j10, UUID updateId) {
        Intrinsics.checkNotNullParameter(updateId, "updateId");
        this.f6839a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6844f.m37368b();
        interfaceC9097kM37368b.mo37279q0(1, j10);
        interfaceC9097kM37368b.mo37280w0(2, this.f6841c.m7085n(updateId));
        try {
            this.f6839a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6839a.m37300B();
                this.f6839a.m37305i();
                this.f6844f.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6839a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6844f.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: n */
    protected void mo7429n() {
        this.f6839a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6848j.m37368b();
        try {
            this.f6839a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6839a.m37300B();
                this.f6839a.m37305i();
                this.f6848j.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6839a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6848j.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: o */
    protected void mo7430o() {
        this.f6839a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6846h.m37368b();
        try {
            this.f6839a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6839a.m37300B();
                this.f6839a.m37305i();
                this.f6846h.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6839a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6846h.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: p */
    protected void mo7431p() {
        this.f6839a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6847i.m37368b();
        try {
            this.f6839a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6839a.m37300B();
                this.f6839a.m37305i();
                this.f6847i.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6839a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6847i.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1919a
    /* JADX INFO: renamed from: q */
    public void mo7432q(C2076a assetEntity) {
        Intrinsics.checkNotNullParameter(assetEntity, "assetEntity");
        this.f6839a.m37302d();
        this.f6839a.m37303e();
        try {
            this.f6843e.m37286j(assetEntity);
            this.f6839a.m37300B();
        } finally {
            this.f6839a.m37305i();
        }
    }
}
