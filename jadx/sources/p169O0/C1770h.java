package p169O0;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p157N0.C1677d;
import p565u0.InterfaceC9093g;

/* JADX INFO: renamed from: O0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1770h {

    /* JADX INFO: renamed from: a */
    private final WorkDatabase f5838a;

    public C1770h(WorkDatabase workDatabase) {
        this.f5838a = workDatabase;
    }

    /* JADX INFO: renamed from: b */
    public static void m6999b(Context context, InterfaceC9093g interfaceC9093g) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            interfaceC9093g.mo37247D();
            try {
                interfaceC9093g.mo37260t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                interfaceC9093g.mo37260t0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                interfaceC9093g.mo37258s0();
            } finally {
                interfaceC9093g.mo37250J0();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m7000a() {
        Long lMo6493a = this.f5838a.mo17857I().mo6493a("reschedule_needed");
        return lMo6493a != null && lMo6493a.longValue() == 1;
    }

    /* JADX INFO: renamed from: c */
    public void m7001c(boolean z10) {
        this.f5838a.mo17857I().mo6494b(new C1677d("reschedule_needed", z10));
    }
}
