package com.facebook.reactnative.androidsdk;

import android.app.Activity;
import com.facebook.C4335a;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import p160N3.InterfaceC1700a;
import p492o3.C8404E;
import p492o3.C8406G;
import p492o3.EnumC8425e;
import p492o3.EnumC8441u;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = FBLoginManagerModule.NAME)
public class FBLoginManagerModule extends FBSDKCallbackManagerBaseJavaModule {
    public static final String NAME = "FBLoginManager";

    /* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.FBLoginManagerModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5025a extends AbstractC5034e {
        public C5025a(Promise promise) {
            super(promise);
        }

        @Override // com.facebook.InterfaceC5078v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C8406G c8406g) {
            if (this.f20061a != null) {
                C4335a.m19183q(c8406g.m36363a());
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putBoolean("isCancelled", false);
                writableMapCreateMap.putArray("grantedPermissions", FBLoginManagerModule.this.setToWritableArray(c8406g.m36365c()));
                writableMapCreateMap.putArray("declinedPermissions", FBLoginManagerModule.this.setToWritableArray(c8406g.m36364b()));
                this.f20061a.resolve(writableMapCreateMap);
                this.f20061a = null;
            }
        }
    }

    public FBLoginManagerModule(ReactApplicationContext reactApplicationContext, C5030a c5030a) {
        super(reactApplicationContext, c5030a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WritableArray setToWritableArray(Set<String> set) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next());
        }
        return writableArrayCreateArray;
    }

    @ReactMethod
    public void getDefaultAudience(Promise promise) {
        promise.resolve(C8404E.m36306o().m36322m().name().toLowerCase(Locale.ROOT));
    }

    @ReactMethod
    public void getLoginBehavior(Promise promise) {
        promise.resolve(C8404E.m36306o().m36324p().name().toLowerCase(Locale.ROOT));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void logInWithPermissions(ReadableArray readableArray, Promise promise) {
        C8404E c8404eM36306o = C8404E.m36306o();
        c8404eM36306o.m36310C(getCallbackManager(), new C5025a(promise));
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            c8404eM36306o.m36325r(currentActivity, AbstractC5035f.m22029p(readableArray));
        }
    }

    @ReactMethod
    public void logOut() {
        C8404E.m36306o().m36331x();
    }

    @ReactMethod
    public void reauthorizeDataAccess(Promise promise) {
        C8404E c8404eM36306o = C8404E.m36306o();
        c8404eM36306o.m36310C(getCallbackManager(), new C5025a(promise));
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            c8404eM36306o.m36309B(currentActivity);
        }
    }

    @ReactMethod
    public void setDefaultAudience(String str) {
        C8404E.m36306o().m36312G(EnumC8425e.valueOf(str.toUpperCase(Locale.ROOT)));
    }

    @ReactMethod
    public void setLoginBehavior(String str) {
        C8404E.m36306o().m36314J(EnumC8441u.valueOf(str.toUpperCase(Locale.ROOT)));
    }
}
