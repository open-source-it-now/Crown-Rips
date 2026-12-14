package com.optimove.android.optimobile;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.api.HuaweiApiAvailability;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class ImplementationUtil {
    private static ImplementationUtil instance;
    private MessagingApi availableMessagingApi;
    private FirebaseMessagingApi firebaseMessagingApi;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum FirebaseMessagingApi {
        UNKNOWN,
        DEPRECATED_1,
        LATEST
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum MessagingApi {
        NONE,
        FCM,
        HMS
    }

    private ImplementationUtil() {
        this.firebaseMessagingApi = FirebaseMessagingApi.UNKNOWN;
    }

    private boolean canLoadClass(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    static ImplementationUtil getInstance(Context context) {
        ImplementationUtil implementationUtil;
        ImplementationUtil implementationUtil2 = instance;
        if (implementationUtil2 != null) {
            return implementationUtil2;
        }
        synchronized (ImplementationUtil.class) {
            implementationUtil = new ImplementationUtil(context);
            instance = implementationUtil;
        }
        return implementationUtil;
    }

    private boolean hasLatestFirebaseMessaging() {
        try {
            FirebaseMessaging.getInstance().getClass().getMethod("getToken", null);
            return true;
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }

    FirebaseMessagingApi getAvailableFirebaseMessagingApi() {
        return this.firebaseMessagingApi;
    }

    MessagingApi getAvailableMessagingApi() {
        return this.availableMessagingApi;
    }

    private ImplementationUtil(Context context) {
        this.firebaseMessagingApi = FirebaseMessagingApi.UNKNOWN;
        if (canLoadClass("com.google.android.gms.common.GoogleApiAvailabilityLight") && GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context) == 0) {
            this.availableMessagingApi = MessagingApi.FCM;
            if (canLoadClass("com.google.firebase.iid.FirebaseInstanceId")) {
                this.firebaseMessagingApi = FirebaseMessagingApi.DEPRECATED_1;
                return;
            } else {
                if (hasLatestFirebaseMessaging()) {
                    this.firebaseMessagingApi = FirebaseMessagingApi.LATEST;
                    return;
                }
                return;
            }
        }
        if (canLoadClass("com.huawei.hms.api.HuaweiApiAvailability") && HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context) == 0) {
            this.availableMessagingApi = MessagingApi.HMS;
        } else {
            this.availableMessagingApi = MessagingApi.NONE;
        }
    }
}
