package com.optimove.android.optimobile;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class PushRegistration {
    private static final String HCM_SCOPE = "HCM";

    /* JADX INFO: renamed from: com.optimove.android.optimobile.PushRegistration$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C58441 {

        /* JADX INFO: renamed from: $SwitchMap$com$optimove$android$optimobile$ImplementationUtil$FirebaseMessagingApi */
        static final /* synthetic */ int[] f22483x629e930;

        /* JADX INFO: renamed from: $SwitchMap$com$optimove$android$optimobile$ImplementationUtil$MessagingApi */
        static final /* synthetic */ int[] f22484xfd603889;

        static {
            int[] iArr = new int[ImplementationUtil.FirebaseMessagingApi.values().length];
            f22483x629e930 = iArr;
            try {
                iArr[ImplementationUtil.FirebaseMessagingApi.LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22483x629e930[ImplementationUtil.FirebaseMessagingApi.DEPRECATED_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22483x629e930[ImplementationUtil.FirebaseMessagingApi.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[ImplementationUtil.MessagingApi.values().length];
            f22484xfd603889 = iArr2;
            try {
                iArr2[ImplementationUtil.MessagingApi.FCM.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22484xfd603889[ImplementationUtil.MessagingApi.HMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class RegisterTask implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.PushRegistration$RegisterTask";
        private final WeakReference<Context> mContextRef;

        RegisterTask(Context context) {
            this.mContextRef = new WeakReference<>(context);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25118a(Context context, Task task) {
            if (!task.isSuccessful()) {
                Log.w(TAG, "Fetching FCM registration token failed for FirebaseMessaging >=21.0.0 ", task.getException());
            } else {
                Optimobile.pushTokenStore(context, PushTokenType.FCM, (String) task.getResult());
            }
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25119b(RegisterTask registerTask) {
            registerTask.getClass();
            OptimobileInitProvider.getAppStateWatcher().registerListener(new AppStateWatcher.AppStateChangedListener() { // from class: com.optimove.android.optimobile.PushRegistration.RegisterTask.1
                @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
                public void activityAvailable(Activity activity) {
                    Intent intent = new Intent(activity, (Class<?>) RequestNotificationPermissionActivity.class);
                    intent.setFlags(196608);
                    activity.startActivity(intent);
                    OptimobileInitProvider.getAppStateWatcher().unregisterListener(this);
                }

                @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
                public void activityUnavailable(Activity activity) {
                }

                @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
                public void appEnteredBackground() {
                }

                @Override // com.optimove.android.optimobile.AppStateWatcher.AppStateChangedListener
                public void appEnteredForeground() {
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m25120c(Context context, Object obj) {
            try {
                Optimobile.pushTokenStore(context, PushTokenType.FCM, (String) obj.getClass().getMethod("getToken", null).invoke(obj, null));
            } catch (Exception e10) {
                Log.e(TAG, "Failed to get FCM token with FirebaseMessaging <21.0.0, in callback : " + e10.getMessage());
            }
        }

        private void createChannelToRequestPermission(Context context) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager.getNotificationChannel("optimobile_ch_general") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("optimobile_ch_general", "General", 3);
                notificationChannel.setSound(null, null);
                notificationChannel.setVibrationPattern(new long[]{0, 250, 250, 250});
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }

        private void registerFcm(Context context, ImplementationUtil implementationUtil) {
            int i10 = C58441.f22483x629e930[implementationUtil.getAvailableFirebaseMessagingApi().ordinal()];
            if (i10 == 1) {
                registerFcmNew(context);
            } else if (i10 == 2) {
                registerFcmOld(context);
            } else {
                if (i10 != 3) {
                    return;
                }
                Log.e(TAG, "FirebaseMessaging version not supported");
            }
        }

        private void registerFcmNew(final Context context) {
            Throwable th;
            FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
            try {
                th = null;
                ((Task) firebaseMessaging.getClass().getMethod("getToken", null).invoke(firebaseMessaging, null)).addOnCompleteListener(Optimobile.executorService, new OnCompleteListener() { // from class: com.optimove.android.optimobile.G
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        PushRegistration.RegisterTask.m25118a(context, task);
                    }
                });
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                th = e10;
            }
            if (th != null) {
                Log.e(TAG, "Failed to get FCM token with FirebaseMessaging >=21.0.0 : " + th.getMessage());
            }
        }

        private void registerFcmOld(final Context context) {
            Throwable th;
            try {
                th = null;
                Object objInvoke = Class.forName("com.google.firebase.iid.FirebaseInstanceId").getMethod("getInstance", null).invoke(null, null);
                Object objInvoke2 = objInvoke.getClass().getMethod("getInstanceId", null).invoke(objInvoke, null);
                objInvoke2.getClass().getMethod("addOnSuccessListener", Executor.class, OnSuccessListener.class).invoke(objInvoke2, Optimobile.executorService, new OnSuccessListener() { // from class: com.optimove.android.optimobile.H
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        PushRegistration.RegisterTask.m25120c(context, obj);
                    }
                });
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                th = e10;
            }
            if (th != null) {
                Log.e(TAG, "Failed to get FCM token with FirebaseMessaging <21.0.0 : " + th.getMessage());
            }
        }

        private void registerHms(Context context) {
            try {
                String hmsAppId = PushRegistration.getHmsAppId(context);
                if (TextUtils.isEmpty(hmsAppId)) {
                    Log.e(TAG, "HMS app ID not found, aborting");
                    return;
                }
                String token = HmsInstanceId.getInstance(context).getToken(hmsAppId, PushRegistration.HCM_SCOPE);
                if (TextUtils.isEmpty(token)) {
                    return;
                }
                Optimobile.pushTokenStore(context, PushTokenType.HCM, token);
            } catch (ApiException e10) {
                Log.e(TAG, "get token failed, " + e10);
            }
        }

        private void requestPermission() {
            Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.I
                @Override // java.lang.Runnable
                public final void run() {
                    PushRegistration.RegisterTask.m25119b(this.f22470a);
                }
            });
        }

        private void requestPermissionIfNeeded(Context context) {
            int i10 = Build.VERSION.SDK_INT;
            if (context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                return;
            }
            if (i10 >= 33 && context.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                requestPermission();
            } else if (i10 >= 33) {
                createChannelToRequestPermission(context);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.mContextRef.get();
            if (context == null) {
                Optimobile.log(TAG, "Context null in registration task, aborting");
                return;
            }
            ImplementationUtil implementationUtil = ImplementationUtil.getInstance(context);
            int i10 = C58441.f22484xfd603889[implementationUtil.getAvailableMessagingApi().ordinal()];
            if (i10 == 1) {
                requestPermissionIfNeeded(context);
                registerFcm(context, implementationUtil);
            } else if (i10 != 2) {
                Log.e(TAG, "No messaging implementation found, please ensure FCM or HMS libraries are loaded and available");
            } else {
                requestPermissionIfNeeded(context);
                registerHms(context);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class UnregisterTask implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.PushRegistration$UnregisterTask";
        private final WeakReference<Context> mContextRef;

        UnregisterTask(Context context) {
            this.mContextRef = new WeakReference<>(context);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m25121a(Context context, Task task) {
            if (task.isSuccessful()) {
                Optimobile.trackEventImmediately(context, "k.push.deviceUnsubscribed", null);
            } else {
                Log.w(TAG, "Deleting FCM registration token failed for FirebaseMessaging >=21.0.0 ", task.getException());
            }
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m25122b(Object obj, Context context, Object obj2) {
            try {
                obj.getClass().getMethod("deleteToken", String.class, String.class).invoke(obj, (String) obj2.getClass().getMethod("getToken", null).invoke(obj2, null), FirebaseMessaging.INSTANCE_ID_SCOPE);
                Optimobile.trackEventImmediately(context, "k.push.deviceUnsubscribed", null);
            } catch (Exception e10) {
                Log.e(TAG, "Failed to delete FCM token with FirebaseMessaging <21.0.0, in callback : " + e10.getMessage());
            }
        }

        private void unregisterFcm(Context context, ImplementationUtil implementationUtil) {
            int i10 = C58441.f22483x629e930[implementationUtil.getAvailableFirebaseMessagingApi().ordinal()];
            if (i10 == 1) {
                unregisterFcmNew(context);
            } else if (i10 == 2) {
                unregisterFcmOld(context);
            } else {
                if (i10 != 3) {
                    return;
                }
                Log.e(TAG, "FirebaseMessaging version not supported");
            }
        }

        private void unregisterFcmNew(final Context context) {
            Throwable th;
            FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance();
            try {
                th = null;
                ((Task) firebaseMessaging.getClass().getMethod("deleteToken", null).invoke(firebaseMessaging, null)).addOnCompleteListener(Optimobile.executorService, new OnCompleteListener() { // from class: com.optimove.android.optimobile.K
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        PushRegistration.UnregisterTask.m25121a(context, task);
                    }
                });
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                th = e10;
            }
            if (th != null) {
                Log.e(TAG, "Failed to get FCM token with FirebaseMessaging >=21.0.0 : " + th.getMessage());
            }
        }

        private void unregisterFcmOld(final Context context) {
            Throwable th;
            try {
                th = null;
                final Object objInvoke = Class.forName("com.google.firebase.iid.FirebaseInstanceId").getMethod("getInstance", null).invoke(null, null);
                Object objInvoke2 = objInvoke.getClass().getMethod("getInstanceId", null).invoke(objInvoke, null);
                objInvoke2.getClass().getMethod("addOnSuccessListener", Executor.class, OnSuccessListener.class).invoke(objInvoke2, Optimobile.executorService, new OnSuccessListener() { // from class: com.optimove.android.optimobile.J
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        PushRegistration.UnregisterTask.m25122b(objInvoke, context, obj);
                    }
                });
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                th = e10;
            }
            if (th != null) {
                Log.e(TAG, "Failed to delete FCM token with FirebaseMessaging <21.0.0 : " + th.getMessage());
            }
        }

        private void unregisterHms(Context context) {
            try {
                String hmsAppId = PushRegistration.getHmsAppId(context);
                if (TextUtils.isEmpty(hmsAppId)) {
                    Log.e(TAG, "HMS app ID not found, aborting");
                } else {
                    HmsInstanceId.getInstance(context).deleteToken(hmsAppId, PushRegistration.HCM_SCOPE);
                    Optimobile.trackEventImmediately(context, "k.push.deviceUnsubscribed", null);
                }
            } catch (ApiException e10) {
                e10.printStackTrace();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.mContextRef.get();
            if (context == null) {
                Optimobile.log(TAG, "Context null in unregistration task, aborting");
                return;
            }
            ImplementationUtil implementationUtil = ImplementationUtil.getInstance(context);
            int i10 = C58441.f22484xfd603889[implementationUtil.getAvailableMessagingApi().ordinal()];
            if (i10 == 1) {
                unregisterFcm(context, implementationUtil);
            } else if (i10 != 2) {
                Log.e(TAG, "No messaging implementation found, please ensure FCM or HMS libraries are loaded and available");
            } else {
                unregisterHms(context);
            }
        }
    }

    PushRegistration() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getHmsAppId(Context context) {
        return AGConnectServicesConfig.fromContext(context).getString("client/app_id");
    }
}
