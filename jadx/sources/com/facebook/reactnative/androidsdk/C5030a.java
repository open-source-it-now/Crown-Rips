package com.facebook.reactnative.androidsdk;

import android.app.Activity;
import android.content.Intent;
import com.facebook.InterfaceC4473r;
import com.facebook.react.bridge.BaseActivityEventListener;

/* JADX INFO: renamed from: com.facebook.reactnative.androidsdk.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5030a extends BaseActivityEventListener {

    /* JADX INFO: renamed from: a */
    private InterfaceC4473r f20054a = InterfaceC4473r.b.m19981a();

    /* JADX INFO: renamed from: a */
    public InterfaceC4473r m22007a() {
        return this.f20054a;
    }

    @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        this.f20054a.mo19980a(i10, i11, intent);
    }
}
