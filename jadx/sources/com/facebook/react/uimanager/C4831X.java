package com.facebook.react.uimanager;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ScrollEndedListeners;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.interfaces.ExtraWindowEventListener;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4831X extends ReactContext {

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f19277a;

    /* JADX INFO: renamed from: b */
    private final String f19278b;

    /* JADX INFO: renamed from: c */
    private final int f19279c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4831X(ReactApplicationContext reactApplicationContext, Context base, String str, int i10) {
        super(base);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactApplicationContext");
        Intrinsics.checkNotNullParameter(base, "base");
        this.f19277a = reactApplicationContext;
        this.f19278b = str;
        this.f19279c = i10;
        initializeFromOther(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void addExtraWindowEventListener(ExtraWindowEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f19277a.addExtraWindowEventListener(listener);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void addLifecycleEventListener(LifecycleEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f19277a.addLifecycleEventListener(listener);
    }

    /* JADX INFO: renamed from: b */
    public final ReactApplicationContext m21061b() {
        return this.f19277a;
    }

    /* JADX INFO: renamed from: c */
    public final int m21062c() {
        return this.f19279c;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void destroy() {
        this.f19277a.destroy();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public CatalystInstance getCatalystInstance() {
        return this.f19277a.getCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public Activity getCurrentActivity() {
        return this.f19277a.getCurrentActivity();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public UIManager getFabricUIManager() {
        return this.f19277a.getFabricUIManager();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public CallInvokerHolder getJSCallInvokerHolder() {
        return this.f19277a.getJSCallInvokerHolder();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public JavaScriptModule getJSModule(Class jsInterface) {
        Intrinsics.checkNotNullParameter(jsInterface, "jsInterface");
        JavaScriptModule jSModule = this.f19277a.getJSModule(jsInterface);
        Intrinsics.checkNotNullExpressionValue(jSModule, "getJSModule(...)");
        return jSModule;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public JavaScriptContextHolder getJavaScriptContextHolder() {
        return this.f19277a.getJavaScriptContextHolder();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public NativeModule getNativeModule(Class nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        return this.f19277a.getNativeModule(nativeModuleInterface);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public Collection getNativeModules() {
        return this.f19277a.getNativeModules();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public ScrollEndedListeners getScrollEndedListeners() {
        ScrollEndedListeners scrollEndedListeners = this.f19277a.getScrollEndedListeners();
        Intrinsics.checkNotNullExpressionValue(scrollEndedListeners, "getScrollEndedListeners(...)");
        return scrollEndedListeners;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public String getSourceURL() {
        return this.f19277a.getSourceURL();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void handleException(Exception exc) {
        this.f19277a.handleException(exc);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasActiveCatalystInstance() {
        return this.f19277a.hasActiveCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasActiveReactInstance() {
        return this.f19277a.hasActiveCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasCatalystInstance() {
        return this.f19277a.hasCatalystInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasCurrentActivity() {
        return this.f19277a.hasCurrentActivity();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasNativeModule(Class nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        return this.f19277a.hasNativeModule(nativeModuleInterface);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean hasReactInstance() {
        return this.f19277a.hasReactInstance();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public boolean isBridgeless() {
        return this.f19277a.isBridgeless();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void onExtraWindowCreate(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.f19277a.onExtraWindowCreate(window);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void onExtraWindowDestroy(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.f19277a.onExtraWindowDestroy(window);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void registerSegment(int i10, String str, Callback callback) {
        this.f19277a.registerSegment(i10, str, callback);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void removeExtraWindowEventListener(ExtraWindowEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f19277a.removeExtraWindowEventListener(listener);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public void removeLifecycleEventListener(LifecycleEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f19277a.removeLifecycleEventListener(listener);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public NativeModule getNativeModule(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return this.f19277a.getNativeModule(moduleName);
    }
}
