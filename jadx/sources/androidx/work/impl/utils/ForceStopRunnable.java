package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.C3923b;
import androidx.work.EnumC3963w;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p073G0.AbstractC0766f;
import p073G0.AbstractC0768h;
import p073G0.C0769i;
import p096I.C0896a;
import p097I0.C0913c;
import p157N0.C1689p;
import p157N0.InterfaceC1687n;
import p157N0.InterfaceC1690q;
import p169O0.AbstractC1766d;
import p169O0.AbstractC1771i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: d */
    private static final String f16188d = AbstractC3953m.m17986f("ForceStopRunnable");

    /* JADX INFO: renamed from: e */
    private static final long f16189e = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a */
    private final Context f16190a;

    /* JADX INFO: renamed from: b */
    private final C0769i f16191b;

    /* JADX INFO: renamed from: c */
    private int f16192c = 0;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private static final String f16193a = AbstractC3953m.m17986f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC3953m.m17984c().mo17990g(f16193a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.m17941g(context);
        }
    }

    public ForceStopRunnable(Context context, C0769i c0769i) {
        this.f16190a = context.getApplicationContext();
        this.f16191b = c0769i;
    }

    /* JADX INFO: renamed from: c */
    static Intent m17939c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: d */
    private static PendingIntent m17940d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, m17939c(context), i10);
    }

    /* JADX INFO: renamed from: g */
    static void m17941g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM17940d = m17940d(context, C0896a.m3434c() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f16189e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM17940d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m17942a() {
        boolean zM3476i = C0913c.m3476i(this.f16190a, this.f16191b);
        WorkDatabase workDatabaseM3058s = this.f16191b.m3058s();
        InterfaceC1690q interfaceC1690qMo17861M = workDatabaseM3058s.mo17861M();
        InterfaceC1687n interfaceC1687nMo17860L = workDatabaseM3058s.mo17860L();
        workDatabaseM3058s.m37303e();
        try {
            List<C1689p> listMo6522i = interfaceC1690qMo17861M.mo6522i();
            boolean z10 = (listMo6522i == null || listMo6522i.isEmpty()) ? false : true;
            if (z10) {
                for (C1689p c1689p : listMo6522i) {
                    interfaceC1690qMo17861M.mo6515b(EnumC3963w.ENQUEUED, c1689p.f5519a);
                    interfaceC1690qMo17861M.mo6516c(c1689p.f5519a, -1L);
                }
            }
            interfaceC1687nMo17860L.mo6506c();
            workDatabaseM3058s.m37300B();
            workDatabaseM3058s.m37305i();
            return z10 || zM3476i;
        } catch (Throwable th) {
            workDatabaseM3058s.m37305i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m17943b() {
        boolean zM17942a = m17942a();
        if (m17946h()) {
            AbstractC3953m.m17984c().mo17987a(f16188d, "Rescheduling Workers.", new Throwable[0]);
            this.f16191b.m3061w();
            this.f16191b.m3055p().m7001c(false);
        } else if (m17944e()) {
            AbstractC3953m.m17984c().mo17987a(f16188d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f16191b.m3061w();
        } else if (zM17942a) {
            AbstractC3953m.m17984c().mo17987a(f16188d, "Found unfinished work, scheduling it.", new Throwable[0]);
            AbstractC0766f.m3021b(this.f16191b.m3054m(), this.f16191b.m3058s(), this.f16191b.m3057r());
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m17944e() {
        try {
            PendingIntent pendingIntentM17940d = m17940d(this.f16190a, C0896a.m3434c() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentM17940d != null) {
                    pendingIntentM17940d.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f16190a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i10 = 0; i10 < historicalProcessExitReasons.size(); i10++) {
                        if (AbstractC1766d.m6991a(historicalProcessExitReasons.get(i10)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM17940d == null) {
                m17941g(this.f16190a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e10) {
            AbstractC3953m.m17984c().mo17991h(f16188d, "Ignoring exception", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m17945f() {
        C3923b c3923bM3054m = this.f16191b.m3054m();
        if (TextUtils.isEmpty(c3923bM3054m.m17797c())) {
            AbstractC3953m.m17984c().mo17987a(f16188d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zM7003b = AbstractC1771i.m7003b(this.f16190a, c3923bM3054m);
        AbstractC3953m.m17984c().mo17987a(f16188d, String.format("Is default app process = %s", Boolean.valueOf(zM7003b)), new Throwable[0]);
        return zM7003b;
    }

    /* JADX INFO: renamed from: h */
    boolean m17946h() {
        return this.f16191b.m3055p().m7000a();
    }

    /* JADX INFO: renamed from: i */
    public void m17947i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m17945f()) {
                while (true) {
                    AbstractC0768h.m3038e(this.f16190a);
                    AbstractC3953m.m17984c().mo17987a(f16188d, "Performing cleanup operations.", new Throwable[0]);
                    try {
                        m17943b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e10) {
                        int i10 = this.f16192c + 1;
                        this.f16192c = i10;
                        if (i10 >= 3) {
                            AbstractC3953m.m17984c().mo17988b(f16188d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            this.f16191b.m3054m().m17798d();
                            throw illegalStateException;
                        }
                        AbstractC3953m.m17984c().mo17987a(f16188d, String.format("Retrying after %s", Long.valueOf(((long) i10) * 300)), e10);
                        m17947i(((long) this.f16192c) * 300);
                    }
                }
            }
            this.f16191b.m3060v();
        } catch (Throwable th) {
            this.f16191b.m3060v();
            throw th;
        }
    }
}
