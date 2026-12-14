package com.facebook.reactnative.androidsdk;

import com.facebook.react.InterfaceC4486M;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5031b implements InterfaceC4486M {

    /* JADX INFO: renamed from: a */
    private C5030a f20055a = new C5030a();

    @Override // com.facebook.react.InterfaceC4486M
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new FBAccessTokenModule(reactApplicationContext), new FBAppEventsLoggerModule(reactApplicationContext), new FBAppLinkModule(reactApplicationContext), new FBGameRequestDialogModule(reactApplicationContext, this.f20055a), new FBGraphRequestModule(reactApplicationContext), new FBLoginManagerModule(reactApplicationContext, this.f20055a), new FBMessageDialogModule(reactApplicationContext, this.f20055a), new FBProfileModule(reactApplicationContext), new FBSettingsModule(), new FBShareDialogModule(reactApplicationContext, this.f20055a));
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new FBLoginButtonManager(reactApplicationContext), new FBSendButtonManager(), new FBShareButtonManager());
    }
}
