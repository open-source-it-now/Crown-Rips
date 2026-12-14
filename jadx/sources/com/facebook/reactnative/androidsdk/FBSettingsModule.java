package com.facebook.reactnative.androidsdk;

import com.facebook.C4322M;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import p160N3.InterfaceC1700a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBSettingsModule.NAME)
public class FBSettingsModule extends BaseJavaModule {
    public static final String NAME = "FBSettings";

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void initializeSDK() {
        C4322M.m19011j();
    }

    @ReactMethod
    public void setAdvertiserIDCollectionEnabled(Boolean bool) {
        C4322M.m18995Z(bool.booleanValue());
    }

    @ReactMethod
    public void setAppID(String str) {
        C4322M.m18997a0(str);
    }

    @ReactMethod
    public void setAppName(String str) {
        C4322M.m18999b0(str);
    }

    @ReactMethod
    public void setAutoLogAppEventsEnabled(Boolean bool) {
        C4322M.m19001c0(bool.booleanValue());
    }

    @ReactMethod
    public void setClientToken(String str) {
        C4322M.m19003d0(str);
    }

    @ReactMethod
    public void setDataProcessingOptions(ReadableArray readableArray, int i10, int i11) {
        C4322M.m19005e0((String[]) AbstractC5035f.m22029p(readableArray).toArray(new String[0]), i10, i11);
    }

    @ReactMethod
    public void setGraphAPIVersion(String str) {
        C4322M.m19007f0(str);
    }
}
