package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.android.core.util.C7236a;
import io.sentry.protocol.C7548a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7205k0 {

    /* JADX INFO: renamed from: a */
    private static final C7236a f28342a = new C7236a(new C7236a.a() { // from class: io.sentry.android.core.f0
        @Override // io.sentry.android.core.util.C7236a.a
        /* JADX INFO: renamed from: a */
        public final Object mo31143a(Context context) {
            return AbstractC7205k0.m31345d(context);
        }
    });

    /* JADX INFO: renamed from: b */
    private static final C7236a f28343b = new C7236a(new C7236a.a() { // from class: io.sentry.android.core.g0
        @Override // io.sentry.android.core.util.C7236a.a
        /* JADX INFO: renamed from: a */
        public final Object mo31143a(Context context) {
            return AbstractC7205k0.m31343b(context);
        }
    });

    /* JADX INFO: renamed from: c */
    private static final C7236a f28344c = new C7236a(new C7236a.a() { // from class: io.sentry.android.core.h0
        @Override // io.sentry.android.core.util.C7236a.a
        /* JADX INFO: renamed from: a */
        public final Object mo31143a(Context context) {
            return AbstractC7205k0.m31342a(context);
        }
    });

    /* JADX INFO: renamed from: d */
    private static final C7236a f28345d = new C7236a(new C7236a.a() { // from class: io.sentry.android.core.i0
        @Override // io.sentry.android.core.util.C7236a.a
        /* JADX INFO: renamed from: a */
        public final Object mo31143a(Context context) {
            return AbstractC7205k0.m31344c(context);
        }
    });

    /* JADX INFO: renamed from: e */
    private static final C7236a f28346e = new C7236a(new C7236a.a() { // from class: io.sentry.android.core.j0
        @Override // io.sentry.android.core.util.C7236a.a
        /* JADX INFO: renamed from: a */
        public final Object mo31143a(Context context) {
            return AbstractC7205k0.m31346e(context);
        }
    });

    /* JADX INFO: renamed from: io.sentry.android.core.k0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        private final boolean f28347a;

        /* JADX INFO: renamed from: b */
        private final String f28348b;

        public a(boolean z10, String str) {
            this.f28347a = z10;
            this.f28348b = str;
        }

        /* JADX INFO: renamed from: a */
        public Map m31366a() {
            HashMap map = new HashMap();
            map.put("isSideLoaded", String.valueOf(this.f28347a));
            String str = this.f28348b;
            if (str != null) {
                map.put("installerStore", str);
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.k0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        private final boolean f28349a;

        /* JADX INFO: renamed from: b */
        private final String[] f28350b;

        public b(boolean z10, String[] strArr) {
            this.f28349a = z10;
            this.f28350b = strArr;
        }

        /* JADX INFO: renamed from: a */
        public String[] m31367a() {
            return this.f28350b;
        }

        /* JADX INFO: renamed from: b */
        public boolean m31368b() {
            return this.f28349a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m31342a(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i10 = applicationInfo.labelRes;
            if (i10 != 0) {
                return context.getString(i10);
            }
            CharSequence charSequence = applicationInfo.nonLocalizedLabel;
            return charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ PackageInfo m31343b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ApplicationInfo m31344c(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ PackageInfo m31345d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ ApplicationInfo m31346e(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m31347f(Context context) {
        if (!context.getPackageName().endsWith(".test")) {
            return false;
        }
        try {
            Iterator<ActivityManager.AppTask> it = ((ActivityManager) context.getSystemService("activity")).getAppTasks().iterator();
            while (it.hasNext()) {
                ComponentName component = it.next().getTaskInfo().baseIntent.getComponent();
                if (component != null && component.getClassName().equals("androidx.compose.ui.tooling.PreviewActivity")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Context m31348g(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    /* JADX INFO: renamed from: h */
    static ApplicationInfo m31349h(Context context, C7133e0 c7133e0) {
        return c7133e0.m31140d() >= 33 ? (ApplicationInfo) f28345d.m31471a(context) : (ApplicationInfo) f28346e.m31471a(context);
    }

    /* JADX INFO: renamed from: i */
    static String m31350i(Context context) {
        return (String) f28344c.m31471a(context);
    }

    /* JADX INFO: renamed from: j */
    static String[] m31351j() {
        return Build.SUPPORTED_ABIS;
    }

    /* JADX INFO: renamed from: k */
    static DisplayMetrics m31352k(Context context, ILogger iLogger) {
        try {
            return context.getResources().getDisplayMetrics();
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error getting DisplayMetrics.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    static String m31353l(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    static String m31354m(ILogger iLogger) {
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        if (!file.canRead()) {
            return property;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                return line;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Exception while attempting to read kernel information", e10);
            return property;
        }
    }

    /* JADX INFO: renamed from: n */
    static ActivityManager.MemoryInfo m31355n(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.mo30530c(EnumC7422f3.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    static PackageInfo m31356o(Context context, int i10, ILogger iLogger, C7133e0 c7133e0) {
        try {
            return c7133e0.m31140d() >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(i10)) : context.getPackageManager().getPackageInfo(context.getPackageName(), i10);
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Error getting package info.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    static PackageInfo m31357p(Context context, C7133e0 c7133e0) {
        return c7133e0.m31140d() >= 33 ? (PackageInfo) f28342a.m31471a(context) : (PackageInfo) f28343b.m31471a(context);
    }

    /* JADX INFO: renamed from: q */
    static String m31358q(PackageInfo packageInfo, C7133e0 c7133e0) {
        return c7133e0.m31140d() >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : m31359r(packageInfo);
    }

    /* JADX INFO: renamed from: r */
    private static String m31359r(PackageInfo packageInfo) {
        return Integer.toString(packageInfo.versionCode);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m31360s() {
        try {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            return runningAppProcessInfo.importance == 100;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    static Intent m31361t(Context context, C7725w3 c7725w3, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        return m31362u(context, new C7133e0(c7725w3.getLogger()), broadcastReceiver, intentFilter, handler);
    }

    /* JADX INFO: renamed from: u */
    static Intent m31362u(Context context, C7133e0 c7133e0, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler) {
        return c7133e0.m31140d() >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, null, handler, 4) : context.registerReceiver(broadcastReceiver, intentFilter, null, handler);
    }

    /* JADX INFO: renamed from: v */
    static a m31363v(Context context, ILogger iLogger, C7133e0 c7133e0) {
        String str;
        try {
            PackageInfo packageInfoM31357p = m31357p(context, c7133e0);
            PackageManager packageManager = context.getPackageManager();
            if (packageInfoM31357p != null && packageManager != null) {
                str = packageInfoM31357p.packageName;
                try {
                    String installerPackageName = packageManager.getInstallerPackageName(str);
                    return new a(installerPackageName == null, installerPackageName);
                } catch (IllegalArgumentException unused) {
                    iLogger.mo30530c(EnumC7422f3.DEBUG, "%s package isn't installed.", str);
                    return null;
                }
            }
        } catch (IllegalArgumentException unused2) {
            str = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    static b m31364w(Context context, C7133e0 c7133e0) {
        Bundle bundle;
        ApplicationInfo applicationInfoM31349h = m31349h(context, c7133e0);
        PackageInfo packageInfoM31357p = m31357p(context, c7133e0);
        if (packageInfoM31357p == null) {
            return null;
        }
        return new b((applicationInfoM31349h == null || (bundle = applicationInfoM31349h.metaData) == null) ? false : bundle.getBoolean("com.android.vending.splits.required"), packageInfoM31357p.splitNames);
    }

    /* JADX INFO: renamed from: x */
    static void m31365x(PackageInfo packageInfo, C7133e0 c7133e0, C7235u0 c7235u0, C7548a c7548a) {
        c7548a.m32695n(packageInfo.packageName);
        c7548a.m32698q(packageInfo.versionName);
        c7548a.m32694m(m31358q(packageInfo, c7133e0));
        HashMap map = new HashMap();
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && strArr.length > 0 && iArr != null && iArr.length > 0) {
            for (int i10 = 0; i10 < strArr.length; i10++) {
                String str = strArr[i10];
                map.put(str.substring(str.lastIndexOf(46) + 1), (iArr[i10] & 2) == 2 ? "granted" : "not_granted");
            }
        }
        c7548a.m32700s(map);
        if (c7235u0 != null) {
            try {
                b bVarM31469o = c7235u0.m31469o();
                if (bVarM31469o != null) {
                    c7548a.m32701t(Boolean.valueOf(bVarM31469o.m31368b()));
                    if (bVarM31469o.m31367a() != null) {
                        c7548a.m32702u(Arrays.asList(bVarM31469o.m31367a()));
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
