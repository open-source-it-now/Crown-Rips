package com.facebook.react;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.activity.AbstractC3303o;
import androidx.appcompat.app.AbstractActivityC3325c;
import p208R3.InterfaceC2147a;
import p208R3.InterfaceC2152f;
import p208R3.InterfaceC2153g;
import p431j4.C7755a;

/* JADX INFO: renamed from: com.facebook.react.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC4776p extends AbstractActivityC3325c implements InterfaceC2147a, InterfaceC2152f {

    /* JADX INFO: renamed from: d */
    private final AbstractC3303o f19030d = new a(true);

    /* JADX INFO: renamed from: c */
    private final C4797s f19029c = mo18931D();

    /* JADX INFO: renamed from: com.facebook.react.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3303o {
        a(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.AbstractC3303o
        /* JADX INFO: renamed from: d */
        public void mo12703d() {
            m12709j(false);
            AbstractActivityC4776p.this.onBackPressed();
            m12709j(true);
        }
    }

    protected AbstractActivityC4776p() {
    }

    /* JADX INFO: renamed from: D */
    protected abstract C4797s mo18931D();

    /* JADX INFO: renamed from: E */
    public C5015w m20725E() {
        return this.f19029c.getReactDelegate();
    }

    /* JADX INFO: renamed from: a */
    public void mo8222a() {
        this.f19030d.m12709j(false);
        super.onBackPressed();
        this.f19030d.m12709j(true);
    }

    @Override // p208R3.InterfaceC2152f
    /* JADX INFO: renamed from: f */
    public void mo8223f(String[] strArr, int i10, InterfaceC2153g interfaceC2153g) {
        this.f19029c.requestPermissions(strArr, i10, interfaceC2153g);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f19029c.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f19029c.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AbstractActivityC3325c, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f19029c.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, androidx.activity.ComponentActivity, androidx.core.app.AbstractActivityC3542f, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f19029c.onCreate(bundle);
        if (C7755a.m33780b(this)) {
            getOnBackPressedDispatcher().m12667h(this, this.f19030d);
        }
    }

    @Override // androidx.appcompat.app.AbstractActivityC3325c, androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f19029c.onDestroy();
    }

    @Override // androidx.appcompat.app.AbstractActivityC3325c, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        return this.f19029c.onKeyDown(i10, keyEvent) || super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        return this.f19029c.onKeyLongPress(i10, keyEvent) || super.onKeyLongPress(i10, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        return this.f19029c.onKeyUp(i10, keyEvent) || super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (this.f19029c.onNewIntent(intent)) {
            return;
        }
        super.onNewIntent(intent);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f19029c.onPause();
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        this.f19029c.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // androidx.fragment.app.AbstractActivityC3701j, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f19029c.onResume();
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        this.f19029c.onUserLeaveHint();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        this.f19029c.onWindowFocusChanged(z10);
    }
}
