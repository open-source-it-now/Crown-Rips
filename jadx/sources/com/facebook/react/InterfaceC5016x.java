package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import p016B3.InterfaceC0145f;
import p088H3.InterfaceC0855a;
import p100I3.InterfaceC0934a;
import p208R3.InterfaceC2147a;

/* JADX INFO: renamed from: com.facebook.react.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5016x {
    /* JADX INFO: renamed from: a */
    boolean mo20865a();

    /* JADX INFO: renamed from: c */
    InterfaceC0855a mo20866c(String str);

    /* JADX INFO: renamed from: d */
    InterfaceC0934a mo20867d(Context context, String str, Bundle bundle);

    /* JADX INFO: renamed from: e */
    void mo20868e(Context context);

    /* JADX INFO: renamed from: f */
    void mo20869f(Activity activity);

    /* JADX INFO: renamed from: g */
    void mo20870g(InterfaceC5017y interfaceC5017y);

    /* JADX INFO: renamed from: h */
    void mo20871h(Activity activity);

    /* JADX INFO: renamed from: i */
    LifecycleState mo20872i();

    /* JADX INFO: renamed from: j */
    ReactContext mo20873j();

    /* JADX INFO: renamed from: k */
    void mo20874k(Activity activity, InterfaceC2147a interfaceC2147a);

    /* JADX INFO: renamed from: l */
    InterfaceC0145f mo20876l();

    /* JADX INFO: renamed from: m */
    void mo20877m(Activity activity);

    /* JADX INFO: renamed from: n */
    void mo20878n(Activity activity);

    /* JADX INFO: renamed from: o */
    void mo20880o(InterfaceC5017y interfaceC5017y);

    void onActivityResult(Activity activity, int i10, int i11, Intent intent);

    void onNewIntent(Intent intent);

    void onWindowFocusChange(boolean z10);

    InterfaceC0855a start();
}
