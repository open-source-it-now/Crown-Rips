package expo.modules.updates.p375db;

import androidx.room.C3870c;
import com.google.android.gms.common.internal.ImagesContract;
import expo.modules.updates.p375db.UpdatesDatabase_Impl;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p188P7.AbstractC1919a;
import p188P7.AbstractC1921c;
import p188P7.AbstractC1923e;
import p188P7.C1920b;
import p188P7.C1922d;
import p188P7.C1924f;
import p462l8.AbstractC8202g;
import p516q0.AbstractC8675q;
import p516q0.C8664f;
import p516q0.C8678t;
import p541s0.AbstractC8902b;
import p541s0.C8905e;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0010\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0\u000f0\fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001c0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010$¨\u0006*"}, m34231d2 = {"Lexpo/modules/updates/db/UpdatesDatabase_Impl;", "Lexpo/modules/updates/db/UpdatesDatabase;", "<init>", "()V", "Lq0/f;", "config", "Lu0/h;", "h", "(Lq0/f;)Lu0/h;", "Landroidx/room/c;", "g", "()Landroidx/room/c;", "", "Ljava/lang/Class;", "", "", "p", "()Ljava/util/Map;", "", "o", "()Ljava/util/Set;", "autoMigrationSpecs", "Lr0/a;", "j", "(Ljava/util/Map;)Ljava/util/List;", "LP7/e;", "Q", "()LP7/e;", "LP7/a;", "O", "()LP7/a;", "LP7/c;", "P", "()LP7/c;", "Lkotlin/Lazy;", "A", "Lkotlin/Lazy;", "_updateDao", "B", "_assetDao", "C", "_jSONDataDao", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class UpdatesDatabase_Impl extends UpdatesDatabase {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Lazy _updateDao = AbstractC8202g.m35228a(new Function0() { // from class: O7.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpdatesDatabase_Impl.m27239W(this.f6526a);
        }
    });

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Lazy _assetDao = AbstractC8202g.m35228a(new Function0() { // from class: O7.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpdatesDatabase_Impl.m27237U(this.f6527a);
        }
    });

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Lazy _jSONDataDao = AbstractC8202g.m35228a(new Function0() { // from class: O7.p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpdatesDatabase_Impl.m27238V(this.f6528a);
        }
    });

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase_Impl$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6371a extends C8678t.b {
        C6371a() {
            super(13);
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: a */
        public void mo17878a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.mo37251L("CREATE TABLE IF NOT EXISTS `updates` (`id` BLOB NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `scope_key` TEXT NOT NULL, `manifest` TEXT NOT NULL, `url` TEXT, `headers` TEXT, `launch_asset_id` INTEGER, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            db2.mo37251L("CREATE INDEX IF NOT EXISTS `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
            db2.mo37251L("CREATE UNIQUE INDEX IF NOT EXISTS `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
            db2.mo37251L("CREATE TABLE IF NOT EXISTS `updates_assets` (`update_id` BLOB NOT NULL, `asset_id` INTEGER NOT NULL, PRIMARY KEY(`update_id`, `asset_id`), FOREIGN KEY(`update_id`) REFERENCES `updates`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            db2.mo37251L("CREATE INDEX IF NOT EXISTS `index_updates_assets_asset_id` ON `updates_assets` (`asset_id`)");
            db2.mo37251L("CREATE TABLE IF NOT EXISTS `assets` (`key` TEXT, `type` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `headers` TEXT, `extra_request_headers` TEXT, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `expected_hash` TEXT, `marked_for_deletion` INTEGER NOT NULL)");
            db2.mo37251L("CREATE UNIQUE INDEX IF NOT EXISTS `index_assets_key` ON `assets` (`key`)");
            db2.mo37251L("CREATE TABLE IF NOT EXISTS `json_data` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, `last_updated` INTEGER NOT NULL, `scope_key` TEXT NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
            db2.mo37251L("CREATE INDEX IF NOT EXISTS `index_json_data_scope_key` ON `json_data` (`scope_key`)");
            db2.mo37251L("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            db2.mo37251L("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f2331836f27deacc936e75b3f1a360bd')");
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: b */
        public void mo17879b(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.mo37251L("DROP TABLE IF EXISTS `updates`");
            db2.mo37251L("DROP TABLE IF EXISTS `updates_assets`");
            db2.mo37251L("DROP TABLE IF EXISTS `assets`");
            db2.mo37251L("DROP TABLE IF EXISTS `json_data`");
            List list = ((AbstractC8675q) UpdatesDatabase_Impl.this).f32592h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC8675q.b) it.next()).m37326b(db2);
                }
            }
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: c */
        public void mo17880c(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            List list = ((AbstractC8675q) UpdatesDatabase_Impl.this).f32592h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC8675q.b) it.next()).m37325a(db2);
                }
            }
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: d */
        public void mo17881d(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            ((AbstractC8675q) UpdatesDatabase_Impl.this).f32585a = db2;
            db2.mo37251L("PRAGMA foreign_keys = ON");
            UpdatesDatabase_Impl.this.m37314w(db2);
            List list = ((AbstractC8675q) UpdatesDatabase_Impl.this).f32592h;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC8675q.b) it.next()).mo17864c(db2);
                }
            }
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: e */
        public void mo17882e(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: f */
        public void mo17883f(InterfaceC9093g db2) throws IOException {
            Intrinsics.checkNotNullParameter(db2, "db");
            AbstractC8902b.m38040a(db2);
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: g */
        public C8678t.c mo17884g(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            HashMap map = new HashMap(13);
            map.put("id", new C8905e.a("id", "BLOB", true, 1, null, 1));
            map.put("commit_time", new C8905e.a("commit_time", "INTEGER", true, 0, null, 1));
            map.put("runtime_version", new C8905e.a("runtime_version", "TEXT", true, 0, null, 1));
            map.put("scope_key", new C8905e.a("scope_key", "TEXT", true, 0, null, 1));
            map.put("manifest", new C8905e.a("manifest", "TEXT", true, 0, null, 1));
            map.put(ImagesContract.URL, new C8905e.a(ImagesContract.URL, "TEXT", false, 0, null, 1));
            map.put("headers", new C8905e.a("headers", "TEXT", false, 0, null, 1));
            map.put("launch_asset_id", new C8905e.a("launch_asset_id", "INTEGER", false, 0, null, 1));
            map.put("status", new C8905e.a("status", "INTEGER", true, 0, null, 1));
            map.put("keep", new C8905e.a("keep", "INTEGER", true, 0, null, 1));
            map.put("last_accessed", new C8905e.a("last_accessed", "INTEGER", true, 0, null, 1));
            map.put("successful_launch_count", new C8905e.a("successful_launch_count", "INTEGER", true, 0, "0", 1));
            map.put("failed_launch_count", new C8905e.a("failed_launch_count", "INTEGER", true, 0, "0", 1));
            HashSet hashSet = new HashSet(1);
            hashSet.add(new C8905e.c("assets", "CASCADE", "NO ACTION", CollectionsKt.m34519e("launch_asset_id"), CollectionsKt.m34519e("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new C8905e.e("index_updates_launch_asset_id", false, CollectionsKt.m34519e("launch_asset_id"), CollectionsKt.m34519e("ASC")));
            hashSet2.add(new C8905e.e("index_updates_scope_key_commit_time", true, CollectionsKt.m34530p("scope_key", "commit_time"), CollectionsKt.m34530p("ASC", "ASC")));
            C8905e c8905e = new C8905e("updates", map, hashSet, hashSet2);
            C8905e.b bVar = C8905e.f33286e;
            C8905e c8905eM38050a = bVar.m38050a(db2, "updates");
            if (!c8905e.equals(c8905eM38050a)) {
                return new C8678t.c(false, "updates(expo.modules.updates.db.entity.UpdateEntity).\n Expected:\n" + c8905e + "\n Found:\n" + c8905eM38050a);
            }
            HashMap map2 = new HashMap(2);
            map2.put("update_id", new C8905e.a("update_id", "BLOB", true, 1, null, 1));
            map2.put("asset_id", new C8905e.a("asset_id", "INTEGER", true, 2, null, 1));
            HashSet hashSet3 = new HashSet(2);
            hashSet3.add(new C8905e.c("updates", "CASCADE", "NO ACTION", CollectionsKt.m34519e("update_id"), CollectionsKt.m34519e("id")));
            hashSet3.add(new C8905e.c("assets", "CASCADE", "NO ACTION", CollectionsKt.m34519e("asset_id"), CollectionsKt.m34519e("id")));
            HashSet hashSet4 = new HashSet(1);
            hashSet4.add(new C8905e.e("index_updates_assets_asset_id", false, CollectionsKt.m34519e("asset_id"), CollectionsKt.m34519e("ASC")));
            C8905e c8905e2 = new C8905e("updates_assets", map2, hashSet3, hashSet4);
            C8905e c8905eM38050a2 = bVar.m38050a(db2, "updates_assets");
            if (!c8905e2.equals(c8905eM38050a2)) {
                return new C8678t.c(false, "updates_assets(expo.modules.updates.db.entity.UpdateAssetEntity).\n Expected:\n" + c8905e2 + "\n Found:\n" + c8905eM38050a2);
            }
            HashMap map3 = new HashMap(13);
            map3.put("key", new C8905e.a("key", "TEXT", false, 0, null, 1));
            map3.put("type", new C8905e.a("type", "TEXT", false, 0, null, 1));
            map3.put("id", new C8905e.a("id", "INTEGER", true, 1, null, 1));
            map3.put(ImagesContract.URL, new C8905e.a(ImagesContract.URL, "TEXT", false, 0, null, 1));
            map3.put("headers", new C8905e.a("headers", "TEXT", false, 0, null, 1));
            map3.put("extra_request_headers", new C8905e.a("extra_request_headers", "TEXT", false, 0, null, 1));
            map3.put("metadata", new C8905e.a("metadata", "TEXT", false, 0, null, 1));
            map3.put("download_time", new C8905e.a("download_time", "INTEGER", false, 0, null, 1));
            map3.put("relative_path", new C8905e.a("relative_path", "TEXT", false, 0, null, 1));
            map3.put("hash", new C8905e.a("hash", "BLOB", false, 0, null, 1));
            map3.put("hash_type", new C8905e.a("hash_type", "INTEGER", true, 0, null, 1));
            map3.put("expected_hash", new C8905e.a("expected_hash", "TEXT", false, 0, null, 1));
            map3.put("marked_for_deletion", new C8905e.a("marked_for_deletion", "INTEGER", true, 0, null, 1));
            HashSet hashSet5 = new HashSet(0);
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new C8905e.e("index_assets_key", true, CollectionsKt.m34519e("key"), CollectionsKt.m34519e("ASC")));
            C8905e c8905e3 = new C8905e("assets", map3, hashSet5, hashSet6);
            C8905e c8905eM38050a3 = bVar.m38050a(db2, "assets");
            if (!c8905e3.equals(c8905eM38050a3)) {
                return new C8678t.c(false, "assets(expo.modules.updates.db.entity.AssetEntity).\n Expected:\n" + c8905e3 + "\n Found:\n" + c8905eM38050a3);
            }
            HashMap map4 = new HashMap(5);
            map4.put("key", new C8905e.a("key", "TEXT", true, 0, null, 1));
            map4.put("value", new C8905e.a("value", "TEXT", true, 0, null, 1));
            map4.put("last_updated", new C8905e.a("last_updated", "INTEGER", true, 0, null, 1));
            map4.put("scope_key", new C8905e.a("scope_key", "TEXT", true, 0, null, 1));
            map4.put("id", new C8905e.a("id", "INTEGER", true, 1, null, 1));
            HashSet hashSet7 = new HashSet(0);
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new C8905e.e("index_json_data_scope_key", false, CollectionsKt.m34519e("scope_key"), CollectionsKt.m34519e("ASC")));
            C8905e c8905e4 = new C8905e("json_data", map4, hashSet7, hashSet8);
            C8905e c8905eM38050a4 = bVar.m38050a(db2, "json_data");
            if (c8905e4.equals(c8905eM38050a4)) {
                return new C8678t.c(true, null);
            }
            return new C8678t.c(false, "json_data(expo.modules.updates.db.entity.JSONDataEntity).\n Expected:\n" + c8905e4 + "\n Found:\n" + c8905eM38050a4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final C1920b m27237U(UpdatesDatabase_Impl updatesDatabase_Impl) {
        return new C1920b(updatesDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final C1922d m27238V(UpdatesDatabase_Impl updatesDatabase_Impl) {
        return new C1922d(updatesDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final C1924f m27239W(UpdatesDatabase_Impl updatesDatabase_Impl) {
        return new C1924f(updatesDatabase_Impl);
    }

    @Override // expo.modules.updates.p375db.UpdatesDatabase
    /* JADX INFO: renamed from: O */
    public AbstractC1919a mo27199O() {
        return (AbstractC1919a) this._assetDao.getValue();
    }

    @Override // expo.modules.updates.p375db.UpdatesDatabase
    /* JADX INFO: renamed from: P */
    public AbstractC1921c mo27200P() {
        return (AbstractC1921c) this._jSONDataDao.getValue();
    }

    @Override // expo.modules.updates.p375db.UpdatesDatabase
    /* JADX INFO: renamed from: Q */
    public AbstractC1923e mo27201Q() {
        return (AbstractC1923e) this._updateDao.getValue();
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: g */
    protected C3870c mo17876g() {
        return new C3870c(this, new HashMap(0), new HashMap(0), "updates", "updates_assets", "assets", "json_data");
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: h */
    protected InterfaceC9094h mo17877h(C8664f config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.f32556c.mo17863a(InterfaceC9094h.b.f34204f.m39128a(config.f32554a).m39126c(config.f32555b).m39125b(new C8678t(config, new C6371a(), "f2331836f27deacc936e75b3f1a360bd", "b5440ed496eaba333f58c3ce160f54f8")).m39124a());
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: j */
    public List mo27243j(Map autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: o */
    public Set mo27244o() {
        return new HashSet();
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: p */
    protected Map mo27245p() {
        HashMap map = new HashMap();
        map.put(AbstractC1923e.class, C1924f.f6866l.m7480a());
        map.put(AbstractC1919a.class, C1920b.f6838l.m7438a());
        map.put(AbstractC1921c.class, C1922d.f6860e.m7452a());
        return map;
    }
}
