package com.facebook.react.uimanager;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import p110J1.AbstractC1026a;
import p160N3.InterfaceC1700a;
import p242U1.C2469c;
import p254V1.C2637a;
import p354d4.C6008a;
import p394g4.C6663a;
import p555t3.C9037c;
import p580v3.C9228b;
import p580v3.EnumC9227a;
import p593w4.C9295a;
import p593w4.C9296b;
import p605x3.C9327a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1700a(name = UIManagerModule.NAME)
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
public class UIManagerModule extends ReactContextBaseJavaModule implements LifecycleEventListener, UIManager {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG;
    public static final String NAME = "UIManager";
    public static final String TAG;
    private final Map<String, Object> mCustomDirectEvents;
    private final ComponentCallbacks2C4827c mMemoryTrimCallback;
    private final Map<String, Object> mModuleConstants;
    private final CopyOnWriteArrayList<UIManagerListener> mUIManagerListeners;
    private final ComponentCallbacks2C4861n0 mViewManagerRegistry;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.UIManagerModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4825a implements InterfaceC4826b {
        C4825a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.UIManagerModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC4826b {
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.UIManagerModule$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class ComponentCallbacks2C4827c implements ComponentCallbacks2 {
        private ComponentCallbacks2C4827c() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    static {
        C9228b.m39638a("UIManagerModule", EnumC9227a.ERROR);
        TAG = UIManagerModule.class.getSimpleName();
        DEBUG = C2469c.m9522a().mo9519a(C2637a.f9348g);
    }

    public UIManagerModule(ReactApplicationContext reactApplicationContext, InterfaceC4863o0 interfaceC4863o0, int i10) {
        super(reactApplicationContext);
        this.mMemoryTrimCallback = new ComponentCallbacks2C4827c();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        C4842e.m21125g(reactApplicationContext);
        this.mModuleConstants = createConstants(interfaceC4863o0);
        this.mCustomDirectEvents = C4841d0.f19298c;
        this.mViewManagerRegistry = new ComponentCallbacks2C4861n0(interfaceC4863o0);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private static Map<String, Object> createConstants(InterfaceC4863o0 interfaceC4863o0) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        C9296b.m39827a(0L, "CreateUIManagerConstants").mo39829a("Lazy", Boolean.TRUE).mo39830b();
        try {
            return C4843e0.m21129b(interfaceC4863o0);
        } finally {
            C9295a.m39822f(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public <T extends View> int addRootView(T t10) {
        return addRootView(t10, null);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mUIManagerListeners.add(uIManagerListener);
    }

    @ReactMethod
    public void createView(int i10, String str, int i11, ReadableMap readableMap) {
        if (DEBUG) {
            String str2 = "(UIManager.createView) tag: " + i10 + ", class: " + str + ", props: " + readableMap;
            AbstractC1026a.m3951b("ReactNative", str2);
            C2469c.m9522a().mo9521c(C2637a.f9348g, str2);
        }
    }

    @ReactMethod
    public void dispatchViewManagerCommand(int i10, Dynamic dynamic, ReadableArray readableArray) {
        UIManager uIManagerM21114g = C4837b0.m21114g(getReactApplicationContext(), 2);
        if (uIManagerM21114g == null) {
            return;
        }
        if (dynamic.getType() == ReadableType.Number) {
            uIManagerM21114g.dispatchCommand(i10, dynamic.asInt(), readableArray);
        } else if (dynamic.getType() == ReadableType.String) {
            uIManagerM21114g.dispatchCommand(i10, dynamic.asString(), readableArray);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return this.mModuleConstants;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getConstantsForViewManager(String str) {
        ViewManager viewManagerM21193i = this.mViewManagerRegistry.m21193i(str);
        if (viewManagerM21193i == null) {
            return null;
        }
        return getConstantsForViewManager(viewManagerM21193i, this.mCustomDirectEvents);
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getDefaultEventTypes() {
        return Arguments.makeNativeMap((Map<String, ? extends Object>) C4843e0.m21128a());
    }

    @Deprecated
    public InterfaceC4826b getDirectEventNamesResolver() {
        return new C4825a();
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        return new HashMap();
    }

    @Deprecated
    public C4835a0 getUIImplementation() {
        return new C4835a0(null, null, null, 0);
    }

    @Deprecated
    public ComponentCallbacks2C4861n0 getViewManagerRegistry_DO_NOT_USE() {
        return this.mViewManagerRegistry;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        getReactApplicationContext().registerComponentCallbacks(this.mMemoryTrimCallback);
        getReactApplicationContext().registerComponentCallbacks(this.mViewManagerRegistry);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.unregisterComponentCallbacks(this.mMemoryTrimCallback);
        reactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        C4847g0.m21142b();
    }

    @ReactMethod
    public void manageChildren(int i10, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) {
        if (DEBUG) {
            String str = "(UIManager.manageChildren) tag: " + i10 + ", moveFrom: " + readableArray + ", moveTo: " + readableArray2 + ", addTags: " + readableArray3 + ", atIndices: " + readableArray4 + ", removeFrom: " + readableArray5;
            AbstractC1026a.m3951b("ReactNative", str);
            C2469c.m9522a().mo9521c(C2637a.f9348g, str);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mUIManagerListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String str) {
        Map map;
        return (str == null || (map = (Map) this.mCustomDirectEvents.get(str)) == null) ? str : (String) map.get("registrationName");
    }

    @Deprecated
    public int resolveRootTagFromReactTag(int i10) {
        if (C6008a.m25540a(i10)) {
            return i10;
        }
        return 0;
    }

    @Override // com.facebook.react.bridge.UIManager
    public View resolveView(int i10) {
        UiThreadUtil.assertOnUiThread();
        return null;
    }

    @Override // com.facebook.react.bridge.UIManager
    @ReactMethod
    public void sendAccessibilityEvent(int i10, int i11) {
        UIManager uIManagerM21114g = C4837b0.m21114g(getReactApplicationContext(), 2);
        if (uIManagerM21114g != null) {
            uIManagerM21114g.sendAccessibilityEvent(i10, i11);
        }
    }

    @ReactMethod
    public void setChildren(int i10, ReadableArray readableArray) {
        if (DEBUG) {
            String str = "(UIManager.setChildren) tag: " + i10 + ", children: " + readableArray;
            AbstractC1026a.m3951b("ReactNative", str);
            C2469c.m9522a().mo9521c(C2637a.f9348g, str);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t10, String str, WritableMap writableMap, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i10) {
        throw new UnsupportedOperationException();
    }

    @ReactMethod
    public void updateView(int i10, String str, ReadableMap readableMap) {
        if (DEBUG) {
            String str2 = "(UIManager.updateView) tag: " + i10 + ", class: " + str + ", props: " + readableMap;
            AbstractC1026a.m3951b("ReactNative", str2);
            C2469c.m9522a().mo9521c(C2637a.f9348g, str2);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int addRootView(T t10, WritableMap writableMap) {
        C9295a.m39818b(0L, "UIManagerModule.addRootView");
        int iM20995a = C4812K.m20995a();
        C9295a.m39822f(0L);
        return iM20995a;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void dispatchCommand(int i10, String str, ReadableArray readableArray) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i10, String str, WritableMap writableMap) {
        receiveEvent(-1, i10, str, writableMap);
    }

    public static WritableMap getConstantsForViewManager(ViewManager viewManager, Map<String, Object> map) {
        C9296b.m39827a(0L, "UIManagerModule.getConstantsForViewManager").mo39829a("ViewManager", viewManager.getName()).mo39829a("Lazy", Boolean.TRUE).mo39830b();
        try {
            Map mapM21131d = C4843e0.m21131d(viewManager, null, null, null, map);
            if (mapM21131d != null) {
                return Arguments.makeNativeMap((Map<String, ? extends Object>) mapM21131d);
            }
            return null;
        } finally {
            C9296b.m39828b(0L).mo39830b();
        }
    }

    public UIManagerModule(ReactApplicationContext reactApplicationContext, List<ViewManager> list, int i10) {
        super(reactApplicationContext);
        this.mMemoryTrimCallback = new ComponentCallbacks2C4827c();
        this.mUIManagerListeners = new CopyOnWriteArrayList<>();
        C4842e.m21125g(reactApplicationContext);
        HashMap mapM38745b = C9037c.m38745b();
        this.mCustomDirectEvents = mapM38745b;
        this.mModuleConstants = createConstants(list, null, mapM38745b);
        this.mViewManagerRegistry = new ComponentCallbacks2C4861n0(list);
        if (C9327a.f34962b) {
            for (ViewManager viewManager : list) {
                C6663a.m29191a(reactApplicationContext, viewManager.getShadowNodeClass(), viewManager.getClass().getSimpleName());
            }
        }
        reactApplicationContext.addLifecycleEventListener(this);
    }

    public static Map<String, Object> createConstants(List<ViewManager> list, Map<String, Object> map, Map<String, Object> map2) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        C9296b.m39827a(0L, "CreateUIManagerConstants").mo39829a("Lazy", Boolean.FALSE).mo39830b();
        try {
            return C4843e0.m21130c(list, map, map2);
        } finally {
            C9295a.m39822f(0L);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
        }
    }

    public void updateInsetsPadding(int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i10, int i11, int i12, int i13, int i14) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i10, int i11) {
    }

    @ReactMethod
    public void measure(int i10, Callback callback) {
    }

    @ReactMethod
    public void measureInWindow(int i10, Callback callback) {
    }

    @ReactMethod
    public void setJSResponder(int i10, boolean z10) {
    }

    public void setViewLocalData(int i10, Object obj) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i10, int i11) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i10, ReadableMap readableMap) {
    }

    public void addUIBlock(InterfaceC4833Z interfaceC4833Z) {
    }

    public void invalidateNodeLayout(int i10) {
    }

    public void prependUIBlock(InterfaceC4833Z interfaceC4833Z) {
    }

    @ReactMethod
    public void removeRootView(int i10) {
    }

    @ReactMethod
    public void setLayoutAnimationEnabledExperimental(boolean z10) {
    }

    @ReactMethod
    public void clearJSResponder() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }

    @ReactMethod
    public void measureLayout(int i10, int i11, Callback callback, Callback callback2) {
    }

    @Override // com.facebook.react.bridge.UIManager
    public void receiveEvent(int i10, int i11, String str, WritableMap writableMap) {
    }

    @ReactMethod
    public void configureNextLayoutAnimation(ReadableMap readableMap, Callback callback, Callback callback2) {
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i10, int i11, ReadableArray readableArray) {
    }

    @ReactMethod
    public void findSubviewIn(int i10, ReadableArray readableArray, Callback callback) {
    }

    public void updateNodeSize(int i10, int i11, int i12) {
    }

    @ReactMethod
    @Deprecated
    public void viewIsDescendantOf(int i10, int i11, Callback callback) {
    }
}
