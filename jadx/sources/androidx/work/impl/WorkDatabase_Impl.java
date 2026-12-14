package androidx.work.impl;

import androidx.room.C3870c;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import p157N0.C1676c;
import p157N0.C1679f;
import p157N0.C1682i;
import p157N0.C1685l;
import p157N0.C1688o;
import p157N0.C1691r;
import p157N0.C1694u;
import p157N0.InterfaceC1675b;
import p157N0.InterfaceC1678e;
import p157N0.InterfaceC1681h;
import p157N0.InterfaceC1684k;
import p157N0.InterfaceC1687n;
import p157N0.InterfaceC1690q;
import p157N0.InterfaceC1693t;
import p516q0.AbstractC8675q;
import p516q0.C8664f;
import p516q0.C8678t;
import p541s0.AbstractC8902b;
import p541s0.C8905e;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* JADX INFO: renamed from: q */
    private volatile InterfaceC1690q f16092q;

    /* JADX INFO: renamed from: r */
    private volatile InterfaceC1675b f16093r;

    /* JADX INFO: renamed from: s */
    private volatile InterfaceC1693t f16094s;

    /* JADX INFO: renamed from: t */
    private volatile InterfaceC1681h f16095t;

    /* JADX INFO: renamed from: u */
    private volatile InterfaceC1684k f16096u;

    /* JADX INFO: renamed from: v */
    private volatile InterfaceC1687n f16097v;

    /* JADX INFO: renamed from: w */
    private volatile InterfaceC1678e f16098w;

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: E */
    public InterfaceC1675b mo17856E() {
        InterfaceC1675b interfaceC1675b;
        if (this.f16093r != null) {
            return this.f16093r;
        }
        synchronized (this) {
            try {
                if (this.f16093r == null) {
                    this.f16093r = new C1676c(this);
                }
                interfaceC1675b = this.f16093r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1675b;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: I */
    public InterfaceC1678e mo17857I() {
        InterfaceC1678e interfaceC1678e;
        if (this.f16098w != null) {
            return this.f16098w;
        }
        synchronized (this) {
            try {
                if (this.f16098w == null) {
                    this.f16098w = new C1679f(this);
                }
                interfaceC1678e = this.f16098w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1678e;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: J */
    public InterfaceC1681h mo17858J() {
        InterfaceC1681h interfaceC1681h;
        if (this.f16095t != null) {
            return this.f16095t;
        }
        synchronized (this) {
            try {
                if (this.f16095t == null) {
                    this.f16095t = new C1682i(this);
                }
                interfaceC1681h = this.f16095t;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1681h;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: K */
    public InterfaceC1684k mo17859K() {
        InterfaceC1684k interfaceC1684k;
        if (this.f16096u != null) {
            return this.f16096u;
        }
        synchronized (this) {
            try {
                if (this.f16096u == null) {
                    this.f16096u = new C1685l(this);
                }
                interfaceC1684k = this.f16096u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1684k;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: L */
    public InterfaceC1687n mo17860L() {
        InterfaceC1687n interfaceC1687n;
        if (this.f16097v != null) {
            return this.f16097v;
        }
        synchronized (this) {
            try {
                if (this.f16097v == null) {
                    this.f16097v = new C1688o(this);
                }
                interfaceC1687n = this.f16097v;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1687n;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: M */
    public InterfaceC1690q mo17861M() {
        InterfaceC1690q interfaceC1690q;
        if (this.f16092q != null) {
            return this.f16092q;
        }
        synchronized (this) {
            try {
                if (this.f16092q == null) {
                    this.f16092q = new C1691r(this);
                }
                interfaceC1690q = this.f16092q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1690q;
    }

    @Override // androidx.work.impl.WorkDatabase
    /* JADX INFO: renamed from: N */
    public InterfaceC1693t mo17862N() {
        InterfaceC1693t interfaceC1693t;
        if (this.f16094s != null) {
            return this.f16094s;
        }
        synchronized (this) {
            try {
                if (this.f16094s == null) {
                    this.f16094s = new C1694u(this);
                }
                interfaceC1693t = this.f16094s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC1693t;
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: g */
    protected C3870c mo17876g() {
        return new C3870c(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // p516q0.AbstractC8675q
    /* JADX INFO: renamed from: h */
    protected InterfaceC9094h mo17877h(C8664f c8664f) {
        return c8664f.f32556c.mo17863a(InterfaceC9094h.b.m39123a(c8664f.f32554a).m39126c(c8664f.f32555b).m39125b(new C8678t(c8664f, new C3933a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).m39124a());
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase_Impl$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3933a extends C8678t.b {
        C3933a(int i10) {
            super(i10);
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: a */
        public void mo17878a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            interfaceC9093g.mo37251L("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: b */
        public void mo17879b(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `Dependency`");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `WorkSpec`");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `WorkTag`");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `SystemIdInfo`");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `WorkName`");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `WorkProgress`");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS `Preference`");
            if (((AbstractC8675q) WorkDatabase_Impl.this).f32592h != null) {
                int size = ((AbstractC8675q) WorkDatabase_Impl.this).f32592h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC8675q.b) ((AbstractC8675q) WorkDatabase_Impl.this).f32592h.get(i10)).m37326b(interfaceC9093g);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: c */
        public void mo17880c(InterfaceC9093g interfaceC9093g) {
            if (((AbstractC8675q) WorkDatabase_Impl.this).f32592h != null) {
                int size = ((AbstractC8675q) WorkDatabase_Impl.this).f32592h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC8675q.b) ((AbstractC8675q) WorkDatabase_Impl.this).f32592h.get(i10)).m37325a(interfaceC9093g);
                }
            }
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: d */
        public void mo17881d(InterfaceC9093g interfaceC9093g) {
            ((AbstractC8675q) WorkDatabase_Impl.this).f32585a = interfaceC9093g;
            interfaceC9093g.mo37251L("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.m37314w(interfaceC9093g);
            if (((AbstractC8675q) WorkDatabase_Impl.this).f32592h != null) {
                int size = ((AbstractC8675q) WorkDatabase_Impl.this).f32592h.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC8675q.b) ((AbstractC8675q) WorkDatabase_Impl.this).f32592h.get(i10)).mo17864c(interfaceC9093g);
                }
            }
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: f */
        public void mo17883f(InterfaceC9093g interfaceC9093g) throws IOException {
            AbstractC8902b.m38040a(interfaceC9093g);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: g */
        public C8678t.c mo17884g(InterfaceC9093g interfaceC9093g) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new C8905e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new C8905e.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new C8905e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new C8905e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new C8905e.e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new C8905e.e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            C8905e c8905e = new C8905e("Dependency", map, hashSet, hashSet2);
            C8905e c8905eM38046a = C8905e.m38046a(interfaceC9093g, "Dependency");
            if (!c8905e.equals(c8905eM38046a)) {
                return new C8678t.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c8905e + "\n Found:\n" + c8905eM38046a);
            }
            HashMap map2 = new HashMap(25);
            map2.put("id", new C8905e.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new C8905e.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new C8905e.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new C8905e.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new C8905e.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new C8905e.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new C8905e.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new C8905e.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new C8905e.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new C8905e.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new C8905e.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new C8905e.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("period_start_time", new C8905e.a("period_start_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new C8905e.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new C8905e.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new C8905e.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new C8905e.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("required_network_type", new C8905e.a("required_network_type", "INTEGER", false, 0, null, 1));
            map2.put("requires_charging", new C8905e.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new C8905e.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new C8905e.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new C8905e.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new C8905e.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new C8905e.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new C8905e.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new C8905e.e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new C8905e.e("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            C8905e c8905e2 = new C8905e("WorkSpec", map2, hashSet3, hashSet4);
            C8905e c8905eM38046a2 = C8905e.m38046a(interfaceC9093g, "WorkSpec");
            if (!c8905e2.equals(c8905eM38046a2)) {
                return new C8678t.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c8905e2 + "\n Found:\n" + c8905eM38046a2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new C8905e.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new C8905e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new C8905e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new C8905e.e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            C8905e c8905e3 = new C8905e("WorkTag", map3, hashSet5, hashSet6);
            C8905e c8905eM38046a3 = C8905e.m38046a(interfaceC9093g, "WorkTag");
            if (!c8905e3.equals(c8905eM38046a3)) {
                return new C8678t.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c8905e3 + "\n Found:\n" + c8905eM38046a3);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new C8905e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("system_id", new C8905e.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new C8905e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            C8905e c8905e4 = new C8905e("SystemIdInfo", map4, hashSet7, new HashSet(0));
            C8905e c8905eM38046a4 = C8905e.m38046a(interfaceC9093g, "SystemIdInfo");
            if (!c8905e4.equals(c8905eM38046a4)) {
                return new C8678t.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c8905e4 + "\n Found:\n" + c8905eM38046a4);
            }
            HashMap map5 = new HashMap(2);
            map5.put(AppMeasurementSdk.ConditionalUserProperty.NAME, new C8905e.a(AppMeasurementSdk.ConditionalUserProperty.NAME, "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new C8905e.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new C8905e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new C8905e.e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            C8905e c8905e5 = new C8905e("WorkName", map5, hashSet8, hashSet9);
            C8905e c8905eM38046a5 = C8905e.m38046a(interfaceC9093g, "WorkName");
            if (!c8905e5.equals(c8905eM38046a5)) {
                return new C8678t.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c8905e5 + "\n Found:\n" + c8905eM38046a5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new C8905e.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put(ReactProgressBarViewManager.PROP_PROGRESS, new C8905e.a(ReactProgressBarViewManager.PROP_PROGRESS, "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new C8905e.c("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            C8905e c8905e6 = new C8905e("WorkProgress", map6, hashSet10, new HashSet(0));
            C8905e c8905eM38046a6 = C8905e.m38046a(interfaceC9093g, "WorkProgress");
            if (!c8905e6.equals(c8905eM38046a6)) {
                return new C8678t.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c8905e6 + "\n Found:\n" + c8905eM38046a6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new C8905e.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new C8905e.a("long_value", "INTEGER", false, 0, null, 1));
            C8905e c8905e7 = new C8905e("Preference", map7, new HashSet(0), new HashSet(0));
            C8905e c8905eM38046a7 = C8905e.m38046a(interfaceC9093g, "Preference");
            if (c8905e7.equals(c8905eM38046a7)) {
                return new C8678t.c(true, null);
            }
            return new C8678t.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c8905e7 + "\n Found:\n" + c8905eM38046a7);
        }

        @Override // p516q0.C8678t.b
        /* JADX INFO: renamed from: e */
        public void mo17882e(InterfaceC9093g interfaceC9093g) {
        }
    }
}
