package com.facebook.react;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p172O3.InterfaceC1784a;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: com.facebook.react.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4646e extends AbstractC4493a implements InterfaceC4492T {

    /* JADX INFO: renamed from: a */
    private final Lazy f18695a = AbstractC8202g.m35229b(EnumC8205j.NONE, new Function0() { // from class: com.facebook.react.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C4646e.m20466j();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Map m20464h() {
        return AbstractC7944L.m34333i();
    }

    /* JADX INFO: renamed from: i */
    private final Map m20465i() {
        return (Map) this.f18695a.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Map m20466j() {
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a(DebuggingOverlayManager.REACT_CLASS, ModuleSpec.INSTANCE.viewManagerSpec(new Provider() { // from class: com.facebook.react.d
            @Override // javax.inject.Provider
            public final Object get() {
                return C4646e.m20467k();
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final NativeModule m20467k() {
        return new DebuggingOverlayManager();
    }

    @Override // com.facebook.react.InterfaceC4492T
    /* JADX INFO: renamed from: a */
    public ViewManager mo12511a(ReactApplicationContext reactContext, String viewManagerName) {
        Provider provider;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(viewManagerName, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) m20465i().getOrDefault(viewManagerName, null);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // com.facebook.react.InterfaceC4492T
    /* JADX INFO: renamed from: b */
    public Collection mo12512b(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return m20465i().keySet();
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: c */
    public InterfaceC1784a mo11457c() {
        return new InterfaceC1784a() { // from class: com.facebook.react.c
            @Override // p172O3.InterfaceC1784a
            /* JADX INFO: renamed from: a */
            public final Map mo7018a() {
                return C4646e.m20464h();
            }
        };
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: d */
    public List mo12513d(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.m34262T0(m20465i().values());
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return null;
    }
}
