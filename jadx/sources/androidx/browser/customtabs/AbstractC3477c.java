package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p326b.InterfaceC3967a;
import p326b.InterfaceC3968b;

/* JADX INFO: renamed from: androidx.browser.customtabs.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3477c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3968b f12946a;

    /* JADX INFO: renamed from: b */
    private final ComponentName f12947b;

    /* JADX INFO: renamed from: c */
    private final Context f12948c;

    AbstractC3477c(InterfaceC3968b interfaceC3968b, ComponentName componentName, Context context) {
        this.f12946a = interfaceC3968b;
        this.f12947b = componentName;
        this.f12948c = context;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14052a(Context context, String str, AbstractServiceConnectionC3479e abstractServiceConnectionC3479e) {
        abstractServiceConnectionC3479e.m14078b(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, abstractServiceConnectionC3479e, 33);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14053b(Context context, String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return m14052a(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC3967a.a m14054c(AbstractC3476b abstractC3476b) {
        return new b(abstractC3476b);
    }

    /* JADX INFO: renamed from: d */
    public static String m14055d(Context context, List list) {
        return m14056e(context, list, false);
    }

    /* JADX INFO: renamed from: e */
    public static String m14056e(Context context, List list, boolean z10) {
        ResolveInfo resolveInfoResolveActivity;
        PackageManager packageManager = context.getPackageManager();
        List<String> arrayList = list == null ? new ArrayList() : list;
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://"));
        if (!z10 && (resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0)) != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            if (list != null) {
                arrayList2.addAll(list);
            }
            arrayList = arrayList2;
        }
        Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
        for (String str2 : arrayList) {
            intent2.setPackage(str2);
            if (packageManager.resolveService(intent2, 0) != null) {
                return str2;
            }
        }
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        return null;
    }

    /* JADX INFO: renamed from: g */
    private C3480f m14057g(AbstractC3476b abstractC3476b, PendingIntent pendingIntent) {
        boolean zMo18022j;
        InterfaceC3967a.a aVarM14054c = m14054c(abstractC3476b);
        try {
            if (pendingIntent != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
                zMo18022j = this.f12946a.mo18023p(aVarM14054c, bundle);
            } else {
                zMo18022j = this.f12946a.mo18022j(aVarM14054c);
            }
            if (zMo18022j) {
                return new C3480f(this.f12946a, aVarM14054c, this.f12947b, pendingIntent);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public C3480f m14058f(AbstractC3476b abstractC3476b) {
        return m14057g(abstractC3476b, null);
    }

    /* JADX INFO: renamed from: h */
    public boolean m14059h(long j10) {
        try {
            return this.f12946a.mo18021i(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends InterfaceC3967a.a {

        /* JADX INFO: renamed from: a */
        private Handler f12950a = new Handler(Looper.getMainLooper());

        b(AbstractC3476b abstractC3476b) {
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: g */
        public Bundle mo14061g(String str, Bundle bundle) {
            return null;
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: n */
        public void mo14063n(String str, Bundle bundle) {
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: q */
        public void mo14064q(int i10, Bundle bundle) {
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: r */
        public void mo14065r(String str, Bundle bundle) {
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: u */
        public void mo14066u(Bundle bundle) {
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: v */
        public void mo14067v(int i10, Uri uri, boolean z10, Bundle bundle) {
        }

        @Override // p326b.InterfaceC3967a
        /* JADX INFO: renamed from: m */
        public void mo14062m(int i10, int i11, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractServiceConnectionC3479e {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f12949b;

        a(Context context) {
            this.f12949b = context;
        }

        @Override // androidx.browser.customtabs.AbstractServiceConnectionC3479e
        /* JADX INFO: renamed from: a */
        public final void mo14060a(ComponentName componentName, AbstractC3477c abstractC3477c) {
            abstractC3477c.m14059h(0L);
            this.f12949b.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
