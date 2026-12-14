package com.facebook.react.views.virtual.view;

import android.view.View;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.C5007f;
import com.facebook.react.views.view.ReactClippingViewManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p444k4.C7868y;
import p444k4.InterfaceC7869z;
import p508p4.EnumC8591a;
import p508p4.EnumC8595e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR0\u0010\"\u001a\u001e\u0012\f\u0012\n !*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n !*\u0004\u0018\u00010\u00000\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, m34231d2 = {"Lcom/facebook/react/views/virtual/view/ReactVirtualViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lcom/facebook/react/views/virtual/view/a;", "Lk4/z;", "<init>", "()V", "Lcom/facebook/react/uimanager/f0;", "getDelegate", "()Lcom/facebook/react/uimanager/f0;", "", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "reactContext", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/virtual/view/a;", "view", "", "value", "", "setInitialHidden", "(Lcom/facebook/react/views/virtual/view/a;Z)V", "", "setRenderState", "(Lcom/facebook/react/views/virtual/view/a;I)V", "nativeId", "setNativeId", "(Lcom/facebook/react/views/virtual/view/a;Ljava/lang/String;)V", "addEventEmitters", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/virtual/view/a;)V", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/virtual/view/a;)Lcom/facebook/react/views/virtual/view/a;", "Lk4/y;", "kotlin.jvm.PlatformType", "_delegate", "Lk4/y;", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactVirtualViewManager.REACT_CLASS)
public final class ReactVirtualViewManager extends ReactClippingViewManager<ViewOnLayoutChangeListenerC5012a> implements InterfaceC7869z {
    public static final String REACT_CLASS = "VirtualView";
    private final C7868y _delegate = new C7868y(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected InterfaceC4845f0 getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // p444k4.InterfaceC7869z
    public /* bridge */ /* synthetic */ void setRemoveClippedSubviews(View view, boolean z10) {
        setRemoveClippedSubviews((C5007f) view, z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C4831X reactContext, ViewOnLayoutChangeListenerC5012a view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(reactContext);
        if (eventDispatcherM21109b == null) {
            return;
        }
        view.setModeChangeEmitter$ReactAndroid_release(new C5014c(view.getId(), C4837b0.m21112e(reactContext), eventDispatcherM21109b));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ViewOnLayoutChangeListenerC5012a createViewInstance(C4831X reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return new ViewOnLayoutChangeListenerC5012a(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ViewOnLayoutChangeListenerC5012a prepareToRecycleView(C4831X reactContext, ViewOnLayoutChangeListenerC5012a view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        view.mo21960w();
        return (ViewOnLayoutChangeListenerC5012a) super.prepareToRecycleView(reactContext, view);
    }

    @Override // p444k4.InterfaceC7869z
    @InterfaceC4073a(name = "initialHidden")
    public void setInitialHidden(ViewOnLayoutChangeListenerC5012a view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getMode$ReactAndroid_release() == null) {
            view.setMode$ReactAndroid_release(value ? EnumC8591a.Hidden : EnumC8591a.Visible);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(ViewOnLayoutChangeListenerC5012a view, String nativeId) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setNativeId(view, nativeId);
    }

    @Override // p444k4.InterfaceC7869z
    @InterfaceC4073a(name = "renderState")
    public void setRenderState(ViewOnLayoutChangeListenerC5012a view, int value) {
        EnumC8595e enumC8595e;
        Intrinsics.checkNotNullParameter(view, "view");
        if (value != 1) {
            enumC8595e = value != 2 ? EnumC8595e.Unknown : EnumC8595e.None;
        } else {
            enumC8595e = EnumC8595e.Rendered;
        }
        view.setRenderState$ReactAndroid_release(enumC8595e);
    }
}
