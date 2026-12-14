package com.facebook.reactnative.androidsdk;

import com.facebook.AbstractC4468m;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import p160N3.InterfaceC1700a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBAccessTokenModule.NAME)
public class FBAccessTokenModule extends ReactContextBaseJavaModule {
    public static final String CHANGE_EVENT_NAME = "fbsdk.accessTokenDidChange";
    public static final String NAME = "FBAccessToken";
    private AbstractC4468m accessTokenTracker;
    private final ReactApplicationContext mReactContext;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBAccessTokenModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5019a extends AbstractC4468m {
        C5019a() {
        }

        @Override // com.facebook.AbstractC4468m
        /* JADX INFO: renamed from: d */
        protected void mo19936d(C4335a c4335a, C4335a c4335a2) {
            try {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) FBAccessTokenModule.this.mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(FBAccessTokenModule.CHANGE_EVENT_NAME, c4335a2 == null ? null : AbstractC5035f.m22014a(c4335a2));
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBAccessTokenModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5020b implements C4335a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Promise f20034a;

        C5020b(Promise promise) {
            this.f20034a = promise;
        }

        @Override // com.facebook.C4335a.a
        /* JADX INFO: renamed from: a */
        public void mo19198a(C5106z c5106z) {
            this.f20034a.reject(c5106z);
        }

        @Override // com.facebook.C4335a.a
        /* JADX INFO: renamed from: b */
        public void mo19199b(C4335a c4335a) {
            this.f20034a.resolve(AbstractC5035f.m22014a(c4335a));
        }
    }

    public FBAccessTokenModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mReactContext = reactApplicationContext;
    }

    @ReactMethod
    public void getCurrentAccessToken(Callback callback) {
        callback.invoke(C4335a.m19181d() == null ? null : AbstractC5035f.m22014a(C4335a.m19181d()));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        this.accessTokenTracker = new C5019a();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        AbstractC4468m abstractC4468m = this.accessTokenTracker;
        if (abstractC4468m != null) {
            abstractC4468m.m19962f();
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        super.onCatalystInstanceDestroy();
        AbstractC4468m abstractC4468m = this.accessTokenTracker;
        if (abstractC4468m != null) {
            abstractC4468m.m19962f();
        }
    }

    @ReactMethod
    public void refreshCurrentAccessTokenAsync(Promise promise) {
        C4335a.m19182p(new C5020b(promise));
    }

    @ReactMethod
    public void setCurrentAccessToken(ReadableMap readableMap) {
        C4335a.m19183q(AbstractC5035f.m22016c(readableMap));
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
