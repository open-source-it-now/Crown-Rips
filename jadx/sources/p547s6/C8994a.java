package p547s6;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.webkit.WebView;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: s6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8994a {

    /* JADX INFO: renamed from: a */
    public static final C8994a f33757a = new C8994a();

    private C8994a() {
    }

    /* JADX INFO: renamed from: a */
    private final Map m38548a(Context context, PackageInfo packageInfo) {
        ApplicationInfo applicationInfo;
        String str = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = packageInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            applicationInfo = m38549b(packageManager, packageName).applicationInfo;
        } catch (PackageManager.NameNotFoundException unused) {
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            return m38550d("PackageManager has no " + packageInfo.packageName);
        }
        if ((applicationInfo.flags & 8388608) == 0) {
            str = "not-installed";
        } else if (!applicationInfo.enabled) {
            str = "disabled";
        }
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("status", str == null ? "available" : "missing"), AbstractC8213r.m35247a("reason", str), AbstractC8213r.m35247a("packageName", packageInfo.packageName), AbstractC8213r.m35247a("versionName", packageInfo.versionName));
    }

    /* JADX INFO: renamed from: b */
    private final PackageInfo m38549b(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(8192L));
            Intrinsics.m34619d(packageInfo);
            return packageInfo;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 8192);
        Intrinsics.m34619d(packageInfo2);
        return packageInfo2;
    }

    /* JADX INFO: renamed from: d */
    private final Map m38550d(String str) {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("status", "unknown"), AbstractC8213r.m35247a("failure", str));
    }

    /* JADX INFO: renamed from: c */
    public final Map m38551c(Context context) {
        try {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            if (currentWebViewPackage == null) {
                return AbstractC7944L.m34336l(AbstractC8213r.m35247a("status", "missing"), AbstractC8213r.m35247a("reason", "no-provider"));
            }
            if (context != null) {
                return m38548a(context, currentWebViewPackage);
            }
            return m38550d("no context to check " + currentWebViewPackage.packageName + " for this user");
        } catch (Throwable th) {
            return m38550d(th.getClass().getName() + ": " + th.getMessage());
        }
    }
}
