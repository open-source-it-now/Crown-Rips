package com.optimove.reactnative;

import android.app.Activity;
import android.util.Log;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.optimove.android.gamifywidgetsdk.GamifyWidgetSDK;
import com.optimove.android.optimobile.InAppInboxItem;
import com.optimove.android.optimobile.InAppInboxSummary;
import com.optimove.android.optimobile.OptimoveInApp;
import com.optimove.reactnative.OptimoveReactNativeModule;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import p160N3.InterfaceC1700a;
import p246U5.C2506e;
import p258V5.C2656a;
import p258V5.C2657b;
import p258V5.C2658c;
import p258V5.C2661f;
import p258V5.C2670o;
import p433j6.AbstractC7760a;
import p433j6.C7763d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC1700a(name = "OptimoveReactNative")
public class OptimoveReactNativeModule extends NativeOptimoveReactNativeSpec {
    public static final String NAME = "OptimoveReactNative";
    private static final String TAG = "com.optimove.reactnative.OptimoveReactNativeModule";

    /* JADX INFO: renamed from: com.optimove.reactnative.OptimoveReactNativeModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C5888a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22553a;

        static {
            int[] iArr = new int[OptimoveInApp.InboxMessagePresentationResult.values().length];
            f22553a = iArr;
            try {
                iArr[OptimoveInApp.InboxMessagePresentationResult.PRESENTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22553a[OptimoveInApp.InboxMessagePresentationResult.FAILED_EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22553a[OptimoveInApp.InboxMessagePresentationResult.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public OptimoveReactNativeModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25163a(Promise promise, C2670o.g gVar) {
        if (gVar == C2670o.g.SUCCESS) {
            promise.resolve(null);
        } else {
            promise.reject(gVar.name(), "Failed to set message read status");
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m25164b(Promise promise, InAppInboxSummary inAppInboxSummary) {
        if (inAppInboxSummary == null) {
            promise.reject("0", "Could not get inbox summary");
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("totalCount", inAppInboxSummary.getTotalCount());
        writableNativeMap.putInt("unreadCount", inAppInboxSummary.getUnreadCount());
        promise.resolve(writableNativeMap);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m25166d(Promise promise, C2670o.g gVar) {
        if (gVar == C2670o.g.SUCCESS) {
            promise.resolve(null);
        } else {
            promise.reject(gVar.name(), "Failed to report click metric");
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m25167e(Promise promise, C2670o.g gVar) {
        if (gVar == C2670o.g.SUCCESS) {
            promise.resolve(null);
        } else {
            promise.reject(gVar.name(), "Failed to delete embedded message");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$embeddedMessagingGetMessages$2(Promise promise, C2670o.g gVar, C2661f c2661f) {
        if (gVar != C2670o.g.SUCCESS || c2661f == null) {
            promise.reject(gVar.name(), "Failed to get embedded messages");
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        for (Map.Entry entry : c2661f.m10301a().entrySet()) {
            String str = (String) entry.getKey();
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            C2658c[] c2658cArrM10276a = ((C2656a) entry.getValue()).m10276a();
            if (c2658cArrM10276a != null) {
                for (C2658c c2658c : c2658cArrM10276a) {
                    writableNativeArray.pushMap(mapEmbeddedMessage(c2658c, simpleDateFormat));
                }
            }
            WritableNativeMap writableNativeMap2 = new WritableNativeMap();
            writableNativeMap2.putString("containerId", str);
            writableNativeMap2.putArray("messages", writableNativeArray);
            writableNativeMap.putMap(str, writableNativeMap2);
        }
        promise.resolve(writableNativeMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$gamifyWidgetOpen$1(String str, String str2, String str3) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        GamifyWidgetSDK.initialize(str);
        GamifyWidgetSDK.getInstance().open(currentActivity, str2, str3);
    }

    private WritableMap mapEmbeddedMessage(C2658c c2658c, SimpleDateFormat simpleDateFormat) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("id", c2658c.m10289i());
        writableNativeMap.putString("containerId", c2658c.m10282b());
        writableNativeMap.putDouble("templateId", c2658c.m10294n());
        writableNativeMap.putString("title", c2658c.m10295o());
        writableNativeMap.putString(FirebaseAnalytics.Param.CONTENT, c2658c.m10283c());
        writableNativeMap.putString("media", c2658c.m10290j());
        writableNativeMap.putString(ImagesContract.URL, c2658c.m10297q());
        writableNativeMap.putString("payload", c2658c.m10292l());
        writableNativeMap.putInt("campaignKind", c2658c.m10281a());
        writableNativeMap.putInt("messageLayoutType", c2658c.m10291k());
        writableNativeMap.putString("engagementId", c2658c.m10286f());
        writableNativeMap.putString("customerId", c2658c.m10285e());
        writableNativeMap.putBoolean("isVisitor", c2658c.m10298r());
        writableNativeMap.putString("createdAt", simpleDateFormat.format(c2658c.m10284d()));
        writableNativeMap.putString("updatedAt", simpleDateFormat.format(c2658c.m10296p()));
        writableNativeMap.putString("executionDateTime", simpleDateFormat.format(c2658c.m10287g()));
        if (c2658c.m10293m() != null) {
            writableNativeMap.putString("readAt", simpleDateFormat.format(c2658c.m10293m()));
        } else {
            writableNativeMap.putNull("readAt");
        }
        if (c2658c.m10288h() != null) {
            writableNativeMap.putString("expiryDate", simpleDateFormat.format(c2658c.m10288h()));
            return writableNativeMap;
        }
        writableNativeMap.putNull("expiryDate");
        return writableNativeMap;
    }

    private WritableMap mapInboxItemToMap(InAppInboxItem inAppInboxItem, SimpleDateFormat simpleDateFormat) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("id", inAppInboxItem.getId());
        writableNativeMap.putString("title", inAppInboxItem.getTitle());
        writableNativeMap.putString("subtitle", inAppInboxItem.getSubtitle());
        writableNativeMap.putBoolean("isRead", inAppInboxItem.isRead());
        writableNativeMap.putString("sentAt", simpleDateFormat.format(inAppInboxItem.getSentAt()));
        Date availableFrom = inAppInboxItem.getAvailableFrom();
        Date availableTo = inAppInboxItem.getAvailableTo();
        Date dismissedAt = inAppInboxItem.getDismissedAt();
        JSONObject data = inAppInboxItem.getData();
        URL imageUrl = inAppInboxItem.getImageUrl();
        if (availableFrom == null) {
            writableNativeMap.putNull("availableFrom");
        } else {
            writableNativeMap.putString("availableFrom", simpleDateFormat.format(availableFrom));
        }
        if (availableTo == null) {
            writableNativeMap.putNull("availableTo");
        } else {
            writableNativeMap.putString("availableTo", simpleDateFormat.format(availableTo));
        }
        if (dismissedAt == null) {
            writableNativeMap.putNull("dismissedAt");
        } else {
            writableNativeMap.putString("dismissedAt", simpleDateFormat.format(dismissedAt));
        }
        if (data == null) {
            writableNativeMap.putNull(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        } else {
            try {
                writableNativeMap.putMap(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, AbstractC7760a.m33794b(data));
            } catch (Throwable th) {
                Log.e(TAG, String.format("Couldn't parse message data due to: %s", th.getMessage()));
            }
        }
        if (imageUrl == null) {
            writableNativeMap.putNull("imageUrl");
        } else {
            writableNativeMap.putString("imageUrl", imageUrl.toString());
        }
        return writableNativeMap;
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void addListener(String str) {
        C7763d.m33808d().m33810a(str);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void embeddedMessagingDeleteMessage(ReadableMap readableMap, final Promise promise) {
        try {
            C2670o.m10314j().m10318i(new C2658c(new JSONObject(readableMap.toHashMap())), new C2670o.c() { // from class: j6.n
                @Override // p258V5.C2670o.c
                /* JADX INFO: renamed from: a */
                public final void mo10327a(C2670o.g gVar) {
                    OptimoveReactNativeModule.m25167e(promise, gVar);
                }
            });
        } catch (JSONException e10) {
            promise.reject("INVALID_MESSAGE", e10.getMessage());
        }
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void embeddedMessagingGetMessages(ReadableArray readableArray, final Promise promise) {
        C2657b[] c2657bArr = new C2657b[readableArray.size()];
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            ReadableMap map = readableArray.getMap(i10);
            c2657bArr[i10] = new C2657b(map.getString("containerId"), map.getInt("limit"));
        }
        C2670o.m10314j().m10319k(c2657bArr, new C2670o.a() { // from class: j6.o
            @Override // p258V5.C2670o.a
            /* JADX INFO: renamed from: a */
            public final void mo10322a(C2670o.g gVar, C2661f c2661f) {
                this.f30106a.lambda$embeddedMessagingGetMessages$2(promise, gVar, c2661f);
            }
        });
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void embeddedMessagingReportClickMetric(ReadableMap readableMap, final Promise promise) {
        try {
            C2670o.m10314j().m10320o(new C2658c(new JSONObject(readableMap.toHashMap())), new C2670o.c() { // from class: j6.m
                @Override // p258V5.C2670o.c
                /* JADX INFO: renamed from: a */
                public final void mo10327a(C2670o.g gVar) {
                    OptimoveReactNativeModule.m25166d(promise, gVar);
                }
            });
        } catch (JSONException e10) {
            promise.reject("INVALID_MESSAGE", e10.getMessage());
        }
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void embeddedMessagingSetAsRead(ReadableMap readableMap, boolean z10, final Promise promise) {
        try {
            C2670o.m10314j().m10321p(new C2658c(new JSONObject(readableMap.toHashMap())), z10, new C2670o.c() { // from class: j6.k
                @Override // p258V5.C2670o.c
                /* JADX INFO: renamed from: a */
                public final void mo10327a(C2670o.g gVar) {
                    OptimoveReactNativeModule.m25163a(promise, gVar);
                }
            });
        } catch (JSONException e10) {
            promise.reject("INVALID_MESSAGE", e10.getMessage());
        }
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void gamifyWidgetOpen(final String str, final String str2, final String str3) {
        getReactApplicationContext().runOnUiQueueThread(new Runnable() { // from class: j6.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f30098a.lambda$gamifyWidgetOpen$1(str, str2, str3);
            }
        });
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OptimoveReactNative";
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void getVisitorId(Promise promise) {
        promise.resolve(C2506e.m9656h().m9670j());
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppDeleteMessageWithIdFromInbox(double d10, Promise promise) {
        boolean zDeleteMessageFromInbox;
        int i10 = (int) d10;
        for (InAppInboxItem inAppInboxItem : OptimoveInApp.getInstance().getInboxItems()) {
            if (i10 == inAppInboxItem.getId()) {
                zDeleteMessageFromInbox = OptimoveInApp.getInstance().deleteMessageFromInbox(inAppInboxItem);
                promise.resolve(Boolean.valueOf(zDeleteMessageFromInbox));
            }
        }
        zDeleteMessageFromInbox = false;
        promise.resolve(Boolean.valueOf(zDeleteMessageFromInbox));
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppGetInboxItems(Promise promise) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        List<InAppInboxItem> inboxItems = OptimoveInApp.getInstance().getInboxItems();
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        Iterator<InAppInboxItem> it = inboxItems.iterator();
        while (it.hasNext()) {
            writableNativeArray.pushMap(mapInboxItemToMap(it.next(), simpleDateFormat));
        }
        promise.resolve(writableNativeArray);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppGetInboxSummary(final Promise promise) {
        OptimoveInApp.getInstance().getInboxSummaryAsync(new OptimoveInApp.InAppInboxSummaryHandler() { // from class: j6.l
            @Override // com.optimove.android.optimobile.OptimoveInApp.InAppInboxSummaryHandler
            public final void run(InAppInboxSummary inAppInboxSummary) {
                OptimoveReactNativeModule.m25164b(promise, inAppInboxSummary);
            }
        });
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppMarkAllInboxItemsAsRead(Promise promise) {
        promise.resolve(Boolean.valueOf(OptimoveInApp.getInstance().markAllInboxItemsAsRead()));
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppMarkAsReadItemWithId(double d10, Promise promise) {
        int i10 = (int) d10;
        for (InAppInboxItem inAppInboxItem : OptimoveInApp.getInstance().getInboxItems()) {
            if (inAppInboxItem.getId() == i10) {
                promise.resolve(Boolean.valueOf(OptimoveInApp.getInstance().markAsRead(inAppInboxItem)));
                return;
            }
        }
        promise.resolve(Boolean.FALSE);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppPresentItemWithId(double d10, Promise promise) {
        List<InAppInboxItem> inboxItems = OptimoveInApp.getInstance().getInboxItems();
        int i10 = (int) d10;
        OptimoveInApp.InboxMessagePresentationResult inboxMessagePresentationResultPresentInboxMessage = OptimoveInApp.InboxMessagePresentationResult.FAILED;
        for (InAppInboxItem inAppInboxItem : inboxItems) {
            if (inAppInboxItem.getId() == i10) {
                inboxMessagePresentationResultPresentInboxMessage = OptimoveInApp.getInstance().presentInboxMessage(inAppInboxItem);
                break;
            }
        }
        int i11 = C5888a.f22553a[inboxMessagePresentationResultPresentInboxMessage.ordinal()];
        if (i11 == 1) {
            promise.resolve(0);
            return;
        }
        if (i11 == 2) {
            promise.resolve(1);
        } else if (i11 != 3) {
            promise.resolve(2);
        } else {
            promise.resolve(3);
        }
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void inAppUpdateConsent(boolean z10) {
        OptimoveInApp.getInstance().updateConsentForUser(z10);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        C7763d.m33808d().m33813g(super.getReactApplicationContext());
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void pushRequestDeviceToken() {
        C2506e.m9656h().m9671p();
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void pushUnregister() {
        C2506e.m9656h().m9673r();
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void registerUser(String str, String str2) {
        C2506e.m9656h().m9674s(str, str2);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void reportEvent(String str, ReadableMap readableMap) {
        if (readableMap == null) {
            C2506e.m9656h().m9676u(str);
        } else {
            C2506e.m9656h().m9677v(str, readableMap.toHashMap());
        }
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void reportScreenVisit(String str, String str2) {
        C2506e.m9656h().m9678w(str, str2);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void setUserEmail(String str) {
        C2506e.m9656h().m9666D(str);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void setUserId(String str) {
        C2506e.m9656h().m9667E(str);
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void signOutUser() {
        C2506e.m9656h().m9668F();
    }

    @Override // com.optimove.reactnative.NativeOptimoveReactNativeSpec
    public void removeListeners(double d10) {
    }
}
