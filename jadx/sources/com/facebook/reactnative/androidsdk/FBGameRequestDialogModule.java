package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import p160N3.InterfaceC1700a;
import p545s4.C8960c;
import p617y2.C9387a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBGameRequestDialogModule.NAME)
public class FBGameRequestDialogModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBGameRequestDialog";

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBGameRequestDialogModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5022a extends AbstractC5034e {
        public C5022a(Promise promise) {
            super(promise);
        }

        @Override // com.facebook.InterfaceC5078v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C9387a.f fVar) {
            if (this.f20061a != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("requestId", fVar.m40021a());
                writableMapCreateMap.putArray("to", AbstractC5035f.m22025l(fVar.m40022b()));
                this.f20061a.resolve(writableMapCreateMap);
                this.f20061a = null;
            }
        }
    }

    public FBGameRequestDialogModule(ReactApplicationContext reactApplicationContext, C5030a c5030a) {
        super(reactApplicationContext, c5030a);
    }

    @ReactMethod
    public void canShow(Promise promise) {
        promise.resolve(Boolean.valueOf(C9387a.m40013r()));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
            return;
        }
        C9387a c9387a = new C9387a(getCurrentActivity());
        C8960c c8960cM22017d = AbstractC5035f.m22017d(readableMap);
        c9387a.m26283j(getCallbackManager(), new C5022a(promise));
        c9387a.m26285m(c8960cM22017d);
    }
}
