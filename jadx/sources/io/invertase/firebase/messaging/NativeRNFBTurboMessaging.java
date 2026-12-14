package io.invertase.firebase.messaging;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.C3550n;
import com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p435j8.C7784g;
import p435j8.C7792o;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeRNFBTurboMessaging extends NativeRNFBTurboMessagingSpec implements ActivityEventListener {
    private static final String TAG = "Messaging";
    private final C7792o executorService;
    ReadableMap initialNotification;
    private final HashMap<String, Boolean> initialNotificationMap;

    public NativeRNFBTurboMessaging(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.initialNotification = null;
        this.initialNotificationMap = new HashMap<>();
        this.executorService = new C7792o(NativeRNFBTurboMessagingSpec.NAME);
        reactApplicationContext.addActivityEventListener(this);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m30190a(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m30191b(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m30192c(boolean z10) {
        FirebaseMessaging.getInstance().setAutoInitEnabled(z10);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m30193d(FirebaseMessaging firebaseMessaging) throws InterruptedException {
        Tasks.await(firebaseMessaging.deleteToken());
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m30194e(boolean z10) {
        FirebaseMessaging.getInstance().setDeliveryMetricsExportToBigQuery(z10);
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m30195f(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.getInstance().deliveryMetricsExportToBigQueryEnabled()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m30196g(FirebaseMessaging firebaseMessaging) {
        return (String) Tasks.await(firebaseMessaging.getToken());
    }

    private ExecutorService getExecutor() {
        return this.executorService.m33885c();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m30197h(boolean z10) {
        FirebaseMessaging.getInstance().setNotificationDelegationEnabled(z10);
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m30198i(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.getInstance().isAutoInitEnabled()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m30199j(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m30200k(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m30201l(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Integer.valueOf(((Boolean) task.getResult()).booleanValue() ? 1 : 0));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$hasPermission$10() {
        return Boolean.valueOf(C3550n.m14603d(getReactApplicationContext()).m14604a());
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m30202m(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.getInstance().isNotificationDelegationEnabled()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m30204o(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    private WritableMap popRemoteMessageMapFromMessagingStore(String str) {
        InterfaceC6910w interfaceC6910wM30224b = C6911x.m30223a().m30224b();
        WritableMap writableMapMo30220a = interfaceC6910wM30224b.mo30220a(str);
        interfaceC6910wM30224b.mo30221b(str);
        return writableMapMo30220a;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Object m30206q(ReadableMap readableMap) {
        FirebaseMessaging.getInstance().send(AbstractC6909v.m30215a(readableMap));
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m30207r(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void deleteToken(String str, String str2, final Promise promise) {
        final FirebaseMessaging firebaseMessaging = (FirebaseMessaging) FirebaseApp.getInstance(str).get(FirebaseMessaging.class);
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NativeRNFBTurboMessaging.m30193d(firebaseMessaging);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.d
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30199j(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getAPNSToken(Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getDidOpenSettingsForNotification(Promise promise) {
        promise.resolve(Boolean.FALSE);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getInitialNotification(Promise promise) {
        ReadableMap readableMap = this.initialNotification;
        if (readableMap != null) {
            promise.resolve(readableMap);
            this.initialNotification = null;
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = currentActivity.getIntent();
            if (intent != null && intent.getExtras() != null) {
                String string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID);
                if (string == null) {
                    string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID_SERVER);
                }
                if (string != null && this.initialNotificationMap.get(string) == null) {
                    RemoteMessage remoteMessage = (RemoteMessage) ReactNativeFirebaseMessagingReceiver.f27450a.m30212a(string);
                    WritableMap writableMapPopRemoteMessageMapFromMessagingStore = remoteMessage == null ? popRemoteMessageMapFromMessagingStore(string) : AbstractC6909v.m30219e(remoteMessage);
                    if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                        promise.resolve(writableMapPopRemoteMessageMapFromMessagingStore);
                        this.initialNotificationMap.put(string, Boolean.TRUE);
                        return;
                    }
                }
            }
        } else {
            Log.w(TAG, "Attempt to call getInitialNotification failed. The current activity is not ready, try calling the method later in the React lifecycle.");
        }
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getIsHeadless(Promise promise) {
        promise.resolve(Boolean.FALSE);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void getToken(String str, String str2, final Promise promise) {
        final FirebaseMessaging firebaseMessaging = (FirebaseMessaging) FirebaseApp.getInstance(str).get(FirebaseMessaging.class);
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NativeRNFBTurboMessaging.m30196g(firebaseMessaging);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.j
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30190a(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    protected Map<String, Object> getTypedExportedConstants() {
        HashMap map = new HashMap();
        map.put("isAutoInitEnabled", Boolean.valueOf(FirebaseMessaging.getInstance().isAutoInitEnabled()));
        map.put("isDeliveryMetricsExportToBigQueryEnabled", Boolean.valueOf(FirebaseMessaging.getInstance().deliveryMetricsExportToBigQueryEnabled()));
        map.put("isNotificationDelegationEnabled", Boolean.valueOf(FirebaseMessaging.getInstance().isNotificationDelegationEnabled()));
        return map;
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void hasPermission(final Promise promise) {
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f27466a.lambda$hasPermission$10();
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.r
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30201l(promise, task);
            }
        });
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        this.executorService.m33891k();
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void isNotificationDelegationEnabled(final Promise promise) {
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(FirebaseMessaging.getInstance().isNotificationDelegationEnabled());
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.n
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30204o(promise, task);
            }
        });
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID);
        if (string == null) {
            string = intent.getExtras().getString(Constants.MessagePayloadKeys.MSGID_SERVER);
        }
        if (string != null) {
            C6907t c6907t = ReactNativeFirebaseMessagingReceiver.f27450a;
            RemoteMessage remoteMessage = (RemoteMessage) c6907t.m30212a(string);
            WritableMap writableMapPopRemoteMessageMapFromMessagingStore = remoteMessage == null ? popRemoteMessageMapFromMessagingStore(string) : AbstractC6909v.m30219e(remoteMessage);
            if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.merge(writableMapPopRemoteMessageMapFromMessagingStore);
                this.initialNotification = writableNativeMap;
                c6907t.m30214c(string);
                C7784g.m33837m().m33852t(AbstractC6909v.m30216b(writableMapPopRemoteMessageMapFromMessagingStore, Boolean.TRUE));
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void registerForRemoteNotifications(Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void requestPermission(ReadableMap readableMap, Promise promise) {
        promise.resolve(1);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void sendMessage(final ReadableMap readableMap, final Promise promise) {
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NativeRNFBTurboMessaging.m30206q(readableMap);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.l
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30191b(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setAPNSToken(String str, String str2, Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setAutoInitEnabled(final boolean z10, final Promise promise) {
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NativeRNFBTurboMessaging.m30192c(z10);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30198i(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setDeliveryMetricsExportToBigQuery(final boolean z10, final Promise promise) {
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NativeRNFBTurboMessaging.m30194e(z10);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30195f(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void setNotificationDelegationEnabled(final boolean z10, final Promise promise) {
        Tasks.call(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return NativeRNFBTurboMessaging.m30197h(z10);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.p
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30202m(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void subscribeToTopic(String str, final Promise promise) {
        FirebaseMessaging.getInstance().subscribeToTopic(str).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.s
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30200k(promise, task);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void unregisterForRemoteNotifications(Promise promise) {
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void unsubscribeFromTopic(String str, final Promise promise) {
        FirebaseMessaging.getInstance().unsubscribeFromTopic(str).addOnCompleteListener(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                NativeRNFBTurboMessaging.m30207r(promise, task);
            }
        });
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void completeNotificationProcessing() {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboMessagingSpec
    public void signalBackgroundMessageHandlerSet() {
    }
}
