package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.AbstractC3953m;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.Map;
import p073G0.InterfaceC0762b;
import p157N0.C1689p;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3937b implements InterfaceC0762b {

    /* JADX INFO: renamed from: d */
    private static final String f16120d = AbstractC3953m.m17986f("CommandHandler");

    /* JADX INFO: renamed from: a */
    private final Context f16121a;

    /* JADX INFO: renamed from: b */
    private final Map f16122b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Object f16123c = new Object();

    C3937b(Context context) {
        this.f16121a = context;
    }

    /* JADX INFO: renamed from: a */
    static Intent m17894a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: renamed from: b */
    static Intent m17895b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: c */
    static Intent m17896c(Context context, String str, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    static Intent m17897e(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: f */
    static Intent m17898f(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: g */
    private void m17899g(Intent intent, int i10, C3940e c3940e) {
        AbstractC3953m.m17984c().mo17987a(f16120d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new C3938c(this.f16121a, i10, c3940e).m17908a();
    }

    /* JADX INFO: renamed from: h */
    private void m17900h(Intent intent, int i10, C3940e c3940e) {
        Bundle extras = intent.getExtras();
        synchronized (this.f16123c) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
                String str = f16120d;
                abstractC3953mM17984c.mo17987a(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.f16122b.containsKey(string)) {
                    AbstractC3953m.m17984c().mo17987a(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    C3939d c3939d = new C3939d(this.f16121a, i10, string, c3940e);
                    this.f16122b.put(string, c3939d);
                    c3939d.m17911e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m17901i(Intent intent, int i10) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z10 = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        AbstractC3953m.m17984c().mo17987a(f16120d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
        mo3001d(string, z10);
    }

    /* JADX INFO: renamed from: j */
    private void m17902j(Intent intent, int i10, C3940e c3940e) {
        AbstractC3953m.m17984c().mo17987a(f16120d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
        c3940e.m17919g().m3061w();
    }

    /* JADX INFO: renamed from: k */
    private void m17903k(Intent intent, int i10, C3940e c3940e) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
        String str = f16120d;
        abstractC3953mM17984c.mo17987a(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase workDatabaseM3058s = c3940e.m17919g().m3058s();
        workDatabaseM3058s.m37303e();
        try {
            C1689p c1689pMo6526m = workDatabaseM3058s.mo17861M().mo6526m(string);
            if (c1689pMo6526m == null) {
                AbstractC3953m.m17984c().mo17991h(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (c1689pMo6526m.f5520b.m18000a()) {
                AbstractC3953m.m17984c().mo17991h(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long jM6508a = c1689pMo6526m.m6508a();
            if (c1689pMo6526m.m6509b()) {
                AbstractC3953m.m17984c().mo17987a(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jM6508a)), new Throwable[0]);
                AbstractC3936a.m17892c(this.f16121a, c3940e.m17919g(), string, jM6508a);
                c3940e.m17922k(new C3940e.b(c3940e, m17894a(this.f16121a), i10));
            } else {
                AbstractC3953m.m17984c().mo17987a(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jM6508a)), new Throwable[0]);
                AbstractC3936a.m17892c(this.f16121a, c3940e.m17919g(), string, jM6508a);
            }
            workDatabaseM3058s.m37300B();
        } finally {
            workDatabaseM3058s.m37305i();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m17904l(Intent intent, C3940e c3940e) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        AbstractC3953m.m17984c().mo17987a(f16120d, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        c3940e.m17919g().m3045B(string);
        AbstractC3936a.m17890a(this.f16121a, c3940e.m17919g(), string);
        c3940e.mo3001d(string, false);
    }

    /* JADX INFO: renamed from: m */
    private static boolean m17905m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        synchronized (this.f16123c) {
            try {
                InterfaceC0762b interfaceC0762b = (InterfaceC0762b) this.f16122b.remove(str);
                if (interfaceC0762b != null) {
                    interfaceC0762b.mo3001d(str, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    boolean m17906n() {
        boolean z10;
        synchronized (this.f16123c) {
            z10 = !this.f16122b.isEmpty();
        }
        return z10;
    }

    /* JADX INFO: renamed from: o */
    void m17907o(Intent intent, int i10, C3940e c3940e) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m17899g(intent, i10, c3940e);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m17902j(intent, i10, c3940e);
            return;
        }
        if (!m17905m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            AbstractC3953m.m17984c().mo17988b(f16120d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m17903k(intent, i10, c3940e);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m17900h(intent, i10, c3940e);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m17904l(intent, c3940e);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m17901i(intent, i10);
        } else {
            AbstractC3953m.m17984c().mo17991h(f16120d, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }
}
