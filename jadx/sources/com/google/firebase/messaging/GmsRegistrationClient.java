package com.google.firebase.messaging;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.cloudmessaging.CloudMessaging;
import com.google.android.gms.cloudmessaging.CloudMessagingClient;
import com.google.android.gms.cloudmessaging.RegisterRequest;
import com.google.android.gms.cloudmessaging.UnregisterRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class GmsRegistrationClient {
    private static final String FCM_SDK_VERSION_PREFIX = "fcm-";
    private static final int GMS_VERSION_Y2026W12 = 261200000;
    static final String MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED = "firebase_messaging_installation_id_enabled";
    private final FirebaseApp app;
    private final CloudMessagingClient client;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final GmsRpc gmsRpc;
    private final Metadata metadata;

    GmsRegistrationClient(Context context, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, GmsRpc gmsRpc, Metadata metadata) {
        this(firebaseApp, firebaseInstallationsApi, gmsRpc, CloudMessaging.getClient(context), metadata);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Task m24295a(GmsRegistrationClient gmsRegistrationClient, Task task) {
        gmsRegistrationClient.getClass();
        if (task.isSuccessful() || !isFidAlreadyUsedException(task.getException())) {
            return task;
        }
        Log.w(Constants.TAG, "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        gmsRegistrationClient.firebaseInstallations.clearFidCache();
        return gmsRegistrationClient.registerInternal();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Task m24296b(final GmsRegistrationClient gmsRegistrationClient, ExecutorService executorService, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getOrCreateException(task));
        }
        final String token = ((InstallationTokenResult) task.getResult()).getToken();
        return gmsRegistrationClient.firebaseInstallations.getId().continueWithTask(executorService, new Continuation() { // from class: com.google.firebase.messaging.B
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return GmsRegistrationClient.m24298d(this.f21923a, token, task2);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Task m24297c(GmsRegistrationClient gmsRegistrationClient, ExecutorService executorService, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getOrCreateException(task));
        }
        final String str = (String) ((Pair) task.getResult()).first;
        return gmsRegistrationClient.registerOverV1(str, (String) ((Pair) task.getResult()).second).continueWith(executorService, new Continuation() { // from class: com.google.firebase.messaging.E
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return GmsRegistrationClient.m24300f(str, task2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Task m24298d(GmsRegistrationClient gmsRegistrationClient, String str, Task task) {
        gmsRegistrationClient.getClass();
        return !task.isSuccessful() ? Tasks.forException(gmsRegistrationClient.getOrCreateException(task)) : Tasks.forResult(new Pair((String) task.getResult(), str));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Task m24299e(GmsRegistrationClient gmsRegistrationClient, Task task) {
        gmsRegistrationClient.getClass();
        if (!task.isSuccessful()) {
            return Tasks.forException(gmsRegistrationClient.getOrCreateException(task));
        }
        String str = (String) ((Pair) task.getResult()).first;
        String str2 = (String) ((Pair) task.getResult()).second;
        return gmsRegistrationClient.client.unregister(new UnregisterRequest(Metadata.getDefaultSenderId(gmsRegistrationClient.app), gmsRegistrationClient.app.getOptions().getApiKey(), str, str2));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m24300f(String str, Task task) throws ExecutionException {
        if (!task.isSuccessful()) {
            throw new ExecutionException(task.getException());
        }
        String str2 = (String) task.getResult();
        if (TextUtils.isEmpty(str2) || !str2.endsWith(str)) {
            throw new ExecutionException(new IllegalArgumentException("Unexpected Error: FID NOT matching!"));
        }
        return str;
    }

    private Task<Pair<String, String>> fetchFidCredentials(final ExecutorService executorService) {
        return this.firebaseInstallations.getToken(false).continueWithTask(executorService, new Continuation() { // from class: com.google.firebase.messaging.C
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.m24296b(this.f21925a, executorService, task);
            }
        });
    }

    private Exception getOrCreateException(Task<?> task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    private boolean haveV1RegistrationSupport() {
        return this.metadata.getGmsVersionCode() >= GMS_VERSION_Y2026W12;
    }

    private static boolean isFidAlreadyUsedException(Exception exc) {
        return (exc == null || TextUtils.isEmpty(exc.getMessage()) || !exc.getMessage().contains("FID_ALREADY_USED:")) ? false : true;
    }

    private Task<String> registerInternal() {
        boolean zIsV1RegistrationEnabled = isV1RegistrationEnabled();
        if (!zIsV1RegistrationEnabled || !haveV1RegistrationSupport()) {
            return this.gmsRpc.getToken(zIsV1RegistrationEnabled);
        }
        final ExecutorService executorServiceNewNetworkIOExecutor = FcmExecutors.newNetworkIOExecutor();
        return fetchFidCredentials(executorServiceNewNetworkIOExecutor).continueWithTask(executorServiceNewNetworkIOExecutor, new Continuation() { // from class: com.google.firebase.messaging.F
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.m24297c(this.f21931a, executorServiceNewNetworkIOExecutor, task);
            }
        });
    }

    private Task<String> registerOverV1(String str, String str2) {
        String apiKey = this.app.getOptions().getApiKey();
        return this.client.register(new RegisterRequest(Metadata.getDefaultSenderId(this.app), this.app.getOptions().getApplicationId(), apiKey, str, str2, "fcm-25.1.2"));
    }

    private Task<Void> unregisterOverV1() {
        ExecutorService executorServiceNewNetworkIOExecutor = FcmExecutors.newNetworkIOExecutor();
        return fetchFidCredentials(executorServiceNewNetworkIOExecutor).continueWithTask(executorServiceNewNetworkIOExecutor, new Continuation() { // from class: com.google.firebase.messaging.A
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.m24299e(this.f21922a, task);
            }
        });
    }

    public boolean isV1RegistrationEnabled() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Context applicationContext = this.app.getApplicationContext();
        try {
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)).metaData) == null || !bundle.containsKey(MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED)) {
                return false;
            }
            return applicationInfo.metaData.getBoolean(MANIFEST_METADATA_FIREBASE_MESSAGING_INSTALLATION_ID_ENABLED);
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public Task<String> register() {
        return registerInternal().continueWithTask(FcmExecutors.newTaskExecutor(), new Continuation() { // from class: com.google.firebase.messaging.D
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return GmsRegistrationClient.m24295a(this.f21929a, task);
            }
        });
    }

    public Task<?> unregister() {
        boolean zIsV1RegistrationEnabled = isV1RegistrationEnabled();
        return (zIsV1RegistrationEnabled && haveV1RegistrationSupport()) ? unregisterOverV1() : this.gmsRpc.deleteToken(zIsV1RegistrationEnabled);
    }

    GmsRegistrationClient(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, GmsRpc gmsRpc, CloudMessagingClient cloudMessagingClient, Metadata metadata) {
        this.client = cloudMessagingClient;
        this.app = firebaseApp;
        this.firebaseInstallations = firebaseInstallationsApi;
        this.gmsRpc = gmsRpc;
        this.metadata = metadata;
    }
}
