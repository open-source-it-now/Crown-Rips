package p169O0;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.C3923b;

/* JADX INFO: renamed from: O0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1771i {

    /* JADX INFO: renamed from: a */
    private static final String f5839a = AbstractC3953m.m17986f("ProcessUtils");

    /* JADX INFO: renamed from: a */
    public static String m7002a(Context context) {
        return Application.getProcessName();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7003b(Context context, C3923b c3923b) {
        String strM7002a = m7002a(context);
        return !TextUtils.isEmpty(c3923b.m17797c()) ? TextUtils.equals(strM7002a, c3923b.m17797c()) : TextUtils.equals(strM7002a, context.getApplicationInfo().processName);
    }
}
