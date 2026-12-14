package io.sentry.react.replay;

import android.view.View;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.InterfaceC4865p0;
import com.facebook.react.uimanager.ViewGroupManager;
import p160N3.InterfaceC1700a;
import p444k4.C7864u;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC1700a(name = "RNSentryReplayUnmask")
public class RNSentryReplayUnmaskManager extends ViewGroupManager<C7608c> implements InterfaceC4865p0 {
    private final C7864u delegate = new C7864u(this);

    @Override // com.facebook.react.uimanager.ViewManager
    public InterfaceC4845f0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSentryReplayUnmask";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C7608c createViewInstance(C4831X c4831x) {
        return new C7608c(c4831x);
    }
}
