package p169O0;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.AbstractC3953m;

/* JADX INFO: renamed from: O0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1769g {

    /* JADX INFO: renamed from: a */
    private static final String f5837a = AbstractC3953m.m17986f("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    public static void m6998a(Context context, Class cls, boolean z10) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            AbstractC3953m.m17984c().mo17987a(f5837a, String.format("%s %s", cls.getName(), z10 ? "enabled" : "disabled"), new Throwable[0]);
        } catch (Exception e10) {
            AbstractC3953m.m17984c().mo17987a(f5837a, String.format("%s could not be %s", cls.getName(), z10 ? "enabled" : "disabled"), e10);
        }
    }
}
