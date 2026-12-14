package p292Y3;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.devsupport.InterfaceC4637v0;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import kotlin.jvm.internal.Intrinsics;
import p004A3.InterfaceC0011f;
import p028C3.InterfaceC0284a;
import p028C3.InterfaceC0286c;

/* JADX INFO: renamed from: Y3.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2942Y implements InterfaceC4637v0, InterfaceC0284a, InterfaceC0011f {

    /* JADX INFO: renamed from: a */
    private final ReactHostImpl f10519a;

    public C2942Y(ReactHostImpl delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f10519a = delegate;
    }

    @Override // com.facebook.react.devsupport.InterfaceC4637v0, p028C3.InterfaceC0284a
    /* JADX INFO: renamed from: a */
    public Activity mo1099a() {
        return this.f10519a.m20856L0();
    }

    @Override // com.facebook.react.devsupport.InterfaceC4637v0
    /* JADX INFO: renamed from: b */
    public View mo11444b(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Activity activityMo1099a = mo1099a();
        if (activityMo1099a == null || this.f10519a.m20848A1(appKey)) {
            return null;
        }
        C2959h0 c2959h0M11491d = C2959h0.f10547e.m11491d(activityMo1099a, appKey, new Bundle());
        c2959h0M11491d.m11471c(this.f10519a);
        c2959h0M11491d.start();
        return c2959h0M11491d.mo3536a();
    }

    @Override // com.facebook.react.devsupport.InterfaceC4637v0
    /* JADX INFO: renamed from: c */
    public void mo11445c(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f10519a.mo20866c(reason);
    }

    @Override // p028C3.InterfaceC0284a
    /* JADX INFO: renamed from: d */
    public InterfaceC0286c mo1100d() {
        return this.f10519a.getReactHostInspectorTarget();
    }

    @Override // com.facebook.react.devsupport.InterfaceC4637v0
    /* JADX INFO: renamed from: e */
    public JavaScriptExecutorFactory mo11446e() {
        throw new IllegalStateException("Not implemented for bridgeless mode");
    }

    @Override // com.facebook.react.devsupport.InterfaceC4637v0
    /* JADX INFO: renamed from: f */
    public void mo11447f(View rootView) {
        C2959h0 surface$ReactAndroid_release;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C2961i0 c2961i0 = rootView instanceof C2961i0 ? (C2961i0) rootView : null;
        if (c2961i0 == null || (surface$ReactAndroid_release = c2961i0.getSurface$ReactAndroid_release()) == null) {
            return;
        }
        surface$ReactAndroid_release.stop();
        surface$ReactAndroid_release.m11474g();
        surface$ReactAndroid_release.m11473e();
    }

    @Override // p004A3.InterfaceC0011f
    public TracingState getTracingState() {
        TracingState tracingState;
        ReactHostInspectorTarget reactHostInspectorTargetM20881s1 = this.f10519a.getReactHostInspectorTarget();
        return (reactHostInspectorTargetM20881s1 == null || (tracingState = reactHostInspectorTargetM20881s1.getTracingState()) == null) ? TracingState.ENABLED_IN_CDP_MODE : tracingState;
    }

    @Override // com.facebook.react.devsupport.InterfaceC4637v0
    /* JADX INFO: renamed from: i */
    public void mo11448i() {
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter;
        ReactContext reactContextMo20873j = this.f10519a.mo20873j();
        if (reactContextMo20873j == null || (rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextMo20873j.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)) == null) {
            return;
        }
        rCTDeviceEventEmitter.emit("toggleElementInspector", null);
    }
}
