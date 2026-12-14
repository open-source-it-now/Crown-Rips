package p157N0;

import android.database.Cursor;
import androidx.work.C3924c;
import androidx.work.C3926e;
import androidx.work.EnumC3963w;
import java.util.ArrayList;
import java.util.List;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.AbstractC8682x;
import p516q0.C8679u;
import p541s0.AbstractC8901a;
import p541s0.AbstractC8902b;
import p541s0.AbstractC8904d;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: N0.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1691r implements InterfaceC1690q {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f5539a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f5540b;

    /* JADX INFO: renamed from: c */
    private final AbstractC8682x f5541c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8682x f5542d;

    /* JADX INFO: renamed from: e */
    private final AbstractC8682x f5543e;

    /* JADX INFO: renamed from: f */
    private final AbstractC8682x f5544f;

    /* JADX INFO: renamed from: g */
    private final AbstractC8682x f5545g;

    /* JADX INFO: renamed from: h */
    private final AbstractC8682x f5546h;

    /* JADX INFO: renamed from: i */
    private final AbstractC8682x f5547i;

    /* JADX INFO: renamed from: j */
    private final AbstractC8682x f5548j;

    /* JADX INFO: renamed from: N0.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8667i {
        a(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k interfaceC9097k, C1689p c1689p) throws Throwable {
            String str = c1689p.f5519a;
            if (str == null) {
                interfaceC9097k.mo37278c1(1);
            } else {
                interfaceC9097k.mo37275M(1, str);
            }
            interfaceC9097k.mo37279q0(2, AbstractC1695v.m6547j(c1689p.f5520b));
            String str2 = c1689p.f5521c;
            if (str2 == null) {
                interfaceC9097k.mo37278c1(3);
            } else {
                interfaceC9097k.mo37275M(3, str2);
            }
            String str3 = c1689p.f5522d;
            if (str3 == null) {
                interfaceC9097k.mo37278c1(4);
            } else {
                interfaceC9097k.mo37275M(4, str3);
            }
            byte[] bArrM17840l = C3926e.m17840l(c1689p.f5523e);
            if (bArrM17840l == null) {
                interfaceC9097k.mo37278c1(5);
            } else {
                interfaceC9097k.mo37280w0(5, bArrM17840l);
            }
            byte[] bArrM17840l2 = C3926e.m17840l(c1689p.f5524f);
            if (bArrM17840l2 == null) {
                interfaceC9097k.mo37278c1(6);
            } else {
                interfaceC9097k.mo37280w0(6, bArrM17840l2);
            }
            interfaceC9097k.mo37279q0(7, c1689p.f5525g);
            interfaceC9097k.mo37279q0(8, c1689p.f5526h);
            interfaceC9097k.mo37279q0(9, c1689p.f5527i);
            interfaceC9097k.mo37279q0(10, c1689p.f5529k);
            interfaceC9097k.mo37279q0(11, AbstractC1695v.m6538a(c1689p.f5530l));
            interfaceC9097k.mo37279q0(12, c1689p.f5531m);
            interfaceC9097k.mo37279q0(13, c1689p.f5532n);
            interfaceC9097k.mo37279q0(14, c1689p.f5533o);
            interfaceC9097k.mo37279q0(15, c1689p.f5534p);
            interfaceC9097k.mo37279q0(16, c1689p.f5535q ? 1L : 0L);
            interfaceC9097k.mo37279q0(17, AbstractC1695v.m6546i(c1689p.f5536r));
            C3924c c3924c = c1689p.f5528j;
            if (c3924c == null) {
                interfaceC9097k.mo37278c1(18);
                interfaceC9097k.mo37278c1(19);
                interfaceC9097k.mo37278c1(20);
                interfaceC9097k.mo37278c1(21);
                interfaceC9097k.mo37278c1(22);
                interfaceC9097k.mo37278c1(23);
                interfaceC9097k.mo37278c1(24);
                interfaceC9097k.mo37278c1(25);
                return;
            }
            interfaceC9097k.mo37279q0(18, AbstractC1695v.m6545h(c3924c.m17810b()));
            interfaceC9097k.mo37279q0(19, c3924c.m17815g() ? 1L : 0L);
            interfaceC9097k.mo37279q0(20, c3924c.m17816h() ? 1L : 0L);
            interfaceC9097k.mo37279q0(21, c3924c.m17814f() ? 1L : 0L);
            interfaceC9097k.mo37279q0(22, c3924c.m17817i() ? 1L : 0L);
            interfaceC9097k.mo37279q0(23, c3924c.m17811c());
            interfaceC9097k.mo37279q0(24, c3924c.m17812d());
            byte[] bArrM6540c = AbstractC1695v.m6540c(c3924c.m17809a());
            if (bArrM6540c == null) {
                interfaceC9097k.mo37278c1(25);
            } else {
                interfaceC9097k.mo37280w0(25, bArrM6540c);
            }
        }
    }

    /* JADX INFO: renamed from: N0.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC8682x {
        b(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: N0.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends AbstractC8682x {
        c(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: N0.r$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends AbstractC8682x {
        d(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: N0.r$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends AbstractC8682x {
        e(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: N0.r$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends AbstractC8682x {
        f(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: N0.r$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g extends AbstractC8682x {
        g(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* JADX INFO: renamed from: N0.r$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h extends AbstractC8682x {
        h(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* JADX INFO: renamed from: N0.r$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i extends AbstractC8682x {
        i(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public C1691r(AbstractC8675q abstractC8675q) {
        this.f5539a = abstractC8675q;
        this.f5540b = new a(abstractC8675q);
        this.f5541c = new b(abstractC8675q);
        this.f5542d = new c(abstractC8675q);
        this.f5543e = new d(abstractC8675q);
        this.f5544f = new e(abstractC8675q);
        this.f5545g = new f(abstractC8675q);
        this.f5546h = new g(abstractC8675q);
        this.f5547i = new h(abstractC8675q);
        this.f5548j = new i(abstractC8675q);
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: a */
    public void mo6514a(String str) {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5541c.m37368b();
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37275M(1, str);
        }
        this.f5539a.m37303e();
        try {
            interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
        } finally {
            this.f5539a.m37305i();
            this.f5541c.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: b */
    public int mo6515b(EnumC3963w enumC3963w, String... strArr) {
        this.f5539a.m37302d();
        StringBuilder sbM38045b = AbstractC8904d.m38045b();
        sbM38045b.append("UPDATE workspec SET state=");
        sbM38045b.append("?");
        sbM38045b.append(" WHERE id IN (");
        AbstractC8904d.m38044a(sbM38045b, strArr.length);
        sbM38045b.append(")");
        InterfaceC9097k interfaceC9097kM37304f = this.f5539a.m37304f(sbM38045b.toString());
        interfaceC9097kM37304f.mo37279q0(1, AbstractC1695v.m6547j(enumC3963w));
        int i10 = 2;
        for (String str : strArr) {
            if (str == null) {
                interfaceC9097kM37304f.mo37278c1(i10);
            } else {
                interfaceC9097kM37304f.mo37275M(i10, str);
            }
            i10++;
        }
        this.f5539a.m37303e();
        try {
            int iMo37276R = interfaceC9097kM37304f.mo37276R();
            this.f5539a.m37300B();
            return iMo37276R;
        } finally {
            this.f5539a.m37305i();
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: c */
    public int mo6516c(String str, long j10) {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5546h.m37368b();
        interfaceC9097kM37368b.mo37279q0(1, j10);
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(2);
        } else {
            interfaceC9097kM37368b.mo37275M(2, str);
        }
        this.f5539a.m37303e();
        try {
            int iMo37276R = interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
            return iMo37276R;
        } finally {
            this.f5539a.m37305i();
            this.f5546h.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: d */
    public List mo6517d(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "state");
            ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
            while (cursorM38041b.moveToNext()) {
                C1689p.b bVar = new C1689p.b();
                bVar.f5537a = cursorM38041b.getString(iM38039d);
                bVar.f5538b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d2));
                arrayList.add(bVar);
            }
            cursorM38041b.close();
            c8679uM37353h.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM38041b.close();
            c8679uM37353h.release();
            throw th;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: e */
    public List mo6518e(long j10) throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        c8679uM37353h.mo37279q0(1, j10);
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "required_network_type");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "requires_charging");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "requires_device_idle");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "requires_battery_not_low");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "requires_storage_not_low");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "trigger_content_update_delay");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "trigger_max_content_delay");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "content_uri_triggers");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "state");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "worker_class_name");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "input_merger_class_name");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "input");
            int iM38039d14 = AbstractC8901a.m38039d(cursorM38041b, "output");
            c8679u = c8679uM37353h;
            try {
                int iM38039d15 = AbstractC8901a.m38039d(cursorM38041b, "initial_delay");
                int iM38039d16 = AbstractC8901a.m38039d(cursorM38041b, "interval_duration");
                int iM38039d17 = AbstractC8901a.m38039d(cursorM38041b, "flex_duration");
                int iM38039d18 = AbstractC8901a.m38039d(cursorM38041b, "run_attempt_count");
                int iM38039d19 = AbstractC8901a.m38039d(cursorM38041b, "backoff_policy");
                int iM38039d20 = AbstractC8901a.m38039d(cursorM38041b, "backoff_delay_duration");
                int iM38039d21 = AbstractC8901a.m38039d(cursorM38041b, "period_start_time");
                int iM38039d22 = AbstractC8901a.m38039d(cursorM38041b, "minimum_retention_duration");
                int iM38039d23 = AbstractC8901a.m38039d(cursorM38041b, "schedule_requested_at");
                int iM38039d24 = AbstractC8901a.m38039d(cursorM38041b, "run_in_foreground");
                int iM38039d25 = AbstractC8901a.m38039d(cursorM38041b, "out_of_quota_policy");
                int i10 = iM38039d14;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    String string = cursorM38041b.getString(iM38039d9);
                    int i11 = iM38039d9;
                    String string2 = cursorM38041b.getString(iM38039d11);
                    int i12 = iM38039d11;
                    C3924c c3924c = new C3924c();
                    int i13 = iM38039d;
                    c3924c.m17819k(AbstractC1695v.m6542e(cursorM38041b.getInt(iM38039d)));
                    c3924c.m17821m(cursorM38041b.getInt(iM38039d2) != 0);
                    c3924c.m17822n(cursorM38041b.getInt(iM38039d3) != 0);
                    c3924c.m17820l(cursorM38041b.getInt(iM38039d4) != 0);
                    c3924c.m17823o(cursorM38041b.getInt(iM38039d5) != 0);
                    int i14 = iM38039d2;
                    int i15 = iM38039d3;
                    c3924c.m17824p(cursorM38041b.getLong(iM38039d6));
                    c3924c.m17825q(cursorM38041b.getLong(iM38039d7));
                    c3924c.m17818j(AbstractC1695v.m6539b(cursorM38041b.getBlob(iM38039d8)));
                    C1689p c1689p = new C1689p(string, string2);
                    c1689p.f5520b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d10));
                    c1689p.f5522d = cursorM38041b.getString(iM38039d12);
                    c1689p.f5523e = C3926e.m17839g(cursorM38041b.getBlob(iM38039d13));
                    int i16 = i10;
                    c1689p.f5524f = C3926e.m17839g(cursorM38041b.getBlob(i16));
                    int i17 = iM38039d15;
                    int i18 = iM38039d4;
                    int i19 = iM38039d5;
                    c1689p.f5525g = cursorM38041b.getLong(i17);
                    int i20 = iM38039d16;
                    int i21 = iM38039d6;
                    c1689p.f5526h = cursorM38041b.getLong(i20);
                    int i22 = iM38039d17;
                    c1689p.f5527i = cursorM38041b.getLong(i22);
                    int i23 = iM38039d18;
                    c1689p.f5529k = cursorM38041b.getInt(i23);
                    int i24 = iM38039d19;
                    c1689p.f5530l = AbstractC1695v.m6541d(cursorM38041b.getInt(i24));
                    iM38039d18 = i23;
                    int i25 = iM38039d20;
                    c1689p.f5531m = cursorM38041b.getLong(i25);
                    int i26 = iM38039d21;
                    c1689p.f5532n = cursorM38041b.getLong(i26);
                    int i27 = iM38039d22;
                    c1689p.f5533o = cursorM38041b.getLong(i27);
                    int i28 = iM38039d23;
                    c1689p.f5534p = cursorM38041b.getLong(i28);
                    int i29 = iM38039d24;
                    c1689p.f5535q = cursorM38041b.getInt(i29) != 0;
                    int i30 = iM38039d25;
                    c1689p.f5536r = AbstractC1695v.m6543f(cursorM38041b.getInt(i30));
                    c1689p.f5528j = c3924c;
                    arrayList.add(c1689p);
                    iM38039d6 = i21;
                    iM38039d16 = i20;
                    iM38039d17 = i22;
                    iM38039d21 = i26;
                    i10 = i16;
                    iM38039d24 = i29;
                    iM38039d2 = i14;
                    iM38039d19 = i24;
                    iM38039d20 = i25;
                    iM38039d11 = i12;
                    iM38039d3 = i15;
                    iM38039d = i13;
                    iM38039d25 = i30;
                    iM38039d4 = i18;
                    iM38039d15 = i17;
                    iM38039d22 = i27;
                    iM38039d23 = i28;
                    iM38039d5 = i19;
                    iM38039d9 = i11;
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
            c8679u = c8679uM37353h;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: f */
    public List mo6519f(int i10) throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        c8679uM37353h.mo37279q0(1, i10);
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "required_network_type");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "requires_charging");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "requires_device_idle");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "requires_battery_not_low");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "requires_storage_not_low");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "trigger_content_update_delay");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "trigger_max_content_delay");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "content_uri_triggers");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "state");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "worker_class_name");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "input_merger_class_name");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "input");
            int iM38039d14 = AbstractC8901a.m38039d(cursorM38041b, "output");
            c8679u = c8679uM37353h;
            try {
                int iM38039d15 = AbstractC8901a.m38039d(cursorM38041b, "initial_delay");
                int iM38039d16 = AbstractC8901a.m38039d(cursorM38041b, "interval_duration");
                int iM38039d17 = AbstractC8901a.m38039d(cursorM38041b, "flex_duration");
                int iM38039d18 = AbstractC8901a.m38039d(cursorM38041b, "run_attempt_count");
                int iM38039d19 = AbstractC8901a.m38039d(cursorM38041b, "backoff_policy");
                int iM38039d20 = AbstractC8901a.m38039d(cursorM38041b, "backoff_delay_duration");
                int iM38039d21 = AbstractC8901a.m38039d(cursorM38041b, "period_start_time");
                int iM38039d22 = AbstractC8901a.m38039d(cursorM38041b, "minimum_retention_duration");
                int iM38039d23 = AbstractC8901a.m38039d(cursorM38041b, "schedule_requested_at");
                int iM38039d24 = AbstractC8901a.m38039d(cursorM38041b, "run_in_foreground");
                int iM38039d25 = AbstractC8901a.m38039d(cursorM38041b, "out_of_quota_policy");
                int i11 = iM38039d14;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    String string = cursorM38041b.getString(iM38039d9);
                    int i12 = iM38039d9;
                    String string2 = cursorM38041b.getString(iM38039d11);
                    int i13 = iM38039d11;
                    C3924c c3924c = new C3924c();
                    int i14 = iM38039d;
                    c3924c.m17819k(AbstractC1695v.m6542e(cursorM38041b.getInt(iM38039d)));
                    c3924c.m17821m(cursorM38041b.getInt(iM38039d2) != 0);
                    c3924c.m17822n(cursorM38041b.getInt(iM38039d3) != 0);
                    c3924c.m17820l(cursorM38041b.getInt(iM38039d4) != 0);
                    c3924c.m17823o(cursorM38041b.getInt(iM38039d5) != 0);
                    int i15 = iM38039d2;
                    int i16 = iM38039d3;
                    c3924c.m17824p(cursorM38041b.getLong(iM38039d6));
                    c3924c.m17825q(cursorM38041b.getLong(iM38039d7));
                    c3924c.m17818j(AbstractC1695v.m6539b(cursorM38041b.getBlob(iM38039d8)));
                    C1689p c1689p = new C1689p(string, string2);
                    c1689p.f5520b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d10));
                    c1689p.f5522d = cursorM38041b.getString(iM38039d12);
                    c1689p.f5523e = C3926e.m17839g(cursorM38041b.getBlob(iM38039d13));
                    int i17 = i11;
                    c1689p.f5524f = C3926e.m17839g(cursorM38041b.getBlob(i17));
                    int i18 = iM38039d15;
                    int i19 = iM38039d4;
                    int i20 = iM38039d5;
                    c1689p.f5525g = cursorM38041b.getLong(i18);
                    int i21 = iM38039d16;
                    int i22 = iM38039d6;
                    c1689p.f5526h = cursorM38041b.getLong(i21);
                    int i23 = iM38039d17;
                    c1689p.f5527i = cursorM38041b.getLong(i23);
                    int i24 = iM38039d18;
                    c1689p.f5529k = cursorM38041b.getInt(i24);
                    int i25 = iM38039d19;
                    c1689p.f5530l = AbstractC1695v.m6541d(cursorM38041b.getInt(i25));
                    iM38039d18 = i24;
                    int i26 = iM38039d20;
                    c1689p.f5531m = cursorM38041b.getLong(i26);
                    int i27 = iM38039d21;
                    c1689p.f5532n = cursorM38041b.getLong(i27);
                    int i28 = iM38039d22;
                    c1689p.f5533o = cursorM38041b.getLong(i28);
                    int i29 = iM38039d23;
                    c1689p.f5534p = cursorM38041b.getLong(i29);
                    int i30 = iM38039d24;
                    c1689p.f5535q = cursorM38041b.getInt(i30) != 0;
                    int i31 = iM38039d25;
                    c1689p.f5536r = AbstractC1695v.m6543f(cursorM38041b.getInt(i31));
                    c1689p.f5528j = c3924c;
                    arrayList.add(c1689p);
                    iM38039d21 = i27;
                    iM38039d6 = i22;
                    iM38039d16 = i21;
                    iM38039d17 = i23;
                    i11 = i17;
                    iM38039d24 = i30;
                    iM38039d2 = i15;
                    iM38039d19 = i25;
                    iM38039d20 = i26;
                    iM38039d11 = i13;
                    iM38039d3 = i16;
                    iM38039d = i14;
                    iM38039d25 = i31;
                    iM38039d4 = i19;
                    iM38039d15 = i18;
                    iM38039d22 = i28;
                    iM38039d23 = i29;
                    iM38039d5 = i20;
                    iM38039d9 = i12;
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
            c8679u = c8679uM37353h;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: g */
    public List mo6520g() throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "required_network_type");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "requires_charging");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "requires_device_idle");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "requires_battery_not_low");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "requires_storage_not_low");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "trigger_content_update_delay");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "trigger_max_content_delay");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "content_uri_triggers");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "state");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "worker_class_name");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "input_merger_class_name");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "input");
            int iM38039d14 = AbstractC8901a.m38039d(cursorM38041b, "output");
            c8679u = c8679uM37353h;
            try {
                int iM38039d15 = AbstractC8901a.m38039d(cursorM38041b, "initial_delay");
                int iM38039d16 = AbstractC8901a.m38039d(cursorM38041b, "interval_duration");
                int iM38039d17 = AbstractC8901a.m38039d(cursorM38041b, "flex_duration");
                int iM38039d18 = AbstractC8901a.m38039d(cursorM38041b, "run_attempt_count");
                int iM38039d19 = AbstractC8901a.m38039d(cursorM38041b, "backoff_policy");
                int iM38039d20 = AbstractC8901a.m38039d(cursorM38041b, "backoff_delay_duration");
                int iM38039d21 = AbstractC8901a.m38039d(cursorM38041b, "period_start_time");
                int iM38039d22 = AbstractC8901a.m38039d(cursorM38041b, "minimum_retention_duration");
                int iM38039d23 = AbstractC8901a.m38039d(cursorM38041b, "schedule_requested_at");
                int iM38039d24 = AbstractC8901a.m38039d(cursorM38041b, "run_in_foreground");
                int iM38039d25 = AbstractC8901a.m38039d(cursorM38041b, "out_of_quota_policy");
                int i10 = iM38039d14;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    String string = cursorM38041b.getString(iM38039d9);
                    int i11 = iM38039d9;
                    String string2 = cursorM38041b.getString(iM38039d11);
                    int i12 = iM38039d11;
                    C3924c c3924c = new C3924c();
                    int i13 = iM38039d;
                    c3924c.m17819k(AbstractC1695v.m6542e(cursorM38041b.getInt(iM38039d)));
                    c3924c.m17821m(cursorM38041b.getInt(iM38039d2) != 0);
                    c3924c.m17822n(cursorM38041b.getInt(iM38039d3) != 0);
                    c3924c.m17820l(cursorM38041b.getInt(iM38039d4) != 0);
                    c3924c.m17823o(cursorM38041b.getInt(iM38039d5) != 0);
                    int i14 = iM38039d2;
                    int i15 = iM38039d3;
                    c3924c.m17824p(cursorM38041b.getLong(iM38039d6));
                    c3924c.m17825q(cursorM38041b.getLong(iM38039d7));
                    c3924c.m17818j(AbstractC1695v.m6539b(cursorM38041b.getBlob(iM38039d8)));
                    C1689p c1689p = new C1689p(string, string2);
                    c1689p.f5520b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d10));
                    c1689p.f5522d = cursorM38041b.getString(iM38039d12);
                    c1689p.f5523e = C3926e.m17839g(cursorM38041b.getBlob(iM38039d13));
                    int i16 = i10;
                    c1689p.f5524f = C3926e.m17839g(cursorM38041b.getBlob(i16));
                    int i17 = iM38039d15;
                    int i18 = iM38039d4;
                    int i19 = iM38039d5;
                    c1689p.f5525g = cursorM38041b.getLong(i17);
                    int i20 = iM38039d16;
                    int i21 = iM38039d6;
                    c1689p.f5526h = cursorM38041b.getLong(i20);
                    int i22 = iM38039d17;
                    c1689p.f5527i = cursorM38041b.getLong(i22);
                    int i23 = iM38039d18;
                    c1689p.f5529k = cursorM38041b.getInt(i23);
                    int i24 = iM38039d19;
                    c1689p.f5530l = AbstractC1695v.m6541d(cursorM38041b.getInt(i24));
                    iM38039d18 = i23;
                    int i25 = iM38039d20;
                    c1689p.f5531m = cursorM38041b.getLong(i25);
                    int i26 = iM38039d21;
                    c1689p.f5532n = cursorM38041b.getLong(i26);
                    int i27 = iM38039d22;
                    c1689p.f5533o = cursorM38041b.getLong(i27);
                    int i28 = iM38039d23;
                    c1689p.f5534p = cursorM38041b.getLong(i28);
                    int i29 = iM38039d24;
                    c1689p.f5535q = cursorM38041b.getInt(i29) != 0;
                    int i30 = iM38039d25;
                    c1689p.f5536r = AbstractC1695v.m6543f(cursorM38041b.getInt(i30));
                    c1689p.f5528j = c3924c;
                    arrayList.add(c1689p);
                    iM38039d21 = i26;
                    iM38039d6 = i21;
                    iM38039d16 = i20;
                    iM38039d17 = i22;
                    i10 = i16;
                    iM38039d24 = i29;
                    iM38039d2 = i14;
                    iM38039d19 = i24;
                    iM38039d20 = i25;
                    iM38039d11 = i12;
                    iM38039d = i13;
                    iM38039d3 = i15;
                    iM38039d25 = i30;
                    iM38039d4 = i18;
                    iM38039d15 = i17;
                    iM38039d22 = i27;
                    iM38039d23 = i28;
                    iM38039d5 = i19;
                    iM38039d9 = i11;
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
            c8679u = c8679uM37353h;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: h */
    public void mo6521h(String str, C3926e c3926e) throws Throwable {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5542d.m37368b();
        byte[] bArrM17840l = C3926e.m17840l(c3926e);
        if (bArrM17840l == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37280w0(1, bArrM17840l);
        }
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(2);
        } else {
            interfaceC9097kM37368b.mo37275M(2, str);
        }
        this.f5539a.m37303e();
        try {
            interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
        } finally {
            this.f5539a.m37305i();
            this.f5542d.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: i */
    public List mo6522i() throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "required_network_type");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "requires_charging");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "requires_device_idle");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "requires_battery_not_low");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "requires_storage_not_low");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "trigger_content_update_delay");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "trigger_max_content_delay");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "content_uri_triggers");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "state");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "worker_class_name");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "input_merger_class_name");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "input");
            int iM38039d14 = AbstractC8901a.m38039d(cursorM38041b, "output");
            c8679u = c8679uM37353h;
            try {
                int iM38039d15 = AbstractC8901a.m38039d(cursorM38041b, "initial_delay");
                int iM38039d16 = AbstractC8901a.m38039d(cursorM38041b, "interval_duration");
                int iM38039d17 = AbstractC8901a.m38039d(cursorM38041b, "flex_duration");
                int iM38039d18 = AbstractC8901a.m38039d(cursorM38041b, "run_attempt_count");
                int iM38039d19 = AbstractC8901a.m38039d(cursorM38041b, "backoff_policy");
                int iM38039d20 = AbstractC8901a.m38039d(cursorM38041b, "backoff_delay_duration");
                int iM38039d21 = AbstractC8901a.m38039d(cursorM38041b, "period_start_time");
                int iM38039d22 = AbstractC8901a.m38039d(cursorM38041b, "minimum_retention_duration");
                int iM38039d23 = AbstractC8901a.m38039d(cursorM38041b, "schedule_requested_at");
                int iM38039d24 = AbstractC8901a.m38039d(cursorM38041b, "run_in_foreground");
                int iM38039d25 = AbstractC8901a.m38039d(cursorM38041b, "out_of_quota_policy");
                int i10 = iM38039d14;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    String string = cursorM38041b.getString(iM38039d9);
                    int i11 = iM38039d9;
                    String string2 = cursorM38041b.getString(iM38039d11);
                    int i12 = iM38039d11;
                    C3924c c3924c = new C3924c();
                    int i13 = iM38039d;
                    c3924c.m17819k(AbstractC1695v.m6542e(cursorM38041b.getInt(iM38039d)));
                    c3924c.m17821m(cursorM38041b.getInt(iM38039d2) != 0);
                    c3924c.m17822n(cursorM38041b.getInt(iM38039d3) != 0);
                    c3924c.m17820l(cursorM38041b.getInt(iM38039d4) != 0);
                    c3924c.m17823o(cursorM38041b.getInt(iM38039d5) != 0);
                    int i14 = iM38039d2;
                    int i15 = iM38039d3;
                    c3924c.m17824p(cursorM38041b.getLong(iM38039d6));
                    c3924c.m17825q(cursorM38041b.getLong(iM38039d7));
                    c3924c.m17818j(AbstractC1695v.m6539b(cursorM38041b.getBlob(iM38039d8)));
                    C1689p c1689p = new C1689p(string, string2);
                    c1689p.f5520b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d10));
                    c1689p.f5522d = cursorM38041b.getString(iM38039d12);
                    c1689p.f5523e = C3926e.m17839g(cursorM38041b.getBlob(iM38039d13));
                    int i16 = i10;
                    c1689p.f5524f = C3926e.m17839g(cursorM38041b.getBlob(i16));
                    int i17 = iM38039d15;
                    int i18 = iM38039d4;
                    int i19 = iM38039d5;
                    c1689p.f5525g = cursorM38041b.getLong(i17);
                    int i20 = iM38039d16;
                    int i21 = iM38039d6;
                    c1689p.f5526h = cursorM38041b.getLong(i20);
                    int i22 = iM38039d17;
                    c1689p.f5527i = cursorM38041b.getLong(i22);
                    int i23 = iM38039d18;
                    c1689p.f5529k = cursorM38041b.getInt(i23);
                    int i24 = iM38039d19;
                    c1689p.f5530l = AbstractC1695v.m6541d(cursorM38041b.getInt(i24));
                    iM38039d18 = i23;
                    int i25 = iM38039d20;
                    c1689p.f5531m = cursorM38041b.getLong(i25);
                    int i26 = iM38039d21;
                    c1689p.f5532n = cursorM38041b.getLong(i26);
                    int i27 = iM38039d22;
                    c1689p.f5533o = cursorM38041b.getLong(i27);
                    int i28 = iM38039d23;
                    c1689p.f5534p = cursorM38041b.getLong(i28);
                    int i29 = iM38039d24;
                    c1689p.f5535q = cursorM38041b.getInt(i29) != 0;
                    int i30 = iM38039d25;
                    c1689p.f5536r = AbstractC1695v.m6543f(cursorM38041b.getInt(i30));
                    c1689p.f5528j = c3924c;
                    arrayList.add(c1689p);
                    iM38039d21 = i26;
                    iM38039d6 = i21;
                    iM38039d16 = i20;
                    iM38039d17 = i22;
                    i10 = i16;
                    iM38039d24 = i29;
                    iM38039d2 = i14;
                    iM38039d19 = i24;
                    iM38039d20 = i25;
                    iM38039d11 = i12;
                    iM38039d = i13;
                    iM38039d3 = i15;
                    iM38039d25 = i30;
                    iM38039d4 = i18;
                    iM38039d15 = i17;
                    iM38039d22 = i27;
                    iM38039d23 = i28;
                    iM38039d5 = i19;
                    iM38039d9 = i11;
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
            c8679u = c8679uM37353h;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: j */
    public boolean mo6523j() {
        boolean z10 = false;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            if (cursorM38041b.moveToFirst() && cursorM38041b.getInt(0) != 0) {
                z10 = true;
            }
            return z10;
        } finally {
            cursorM38041b.close();
            c8679uM37353h.release();
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: k */
    public List mo6524k(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
            while (cursorM38041b.moveToNext()) {
                arrayList.add(cursorM38041b.getString(0));
            }
            cursorM38041b.close();
            c8679uM37353h.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM38041b.close();
            c8679uM37353h.release();
            throw th;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: l */
    public EnumC3963w mo6525l(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            return cursorM38041b.moveToFirst() ? AbstractC1695v.m6544g(cursorM38041b.getInt(0)) : null;
        } finally {
            cursorM38041b.close();
            c8679uM37353h.release();
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: m */
    public C1689p mo6526m(String str) throws Throwable {
        C8679u c8679u;
        C1689p c1689p;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "required_network_type");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "requires_charging");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "requires_device_idle");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "requires_battery_not_low");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "requires_storage_not_low");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "trigger_content_update_delay");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "trigger_max_content_delay");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "content_uri_triggers");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "state");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "worker_class_name");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "input_merger_class_name");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "input");
            int iM38039d14 = AbstractC8901a.m38039d(cursorM38041b, "output");
            c8679u = c8679uM37353h;
            try {
                int iM38039d15 = AbstractC8901a.m38039d(cursorM38041b, "initial_delay");
                int iM38039d16 = AbstractC8901a.m38039d(cursorM38041b, "interval_duration");
                int iM38039d17 = AbstractC8901a.m38039d(cursorM38041b, "flex_duration");
                int iM38039d18 = AbstractC8901a.m38039d(cursorM38041b, "run_attempt_count");
                int iM38039d19 = AbstractC8901a.m38039d(cursorM38041b, "backoff_policy");
                int iM38039d20 = AbstractC8901a.m38039d(cursorM38041b, "backoff_delay_duration");
                int iM38039d21 = AbstractC8901a.m38039d(cursorM38041b, "period_start_time");
                int iM38039d22 = AbstractC8901a.m38039d(cursorM38041b, "minimum_retention_duration");
                int iM38039d23 = AbstractC8901a.m38039d(cursorM38041b, "schedule_requested_at");
                int iM38039d24 = AbstractC8901a.m38039d(cursorM38041b, "run_in_foreground");
                int iM38039d25 = AbstractC8901a.m38039d(cursorM38041b, "out_of_quota_policy");
                if (cursorM38041b.moveToFirst()) {
                    String string = cursorM38041b.getString(iM38039d9);
                    String string2 = cursorM38041b.getString(iM38039d11);
                    C3924c c3924c = new C3924c();
                    c3924c.m17819k(AbstractC1695v.m6542e(cursorM38041b.getInt(iM38039d)));
                    c3924c.m17821m(cursorM38041b.getInt(iM38039d2) != 0);
                    c3924c.m17822n(cursorM38041b.getInt(iM38039d3) != 0);
                    c3924c.m17820l(cursorM38041b.getInt(iM38039d4) != 0);
                    c3924c.m17823o(cursorM38041b.getInt(iM38039d5) != 0);
                    c3924c.m17824p(cursorM38041b.getLong(iM38039d6));
                    c3924c.m17825q(cursorM38041b.getLong(iM38039d7));
                    c3924c.m17818j(AbstractC1695v.m6539b(cursorM38041b.getBlob(iM38039d8)));
                    C1689p c1689p2 = new C1689p(string, string2);
                    c1689p2.f5520b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d10));
                    c1689p2.f5522d = cursorM38041b.getString(iM38039d12);
                    c1689p2.f5523e = C3926e.m17839g(cursorM38041b.getBlob(iM38039d13));
                    c1689p2.f5524f = C3926e.m17839g(cursorM38041b.getBlob(iM38039d14));
                    c1689p2.f5525g = cursorM38041b.getLong(iM38039d15);
                    c1689p2.f5526h = cursorM38041b.getLong(iM38039d16);
                    c1689p2.f5527i = cursorM38041b.getLong(iM38039d17);
                    c1689p2.f5529k = cursorM38041b.getInt(iM38039d18);
                    c1689p2.f5530l = AbstractC1695v.m6541d(cursorM38041b.getInt(iM38039d19));
                    c1689p2.f5531m = cursorM38041b.getLong(iM38039d20);
                    c1689p2.f5532n = cursorM38041b.getLong(iM38039d21);
                    c1689p2.f5533o = cursorM38041b.getLong(iM38039d22);
                    c1689p2.f5534p = cursorM38041b.getLong(iM38039d23);
                    c1689p2.f5535q = cursorM38041b.getInt(iM38039d24) != 0;
                    c1689p2.f5536r = AbstractC1695v.m6543f(cursorM38041b.getInt(iM38039d25));
                    c1689p2.f5528j = c3924c;
                    c1689p = c1689p2;
                } else {
                    c1689p = null;
                }
                cursorM38041b.close();
                c8679u.release();
                return c1689p;
            } catch (Throwable th) {
                th = th;
                cursorM38041b.close();
                c8679u.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c8679u = c8679uM37353h;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: n */
    public int mo6527n(String str) {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5545g.m37368b();
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37275M(1, str);
        }
        this.f5539a.m37303e();
        try {
            int iMo37276R = interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
            return iMo37276R;
        } finally {
            this.f5539a.m37305i();
            this.f5545g.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: o */
    public List mo6528o(String str) {
        C8679u c8679uM37353h = C8679u.m37353h("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            c8679uM37353h.mo37278c1(1);
        } else {
            c8679uM37353h.mo37275M(1, str);
        }
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
            while (cursorM38041b.moveToNext()) {
                arrayList.add(C3926e.m17839g(cursorM38041b.getBlob(0)));
            }
            cursorM38041b.close();
            c8679uM37353h.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM38041b.close();
            c8679uM37353h.release();
            throw th;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: p */
    public int mo6529p(String str) {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5544f.m37368b();
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(1);
        } else {
            interfaceC9097kM37368b.mo37275M(1, str);
        }
        this.f5539a.m37303e();
        try {
            int iMo37276R = interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
            return iMo37276R;
        } finally {
            this.f5539a.m37305i();
            this.f5544f.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: q */
    public void mo6530q(String str, long j10) {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5543e.m37368b();
        interfaceC9097kM37368b.mo37279q0(1, j10);
        if (str == null) {
            interfaceC9097kM37368b.mo37278c1(2);
        } else {
            interfaceC9097kM37368b.mo37275M(2, str);
        }
        this.f5539a.m37303e();
        try {
            interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
        } finally {
            this.f5539a.m37305i();
            this.f5543e.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: r */
    public List mo6531r(int i10) throws Throwable {
        C8679u c8679u;
        C8679u c8679uM37353h = C8679u.m37353h("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        c8679uM37353h.mo37279q0(1, i10);
        this.f5539a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f5539a, c8679uM37353h, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "required_network_type");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "requires_charging");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "requires_device_idle");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "requires_battery_not_low");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "requires_storage_not_low");
            int iM38039d6 = AbstractC8901a.m38039d(cursorM38041b, "trigger_content_update_delay");
            int iM38039d7 = AbstractC8901a.m38039d(cursorM38041b, "trigger_max_content_delay");
            int iM38039d8 = AbstractC8901a.m38039d(cursorM38041b, "content_uri_triggers");
            int iM38039d9 = AbstractC8901a.m38039d(cursorM38041b, "id");
            int iM38039d10 = AbstractC8901a.m38039d(cursorM38041b, "state");
            int iM38039d11 = AbstractC8901a.m38039d(cursorM38041b, "worker_class_name");
            int iM38039d12 = AbstractC8901a.m38039d(cursorM38041b, "input_merger_class_name");
            int iM38039d13 = AbstractC8901a.m38039d(cursorM38041b, "input");
            int iM38039d14 = AbstractC8901a.m38039d(cursorM38041b, "output");
            c8679u = c8679uM37353h;
            try {
                int iM38039d15 = AbstractC8901a.m38039d(cursorM38041b, "initial_delay");
                int iM38039d16 = AbstractC8901a.m38039d(cursorM38041b, "interval_duration");
                int iM38039d17 = AbstractC8901a.m38039d(cursorM38041b, "flex_duration");
                int iM38039d18 = AbstractC8901a.m38039d(cursorM38041b, "run_attempt_count");
                int iM38039d19 = AbstractC8901a.m38039d(cursorM38041b, "backoff_policy");
                int iM38039d20 = AbstractC8901a.m38039d(cursorM38041b, "backoff_delay_duration");
                int iM38039d21 = AbstractC8901a.m38039d(cursorM38041b, "period_start_time");
                int iM38039d22 = AbstractC8901a.m38039d(cursorM38041b, "minimum_retention_duration");
                int iM38039d23 = AbstractC8901a.m38039d(cursorM38041b, "schedule_requested_at");
                int iM38039d24 = AbstractC8901a.m38039d(cursorM38041b, "run_in_foreground");
                int iM38039d25 = AbstractC8901a.m38039d(cursorM38041b, "out_of_quota_policy");
                int i11 = iM38039d14;
                ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
                while (cursorM38041b.moveToNext()) {
                    String string = cursorM38041b.getString(iM38039d9);
                    int i12 = iM38039d9;
                    String string2 = cursorM38041b.getString(iM38039d11);
                    int i13 = iM38039d11;
                    C3924c c3924c = new C3924c();
                    int i14 = iM38039d;
                    c3924c.m17819k(AbstractC1695v.m6542e(cursorM38041b.getInt(iM38039d)));
                    c3924c.m17821m(cursorM38041b.getInt(iM38039d2) != 0);
                    c3924c.m17822n(cursorM38041b.getInt(iM38039d3) != 0);
                    c3924c.m17820l(cursorM38041b.getInt(iM38039d4) != 0);
                    c3924c.m17823o(cursorM38041b.getInt(iM38039d5) != 0);
                    int i15 = iM38039d2;
                    int i16 = iM38039d3;
                    c3924c.m17824p(cursorM38041b.getLong(iM38039d6));
                    c3924c.m17825q(cursorM38041b.getLong(iM38039d7));
                    c3924c.m17818j(AbstractC1695v.m6539b(cursorM38041b.getBlob(iM38039d8)));
                    C1689p c1689p = new C1689p(string, string2);
                    c1689p.f5520b = AbstractC1695v.m6544g(cursorM38041b.getInt(iM38039d10));
                    c1689p.f5522d = cursorM38041b.getString(iM38039d12);
                    c1689p.f5523e = C3926e.m17839g(cursorM38041b.getBlob(iM38039d13));
                    int i17 = i11;
                    c1689p.f5524f = C3926e.m17839g(cursorM38041b.getBlob(i17));
                    int i18 = iM38039d15;
                    int i19 = iM38039d4;
                    int i20 = iM38039d5;
                    c1689p.f5525g = cursorM38041b.getLong(i18);
                    int i21 = iM38039d16;
                    int i22 = iM38039d6;
                    c1689p.f5526h = cursorM38041b.getLong(i21);
                    int i23 = iM38039d17;
                    c1689p.f5527i = cursorM38041b.getLong(i23);
                    int i24 = iM38039d18;
                    c1689p.f5529k = cursorM38041b.getInt(i24);
                    int i25 = iM38039d19;
                    c1689p.f5530l = AbstractC1695v.m6541d(cursorM38041b.getInt(i25));
                    iM38039d18 = i24;
                    int i26 = iM38039d20;
                    c1689p.f5531m = cursorM38041b.getLong(i26);
                    int i27 = iM38039d21;
                    c1689p.f5532n = cursorM38041b.getLong(i27);
                    int i28 = iM38039d22;
                    c1689p.f5533o = cursorM38041b.getLong(i28);
                    int i29 = iM38039d23;
                    c1689p.f5534p = cursorM38041b.getLong(i29);
                    int i30 = iM38039d24;
                    c1689p.f5535q = cursorM38041b.getInt(i30) != 0;
                    int i31 = iM38039d25;
                    c1689p.f5536r = AbstractC1695v.m6543f(cursorM38041b.getInt(i31));
                    c1689p.f5528j = c3924c;
                    arrayList.add(c1689p);
                    iM38039d21 = i27;
                    iM38039d6 = i22;
                    iM38039d16 = i21;
                    iM38039d17 = i23;
                    i11 = i17;
                    iM38039d24 = i30;
                    iM38039d2 = i15;
                    iM38039d19 = i25;
                    iM38039d20 = i26;
                    iM38039d11 = i13;
                    iM38039d3 = i16;
                    iM38039d = i14;
                    iM38039d25 = i31;
                    iM38039d4 = i19;
                    iM38039d15 = i18;
                    iM38039d22 = i28;
                    iM38039d23 = i29;
                    iM38039d5 = i20;
                    iM38039d9 = i12;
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
            c8679u = c8679uM37353h;
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: s */
    public int mo6532s() {
        this.f5539a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f5547i.m37368b();
        this.f5539a.m37303e();
        try {
            int iMo37276R = interfaceC9097kM37368b.mo37276R();
            this.f5539a.m37300B();
            return iMo37276R;
        } finally {
            this.f5539a.m37305i();
            this.f5547i.m37370h(interfaceC9097kM37368b);
        }
    }

    @Override // p157N0.InterfaceC1690q
    /* JADX INFO: renamed from: t */
    public void mo6533t(C1689p c1689p) {
        this.f5539a.m37302d();
        this.f5539a.m37303e();
        try {
            this.f5540b.m37288j(c1689p);
            this.f5539a.m37300B();
        } finally {
            this.f5539a.m37305i();
        }
    }
}
