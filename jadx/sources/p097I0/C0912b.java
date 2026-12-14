package p097I0;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.AbstractC3953m;
import androidx.work.C3924c;
import androidx.work.C3925d;
import androidx.work.EnumC3922a;
import androidx.work.EnumC3954n;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import p096I.C0896a;
import p157N0.C1689p;

/* JADX INFO: renamed from: I0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C0912b {

    /* JADX INFO: renamed from: b */
    private static final String f2908b = AbstractC3953m.m17986f("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    private final ComponentName f2909a;

    /* JADX INFO: renamed from: I0.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f2910a;

        static {
            int[] iArr = new int[EnumC3954n.values().length];
            f2910a = iArr;
            try {
                iArr[EnumC3954n.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2910a[EnumC3954n.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2910a[EnumC3954n.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2910a[EnumC3954n.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2910a[EnumC3954n.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    C0912b(Context context) {
        this.f2909a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX INFO: renamed from: b */
    private static JobInfo.TriggerContentUri m3467b(C3925d.a aVar) {
        return new JobInfo.TriggerContentUri(aVar.m17831a(), aVar.m17832b() ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    static int m3468c(EnumC3954n enumC3954n) {
        int i10 = a.f2910a[enumC3954n.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        AbstractC3953m.m17984c().mo17987a(f2908b, String.format("API version too low. Cannot convert network type value %s", enumC3954n), new Throwable[0]);
        return 1;
    }

    /* JADX INFO: renamed from: d */
    static void m3469d(JobInfo.Builder builder, EnumC3954n enumC3954n) {
        if (Build.VERSION.SDK_INT < 30 || enumC3954n != EnumC3954n.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m3468c(enumC3954n));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* JADX INFO: renamed from: a */
    JobInfo m3470a(C1689p c1689p, int i10) {
        C3924c c3924c = c1689p.f5528j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c1689p.f5519a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c1689p.m6511d());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f2909a).setRequiresCharging(c3924c.m17815g()).setRequiresDeviceIdle(c3924c.m17816h()).setExtras(persistableBundle);
        m3469d(extras, c3924c.m17810b());
        if (!c3924c.m17816h()) {
            extras.setBackoffCriteria(c1689p.f5531m, c1689p.f5530l == EnumC3922a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(c1689p.m6508a() - System.currentTimeMillis(), 0L);
        if (jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c1689p.f5535q) {
            extras.setImportantWhileForeground(true);
        }
        if (c3924c.m17813e()) {
            Iterator it = c3924c.m17809a().m17829b().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m3467b((C3925d.a) it.next()));
            }
            extras.setTriggerContentUpdateDelay(c3924c.m17811c());
            extras.setTriggerContentMaxDelay(c3924c.m17812d());
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(c3924c.m17814f());
        extras.setRequiresStorageNotLow(c3924c.m17817i());
        boolean z10 = c1689p.f5529k > 0;
        if (C0896a.m3434c() && c1689p.f5535q && !z10) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
