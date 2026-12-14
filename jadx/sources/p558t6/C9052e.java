package p558t6;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.SparseArray;
import androidx.core.app.C3550n;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;
import p208R3.InterfaceC2152f;
import p208R3.InterfaceC2153g;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: t6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9052e {

    /* JADX INFO: renamed from: b */
    private static int f33921b;

    /* JADX INFO: renamed from: a */
    public static final C9052e f33920a = new C9052e();

    /* JADX INFO: renamed from: c */
    private static final Map f33922c = AbstractC7944L.m34336l(AbstractC8213r.m35247a("android.permission.ACCEPT_HANDOVER", 28), AbstractC8213r.m35247a("android.permission.ACCESS_BACKGROUND_LOCATION", 29), AbstractC8213r.m35247a("android.permission.ACCESS_MEDIA_LOCATION", 29), AbstractC8213r.m35247a("android.permission.ACTIVITY_RECOGNITION", 29), AbstractC8213r.m35247a("android.permission.ANSWER_PHONE_CALLS", 26), AbstractC8213r.m35247a("android.permission.BLUETOOTH_ADVERTISE", 31), AbstractC8213r.m35247a("android.permission.BLUETOOTH_CONNECT", 31), AbstractC8213r.m35247a("android.permission.BLUETOOTH_SCAN", 31), AbstractC8213r.m35247a("android.permission.BODY_SENSORS_BACKGROUND", 33), AbstractC8213r.m35247a("android.permission.NEARBY_WIFI_DEVICES", 33), AbstractC8213r.m35247a("android.permission.READ_MEDIA_AUDIO", 33), AbstractC8213r.m35247a("android.permission.READ_MEDIA_IMAGES", 33), AbstractC8213r.m35247a("android.permission.READ_MEDIA_VIDEO", 33), AbstractC8213r.m35247a("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", 34), AbstractC8213r.m35247a("android.permission.READ_PHONE_NUMBERS", 26), AbstractC8213r.m35247a("android.permission.UWB_RANGING", 31));

    private C9052e() {
    }

    /* JADX INFO: renamed from: i */
    private final InterfaceC2152f m38772i(ReactApplicationContext reactApplicationContext) {
        ComponentCallbacks2 currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof InterfaceC2152f) {
            return (InterfaceC2152f) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    /* JADX INFO: renamed from: j */
    private final boolean m38773j(String str) {
        if (StringsKt.m35015K(str, "android.", false, 2, null) || StringsKt.m35015K(str, "com.android", false, 2, null)) {
            int i10 = Build.VERSION.SDK_INT;
            Integer num = (Integer) f33922c.get(str);
            if (i10 >= (num != null ? num.intValue() : 1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m38774p(Promise promise, String str, Object[] args) {
        String str2;
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = args[0];
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.IntArray");
        Object obj2 = args[1];
        Intrinsics.m34620e(obj2, "null cannot be cast to non-null type com.facebook.react.modules.core.PermissionAwareActivity");
        InterfaceC2152f interfaceC2152f = (InterfaceC2152f) obj2;
        Integer numN = AbstractC7967j.m34458N((int[]) obj, 0);
        if (numN != null && numN.intValue() == 0) {
            str2 = "granted";
        } else {
            str2 = interfaceC2152f.shouldShowRequestPermissionRationale(str) ? "denied" : "blocked";
        }
        promise.resolve(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final void m38775s(ArrayList arrayList, Promise promise, WritableMap writableMap, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        int i10 = 0;
        Object obj = args[0];
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) obj;
        Object obj2 = args[1];
        Intrinsics.m34620e(obj2, "null cannot be cast to non-null type com.facebook.react.modules.core.PermissionAwareActivity");
        InterfaceC2152f interfaceC2152f = (InterfaceC2152f) obj2;
        for (Object obj3 : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            String str = (String) obj3;
            Integer numN = AbstractC7967j.m34458N(iArr, i10);
            writableMap.putString(str, (numN != null && numN.intValue() == 0) ? "granted" : interfaceC2152f.shouldShowRequestPermissionRationale(str) ? "denied" : "blocked");
            i10 = i11;
        }
        promise.resolve(writableMap);
    }

    /* JADX INFO: renamed from: c */
    public final void m38776c(ReactApplicationContext reactContext, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (Build.VERSION.SDK_INT < 31) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        Object systemService = reactContext.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        promise.resolve(Boolean.valueOf(alarmManager != null ? alarmManager.canScheduleExactAlarms() : false));
    }

    /* JADX INFO: renamed from: d */
    public final void m38777d(ReactApplicationContext reactContext, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (Build.VERSION.SDK_INT < 34) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        Object systemService = reactContext.getSystemService("notification");
        Intrinsics.m34620e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        promise.resolve(Boolean.valueOf(((NotificationManager) systemService).canUseFullScreenIntent()));
    }

    /* JADX INFO: renamed from: e */
    public final void m38778e(ReactApplicationContext reactContext, String permission, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (!m38773j(permission)) {
            promise.resolve("unavailable");
        } else if (reactContext.getBaseContext().checkSelfPermission(permission) == 0) {
            promise.resolve("granted");
        } else {
            promise.resolve("denied");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m38779f(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        promise.reject("Permissions:checkLocationAccuracy", "checkLocationAccuracy is not supported on Android");
    }

    /* JADX INFO: renamed from: g */
    public final void m38780g(ReactApplicationContext reactContext, ReadableArray permissions, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(promise, "promise");
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Context baseContext = reactContext.getBaseContext();
        int size = permissions.size();
        for (int i10 = 0; i10 < size; i10++) {
            String string = permissions.getString(i10);
            if (string != null && !StringsKt.m34894f0(string)) {
                writableNativeMap.putString(string, m38773j(string) ? baseContext.checkSelfPermission(string) == 0 ? "granted" : "denied" : "unavailable");
            }
        }
        promise.resolve(writableNativeMap);
    }

    /* JADX INFO: renamed from: h */
    public final void m38781h(ReactApplicationContext reactContext, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(promise, "promise");
        boolean zM14604a = C3550n.m14603d(reactContext).m14604a();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("status", zM14604a ? "granted" : "denied");
        writableMapCreateMap.putMap("settings", Arguments.createMap());
        promise.resolve(writableMapCreateMap);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m38782k(ReactApplicationContext reactContext, SparseArray callbacks, int i10, int[] grantResults) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        try {
            Callback callback = (Callback) callbacks.get(i10);
            if (callback != null) {
                callback.invoke(grantResults, m38772i(reactContext));
                callbacks.remove(i10);
            } else {
                AbstractC1026a.m3946H("PermissionsModule", "Unable to find callback with requestCode %d", Integer.valueOf(i10));
            }
            return callbacks.size() == 0;
        } catch (IllegalStateException e10) {
            AbstractC1026a.m3962m("PermissionsModule", e10, "Unexpected invocation of `onRequestPermissionsResult`", new Object[0]);
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m38783l(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        promise.reject("Permissions:openContactPicker", "openContactPicker is not supported on Android");
    }

    /* JADX INFO: renamed from: m */
    public final void m38784m(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        promise.reject("Permissions:openPhotoPicker", "openPhotoPicker is not supported on Android");
    }

    /* JADX INFO: renamed from: n */
    public final void m38785n(ReactApplicationContext reactContext, String str, Promise promise) {
        Intent intent;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            String packageName = reactContext.getPackageName();
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31 && Intrinsics.m34617b(str, "alarms")) {
                intent = new Intent();
                intent.setAction("android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                intent.setData(Uri.parse("package:" + packageName));
            } else if (i10 >= 34 && Intrinsics.m34617b(str, "fullscreen")) {
                intent = new Intent();
                intent.setAction("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent.setData(Uri.parse("package:" + packageName));
            } else if (Intrinsics.m34617b(str, "notifications")) {
                intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", packageName);
            } else {
                intent = new Intent();
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:" + packageName));
            }
            intent.addFlags(268435456);
            reactContext.startActivity(intent);
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m38786o(ReactApplicationContext reactContext, InterfaceC2153g listener, SparseArray callbacks, final String permission, final Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(promise, "promise");
        if (!m38773j(permission)) {
            promise.resolve("unavailable");
            return;
        }
        if (reactContext.getBaseContext().checkSelfPermission(permission) == 0) {
            promise.resolve("granted");
            return;
        }
        try {
            InterfaceC2152f interfaceC2152fM38772i = m38772i(reactContext);
            callbacks.put(f33921b, new Callback() { // from class: t6.c
                @Override // com.facebook.react.bridge.Callback
                public final void invoke(Object[] objArr) {
                    C9052e.m38774p(promise, permission, objArr);
                }
            });
            interfaceC2152fM38772i.mo8223f(new String[]{permission}, f33921b, listener);
            f33921b++;
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m38787q(Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        promise.reject("Permissions:requestLocationAccuracy", "requestLocationAccuracy is not supported on Android");
    }

    /* JADX INFO: renamed from: r */
    public final void m38788r(ReactApplicationContext reactContext, InterfaceC2153g listener, SparseArray callbacks, ReadableArray permissions, final Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(promise, "promise");
        final WritableNativeMap writableNativeMap = new WritableNativeMap();
        final ArrayList arrayList = new ArrayList();
        Context baseContext = reactContext.getBaseContext();
        int size = permissions.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            String string = permissions.getString(i11);
            if (string != null && !StringsKt.m34894f0(string)) {
                if (!m38773j(string)) {
                    writableNativeMap.putString(string, "unavailable");
                } else if (baseContext.checkSelfPermission(string) == 0) {
                    writableNativeMap.putString(string, "granted");
                } else {
                    arrayList.add(string);
                }
                i10++;
            }
        }
        if (permissions.size() == i10) {
            promise.resolve(writableNativeMap);
            return;
        }
        try {
            InterfaceC2152f interfaceC2152fM38772i = m38772i(reactContext);
            callbacks.put(f33921b, new Callback() { // from class: t6.d
                @Override // com.facebook.react.bridge.Callback
                public final void invoke(Object[] objArr) {
                    C9052e.m38775s(arrayList, promise, writableNativeMap, objArr);
                }
            });
            interfaceC2152fM38772i.mo8223f((String[]) arrayList.toArray(new String[0]), f33921b, listener);
            f33921b++;
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m38789t(ReactApplicationContext reactContext, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(promise, "promise");
        boolean zM14604a = C3550n.m14603d(reactContext).m14604a();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("status", zM14604a ? "granted" : "blocked");
        writableMapCreateMap.putMap("settings", Arguments.createMap());
        promise.resolve(writableMapCreateMap);
    }

    /* JADX INFO: renamed from: u */
    public final void m38790u(ReactApplicationContext reactContext, String permission, Promise promise) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            promise.resolve(Boolean.valueOf(m38772i(reactContext).shouldShowRequestPermissionRationale(permission)));
        } catch (IllegalStateException e10) {
            promise.reject("E_INVALID_ACTIVITY", e10);
        }
    }
}
