package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.share.widget.C5037a;
import p160N3.InterfaceC1700a;
import p520q4.C8718b;
import p545s4.AbstractC8962e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBMessageDialogModule.NAME)
public class FBMessageDialogModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBMessageDialog";
    private boolean mShouldFailOnDataError;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBMessageDialogModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5026a extends AbstractC5034e {
        public C5026a(Promise promise) {
            super(promise);
        }

        @Override // com.facebook.InterfaceC5078v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C8718b c8718b) {
            if (this.f20061a != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("postId", c8718b.m37416a());
                this.f20061a.resolve(writableMapCreateMap);
                this.f20061a = null;
            }
        }
    }

    public FBMessageDialogModule(ReactApplicationContext reactApplicationContext, C5030a c5030a) {
        super(reactApplicationContext, c5030a);
    }

    @ReactMethod
    public void canShow(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
        } else {
            promise.resolve(Boolean.valueOf(new C5037a(getCurrentActivity()).m26279b(AbstractC5035f.m22018e(readableMap))));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void setShouldFailOnDataError(boolean z10) {
        this.mShouldFailOnDataError = z10;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
            return;
        }
        AbstractC8962e abstractC8962eM22018e = AbstractC5035f.m22018e(readableMap);
        C5037a c5037a = new C5037a(getCurrentActivity());
        c5037a.mo22041t(this.mShouldFailOnDataError);
        c5037a.m26283j(getCallbackManager(), new C5026a(promise));
        c5037a.m26285m(abstractC8962eM22018e);
    }
}
