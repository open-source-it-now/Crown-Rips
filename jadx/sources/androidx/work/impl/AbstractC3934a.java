package androidx.work.impl;

import android.content.Context;
import p169O0.C1768f;
import p169O0.C1770h;
import p528r0.AbstractC8853a;
import p565u0.InterfaceC9093g;

/* JADX INFO: renamed from: androidx.work.impl.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3934a {

    /* JADX INFO: renamed from: a */
    public static AbstractC8853a f16100a = new a(1, 2);

    /* JADX INFO: renamed from: b */
    public static AbstractC8853a f16101b = new b(3, 4);

    /* JADX INFO: renamed from: c */
    public static AbstractC8853a f16102c = new c(4, 5);

    /* JADX INFO: renamed from: d */
    public static AbstractC8853a f16103d = new d(6, 7);

    /* JADX INFO: renamed from: e */
    public static AbstractC8853a f16104e = new e(7, 8);

    /* JADX INFO: renamed from: f */
    public static AbstractC8853a f16105f = new f(8, 9);

    /* JADX INFO: renamed from: g */
    public static AbstractC8853a f16106g = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8853a {
        a(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            interfaceC9093g.mo37251L("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            interfaceC9093g.mo37251L("DROP TABLE IF EXISTS alarmInfo");
            interfaceC9093g.mo37251L("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC8853a {
        b(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC8853a {
        c(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            interfaceC9093g.mo37251L("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC8853a {
        d(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AbstractC8853a {
        e(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends AbstractC8853a {
        f(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g extends AbstractC8853a {
        g(int i10, int i11) {
            super(i10, i11);
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class h extends AbstractC8853a {

        /* JADX INFO: renamed from: c */
        final Context f16107c;

        public h(Context context, int i10, int i11) {
            super(i10, i11);
            this.f16107c = context;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            if (this.f33138b >= 10) {
                interfaceC9093g.mo37260t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f16107c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class i extends AbstractC8853a {

        /* JADX INFO: renamed from: c */
        final Context f16108c;

        public i(Context context) {
            super(9, 10);
            this.f16108c = context;
        }

        @Override // p528r0.AbstractC8853a
        /* JADX INFO: renamed from: a */
        public void mo17885a(InterfaceC9093g interfaceC9093g) {
            interfaceC9093g.mo37251L("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            C1770h.m6999b(this.f16108c, interfaceC9093g);
            C1768f.m6993a(this.f16108c, interfaceC9093g);
        }
    }
}
