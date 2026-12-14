package io.invertase.firebase.analytics;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.invertase.firebase.analytics.NativeRNFBTurboAnalytics;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeRNFBTurboAnalytics extends NativeRNFBTurboAnalyticsSpec {
    private static final long GET_SESSION_ID_TIMEOUT_MS = 60000;
    private static final String[] LONG_NUMERIC_PARAM_KEYS = {FirebaseAnalytics.Param.QUANTITY, FirebaseAnalytics.Param.INDEX, FirebaseAnalytics.Param.LEVEL, FirebaseAnalytics.Param.NUMBER_OF_NIGHTS, FirebaseAnalytics.Param.NUMBER_OF_PASSENGERS, FirebaseAnalytics.Param.NUMBER_OF_ROOMS, FirebaseAnalytics.Param.SCORE};
    private static final String SERVICE_NAME = "Analytics";
    private final C6884a module;

    public NativeRNFBTurboAnalytics(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.module = new C6884a(reactApplicationContext, SERVICE_NAME);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30146a(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m30147b(Handler handler, Runnable runnable, AtomicBoolean atomicBoolean, Promise promise, Task task) {
        handler.removeCallbacks(runnable);
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!task.isSuccessful()) {
                ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
            } else {
                Long l10 = (Long) task.getResult();
                promise.resolve(l10 != null ? Double.valueOf(l10.doubleValue()) : null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m30148c(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    private static void coerceLongNumericParams(Bundle bundle) {
        for (String str : LONG_NUMERIC_PARAM_KEYS) {
            if (bundle.containsKey(str)) {
                bundle.putLong(str, (long) bundle.getDouble(str));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    private static void coerceSuccessParamToLong(Bundle bundle) {
        if (bundle.containsKey(FirebaseAnalytics.Param.SUCCESS)) {
            Object obj = bundle.get(FirebaseAnalytics.Param.SUCCESS);
            bundle.remove(FirebaseAnalytics.Param.SUCCESS);
            long j10 = 1;
            long j11 = 0;
            if (obj instanceof Boolean) {
                if (!((Boolean) obj).booleanValue()) {
                    j10 = 0;
                }
                j11 = j10;
            } else if (obj instanceof Number) {
                if (((Number) obj).longValue() == 0) {
                    j10 = 0;
                }
                j11 = j10;
            } else if (obj instanceof String) {
                String lowerCase = ((String) obj).trim().toLowerCase(Locale.ROOT);
                if (!"1".equals(lowerCase) && !"true".equals(lowerCase) && !"yes".equals(lowerCase)) {
                    j10 = 0;
                }
                j11 = j10;
            }
            bundle.putLong(FirebaseAnalytics.Param.SUCCESS, j11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m30149d(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m30150e(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m30151f(AtomicBoolean atomicBoolean, Promise promise) {
        if (atomicBoolean.compareAndSet(false, true)) {
            promise.resolve(null);
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m30152g(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m30153h(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m30154i(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m30155j(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m30156k(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m30157l(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    private Bundle toBundle(ReadableMap readableMap) {
        Bundle bundle = Arguments.toBundle(readableMap);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(FirebaseAnalytics.Param.ITEMS);
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if (arrayList.isEmpty()) {
                bundle.putParcelableArray(FirebaseAnalytics.Param.ITEMS, new Bundle[0]);
            } else {
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (Object obj2 : arrayList) {
                    if (obj2 instanceof Bundle) {
                        Bundle bundle2 = (Bundle) obj2;
                        coerceLongNumericParams(bundle2);
                        arrayList2.add(bundle2);
                    }
                }
                bundle.putParcelableArray(FirebaseAnalytics.Param.ITEMS, (Parcelable[]) arrayList2.toArray(new Bundle[0]));
            }
        }
        coerceLongNumericParams(bundle);
        coerceSuccessParamToLong(bundle);
        if (bundle.containsKey(FirebaseAnalytics.Param.EXTEND_SESSION)) {
            bundle.putLong(FirebaseAnalytics.Param.EXTEND_SESSION, (long) bundle.getDouble(FirebaseAnalytics.Param.EXTEND_SESSION));
        }
        return bundle;
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void getAppInstanceId(final Promise promise) {
        this.module.m30183l().addOnCompleteListener(new OnCompleteListener() { // from class: i8.k
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30154i(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void getSessionId(final Promise promise) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: i8.f
            @Override // java.lang.Runnable
            public final void run() {
                NativeRNFBTurboAnalytics.m30151f(atomicBoolean, promise);
            }
        };
        handler.postDelayed(runnable, GET_SESSION_ID_TIMEOUT_MS);
        this.module.m30184m().addOnCompleteListener(new OnCompleteListener() { // from class: i8.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30147b(handler, runnable, atomicBoolean, promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithEmailAddress(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithEmailAddress is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithHashedEmailAddress(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithHashedEmailAddress is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithHashedPhoneNumber(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithHashedPhoneNumber is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithPhoneNumber(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithPhoneNumber is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void logEvent(String str, ReadableMap readableMap, final Promise promise) {
        this.module.m30185w(str, toBundle(readableMap)).addOnCompleteListener(new OnCompleteListener() { // from class: i8.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30156k(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void logTransaction(String str, Promise promise) {
        promise.reject("platform-unsupported", "logTransaction is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void resetAnalyticsData(final Promise promise) {
        this.module.m30186y().addOnCompleteListener(new OnCompleteListener() { // from class: i8.j
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30152g(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setAnalyticsCollectionEnabled(boolean z10, final Promise promise) {
        this.module.m30187z(Boolean.valueOf(z10)).addOnCompleteListener(new OnCompleteListener() { // from class: i8.i
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30146a(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setConsent(ReadableMap readableMap, final Promise promise) {
        this.module.m30177A(Arguments.toBundle(readableMap)).addOnCompleteListener(new OnCompleteListener() { // from class: i8.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30157l(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setDefaultEventParameters(ReadableMap readableMap, final Promise promise) {
        this.module.m30178B(toBundle(readableMap)).addOnCompleteListener(new OnCompleteListener() { // from class: i8.d
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30149d(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setSessionTimeoutDuration(double d10, final Promise promise) {
        this.module.m30179C((long) d10).addOnCompleteListener(new OnCompleteListener() { // from class: i8.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30153h(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setUserId(String str, final Promise promise) {
        this.module.m30180D(str).addOnCompleteListener(new OnCompleteListener() { // from class: i8.a
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30148c(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setUserProperties(ReadableMap readableMap, final Promise promise) {
        this.module.m30181E(Arguments.toBundle(readableMap)).addOnCompleteListener(new OnCompleteListener() { // from class: i8.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30150e(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setUserProperty(String str, String str2, final Promise promise) {
        this.module.m30182F(str, str2).addOnCompleteListener(new OnCompleteListener() { // from class: i8.c
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboAnalytics.m30155j(promise, task);
            }
        });
    }
}
