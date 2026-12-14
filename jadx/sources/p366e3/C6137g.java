package p366e3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.facebook.C4322M;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: e3.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6137g {

    /* JADX INFO: renamed from: a */
    public static final C6137g f23276a = new C6137g();

    /* JADX INFO: renamed from: b */
    private static final String[] f23277b = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    private C6137g() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m26254a() {
        if (C7754a.m33777c(C6137g.class)) {
            return null;
        }
        try {
            Context contextM19014m = C4322M.m19014m();
            List<ResolveInfo> listQueryIntentServices = contextM19014m.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentServices, "context.packageManager.q…ervices(serviceIntent, 0)");
            HashSet hashSetB0 = AbstractC7967j.m34435B0(f23277b);
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && hashSetB0.contains(serviceInfo.packageName)) {
                    return serviceInfo.packageName;
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6137g.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m26255b() {
        if (C7754a.m33777c(C6137g.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + C4322M.m19014m().getPackageName();
        } catch (Throwable th) {
            C7754a.m33776b(th, C6137g.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m26256c(String developerDefinedRedirectURI) {
        if (C7754a.m33777c(C6137g.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            if (C6125V.m26141e(C4322M.m19014m(), developerDefinedRedirectURI)) {
                return developerDefinedRedirectURI;
            }
            return C6125V.m26141e(C4322M.m19014m(), m26255b()) ? m26255b() : "";
        } catch (Throwable th) {
            C7754a.m33776b(th, C6137g.class);
            return null;
        }
    }
}
