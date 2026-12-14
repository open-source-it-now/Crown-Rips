package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.impl.WorkDatabase;
import p073G0.C0769i;
import p157N0.C1680g;
import p157N0.InterfaceC1681h;
import p169O0.C1768f;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3936a {

    /* JADX INFO: renamed from: a */
    private static final String f16119a = AbstractC3953m.m17986f("Alarms");

    /* JADX INFO: renamed from: a */
    public static void m17890a(Context context, C0769i c0769i, String str) {
        InterfaceC1681h interfaceC1681hMo17858J = c0769i.m3058s().mo17858J();
        C1680g c1680gMo6497b = interfaceC1681hMo17858J.mo6497b(str);
        if (c1680gMo6497b != null) {
            m17891b(context, str, c1680gMo6497b.f5497b);
            AbstractC3953m.m17984c().mo17987a(f16119a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            interfaceC1681hMo17858J.mo6499d(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m17891b(Context context, String str, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, C3937b.m17895b(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        AbstractC3953m.m17984c().mo17987a(f16119a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i10)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    /* JADX INFO: renamed from: c */
    public static void m17892c(Context context, C0769i c0769i, String str, long j10) {
        WorkDatabase workDatabaseM3058s = c0769i.m3058s();
        InterfaceC1681h interfaceC1681hMo17858J = workDatabaseM3058s.mo17858J();
        C1680g c1680gMo6497b = interfaceC1681hMo17858J.mo6497b(str);
        if (c1680gMo6497b != null) {
            m17891b(context, str, c1680gMo6497b.f5497b);
            m17893d(context, str, c1680gMo6497b.f5497b, j10);
        } else {
            int iM6996b = new C1768f(workDatabaseM3058s).m6996b();
            interfaceC1681hMo17858J.mo6498c(new C1680g(str, iM6996b));
            m17893d(context, str, iM6996b, j10);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m17893d(Context context, String str, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, C3937b.m17895b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
