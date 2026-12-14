package p317a4;

import com.facebook.react.AbstractC4493a;
import com.facebook.react.InterfaceC4492T;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.modules.devtoolsruntimesettings.ReactDevToolsRuntimeSettingsModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.reactdevtoolssettings.ReactDevToolsSettingsManagerModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactNestedScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.SelectableTextViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.react.views.virtual.view.ReactVirtualViewManager;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p124K3.C1212b;
import p147M2.C1511u;
import p160N3.InterfaceC1700a;
import p172O3.InterfaceC1784a;
import p462l8.AbstractC8213r;
import p555t3.C9035a;

/* JADX INFO: renamed from: a4.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3222s extends AbstractC4493a implements InterfaceC4492T {

    /* JADX INFO: renamed from: a */
    private final Map f11472a;

    public C3222s(AbstractC3204a abstractC3204a) {
        ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
        this.f11472a = AbstractC7944L.m34336l(AbstractC8213r.m35247a(ReactDrawerLayoutManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.j
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12508x();
            }
        })), AbstractC8213r.m35247a(ReactHorizontalScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.q
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12509y();
            }
        })), AbstractC8213r.m35247a(ReactHorizontalScrollContainerViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.r
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12481F();
            }
        })), AbstractC8213r.m35247a(ReactProgressBarViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.c
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12482G();
            }
        })), AbstractC8213r.m35247a(ReactSafeAreaViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.d
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12483H();
            }
        })), AbstractC8213r.m35247a("RCTScrollView", companion.viewManagerSpec(new Provider() { // from class: a4.e
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12484I();
            }
        })), AbstractC8213r.m35247a(ReactSwitchManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.f
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12485J();
            }
        })), AbstractC8213r.m35247a(SwipeRefreshLayoutManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.g
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12486K();
            }
        })), AbstractC8213r.m35247a(ReactImageManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.h
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12487L();
            }
        })), AbstractC8213r.m35247a(ReactModalHostManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.i
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12488M();
            }
        })), AbstractC8213r.m35247a(ReactTextInputManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.k
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12510z();
            }
        })), AbstractC8213r.m35247a("RCTText", companion.viewManagerSpec(new Provider() { // from class: a4.l
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12476A();
            }
        })), AbstractC8213r.m35247a(SelectableTextViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.m
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12477B();
            }
        })), AbstractC8213r.m35247a(ReactViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.n
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12478C();
            }
        })), AbstractC8213r.m35247a(ReactVirtualViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.o
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12479D();
            }
        })), AbstractC8213r.m35247a(ReactUnimplementedViewManager.REACT_CLASS, companion.viewManagerSpec(new Provider() { // from class: a4.p
            @Override // javax.inject.Provider
            public final Object get() {
                return C3222s.m12480E();
            }
        })));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final NativeModule m12476A() {
        return C1212b.m4561t() ? new PreparedLayoutTextViewManager(null, 1, null) : new ReactTextViewManager(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final NativeModule m12477B() {
        return new SelectableTextViewManager(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final NativeModule m12478C() {
        return new ReactViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final NativeModule m12479D() {
        return new ReactVirtualViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final NativeModule m12480E() {
        return new ReactUnimplementedViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final NativeModule m12481F() {
        return new ReactHorizontalScrollContainerViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final NativeModule m12482G() {
        return new ReactProgressBarViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final NativeModule m12483H() {
        return new ReactSafeAreaViewManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final NativeModule m12484I() {
        return C1212b.m4536K() ? new ReactNestedScrollViewManager(null, 1, null) : new ReactScrollViewManager(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final NativeModule m12485J() {
        return new ReactSwitchManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final NativeModule m12486K() {
        return new SwipeRefreshLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final NativeModule m12487L() {
        return new ReactImageManager(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final NativeModule m12488M() {
        return new ReactModalHostManager();
    }

    /* JADX INFO: renamed from: v */
    private final InterfaceC1784a m12506v() {
        Class[] clsArr = (Class[]) AbstractC7967j.m34440E(new Class[]{AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, DevLoadingModule.class, FileReaderModule.class, ClipboardModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, C1212b.m4544c() ? null : NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ReactDevToolsSettingsManagerModule.class, ReactDevToolsRuntimeSettingsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class}).toArray(new Class[0]);
        ArrayList<Class> arrayList = new ArrayList();
        for (Class cls : clsArr) {
            if (cls.isAnnotationPresent(InterfaceC1700a.class)) {
                arrayList.add(cls);
            }
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(arrayList, 10)), 16));
        for (Class cls2 : arrayList) {
            Annotation annotation = cls2.getAnnotation(InterfaceC1700a.class);
            if (annotation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC1700a interfaceC1700a = (InterfaceC1700a) annotation;
            String strName = interfaceC1700a.name();
            String strName2 = interfaceC1700a.name();
            String name = cls2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Pair pairM35247a = AbstractC8213r.m35247a(strName, new ReactModuleInfo(strName2, name, interfaceC1700a.canOverrideExistingModule(), interfaceC1700a.needsEagerInit(), interfaceC1700a.isCxxModule(), ReactModuleInfo.f18823g.m20570a(cls2)));
            linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
        }
        return new InterfaceC1784a() { // from class: a4.b
            @Override // p172O3.InterfaceC1784a
            /* JADX INFO: renamed from: a */
            public final Map mo7018a() {
                return C3222s.m12507w(linkedHashMap);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final NativeModule m12508x() {
        return new ReactDrawerLayoutManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final NativeModule m12509y() {
        return new ReactHorizontalScrollViewManager(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final NativeModule m12510z() {
        return new ReactTextInputManager();
    }

    @Override // com.facebook.react.InterfaceC4492T
    /* JADX INFO: renamed from: a */
    public ViewManager mo12511a(ReactApplicationContext reactContext, String viewManagerName) {
        Provider provider;
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(viewManagerName, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) this.f11472a.get(viewManagerName);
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
        return this.f11472a.keySet();
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: c */
    public InterfaceC1784a mo11457c() {
        if (!C9035a.m38737a()) {
            return m12506v();
        }
        try {
            Class clsM38738b = C9035a.m38738b("com.facebook.react.shell.MainReactPackage$$ReactModuleInfoProvider");
            Object objNewInstance = clsM38738b != null ? clsM38738b.newInstance() : null;
            InterfaceC1784a interfaceC1784a = objNewInstance instanceof InterfaceC1784a ? (InterfaceC1784a) objNewInstance : null;
            return interfaceC1784a == null ? m12506v() : interfaceC1784a;
        } catch (ClassNotFoundException unused) {
            return m12506v();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for MainReactPackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for MainReactPackage$$ReactModuleInfoProvider", e11);
        }
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.m34530p(new ReactDrawerLayoutManager(), new ReactHorizontalScrollViewManager(null, 1, null), new ReactHorizontalScrollContainerViewManager(), new ReactProgressBarViewManager(), C1212b.m4536K() ? new ReactNestedScrollViewManager(null, 1, null) : new ReactScrollViewManager(null, 1, null), new ReactSwitchManager(), new ReactSafeAreaViewManager(), new SwipeRefreshLayoutManager(), new ReactImageManager(null, null, null, 7, null), new ReactModalHostManager(), new ReactTextInputManager(), C1212b.m4561t() ? new PreparedLayoutTextViewManager(null, 1, null) : new ReactTextViewManager(null, 1, null), new SelectableTextViewManager(null, 1, null), new ReactViewManager(), new ReactVirtualViewManager(), new ReactUnimplementedViewManager());
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: d */
    public List mo12513d(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.m34262T0(this.f11472a.values());
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        if (Intrinsics.m34617b(name, "AccessibilityInfo")) {
            return new AccessibilityInfoModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "Appearance")) {
            return new AppearanceModule(reactContext, null, 2, null);
        }
        if (Intrinsics.m34617b(name, "AppState")) {
            return new AppStateModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "BlobModule")) {
            return new BlobModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "DevLoadingView")) {
            return new DevLoadingModule(reactContext);
        }
        if (Intrinsics.m34617b(name, FileReaderModule.INSTANCE.m20581a())) {
            return new FileReaderModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "Clipboard")) {
            return new ClipboardModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "DialogManagerAndroid")) {
            return new DialogModule(reactContext);
        }
        if (Intrinsics.m34617b(name, FrescoModule.NAME)) {
            return new FrescoModule(reactContext, true, (C1511u) null);
        }
        if (Intrinsics.m34617b(name, "I18nManager")) {
            return new I18nManagerModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "ImageLoader")) {
            return new ImageLoaderModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "ImageStoreManager")) {
            return new ImageStoreManager(reactContext);
        }
        if (Intrinsics.m34617b(name, "IntentAndroid")) {
            return new IntentModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "NativeAnimatedModule")) {
            if (C1212b.m4544c()) {
                return null;
            }
            return new NativeAnimatedModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "Networking")) {
            return new NetworkingModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "PermissionsAndroid")) {
            return new PermissionsModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "ShareModule")) {
            return new ShareModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "StatusBarManager")) {
            return new StatusBarModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "SoundManager")) {
            return new SoundManagerModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "ToastAndroid")) {
            return new ToastModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "Vibration")) {
            return new VibrationModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "WebSocketModule")) {
            return new WebSocketModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "ReactDevToolsSettingsManager")) {
            return new ReactDevToolsSettingsManagerModule(reactContext);
        }
        if (Intrinsics.m34617b(name, "ReactDevToolsRuntimeSettingsModule")) {
            return new ReactDevToolsRuntimeSettingsModule(reactContext);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Map m12507w(Map map) {
        return map;
    }
}
