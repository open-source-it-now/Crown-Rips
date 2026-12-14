package p029C4;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: C4.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C0309k implements InterfaceC0303e {

    /* JADX INFO: renamed from: a */
    private final a f1196a;

    /* JADX INFO: renamed from: b */
    private final C0307i f1197b;

    /* JADX INFO: renamed from: c */
    private final Map f1198c;

    /* JADX INFO: renamed from: C4.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        private final Context f1199a;

        /* JADX INFO: renamed from: b */
        private Map f1200b = null;

        a(Context context) {
            this.f1199a = context;
        }

        /* JADX INFO: renamed from: a */
        private Map m1159a(Context context) {
            Bundle bundleM1161d = m1161d(context);
            if (bundleM1161d == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM1161d.keySet()) {
                Object obj = bundleM1161d.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: c */
        private Map m1160c() {
            if (this.f1200b == null) {
                this.f1200b = m1159a(this.f1199a);
            }
            return this.f1200b;
        }

        /* JADX INFO: renamed from: d */
        private static Bundle m1161d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        InterfaceC0302d m1162b(String str) {
            String str2 = (String) m1160c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (InterfaceC0302d) Class.forName(str2).asSubclass(InterfaceC0302d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e10) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e10);
                return null;
            } catch (IllegalAccessException e11) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e11);
                return null;
            } catch (InstantiationException e12) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e12);
                return null;
            } catch (NoSuchMethodException e13) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e13);
                return null;
            } catch (InvocationTargetException e14) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e14);
                return null;
            }
        }
    }

    C0309k(Context context, C0307i c0307i) {
        this(new a(context), c0307i);
    }

    @Override // p029C4.InterfaceC0303e
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC0311m mo1148a(String str) {
        if (this.f1198c.containsKey(str)) {
            return (InterfaceC0311m) this.f1198c.get(str);
        }
        InterfaceC0302d interfaceC0302dM1162b = this.f1196a.m1162b(str);
        if (interfaceC0302dM1162b == null) {
            return null;
        }
        InterfaceC0311m interfaceC0311mCreate = interfaceC0302dM1162b.create(this.f1197b.m1155a(str));
        this.f1198c.put(str, interfaceC0311mCreate);
        return interfaceC0311mCreate;
    }

    C0309k(a aVar, C0307i c0307i) {
        this.f1198c = new HashMap();
        this.f1196a = aVar;
        this.f1197b = c0307i;
    }
}
