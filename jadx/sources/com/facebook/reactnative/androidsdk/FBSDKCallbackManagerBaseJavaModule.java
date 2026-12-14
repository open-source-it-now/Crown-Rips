package com.facebook.reactnative.androidsdk;

import com.facebook.InterfaceC4473r;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FBSDKCallbackManagerBaseJavaModule extends ReactContextBaseJavaModule {
    private final C5030a mActivityEventListener;

    protected FBSDKCallbackManagerBaseJavaModule(ReactApplicationContext reactApplicationContext, C5030a c5030a) {
        super(reactApplicationContext);
        this.mActivityEventListener = c5030a;
        reactApplicationContext.addActivityEventListener(c5030a);
    }

    protected InterfaceC4473r getCallbackManager() {
        return this.mActivityEventListener.m22007a();
    }
}
