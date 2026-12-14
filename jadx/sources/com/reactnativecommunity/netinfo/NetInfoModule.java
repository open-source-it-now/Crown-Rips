package com.reactnativecommunity.netinfo;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class NetInfoModule extends NativeRNCNetInfoSpec {
    private C5894d implementation;

    NetInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.implementation = new C5894d(reactApplicationContext);
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void addListener(String str) {
        this.implementation.m25194b(str);
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void getCurrentState(String str, Promise promise) {
        this.implementation.m25195c(str, promise);
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeRNCNetInfoSpec.NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        this.implementation.m25196d();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        this.implementation.m25198f();
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void removeListeners(double d10) {
        this.implementation.m25199g(d10);
    }

    @Override // com.reactnativecommunity.netinfo.NativeRNCNetInfoSpec
    @ReactMethod
    public void configure(ReadableMap readableMap) {
    }
}
