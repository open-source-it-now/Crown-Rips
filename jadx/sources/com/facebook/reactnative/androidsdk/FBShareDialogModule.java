package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.share.widget.C5041e;
import java.util.Locale;
import p160N3.InterfaceC1700a;
import p520q4.C8718b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBShareDialogModule.NAME)
public class FBShareDialogModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBShareDialog";
    private C5041e.d mShareDialogMode;
    private boolean mShouldFailOnError;

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBShareDialogModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5029a extends AbstractC5034e {
        public C5029a(Promise promise) {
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

    public FBShareDialogModule(ReactApplicationContext reactApplicationContext, C5030a c5030a) {
        super(reactApplicationContext, c5030a);
    }

    @ReactMethod
    public void canShow(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
        } else {
            C5041e c5041e = new C5041e(getCurrentActivity());
            promise.resolve(Boolean.valueOf(this.mShareDialogMode == null ? c5041e.m26279b(AbstractC5035f.m22018e(readableMap)) : c5041e.m22053q(AbstractC5035f.m22018e(readableMap), this.mShareDialogMode)));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void setMode(String str) {
        this.mShareDialogMode = C5041e.d.valueOf(str.toUpperCase(Locale.ROOT));
    }

    @ReactMethod
    public void setShouldFailOnError(boolean z10) {
        this.mShouldFailOnError = z10;
    }

    @ReactMethod
    public void show(ReadableMap readableMap, Promise promise) {
        if (getCurrentActivity() == null) {
            promise.reject("No current activity.");
            return;
        }
        C5041e c5041e = new C5041e(getCurrentActivity());
        c5041e.m26283j(getCallbackManager(), new C5029a(promise));
        c5041e.mo22041t(this.mShouldFailOnError);
        if (this.mShareDialogMode != null) {
            c5041e.m22054u(AbstractC5035f.m22018e(readableMap), this.mShareDialogMode);
        } else {
            c5041e.m26285m(AbstractC5035f.m22018e(readableMap));
        }
    }
}
