package com.facebook.react.runtime;

import android.content.res.AssetManager;
import com.facebook.fbreact.specs.NativeExceptionsManagerSpec;
import com.facebook.jni.HybridData;
import com.facebook.react.AbstractC4489P;
import com.facebook.react.C4646e;
import com.facebook.react.InterfaceC4486M;
import com.facebook.react.InterfaceC4492T;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSBundleLoaderDelegate;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.MessageQueueThreadSpec;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.devsupport.C4566F0;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.AnimationBackendChoreographer;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.C4713b;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.C4843e0;
import com.facebook.react.uimanager.C4866q;
import com.facebook.react.uimanager.ComponentCallbacks2C4861n0;
import com.facebook.react.uimanager.ComponentNameResolver;
import com.facebook.react.uimanager.ComponentNameResolverBinding;
import com.facebook.react.uimanager.InterfaceC4863o0;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.soloader.SoLoader;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p110J1.AbstractC1026a;
import p112J3.C1035a;
import p124K3.C1212b;
import p160N3.InterfaceC1700a;
import p292Y3.C2946b;
import p292Y3.C2950d;
import p292Y3.C2959h0;
import p292Y3.C2961i0;
import p292Y3.InterfaceC2952e;
import p431j4.C7758d;
import p593w4.C9295a;
import p593w4.C9296b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u0092\u00012\u00020\u0001:\u0003unqBA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\\\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0083 ¢\u0006\u0004\b!\u0010\"J \u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0082 ¢\u0006\u0004\b'\u0010(J \u0010,\u001a\u00020&2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020#H\u0082 ¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.H\u0082 ¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201H\u0082 ¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204H\u0082 ¢\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u000207H\u0082 ¢\u0006\u0004\b8\u00109J \u0010=\u001a\u00020&2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020#H\u0082 ¢\u0006\u0004\b=\u0010>J\u0018\u0010@\u001a\u00020&2\u0006\u0010?\u001a\u00020:H\u0082 ¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020&¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020&2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ%\u0010L\u001a\u00020\f\"\b\b\u0000\u0010I*\u00020H2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000J¢\u0006\u0004\bL\u0010MJ'\u0010N\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010I*\u00020H2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000J¢\u0006\u0004\bN\u0010OJ#\u0010Q\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010I*\u00020H2\u0006\u0010P\u001a\u00020#H\u0007¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020&2\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020&2\u0006\u0010T\u001a\u00020SH\u0007¢\u0006\u0004\bW\u0010VJ\u000f\u0010X\u001a\u00020&H\u0007¢\u0006\u0004\bX\u0010CJ\u0010\u0010Z\u001a\u00020YH\u0086 ¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u000201H\u0086 ¢\u0006\u0004\b\\\u00103J(\u0010a\u001a\u00020&2\u0006\u0010]\u001a\u00020#2\u0006\u0010^\u001a\u00020#2\u0006\u0010`\u001a\u00020_H\u0086 ¢\u0006\u0004\ba\u0010bJ\u0010\u0010c\u001a\u00020&H\u0087 ¢\u0006\u0004\bc\u0010CJ\u0015\u0010e\u001a\u00020&2\u0006\u0010d\u001a\u00020:¢\u0006\u0004\be\u0010AJ\u001d\u0010g\u001a\u00020&2\u0006\u0010;\u001a\u00020:2\u0006\u0010f\u001a\u00020#¢\u0006\u0004\bg\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010j\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bj\u0010k\u0012\u0004\bl\u0010CR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0017\u0010}\u001a\u00020x8\u0006¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001b\u0010\u0083\u0001\u001a\u00020~8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001d\u0010\u0089\u0001\u001a\u00030\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020H0\u008a\u00018F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0015\u0010\u0091\u0001\u001a\u00030\u008e\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0093\u0001"}, m34231d2 = {"Lcom/facebook/react/runtime/ReactInstance;", "", "LY3/b;", "context", "LY3/e;", "delegate", "Lcom/facebook/react/fabric/ComponentFactory;", "componentFactory", "LB3/f;", "devSupportManager", "Lcom/facebook/react/bridge/queue/QueueThreadExceptionHandler;", "exceptionHandler", "", "useDevSupport", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "<init>", "(LY3/b;LY3/e;Lcom/facebook/react/fabric/ComponentFactory;LB3/f;Lcom/facebook/react/bridge/queue/QueueThreadExceptionHandler;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)V", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/bridge/queue/MessageQueueThread;", "jsMessageQueueThread", "nativeModulesMessageQueueThread", "Lcom/facebook/react/modules/core/JavaTimerManager;", "timerManager", "Lcom/facebook/react/runtime/JSTimerExecutor;", "jsTimerExecutor", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;", "jReactExceptionsManager", "Lcom/facebook/react/runtime/BindingsInstaller;", "jBindingsInstaller", "isProfiling", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;Lcom/facebook/react/runtime/BindingsInstaller;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)Lcom/facebook/jni/HybridData;", "", "fileName", "sourceURL", "", "loadJSBundleFromFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/res/AssetManager;", "assetManager", "assetURL", "loadJSBundleFromAssets", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getNativeMethodCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getUnbufferedRuntimeExecutor", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "Lcom/facebook/react/bridge/RuntimeScheduler;", "getRuntimeScheduler", "()Lcom/facebook/react/bridge/RuntimeScheduler;", "", "getJavaScriptContext", "()J", "", "segmentId", "segmentPath", "registerSegmentNative", "(ILjava/lang/String;)V", "pressureLevel", "handleMemoryPressureJs", "(I)V", "w", "()V", "Lcom/facebook/react/bridge/JSBundleLoader;", "bundleLoader", "y", "(Lcom/facebook/react/bridge/JSBundleLoader;)V", "Lcom/facebook/react/bridge/NativeModule;", "T", "Ljava/lang/Class;", "nativeModuleInterface", "v", "(Ljava/lang/Class;)Z", "q", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "nativeModuleName", "r", "(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;", "LY3/h0;", "surface", "A", "(LY3/h0;)V", "B", "m", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getJSCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getBufferedRuntimeExecutor", "moduleName", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "callFunctionOnModule", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)V", "unregisterFromInspector", FirebaseAnalytics.Param.LEVEL, "u", "path", "z", "a", "LY3/b;", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;", "b", "Lcom/facebook/react/internal/turbomodule/core/TurboModuleManager;", "turboModuleManager", "c", "Lcom/facebook/react/modules/core/JavaTimerManager;", "javaTimerManager", "Lcom/facebook/react/runtime/ReactInstance$b;", "d", "Lcom/facebook/react/runtime/ReactInstance$b;", "viewManagerResolver", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "e", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "t", "()Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "reactQueueConfiguration", "Lcom/facebook/react/fabric/FabricUIManager;", "f", "Lcom/facebook/react/fabric/FabricUIManager;", "o", "()Lcom/facebook/react/fabric/FabricUIManager;", "fabricUIManager", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "g", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "p", "()Lcom/facebook/react/bridge/JavaScriptContextHolder;", "javaScriptContextHolder", "", "s", "()Ljava/util/Collection;", "nativeModules", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "n", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "h", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class ReactInstance {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    private static final String f19082i;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final C2946b context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TurboModuleManager turboModuleManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final JavaTimerManager javaTimerManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C4791b viewManagerResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ReactQueueConfiguration reactQueueConfiguration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final FabricUIManager fabricUIManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final JavaScriptContextHolder javaScriptContextHolder;
    private final HybridData mHybridData;

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactInstance$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4790a implements ComponentNameResolver {
        C4790a() {
        }

        @Override // com.facebook.react.uimanager.ComponentNameResolver
        public String[] getComponentNames() {
            Collection collectionMo20920a = ReactInstance.this.viewManagerResolver.mo20920a();
            if (!collectionMo20920a.isEmpty()) {
                return (String[]) collectionMo20920a.toArray(new String[0]);
            }
            AbstractC1026a.m3959j(ReactInstance.f19082i, "No ViewManager names found");
            return new String[0];
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactInstance$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4791b implements InterfaceC4863o0 {

        /* JADX INFO: renamed from: a */
        private final List f19091a;

        /* JADX INFO: renamed from: b */
        private final C2946b f19092b;

        /* JADX INFO: renamed from: c */
        private final Map f19093c;

        /* JADX INFO: renamed from: d */
        private Map f19094d;

        public C4791b(List reactPackages, C2946b context) {
            Intrinsics.checkNotNullParameter(reactPackages, "reactPackages");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f19091a = reactPackages;
            this.f19092b = context;
            this.f19093c = new HashMap();
        }

        @Override // com.facebook.react.uimanager.InterfaceC4863o0
        /* JADX INFO: renamed from: a */
        public Collection mo20920a() {
            HashSet hashSet = new HashSet();
            hashSet.addAll(m20924e());
            hashSet.addAll(m20922c().keySet());
            return hashSet;
        }

        @Override // com.facebook.react.uimanager.InterfaceC4863o0
        /* JADX INFO: renamed from: b */
        public ViewManager mo20921b(String viewManagerName) {
            Intrinsics.checkNotNullParameter(viewManagerName, "viewManagerName");
            ViewManager viewManagerM20923d = m20923d(viewManagerName);
            return viewManagerM20923d != null ? viewManagerM20923d : (ViewManager) m20922c().get(viewManagerName);
        }

        /* JADX INFO: renamed from: c */
        public final synchronized Map m20922c() {
            Map map = this.f19094d;
            if (map != null) {
                if (map == null) {
                    Intrinsics.m34635t("_eagerViewManagerMap");
                    map = null;
                }
                return map;
            }
            HashMap map2 = new HashMap();
            for (InterfaceC4486M interfaceC4486M : this.f19091a) {
                if (!(interfaceC4486M instanceof InterfaceC4492T)) {
                    for (ViewManager viewManager : interfaceC4486M.createViewManagers(this.f19092b)) {
                        map2.put(viewManager.getName(), viewManager);
                    }
                }
            }
            this.f19094d = map2;
            return map2;
        }

        /* JADX INFO: renamed from: d */
        public final synchronized ViewManager m20923d(String viewManagerName) {
            ViewManager viewManagerMo12511a;
            Intrinsics.checkNotNullParameter(viewManagerName, "viewManagerName");
            if (this.f19093c.containsKey(viewManagerName)) {
                return (ViewManager) this.f19093c.get(viewManagerName);
            }
            for (InterfaceC4486M interfaceC4486M : this.f19091a) {
                if ((interfaceC4486M instanceof InterfaceC4492T) && (viewManagerMo12511a = ((InterfaceC4492T) interfaceC4486M).mo12511a(this.f19092b, viewManagerName)) != null) {
                    this.f19093c.put(viewManagerName, viewManagerMo12511a);
                    return viewManagerMo12511a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final synchronized Collection m20924e() {
            HashSet hashSet;
            try {
                hashSet = new HashSet();
                for (InterfaceC4486M interfaceC4486M : this.f19091a) {
                    if (interfaceC4486M instanceof InterfaceC4492T) {
                        Collection collectionMo12512b = ((InterfaceC4492T) interfaceC4486M).mo12512b(this.f19092b);
                        if (collectionMo12512b == null) {
                            C7758d.m33787d(this.f19092b, "The ReactPackage called: `" + interfaceC4486M.getClass().getSimpleName() + "` is returning null for getViewManagerNames(). This is violating the signature of the method. That method should be updated to return an empty collection.");
                        } else {
                            hashSet.addAll(collectionMo12512b);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
            return hashSet;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactInstance$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final Map m20927c(List list, Map map) {
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
            C9296b.m39827a(0L, "CreateUIManagerConstants").mo39829a("Lazy", Boolean.FALSE).mo39830b();
            try {
                return C4843e0.m21130c(list, null, map);
            } finally {
                C9295a.m39822f(0L);
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final NativeMap m20928d(ViewManager viewManager, Map map) {
            C9296b.a aVarM39827a = C9296b.m39827a(0L, "ReactInstance.getConstantsForViewManager");
            String name = viewManager.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            aVarM39827a.mo39829a("ViewManager", name).mo39829a("Lazy", Boolean.TRUE).mo39830b();
            try {
                return Arguments.makeNativeMap((Map<String, ? extends Object>) C4843e0.m21131d(viewManager, null, null, null, map));
            } finally {
                C9296b.m39828b(0L).mo39830b();
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactInstance$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class C4793d implements ReactJsExceptionHandler {

        /* JADX INFO: renamed from: a */
        private final QueueThreadExceptionHandler f19095a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ReactInstance f19096b;

        public C4793d(ReactInstance reactInstance, QueueThreadExceptionHandler queueThreadExceptionHandler) {
            Intrinsics.checkNotNullParameter(queueThreadExceptionHandler, "queueThreadExceptionHandler");
            this.f19096b = reactInstance;
            this.f19095a = queueThreadExceptionHandler;
        }

        @Override // com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler
        public void reportJsException(ReactJsExceptionHandler.ProcessedError errorMap) {
            Intrinsics.checkNotNullParameter(errorMap, "errorMap");
            JavaOnlyMap javaOnlyMapM20229b = C4566F0.m20229b(errorMap);
            try {
                NativeModule nativeModuleM20912r = this.f19096b.m20912r("ExceptionsManager");
                if (nativeModuleM20912r == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ((NativeExceptionsManagerSpec) nativeModuleM20912r).reportException(javaOnlyMapM20229b);
            } catch (Exception e10) {
                this.f19095a.handleException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactInstance$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4794e implements JSBundleLoaderDelegate {
        C4794e() {
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void loadScriptFromAssets(AssetManager assetManager, String assetURL, boolean z10) {
            Intrinsics.checkNotNullParameter(assetManager, "assetManager");
            Intrinsics.checkNotNullParameter(assetURL, "assetURL");
            ReactInstance.this.context.m11453d(assetURL);
            ReactInstance.this.loadJSBundleFromAssets(assetManager, assetURL);
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void loadScriptFromFile(String fileName, String sourceURL, boolean z10) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(sourceURL, "sourceURL");
            ReactInstance.this.context.m11453d(sourceURL);
            ReactInstance.this.loadJSBundleFromFile(fileName, sourceURL);
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void loadSplitBundleFromFile(String fileName, String sourceURL) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(sourceURL, "sourceURL");
            ReactInstance.this.loadJSBundleFromFile(fileName, sourceURL);
        }

        @Override // com.facebook.react.bridge.JSBundleLoaderDelegate
        public void setSourceURLs(String deviceURL, String remoteURL) {
            Intrinsics.checkNotNullParameter(deviceURL, "deviceURL");
            Intrinsics.checkNotNullParameter(remoteURL, "remoteURL");
            ReactInstance.this.context.m11453d(deviceURL);
        }
    }

    static {
        String simpleName = ReactInstance.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f19082i = simpleName;
        SoLoader.m22127t("rninstance");
    }

    public ReactInstance(C2946b context, InterfaceC2952e delegate, ComponentFactory componentFactory, InterfaceC0145f devSupportManager, QueueThreadExceptionHandler exceptionHandler, boolean z10, ReactHostInspectorTarget reactHostInspectorTarget) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        Intrinsics.checkNotNullParameter(exceptionHandler, "exceptionHandler");
        this.context = context;
        C9295a.m39818b(0L, "ReactInstance.initialize");
        MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.INSTANCE;
        ReactQueueConfigurationImpl reactQueueConfigurationImplCreate = ReactQueueConfigurationImpl.INSTANCE.create(new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), exceptionHandler);
        this.reactQueueConfiguration = reactQueueConfigurationImplCreate;
        AbstractC1026a.m3951b(f19082i, "Calling initializeMessageQueueThreads()");
        context.initializeMessageQueueThreads(reactQueueConfigurationImplCreate);
        MessageQueueThread jSQueueThread = reactQueueConfigurationImplCreate.getJSQueueThread();
        MessageQueueThread nativeModulesQueueThread = reactQueueConfigurationImplCreate.getNativeModulesQueueThread();
        C4713b.b bVar = C4713b.f18865f;
        bVar.m20640b(C1035a.m4005b());
        devSupportManager.mo581B();
        JSTimerExecutor jSTimerExecutor = new JSTimerExecutor();
        JavaTimerManager javaTimerManager = new JavaTimerManager(context, jSTimerExecutor, bVar.m20639a(), devSupportManager);
        this.javaTimerManager = javaTimerManager;
        this.mHybridData = initHybrid(delegate.getJsRuntimeFactory(), jSQueueThread, nativeModulesQueueThread, javaTimerManager, jSTimerExecutor, new C4793d(this, exceptionHandler), delegate.getBindingsInstaller(), C9295a.m39823g(0L) || InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.javaScriptContextHolder = new JavaScriptContextHolder(getJavaScriptContext());
        C9295a.m39818b(0L, "ReactInstance.initialize#initTurboModules");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2950d(context.m11452c(), context.m11451b()));
        if (z10) {
            arrayList.add(new C4646e());
        }
        arrayList.addAll(delegate.getReactPackages());
        AbstractC4489P abstractC4489PM20085a = delegate.getTurboModuleManagerDelegateBuilder().m20087c(arrayList).m20088d(context).m20085a();
        RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.turboModuleManager = new TurboModuleManager(unbufferedRuntimeExecutor, abstractC4489PM20085a, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        C9295a.m39822f(0L);
        C9295a.m39818b(0L, "ReactInstance.initialize#initFabric");
        C4791b c4791b = new C4791b(arrayList, context);
        this.viewManagerResolver = c4791b;
        ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new C4790a());
        if (C1212b.m4535J()) {
            final HashMap map = new HashMap();
            UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new UIConstantsProviderBinding.DefaultEventTypesProvider() { // from class: Y3.c0
                @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
                public final NativeMap getDefaultEventTypes() {
                    return ReactInstance.m20896e();
                }
            }, new UIConstantsProviderBinding.ConstantsForViewManagerProvider() { // from class: Y3.d0
                @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsForViewManagerProvider
                public final NativeMap getConstantsForViewManager(String str) {
                    return ReactInstance.m20897f(this.f10534a, map, str);
                }
            }, new UIConstantsProviderBinding.ConstantsProvider() { // from class: Y3.e0
                @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsProvider
                public final NativeMap getConstants() {
                    return ReactInstance.m20898g(this.f10536a, map);
                }
            });
        }
        EventBeatManager eventBeatManager = new EventBeatManager();
        FabricUIManager fabricUIManager = new FabricUIManager(context, new ComponentCallbacks2C4861n0(c4791b), eventBeatManager);
        this.fabricUIManager = fabricUIManager;
        C4842e.m21125g(context);
        new FabricUIManagerBinding().register(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory, new AnimationBackendChoreographer(context));
        fabricUIManager.initialize();
        C9295a.m39822f(0L);
        C9295a.m39822f(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final NativeMap m20896e() {
        return Arguments.makeNativeMap((Map<String, ? extends Object>) C4843e0.m21128a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final NativeMap m20897f(ReactInstance reactInstance, Map map, String viewManagerName) {
        Intrinsics.checkNotNullParameter(viewManagerName, "viewManagerName");
        ViewManager viewManagerMo20921b = reactInstance.viewManagerResolver.mo20921b(viewManagerName);
        if (viewManagerMo20921b == null) {
            return null;
        }
        return INSTANCE.m20928d(viewManagerMo20921b, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final NativeMap m20898g(ReactInstance reactInstance, Map map) {
        Map mapM20927c = INSTANCE.m20927c(new ArrayList(reactInstance.viewManagerResolver.m20922c().values()), map);
        Collection collectionM20924e = reactInstance.viewManagerResolver.m20924e();
        if (!collectionM20924e.isEmpty()) {
            mapM20927c.put("ViewManagerNames", new ArrayList(collectionM20924e));
            mapM20927c.put("LazyViewManagersEnabled", Boolean.TRUE);
        }
        return Arguments.makeNativeMap((Map<String, ? extends Object>) mapM20927c);
    }

    private final native long getJavaScriptContext();

    private final native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native RuntimeScheduler getRuntimeScheduler();

    private final native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int pressureLevel);

    private final native HybridData initHybrid(JSRuntimeFactory jsRuntimeFactory, MessageQueueThread jsMessageQueueThread, MessageQueueThread nativeModulesMessageQueueThread, JavaTimerManager timerManager, JSTimerExecutor jsTimerExecutor, ReactJsExceptionHandler jReactExceptionsManager, BindingsInstaller jBindingsInstaller, boolean isProfiling, ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(AssetManager assetManager, String assetURL);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(String fileName, String sourceURL);

    private final native void registerSegmentNative(int segmentId, String segmentPath);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final void m20904x(ReactInstance reactInstance) {
        C9295a.m39818b(0L, "initializeEagerTurboModules");
        Iterator<String> it = reactInstance.turboModuleManager.getEagerInitModuleNames().iterator();
        while (it.hasNext()) {
            reactInstance.turboModuleManager.getModule(it.next());
        }
        C9295a.m39822f(0L);
    }

    /* JADX INFO: renamed from: A */
    public final void m20905A(C2959h0 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        String str = f19082i;
        AbstractC1026a.m3951b(str, "startSurface() is called with surface: " + surface.m11480m());
        C9295a.m39818b(0L, "ReactInstance.startSurface");
        C2961i0 c2961i0Mo3536a = surface.mo3536a();
        if (c2961i0Mo3536a == null) {
            throw new IllegalStateException("Starting surface without a view is not supported, use prerenderSurface instead.");
        }
        if (c2961i0Mo3536a.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException(str, new C4866q("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            c2961i0Mo3536a.setId(-1);
        }
        if (surface.m11483p()) {
            this.fabricUIManager.attachRootView(surface.m11479l(), c2961i0Mo3536a);
        } else {
            this.fabricUIManager.startSurface(surface.m11479l(), surface.m11475h(), c2961i0Mo3536a);
        }
        C9295a.m39822f(0L);
    }

    /* JADX INFO: renamed from: B */
    public final void m20906B(C2959h0 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        AbstractC1026a.m3951b(f19082i, "stopSurface() is called with surface: " + surface.m11480m());
        this.fabricUIManager.stopSurface(surface.m11479l());
    }

    public final native void callFunctionOnModule(String moduleName, String methodName, NativeArray args);

    public final native RuntimeExecutor getBufferedRuntimeExecutor();

    public final native CallInvokerHolderImpl getJSCallInvokerHolder();

    /* JADX INFO: renamed from: m */
    public final void m20907m() {
        AbstractC1026a.m3951b(f19082i, "ReactInstance.destroy() is called.");
        this.reactQueueConfiguration.destroy();
        this.turboModuleManager.invalidate();
        this.fabricUIManager.invalidate();
        this.javaTimerManager.m20613x();
        this.mHybridData.resetNative();
        this.javaScriptContextHolder.clear();
    }

    /* JADX INFO: renamed from: n */
    public final EventDispatcher m20908n() {
        EventDispatcher eventDispatcher = this.fabricUIManager.getEventDispatcher();
        Intrinsics.checkNotNullExpressionValue(eventDispatcher, "<get-eventDispatcher>(...)");
        return eventDispatcher;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final FabricUIManager getFabricUIManager() {
        return this.fabricUIManager;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        return this.javaScriptContextHolder;
    }

    /* JADX INFO: renamed from: q */
    public final NativeModule m20911q(Class nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        InterfaceC1700a interfaceC1700a = (InterfaceC1700a) nativeModuleInterface.getAnnotation(InterfaceC1700a.class);
        if (interfaceC1700a != null) {
            return m20912r(interfaceC1700a.name());
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final NativeModule m20912r(String nativeModuleName) {
        NativeModule module;
        Intrinsics.checkNotNullParameter(nativeModuleName, "nativeModuleName");
        synchronized (this.turboModuleManager) {
            module = this.turboModuleManager.getModule(nativeModuleName);
        }
        return module;
    }

    /* JADX INFO: renamed from: s */
    public final Collection m20913s() {
        return this.turboModuleManager.getModules();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ReactQueueConfiguration getReactQueueConfiguration() {
        return this.reactQueueConfiguration;
    }

    /* JADX INFO: renamed from: u */
    public final void m20915u(int level) {
        try {
            handleMemoryPressureJs(level);
        } catch (NullPointerException unused) {
            ReactSoftExceptionLogger.logSoftException(f19082i, new ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    public final native void unregisterFromInspector();

    /* JADX INFO: renamed from: v */
    public final boolean m20916v(Class nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        InterfaceC1700a interfaceC1700a = (InterfaceC1700a) nativeModuleInterface.getAnnotation(InterfaceC1700a.class);
        if (interfaceC1700a != null) {
            return this.turboModuleManager.hasModule(interfaceC1700a.name());
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final void m20917w() {
        this.reactQueueConfiguration.getNativeModulesQueueThread().runOnQueue(new Runnable() { // from class: Y3.b0
            @Override // java.lang.Runnable
            public final void run() {
                ReactInstance.m20904x(this.f10530a);
            }
        });
    }

    /* JADX INFO: renamed from: y */
    public final void m20918y(JSBundleLoader bundleLoader) {
        Intrinsics.checkNotNullParameter(bundleLoader, "bundleLoader");
        C9295a.m39818b(0L, "ReactInstance.loadJSBundle");
        bundleLoader.loadScript(new C4794e());
        C9295a.m39822f(0L);
    }

    /* JADX INFO: renamed from: z */
    public final void m20919z(int segmentId, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        registerSegmentNative(segmentId, path);
    }
}
