package com.facebook.reactnative.androidsdk;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.SimpleViewManager;
import java.util.Locale;
import p342c4.InterfaceC4073a;
import p492o3.EnumC8425e;
import p492o3.EnumC8441u;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class FBLoginButtonManager extends SimpleViewManager<C5032c> {
    public static final String REACT_CLASS = "RCTFBLoginButton";
    private final C5030a mActivityEventListener;

    public FBLoginButtonManager(ReactApplicationContext reactApplicationContext) {
        C5030a c5030a = new C5030a();
        this.mActivityEventListener = c5030a;
        reactApplicationContext.addActivityEventListener(c5030a);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC4073a(name = "defaultAudience")
    public void setDefaultAudience(C5032c c5032c, String str) {
        EnumC8425e enumC8425eValueOf = EnumC8425e.FRIENDS;
        if (str != null) {
            enumC8425eValueOf = EnumC8425e.valueOf(str.toUpperCase(Locale.ROOT));
        }
        c5032c.setDefaultAudience(enumC8425eValueOf);
    }

    @InterfaceC4073a(name = "loginBehaviorAndroid")
    public void setLoginBehavior(C5032c c5032c, String str) {
        EnumC8441u enumC8441uValueOf = EnumC8441u.NATIVE_WITH_FALLBACK;
        if (str != null) {
            enumC8441uValueOf = EnumC8441u.valueOf(str.toUpperCase(Locale.ROOT));
        }
        c5032c.setLoginBehavior(enumC8441uValueOf);
    }

    @InterfaceC4073a(name = "permissions")
    public void setPermissions(C5032c c5032c, ReadableArray readableArray) {
        c5032c.setPermissions(AbstractC5035f.m22029p(readableArray));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C5032c createViewInstance(C4831X c4831x) {
        return new C5032c(c4831x, this.mActivityEventListener.m22007a());
    }
}
