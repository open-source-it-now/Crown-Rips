package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import p160N3.InterfaceC1700a;
import p366e3.C6124U;
import p629z1.C9479a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBAppLinkModule.NAME)
public class FBAppLinkModule extends ReactContextBaseJavaModule {
    public static final String NAME = "FBAppLink";
    private final ReactApplicationContext mReactContext;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBAppLinkModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5021a implements C9479a.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Promise f20036a;

        C5021a(Promise promise) {
            this.f20036a = promise;
        }

        @Override // p629z1.C9479a.b
        /* JADX INFO: renamed from: a */
        public void mo21997a(C9479a c9479a) {
            if (c9479a == null) {
                this.f20036a.resolve(null);
            } else {
                this.f20036a.resolve(c9479a.m40315g().toString());
            }
        }
    }

    public FBAppLinkModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mReactContext = reactApplicationContext;
    }

    private C9479a.b createCompletionHandler(Promise promise) {
        return new C5021a(promise);
    }

    @ReactMethod
    public void fetchDeferredAppLink(Promise promise) {
        try {
            C9479a.m40311d(this.mReactContext.getApplicationContext(), createCompletionHandler(promise));
        } catch (Exception e10) {
            promise.resolve(null);
            C6124U.m26107m0(getName(), "Received error while fetching deferred app link", e10);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }
}
