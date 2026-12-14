package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import p326b.InterfaceC3967a;
import p326b.InterfaceC3968b;

/* JADX INFO: renamed from: androidx.browser.customtabs.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3480f {

    /* JADX INFO: renamed from: a */
    private final Object f12965a = new Object();

    /* JADX INFO: renamed from: b */
    private final InterfaceC3968b f12966b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3967a f12967c;

    /* JADX INFO: renamed from: d */
    private final ComponentName f12968d;

    /* JADX INFO: renamed from: e */
    private final PendingIntent f12969e;

    C3480f(InterfaceC3968b interfaceC3968b, InterfaceC3967a interfaceC3967a, ComponentName componentName, PendingIntent pendingIntent) {
        this.f12966b = interfaceC3968b;
        this.f12967c = interfaceC3967a;
        this.f12968d = componentName;
        this.f12969e = pendingIntent;
    }

    /* JADX INFO: renamed from: a */
    private void m14079a(Bundle bundle) {
        PendingIntent pendingIntent = this.f12969e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    /* JADX INFO: renamed from: b */
    private Bundle m14080b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        m14079a(bundle2);
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    IBinder m14081c() {
        return this.f12967c.asBinder();
    }

    /* JADX INFO: renamed from: d */
    ComponentName m14082d() {
        return this.f12968d;
    }

    /* JADX INFO: renamed from: e */
    PendingIntent m14083e() {
        return this.f12969e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m14084f(Uri uri, Bundle bundle, List list) {
        try {
            return this.f12966b.mo18020h(this.f12967c, uri, m14080b(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
