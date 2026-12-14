package expo.modules.updates.p375db;

import android.content.Context;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p188P7.AbstractC1919a;
import p188P7.AbstractC1921c;
import p188P7.AbstractC1923e;
import p190P9.AbstractC1948K;
import p190P9.AbstractC2028u0;
import p516q0.AbstractC8675q;
import p516q0.C8674p;
import p528r0.AbstractC8853a;
import p565u0.InterfaceC9093g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m34231d2 = {"Lexpo/modules/updates/db/UpdatesDatabase;", "Lq0/q;", "<init>", "()V", "LP7/e;", "Q", "()LP7/e;", "LP7/a;", "O", "()LP7/a;", "LP7/c;", "P", "()LP7/c;", "p", "j", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public abstract class UpdatesDatabase extends AbstractC8675q {

    /* JADX INFO: renamed from: q */
    private static volatile UpdatesDatabase f24197q;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r */
    private static final AbstractC8853a f24198r = new C6364d();

    /* JADX INFO: renamed from: s */
    private static final AbstractC8853a f24199s = new C6365e();

    /* JADX INFO: renamed from: t */
    private static final AbstractC8853a f24200t = new C6366f();

    /* JADX INFO: renamed from: u */
    private static final AbstractC8853a f24201u = new C6367g();

    /* JADX INFO: renamed from: v */
    private static final AbstractC8853a f24202v = new C6368h();

    /* JADX INFO: renamed from: w */
    private static final AbstractC8853a f24203w = new C6369i();

    /* JADX INFO: renamed from: x */
    private static final AbstractC8853a f24204x = new C6361a();

    /* JADX INFO: renamed from: y */
    private static final AbstractC8853a f24205y = new C6362b();

    /* JADX INFO: renamed from: z */
    private static final AbstractC8853a f24206z = new C6363c();

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6361a extends AbstractC8853a {
        C6361a() {
            super(10, 11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27203c(InterfaceC9093g runInTransaction) {
            Intrinsics.checkNotNullParameter(runInTransaction, "$this$runInTransaction");
            runInTransaction.mo37251L("UPDATE `assets` SET `expected_hash` = NULL");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27222m(db2, new Function1() { // from class: O7.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6361a.m27203c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6362b extends AbstractC8853a {
        C6362b() {
            super(11, 12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27205c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE TABLE `new_updates` (`id` BLOB NOT NULL, `scope_key` TEXT NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `launch_asset_id` INTEGER, `manifest` TEXT NOT NULL, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            runInTransactionWithForeignKeysOff.mo37251L("INSERT INTO `new_updates` (`id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, `successful_launch_count`, `failed_launch_count`) SELECT `id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, `successful_launch_count`, `failed_launch_count` FROM `updates` WHERE `manifest` IS NOT NULL");
            runInTransactionWithForeignKeysOff.mo37251L("DROP TABLE `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `new_updates` RENAME TO `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE INDEX `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE UNIQUE INDEX `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6362b.m27205c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6363c extends AbstractC8853a {
        C6363c() {
            super(12, 13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27207c(InterfaceC9093g runInTransaction) {
            Intrinsics.checkNotNullParameter(runInTransaction, "$this$runInTransaction");
            runInTransaction.mo37251L("ALTER TABLE `updates` ADD COLUMN `url` TEXT");
            runInTransaction.mo37251L("ALTER TABLE `updates` ADD COLUMN `headers` TEXT");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27222m(db2, new Function1() { // from class: O7.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6363c.m27207c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6364d extends AbstractC8853a {
        C6364d() {
            super(4, 5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27209c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE TABLE `new_assets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `key` TEXT, `headers` TEXT, `type` TEXT NOT NULL, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `marked_for_deletion` INTEGER NOT NULL)");
            runInTransactionWithForeignKeysOff.mo37251L("INSERT INTO `new_assets` (`id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion`) SELECT `id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion` FROM `assets`");
            runInTransactionWithForeignKeysOff.mo37251L("DROP TABLE `assets`");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `new_assets` RENAME TO `assets`");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE UNIQUE INDEX `index_assets_key` ON `assets` (`key`)");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6364d.m27209c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6365e extends AbstractC8853a {
        C6365e() {
            super(5, 6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27211c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE TABLE `new_updates` (`id` BLOB NOT NULL, `scope_key` TEXT NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `launch_asset_id` INTEGER, `manifest` TEXT, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            runInTransactionWithForeignKeysOff.mo37260t0("INSERT INTO `new_updates` (`id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`) SELECT `id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `metadata` AS `manifest`, `status`, `keep`, ?1 AS `last_accessed` FROM `updates`", new Object[]{Long.valueOf(new Date().getTime())});
            runInTransactionWithForeignKeysOff.mo37251L("DROP TABLE `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `new_updates` RENAME TO `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE INDEX `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE UNIQUE INDEX `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6365e.m27211c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6366f extends AbstractC8853a {
        C6366f() {
            super(6, 7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27213c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE TABLE IF NOT EXISTS `new_assets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url` TEXT, `key` TEXT, `headers` TEXT, `type` TEXT, `metadata` TEXT, `download_time` INTEGER, `relative_path` TEXT, `hash` BLOB, `hash_type` INTEGER NOT NULL, `marked_for_deletion` INTEGER NOT NULL)");
            runInTransactionWithForeignKeysOff.mo37251L("INSERT INTO `new_assets` (`id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion`) SELECT `id`, `url`, `key`, `headers`, `type`, `metadata`, `download_time`, `relative_path`, `hash`, `hash_type`, `marked_for_deletion` FROM `assets`");
            runInTransactionWithForeignKeysOff.mo37251L("DROP TABLE `assets`");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `new_assets` RENAME TO `assets`");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE UNIQUE INDEX `index_assets_key` ON `assets` (`key`)");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6366f.m27213c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6367g extends AbstractC8853a {
        C6367g() {
            super(7, 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27215c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE TABLE `new_updates` (`id` BLOB NOT NULL, `scope_key` TEXT NOT NULL, `commit_time` INTEGER NOT NULL, `runtime_version` TEXT NOT NULL, `launch_asset_id` INTEGER, `manifest` TEXT, `status` INTEGER NOT NULL, `keep` INTEGER NOT NULL, `last_accessed` INTEGER NOT NULL, `successful_launch_count` INTEGER NOT NULL DEFAULT 0, `failed_launch_count` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`), FOREIGN KEY(`launch_asset_id`) REFERENCES `assets`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
            runInTransactionWithForeignKeysOff.mo37251L("INSERT INTO `new_updates` (`id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, `successful_launch_count`, `failed_launch_count`) SELECT `id`, `scope_key`, `commit_time`, `runtime_version`, `launch_asset_id`, `manifest`, `status`, `keep`, `last_accessed`, 1 AS `successful_launch_count`, 0 AS `failed_launch_count` FROM `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("DROP TABLE `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `new_updates` RENAME TO `updates`");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE INDEX `index_updates_launch_asset_id` ON `updates` (`launch_asset_id`)");
            runInTransactionWithForeignKeysOff.mo37251L("CREATE UNIQUE INDEX `index_updates_scope_key_commit_time` ON `updates` (`scope_key`, `commit_time`)");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6367g.m27215c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6368h extends AbstractC8853a {
        C6368h() {
            super(8, 9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27217c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `assets` ADD COLUMN `extra_request_headers` TEXT");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6368h.m27217c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6369i extends AbstractC8853a {
        C6369i() {
            super(9, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m27219c(InterfaceC9093g runInTransactionWithForeignKeysOff) {
            Intrinsics.checkNotNullParameter(runInTransactionWithForeignKeysOff, "$this$runInTransactionWithForeignKeysOff");
            runInTransactionWithForeignKeysOff.mo37251L("ALTER TABLE `assets` ADD COLUMN `expected_hash` TEXT");
            return Unit.f30640a;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            UpdatesDatabase.INSTANCE.m27223n(db2, new Function1() { // from class: O7.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UpdatesDatabase.C6369i.m27219c((InterfaceC9093g) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.db.UpdatesDatabase$j, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public final void m27222m(InterfaceC9093g interfaceC9093g, Function1 function1) {
            interfaceC9093g.mo37247D();
            try {
                function1.invoke(interfaceC9093g);
                interfaceC9093g.mo37258s0();
            } finally {
                interfaceC9093g.mo37250J0();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public final void m27223n(InterfaceC9093g interfaceC9093g, Function1 function1) {
            try {
                interfaceC9093g.mo37251L("PRAGMA foreign_keys=OFF");
                m27222m(interfaceC9093g, function1);
            } finally {
                interfaceC9093g.mo37251L("PRAGMA foreign_keys=ON");
            }
        }

        /* JADX INFO: renamed from: c */
        public final UpdatesDatabase m27224c(Context context, AbstractC1948K abstractC1948K) {
            UpdatesDatabase updatesDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            UpdatesDatabase updatesDatabase2 = UpdatesDatabase.f24197q;
            if (updatesDatabase2 != null) {
                return updatesDatabase2;
            }
            synchronized (this) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    AbstractC8675q.a aVarM37291a = C8674p.m37291a(applicationContext, UpdatesDatabase.class, "updates.db");
                    if (abstractC1948K != null) {
                        aVarM37291a.m37324g(AbstractC2028u0.m7845a(abstractC1948K));
                    }
                    Companion companion = UpdatesDatabase.INSTANCE;
                    updatesDatabase = (UpdatesDatabase) aVarM37291a.m37319b(companion.m27228g(), companion.m27229h(), companion.m27230i(), companion.m27231j(), companion.m27232k(), companion.m27233l(), companion.m27225d(), companion.m27226e(), companion.m27227f()).m37320c().m37322e().m37321d();
                    UpdatesDatabase.f24197q = updatesDatabase;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return updatesDatabase;
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC8853a m27225d() {
            return UpdatesDatabase.f24204x;
        }

        /* JADX INFO: renamed from: e */
        public final AbstractC8853a m27226e() {
            return UpdatesDatabase.f24205y;
        }

        /* JADX INFO: renamed from: f */
        public final AbstractC8853a m27227f() {
            return UpdatesDatabase.f24206z;
        }

        /* JADX INFO: renamed from: g */
        public final AbstractC8853a m27228g() {
            return UpdatesDatabase.f24198r;
        }

        /* JADX INFO: renamed from: h */
        public final AbstractC8853a m27229h() {
            return UpdatesDatabase.f24199s;
        }

        /* JADX INFO: renamed from: i */
        public final AbstractC8853a m27230i() {
            return UpdatesDatabase.f24200t;
        }

        /* JADX INFO: renamed from: j */
        public final AbstractC8853a m27231j() {
            return UpdatesDatabase.f24201u;
        }

        /* JADX INFO: renamed from: k */
        public final AbstractC8853a m27232k() {
            return UpdatesDatabase.f24202v;
        }

        /* JADX INFO: renamed from: l */
        public final AbstractC8853a m27233l() {
            return UpdatesDatabase.f24203w;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: O */
    public abstract AbstractC1919a mo27199O();

    /* JADX INFO: renamed from: P */
    public abstract AbstractC1921c mo27200P();

    /* JADX INFO: renamed from: Q */
    public abstract AbstractC1923e mo27201Q();
}
