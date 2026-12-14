package com.facebook.react.defaults;

import com.facebook.react.AbstractC4489P;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.runtime.BindingsInstaller;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p292Y3.InterfaceC2952e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\t\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R$\u0010%\u001a\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00050#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u001a\u0010*\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001e\u0010)¨\u0006+"}, m34231d2 = {"Lcom/facebook/react/defaults/DefaultReactHostDelegate;", "LY3/e;", "Ljava/lang/Exception;", "Lkotlin/Exception;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "c", "(Ljava/lang/Exception;)V", "", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "jsMainModulePath", "Lcom/facebook/react/bridge/JSBundleLoader;", "b", "Lcom/facebook/react/bridge/JSBundleLoader;", "d", "()Lcom/facebook/react/bridge/JSBundleLoader;", "jsBundleLoader", "", "Lcom/facebook/react/M;", "Ljava/util/List;", "()Ljava/util/List;", "reactPackages", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "()Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/runtime/BindingsInstaller;", "e", "Lcom/facebook/react/runtime/BindingsInstaller;", "getBindingsInstaller", "()Lcom/facebook/react/runtime/BindingsInstaller;", "bindingsInstaller", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "exceptionHandler", "Lcom/facebook/react/P$a;", "g", "Lcom/facebook/react/P$a;", "()Lcom/facebook/react/P$a;", "turboModuleManagerDelegateBuilder", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class DefaultReactHostDelegate implements InterfaceC2952e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String jsMainModulePath;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final JSBundleLoader jsBundleLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List reactPackages;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final JSRuntimeFactory jsRuntimeFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final BindingsInstaller bindingsInstaller;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function1 exceptionHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AbstractC4489P.a turboModuleManagerDelegateBuilder;

    @Override // p292Y3.InterfaceC2952e
    /* JADX INFO: renamed from: a, reason: from getter */
    public JSRuntimeFactory getJsRuntimeFactory() {
        return this.jsRuntimeFactory;
    }

    @Override // p292Y3.InterfaceC2952e
    /* JADX INFO: renamed from: b, reason: from getter */
    public List getReactPackages() {
        return this.reactPackages;
    }

    @Override // p292Y3.InterfaceC2952e
    /* JADX INFO: renamed from: c */
    public void mo11460c(Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.exceptionHandler.invoke(error);
    }

    @Override // p292Y3.InterfaceC2952e
    /* JADX INFO: renamed from: d, reason: from getter */
    public JSBundleLoader getJsBundleLoader() {
        return this.jsBundleLoader;
    }

    @Override // p292Y3.InterfaceC2952e
    /* JADX INFO: renamed from: e, reason: from getter */
    public AbstractC4489P.a getTurboModuleManagerDelegateBuilder() {
        return this.turboModuleManagerDelegateBuilder;
    }

    @Override // p292Y3.InterfaceC2952e
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getJsMainModulePath() {
        return this.jsMainModulePath;
    }

    @Override // p292Y3.InterfaceC2952e
    public BindingsInstaller getBindingsInstaller() {
        return this.bindingsInstaller;
    }
}
