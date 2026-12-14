package p371e8;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.browser.customtabs.AbstractC3477c;
import androidx.browser.customtabs.C3478d;
import expo.modules.webbrowser.BrowserProxyActivity;
import expo.modules.webbrowser.OpenBrowserOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;

/* JADX INFO: renamed from: e8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6188a {

    /* JADX INFO: renamed from: a */
    private final C2676d f23583a;

    public C6188a(C2676d appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f23583a = appContext;
    }

    /* JADX INFO: renamed from: b */
    private final Activity m26496b() {
        return this.f23583a.m10348D();
    }

    /* JADX INFO: renamed from: f */
    private final PackageManager m26497f() throws C6198k {
        PackageManager packageManager = m26496b().getPackageManager();
        if (packageManager != null) {
            return packageManager;
        }
        throw new C6198k();
    }

    /* JADX INFO: renamed from: h */
    private final List m26498h(C3478d c3478d) {
        List<ResolveInfo> listQueryIntentActivities = m26497f().queryIntentActivities(c3478d.f12952a, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        return listQueryIntentActivities;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26499a(C3478d customTabsIntent) {
        Intrinsics.checkNotNullParameter(customTabsIntent, "customTabsIntent");
        return !m26498h(customTabsIntent).isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m26500c() {
        List listM26498h = m26498h(AbstractC6189b.m26507c());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listM26498h.iterator();
        while (it.hasNext()) {
            String packageName = ((ResolveInfo) it.next()).activityInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            linkedHashSet.add(packageName);
        }
        return new ArrayList(linkedHashSet);
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m26501d() {
        List<ResolveInfo> listQueryIntentServices = m26497f().queryIntentServices(AbstractC6189b.m26508d(), 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "queryIntentServices(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            String packageName = it.next().serviceInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            linkedHashSet.add(packageName);
        }
        return new ArrayList(linkedHashSet);
    }

    /* JADX INFO: renamed from: e */
    public final String m26502e() {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivity = m26497f().resolveActivity(AbstractC6189b.m26507c().f12952a, 0);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }

    /* JADX INFO: renamed from: g */
    public final String m26503g(List list) {
        if (list == null) {
            list = m26500c();
        }
        return AbstractC3477c.m14055d(m26496b(), list);
    }

    /* JADX INFO: renamed from: i */
    public final void m26504i(C3478d tabsIntent, OpenBrowserOptions options) throws C6197j {
        Intrinsics.checkNotNullParameter(tabsIntent, "tabsIntent");
        Intrinsics.checkNotNullParameter(options, "options");
        Uri data = tabsIntent.f12952a.getData();
        if (data == null) {
            throw new C6197j();
        }
        if (!options.getShouldCreateTask()) {
            tabsIntent.m14068a(m26496b(), data);
            return;
        }
        if (options.getUseProxyActivity()) {
            Intent intent = new Intent(m26496b(), (Class<?>) BrowserProxyActivity.class);
            intent.putExtra("expo.modules.webbrowser.EXTRA_URL", data.toString());
            intent.putExtra("expo.modules.webbrowser.EXTRA_CUSTOM_TABS_INTENT_DATA", tabsIntent.f12952a);
            intent.addFlags(268435456);
            m26496b().startActivity(intent);
            return;
        }
        tabsIntent.f12952a.addFlags(268435456);
        if (!options.getShowInRecents()) {
            tabsIntent.f12952a.addFlags(8388608);
            tabsIntent.f12952a.addFlags(1073741824);
        }
        tabsIntent.m14068a(m26496b(), data);
    }
}
