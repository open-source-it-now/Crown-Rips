package p590w1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.C4322M;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p366e3.C6146p;
import p430j3.C7754a;
import p519q3.InterfaceC8716a;
import p566u1.C9105h;

/* JADX INFO: renamed from: w1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9290e {

    /* JADX INFO: renamed from: a */
    public static final C9290e f34872a = new C9290e();

    /* JADX INFO: renamed from: b */
    private static final String f34873b = C9290e.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static Boolean f34874c;

    /* JADX INFO: renamed from: w1.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        MOBILE_APP_INSTALL("MOBILE_APP_INSTALL"),
        CUSTOM_APP_EVENTS("CUSTOM_APP_EVENTS");


        /* JADX INFO: renamed from: a */
        private final String f34878a;

        a(String str) {
            this.f34878a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f34878a;
        }
    }

    /* JADX INFO: renamed from: w1.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        private final CountDownLatch f34879a = new CountDownLatch(1);

        /* JADX INFO: renamed from: b */
        private IBinder f34880b;

        /* JADX INFO: renamed from: a */
        public final IBinder m39799a() throws InterruptedException {
            this.f34879a.await(5L, TimeUnit.SECONDS);
            return this.f34880b;
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f34879a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder serviceBinder) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(serviceBinder, "serviceBinder");
            this.f34880b = serviceBinder;
            this.f34879a.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    /* JADX INFO: renamed from: w1.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        OPERATION_SUCCESS,
        SERVICE_NOT_AVAILABLE,
        SERVICE_ERROR
    }

    private C9290e() {
    }

    /* JADX INFO: renamed from: a */
    private final Intent m39793a(Context context) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage("com.facebook.katana");
                if (packageManager.resolveService(intent, 0) != null && C6146p.m26303a(context, "com.facebook.katana")) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage("com.facebook.wakizashi");
                if (packageManager.resolveService(intent2, 0) != null && C6146p.m26303a(context, "com.facebook.wakizashi")) {
                    return intent2;
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m39794b() {
        if (C7754a.m33777c(C9290e.class)) {
            return false;
        }
        try {
            if (f34874c == null) {
                f34874c = Boolean.valueOf(f34872a.m39793a(C4322M.m19014m()) != null);
            }
            Boolean bool = f34874c;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9290e.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final c m39795c(String applicationId, List appEvents) {
        if (C7754a.m33777c(C9290e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            return f34872a.m39796d(a.CUSTOM_APP_EVENTS, applicationId, appEvents);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9290e.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final c m39796d(a aVar, String str, List list) {
        c cVar;
        String str2;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            c cVar2 = c.SERVICE_NOT_AVAILABLE;
            C9105h.m39157b();
            Context contextM19014m = C4322M.m19014m();
            Intent intentM39793a = m39793a(contextM19014m);
            if (intentM39793a == null) {
                return cVar2;
            }
            b bVar = new b();
            try {
                if (!contextM19014m.bindService(intentM39793a, bVar, 1)) {
                    return c.SERVICE_ERROR;
                }
                try {
                    IBinder iBinderM39799a = bVar.m39799a();
                    if (iBinderM39799a != null) {
                        InterfaceC8716a interfaceC8716aM37413y = InterfaceC8716a.a.m37413y(iBinderM39799a);
                        Bundle bundleM39790a = C9289d.m39790a(aVar, str, list);
                        if (bundleM39790a != null) {
                            interfaceC8716aM37413y.mo37412f(bundleM39790a);
                            C6124U.m26105l0(f34873b, "Successfully sent events to the remote service: " + bundleM39790a);
                        }
                        cVar2 = c.OPERATION_SUCCESS;
                    }
                    contextM19014m.unbindService(bVar);
                    C6124U.m26105l0(f34873b, "Unbound from the remote service");
                    return cVar2;
                } catch (RemoteException e10) {
                    cVar = c.SERVICE_ERROR;
                    str2 = f34873b;
                    C6124U.m26103k0(str2, e10);
                    contextM19014m.unbindService(bVar);
                    C6124U.m26105l0(str2, "Unbound from the remote service");
                    return cVar;
                } catch (InterruptedException e11) {
                    cVar = c.SERVICE_ERROR;
                    str2 = f34873b;
                    C6124U.m26103k0(str2, e11);
                    contextM19014m.unbindService(bVar);
                    C6124U.m26105l0(str2, "Unbound from the remote service");
                    return cVar;
                }
            } catch (Throwable th) {
                contextM19014m.unbindService(bVar);
                C6124U.m26105l0(f34873b, "Unbound from the remote service");
                throw th;
            }
        } catch (Throwable th2) {
            C7754a.m33776b(th2, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final c m39797e(String applicationId) {
        if (C7754a.m33777c(C9290e.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            return f34872a.m39796d(a.MOBILE_APP_INSTALL, applicationId, CollectionsKt.m34527m());
        } catch (Throwable th) {
            C7754a.m33776b(th, C9290e.class);
            return null;
        }
    }
}
