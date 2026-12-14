package com.reactnativegooglesignin;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.SimpleViewManager;
import com.google.android.gms.common.SignInButton;
import java.util.HashMap;
import java.util.Map;
import p342c4.InterfaceC4073a;
import p444k4.InterfaceC7862s;
import p555t3.C9037c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class RNGoogleSigninButtonViewManager extends SimpleViewManager<SignInButton> implements InterfaceC7862s {
    public static final String MODULE_NAME = "RNGoogleSigninButton";
    private static final View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.reactnativegooglesignin.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RNGoogleSigninButtonViewManager.m25337a(view);
        }
    };
    private final InterfaceC4845f0 mDelegate = new C5923d(this);

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25337a(View view) {
        ReactContext reactContext = (ReactContext) view.getContext();
        int id = view.getId();
        C4837b0.m21110c(reactContext, id).mo21136b(new C5933n(C4837b0.m21112e(reactContext), id));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new HashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.put("topPress", C9037c.m38746c("phasedRegistrationNames", C9037c.m38746c("bubbled", "onPress")));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C4831X c4831x, SignInButton signInButton) {
        signInButton.setOnClickListener(mOnClickListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public SignInButton createViewInstance(C4831X c4831x) {
        return new SignInButton(c4831x);
    }

    @Override // p444k4.InterfaceC7862s
    @InterfaceC4073a(name = "color")
    public void setColor(SignInButton signInButton, String str) {
        if (str == null) {
            signInButton.setColorScheme(2);
        } else {
            signInButton.setColorScheme(!"dark".equals(str) ? 1 : 0);
        }
    }

    @Override // p444k4.InterfaceC7862s
    @InterfaceC4073a(name = "disabled")
    public void setDisabled(SignInButton signInButton, boolean z10) {
        signInButton.setEnabled(!z10);
    }

    @Override // p444k4.InterfaceC7862s
    @InterfaceC4073a(name = "size")
    public void setSize(SignInButton signInButton, int i10) {
        signInButton.setSize(i10);
    }
}
