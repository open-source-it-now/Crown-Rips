package p266W1;

import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.C4322M;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p090H5.C0869e;
import p090H5.C0872h;
import p090H5.EnumC0865a;
import p090H5.EnumC0867c;
import p126K5.C1224b;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6153w;
import p366e3.EnumC6121Q;
import p430j3.C7754a;

/* JADX INFO: renamed from: W1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2749a {

    /* JADX INFO: renamed from: a */
    public static final C2749a f9789a = new C2749a();

    /* JADX INFO: renamed from: b */
    private static final String f9790b = C2749a.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static final HashMap f9791c = new HashMap();

    /* JADX INFO: renamed from: W1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements NsdManager.RegistrationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f9792a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f9793b;

        a(String str, String str2) {
            this.f9792a = str;
            this.f9793b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo serviceInfo, int i10) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
            C2749a.m10672a(this.f9793b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo NsdServiceInfo) {
            Intrinsics.checkNotNullParameter(NsdServiceInfo, "NsdServiceInfo");
            if (Intrinsics.m34617b(this.f9792a, NsdServiceInfo.getServiceName())) {
                return;
            }
            C2749a.m10672a(this.f9793b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo serviceInfo) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo serviceInfo, int i10) {
            Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        }
    }

    private C2749a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m10672a(String str) {
        if (C7754a.m33777c(C2749a.class)) {
            return;
        }
        try {
            f9789a.m10673b(str);
        } catch (Throwable th) {
            C7754a.m33776b(th, C2749a.class);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m10673b(String str) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) f9791c.get(str);
            if (registrationListener != null) {
                Object systemService = C4322M.m19014m().getSystemService("servicediscovery");
                Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                try {
                    ((NsdManager) systemService).unregisterService(registrationListener);
                } catch (IllegalArgumentException e10) {
                    C6124U.m26103k0(f9790b, e10);
                }
                f9791c.remove(str);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Bitmap m10674c(String str) {
        if (C7754a.m33777c(C2749a.class)) {
            return null;
        }
        try {
            EnumMap enumMap = new EnumMap(EnumC0867c.class);
            enumMap.put(EnumC0867c.MARGIN, 2);
            try {
                C1224b c1224bMo3322a = new C0869e().mo3322a(str, EnumC0865a.QR_CODE, 200, 200, enumMap);
                int iM4589e = c1224bMo3322a.m4589e();
                int iM4590f = c1224bMo3322a.m4590f();
                int[] iArr = new int[iM4589e * iM4590f];
                for (int i10 = 0; i10 < iM4589e; i10++) {
                    int i11 = i10 * iM4590f;
                    for (int i12 = 0; i12 < iM4590f; i12++) {
                        iArr[i11 + i12] = c1224bMo3322a.m4588d(i12, i10) ? -16777216 : -1;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM4590f, iM4589e, Bitmap.Config.ARGB_8888);
                try {
                    bitmapCreateBitmap.setPixels(iArr, 0, iM4590f, 0, 0, iM4590f, iM4589e);
                    return bitmapCreateBitmap;
                } catch (C0872h unused) {
                    return bitmapCreateBitmap;
                }
            } catch (C0872h unused2) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C2749a.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m10675d(Map map) {
        if (C7754a.m33777c(C2749a.class)) {
            return null;
        }
        if (map == null) {
            try {
                map = new HashMap();
            } catch (Throwable th) {
                C7754a.m33776b(th, C2749a.class);
                return null;
            }
        }
        String DEVICE = Build.DEVICE;
        Intrinsics.checkNotNullExpressionValue(DEVICE, "DEVICE");
        map.put("device", DEVICE);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        map.put("model", MODEL);
        String string = new JSONObject(map).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(deviceInfo as Map<*, *>).toString()");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m10676e() {
        if (C7754a.m33777c(C2749a.class)) {
            return false;
        }
        try {
            C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
            return c6153wM25899f != null && c6153wM25899f.m26360x().contains(EnumC6121Q.Enabled);
        } catch (Throwable th) {
            C7754a.m33776b(th, C2749a.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m10677f(String str) {
        if (C7754a.m33777c(C2749a.class)) {
            return false;
        }
        try {
            if (m10676e()) {
                return f9789a.m10678g(str);
            }
            return false;
        } catch (Throwable th) {
            C7754a.m33776b(th, C2749a.class);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m10678g(String str) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            HashMap map = f9791c;
            if (map.containsKey(str)) {
                return true;
            }
            String str2 = "fbsdk_" + ("android-" + StringsKt.m35008D(C4322M.m18974E(), '.', '|', false, 4, null)) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = C4322M.m19014m().getSystemService("servicediscovery");
            Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            a aVar = new a(str2, str);
            map.put(str, aVar);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
            return true;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
