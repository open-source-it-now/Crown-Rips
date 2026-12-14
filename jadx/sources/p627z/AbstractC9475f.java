package p627z;

import android.content.Context;
import android.os.Process;
import androidx.core.app.AbstractC3540d;
import p144M.AbstractC1451b;

/* JADX INFO: renamed from: z.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9475f {
    /* JADX INFO: renamed from: a */
    public static int m40295a(Context context, String str, int i10, int i11, String str2) {
        if (context.checkPermission(str, i10, i11) == -1) {
            return -1;
        }
        String strM14473c = AbstractC3540d.m14473c(str);
        if (strM14473c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i11);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i11 || !AbstractC1451b.m5365a(context.getPackageName(), str2)) ? AbstractC3540d.m14472b(context, strM14473c, str2) : AbstractC3540d.m14471a(context, i11, strM14473c, str2)) == 0 ? 0 : -2;
    }

    /* JADX INFO: renamed from: b */
    public static int m40296b(Context context, String str) {
        return m40295a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
