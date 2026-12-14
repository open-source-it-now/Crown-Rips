package com.optimove.reactnative;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NativeOptimoveReactNativeSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "OptimoveReactNative";

    public NativeOptimoveReactNativeSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public abstract void addListener(String str);

    @ReactMethod
    public abstract void embeddedMessagingDeleteMessage(ReadableMap readableMap, Promise promise);

    @ReactMethod
    public abstract void embeddedMessagingGetMessages(ReadableArray readableArray, Promise promise);

    @ReactMethod
    public abstract void embeddedMessagingReportClickMetric(ReadableMap readableMap, Promise promise);

    @ReactMethod
    public abstract void embeddedMessagingSetAsRead(ReadableMap readableMap, boolean z10, Promise promise);

    @ReactMethod
    public abstract void gamifyWidgetOpen(String str, String str2, String str3);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OptimoveReactNative";
    }

    @ReactMethod
    public abstract void getVisitorId(Promise promise);

    @ReactMethod
    public abstract void inAppDeleteMessageWithIdFromInbox(double d10, Promise promise);

    @ReactMethod
    public abstract void inAppGetInboxItems(Promise promise);

    @ReactMethod
    public abstract void inAppGetInboxSummary(Promise promise);

    @ReactMethod
    public abstract void inAppMarkAllInboxItemsAsRead(Promise promise);

    @ReactMethod
    public abstract void inAppMarkAsReadItemWithId(double d10, Promise promise);

    @ReactMethod
    public abstract void inAppPresentItemWithId(double d10, Promise promise);

    @ReactMethod
    public abstract void inAppUpdateConsent(boolean z10);

    @ReactMethod
    public abstract void pushRequestDeviceToken();

    @ReactMethod
    public abstract void pushUnregister();

    @ReactMethod
    public abstract void registerUser(String str, String str2);

    @ReactMethod
    public abstract void removeListeners(double d10);

    @ReactMethod
    public abstract void reportEvent(String str, ReadableMap readableMap);

    @ReactMethod
    public abstract void reportScreenVisit(String str, String str2);

    @ReactMethod
    public abstract void setUserEmail(String str);

    @ReactMethod
    public abstract void setUserId(String str);

    @ReactMethod
    public abstract void signOutUser();
}
