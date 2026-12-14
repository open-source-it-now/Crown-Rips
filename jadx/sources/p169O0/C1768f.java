package p169O0;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p157N0.C1677d;
import p565u0.InterfaceC9093g;

/* JADX INFO: renamed from: O0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1768f {

    /* JADX INFO: renamed from: a */
    private final WorkDatabase f5836a;

    public C1768f(WorkDatabase workDatabase) {
        this.f5836a = workDatabase;
    }

    /* JADX INFO: renamed from: a */
    public static void m6993a(Context context, InterfaceC9093g interfaceC9093g) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            interfaceC9093g.mo37247D();
            try {
                interfaceC9093g.mo37260t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                interfaceC9093g.mo37260t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences.edit().clear().apply();
                interfaceC9093g.mo37258s0();
            } finally {
                interfaceC9093g.mo37250J0();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private int m6994c(String str) {
        this.f5836a.m37303e();
        try {
            Long lMo6493a = this.f5836a.mo17857I().mo6493a(str);
            int i10 = 0;
            int iIntValue = lMo6493a != null ? lMo6493a.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i10 = iIntValue + 1;
            }
            m6995e(str, i10);
            this.f5836a.m37300B();
            return iIntValue;
        } finally {
            this.f5836a.m37305i();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m6995e(String str, int i10) {
        this.f5836a.mo17857I().mo6494b(new C1677d(str, i10));
    }

    /* JADX INFO: renamed from: b */
    public int m6996b() {
        int iM6994c;
        synchronized (C1768f.class) {
            iM6994c = m6994c("next_alarm_manager_id");
        }
        return iM6994c;
    }

    /* JADX INFO: renamed from: d */
    public int m6997d(int i10, int i11) {
        synchronized (C1768f.class) {
            int iM6994c = m6994c("next_job_scheduler_id");
            if (iM6994c < i10 || iM6994c > i11) {
                m6995e("next_job_scheduler_id", i10 + 1);
            } else {
                i10 = iM6994c;
            }
        }
        return i10;
    }
}
