package p627z;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.app.C3550n;
import java.io.File;
import java.util.concurrent.Executor;
import p012B.AbstractC0100k;
import p144M.AbstractC1451b;

/* JADX INFO: renamed from: z.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9471b {

    /* JADX INFO: renamed from: a */
    private static final Object f35447a = new Object();

    /* JADX INFO: renamed from: z.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Drawable m40269a(Context context, int i10) {
            return context.getDrawable(i10);
        }

        /* JADX INFO: renamed from: b */
        static File m40270b(Context context) {
            return context.getNoBackupFilesDir();
        }
    }

    /* JADX INFO: renamed from: z.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static int m40271a(Context context, int i10) {
            return context.getColor(i10);
        }

        /* JADX INFO: renamed from: b */
        static Object m40272b(Context context, Class cls) {
            return context.getSystemService(cls);
        }
    }

    /* JADX INFO: renamed from: z.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        static Context m40273a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: renamed from: z.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d {
        /* JADX INFO: renamed from: a */
        static Intent m40274a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
            return ((i10 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i10 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, AbstractC9471b.m40263l(context), handler);
        }

        /* JADX INFO: renamed from: b */
        static ComponentName m40275b(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* JADX INFO: renamed from: z.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e {
        /* JADX INFO: renamed from: a */
        static Executor m40276a(Context context) {
            return context.getMainExecutor();
        }
    }

    /* JADX INFO: renamed from: z.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class f {
        /* JADX INFO: renamed from: a */
        static String m40277a(Context context) {
            return context.getAttributionTag();
        }
    }

    /* JADX INFO: renamed from: z.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class g {
        /* JADX INFO: renamed from: a */
        static Intent m40278a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m40252a(Context context, String str) {
        AbstractC1451b.m5368d(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return C3550n.m14603d(context).m14604a() ? 0 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static Context m40253b(Context context) {
        return c.m40273a(context);
    }

    /* JADX INFO: renamed from: c */
    public static String m40254c(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            return f.m40277a(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static int m40255d(Context context, int i10) {
        return b.m40271a(context, i10);
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m40256e(Context context, int i10) {
        return AbstractC0100k.m435e(context.getResources(), i10, context.getTheme());
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m40257f(Context context, int i10) {
        return a.m40269a(context, i10);
    }

    /* JADX INFO: renamed from: g */
    public static File[] m40258g(Context context) {
        return context.getExternalCacheDirs();
    }

    /* JADX INFO: renamed from: h */
    public static File[] m40259h(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    /* JADX INFO: renamed from: i */
    public static Executor m40260i(Context context) {
        return e.m40276a(context);
    }

    /* JADX INFO: renamed from: j */
    public static File m40261j(Context context) {
        return a.m40270b(context);
    }

    /* JADX INFO: renamed from: k */
    public static Object m40262k(Context context, Class cls) {
        return b.m40272b(context, cls);
    }

    /* JADX INFO: renamed from: l */
    static String m40263l(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (AbstractC9475f.m40296b(context, str) == 0) {
            return str;
        }
        String str2 = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (AbstractC9475f.m40296b(context, str2) == 0) {
            return str2;
        }
        throw new RuntimeException("Permission " + str2 + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    /* JADX INFO: renamed from: m */
    public static Intent m40264m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i10) {
        return m40265n(context, broadcastReceiver, intentFilter, null, null, i10);
    }

    /* JADX INFO: renamed from: n */
    public static Intent m40265n(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i10) {
        int i11 = i10 & 1;
        if (i11 != 0 && (i10 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i11 != 0) {
            i10 |= 2;
        }
        int i12 = i10;
        int i13 = i12 & 2;
        if (i13 == 0 && (i12 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i13 == 0 || (i12 & 4) == 0) {
            return Build.VERSION.SDK_INT >= 33 ? g.m40278a(context, broadcastReceiver, intentFilter, str, handler, i12) : d.m40274a(context, broadcastReceiver, intentFilter, str, handler, i12);
        }
        throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
    }

    /* JADX INFO: renamed from: o */
    public static boolean m40266o(Context context, Intent[] intentArr, Bundle bundle) {
        context.startActivities(intentArr, bundle);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public static void m40267p(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    /* JADX INFO: renamed from: q */
    public static void m40268q(Context context, Intent intent) {
        d.m40275b(context, intent);
    }
}
