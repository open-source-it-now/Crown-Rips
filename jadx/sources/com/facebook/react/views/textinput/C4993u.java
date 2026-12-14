package com.facebook.react.views.textinput;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.events.EventDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4993u implements TextWatcher {

    /* JADX INFO: renamed from: a */
    private final C4982j f19955a;

    /* JADX INFO: renamed from: b */
    private final EventDispatcher f19956b;

    /* JADX INFO: renamed from: c */
    private final int f19957c;

    /* JADX INFO: renamed from: d */
    private String f19958d;

    public C4993u(ReactContext reactContext, C4982j editText) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.f19955a = editText;
        this.f19956b = C4837b0.m21109b(reactContext);
        this.f19957c = C4837b0.m21112e(reactContext);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(s10, "s");
        this.f19958d = s10.toString();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(s10, "s");
        if (this.f19955a.getDisableTextDiffing$ReactAndroid_release()) {
            return;
        }
        if (i12 == 0 && i11 == 0) {
            return;
        }
        String strSubstring = s10.toString().substring(i10, i10 + i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str = this.f19958d;
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strSubstring2 = str.substring(i10, i10 + i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        if (i12 == i11 && Intrinsics.m34617b(strSubstring, strSubstring2)) {
            return;
        }
        InterfaceC4830W stateWrapper = this.f19955a.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putInt("mostRecentEventCount", this.f19955a.m21892B());
            writableNativeMap.putInt("opaqueCacheId", this.f19955a.getId());
            stateWrapper.updateState(writableNativeMap);
        }
        EventDispatcher eventDispatcher = this.f19956b;
        if (eventDispatcher != null) {
            eventDispatcher.mo21136b(new C4984l(this.f19957c, this.f19955a.getId(), s10.toString(), this.f19955a.m21892B(), this.f19955a.getSelectionStart(), this.f19955a.getSelectionEnd()));
        }
    }
}
