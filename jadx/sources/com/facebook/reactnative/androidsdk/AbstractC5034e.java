package com.facebook.reactnative.androidsdk;

import com.facebook.C5106z;
import com.facebook.InterfaceC5078v;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5034e implements InterfaceC5078v {

    /* JADX INFO: renamed from: a */
    Promise f20061a;

    public AbstractC5034e(Promise promise) {
        this.f20061a = promise;
    }

    @Override // com.facebook.InterfaceC5078v
    /* JADX INFO: renamed from: a */
    public void mo22012a(C5106z c5106z) {
        Promise promise = this.f20061a;
        if (promise != null) {
            promise.reject(c5106z);
            this.f20061a = null;
        }
    }

    @Override // com.facebook.InterfaceC5078v
    public void onCancel() {
        if (this.f20061a != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean("isCancelled", true);
            this.f20061a.resolve(writableMapCreateMap);
            this.f20061a = null;
        }
    }
}
