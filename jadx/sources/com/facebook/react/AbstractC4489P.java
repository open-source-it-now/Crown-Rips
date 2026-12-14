package com.facebook.react;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p124K3.C1219i;
import p160N3.InterfaceC1700a;

/* JADX INFO: renamed from: com.facebook.react.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4489P extends TurboModuleManagerDelegate {
    private final List<b> moduleProviders;
    private final Map<b, Map<String, ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    /* JADX INFO: renamed from: com.facebook.react.P$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        private List f18254a;

        /* JADX INFO: renamed from: b */
        private ReactApplicationContext f18255b;

        /* JADX INFO: renamed from: a */
        public final AbstractC4489P m20085a() {
            ReactApplicationContext reactApplicationContext = this.f18255b;
            if (reactApplicationContext == null) {
                throw new IllegalArgumentException("The ReactApplicationContext must be provided to create ReactPackageTurboModuleManagerDelegate");
            }
            List list = this.f18254a;
            if (list != null) {
                return mo20086b(reactApplicationContext, list);
            }
            throw new IllegalArgumentException("A set of ReactPackages must be provided to create ReactPackageTurboModuleManagerDelegate");
        }

        /* JADX INFO: renamed from: b */
        protected abstract AbstractC4489P mo20086b(ReactApplicationContext reactApplicationContext, List list);

        /* JADX INFO: renamed from: c */
        public final a m20087c(List packages) {
            Intrinsics.checkNotNullParameter(packages, "packages");
            this.f18254a = CollectionsKt.m34262T0(packages);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m20088d(ReactApplicationContext reactApplicationContext) {
            this.f18255b = reactApplicationContext;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.P$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        NativeModule getModule(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC4489P(ReactApplicationContext reactApplicationContext, List packages, HybridData hybridData) {
        super(hybridData);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactApplicationContext");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(hybridData, "hybridData");
        this.moduleProviders = new ArrayList();
        this.packageModuleInfos = new LinkedHashMap();
        this.shouldEnableLegacyModuleInterop = C1219i.m4569a() && C1219i.m4572d();
        m20081c(reactApplicationContext, packages);
    }

    /* JADX INFO: renamed from: c */
    private final void m20081c(final ReactApplicationContext reactApplicationContext, List list) {
        String name;
        ReactModuleInfo reactModuleInfo;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final InterfaceC4486M interfaceC4486M = (InterfaceC4486M) it.next();
            if (interfaceC4486M instanceof AbstractC4493a) {
                b bVar = new b() { // from class: com.facebook.react.N
                    @Override // com.facebook.react.AbstractC4489P.b
                    public final NativeModule getModule(String str) {
                        return AbstractC4489P.m20082d(interfaceC4486M, reactApplicationContext, str);
                    }
                };
                this.moduleProviders.add(bVar);
                this.packageModuleInfos.put(bVar, ((AbstractC4493a) interfaceC4486M).mo11457c().mo7018a());
            } else if (m20084f()) {
                List<NativeModule> listCreateNativeModules = interfaceC4486M.createNativeModules(reactApplicationContext);
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (NativeModule nativeModule : listCreateNativeModules) {
                    Class<?> cls = nativeModule.getClass();
                    InterfaceC1700a interfaceC1700a = (InterfaceC1700a) cls.getAnnotation(InterfaceC1700a.class);
                    if (interfaceC1700a == null || (name = interfaceC1700a.name()) == null) {
                        name = nativeModule.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    }
                    String str = name;
                    if (interfaceC1700a != null) {
                        String name2 = cls.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        reactModuleInfo = new ReactModuleInfo(str, name2, interfaceC1700a.canOverrideExistingModule(), true, false, ReactModuleInfo.f18823g.m20570a(cls));
                    } else {
                        String name3 = cls.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        reactModuleInfo = new ReactModuleInfo(str, name3, nativeModule.canOverrideExistingModule(), true, false, ReactModuleInfo.f18823g.m20570a(cls));
                    }
                    linkedHashMap2.put(str, reactModuleInfo);
                    linkedHashMap.put(str, nativeModule);
                }
                b bVar2 = new b() { // from class: com.facebook.react.O
                    @Override // com.facebook.react.AbstractC4489P.b
                    public final NativeModule getModule(String str2) {
                        return AbstractC4489P.m20083e(linkedHashMap, str2);
                    }
                };
                this.moduleProviders.add(bVar2);
                this.packageModuleInfos.put(bVar2, linkedHashMap2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final NativeModule m20082d(InterfaceC4486M interfaceC4486M, ReactApplicationContext reactApplicationContext, String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return ((AbstractC4493a) interfaceC4486M).getModule(moduleName, reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final NativeModule m20083e(Map map, String module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return (NativeModule) map.get(module);
    }

    /* JADX INFO: renamed from: f */
    private final boolean m20084f() {
        return this.shouldEnableLegacyModuleInterop;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public List<String> getEagerInitModuleNames() {
        Collection<ReactModuleInfo> collectionM;
        List listC = CollectionsKt.m34517c();
        Iterator<b> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collectionM = map.values()) == null) {
                collectionM = CollectionsKt.m34527m();
            }
            for (ReactModuleInfo reactModuleInfo : collectionM) {
                if (reactModuleInfo.m20567c() && reactModuleInfo.m20569e()) {
                    listC.add(reactModuleInfo.m20568d());
                }
            }
        }
        return CollectionsKt.m34515a(listC);
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public NativeModule getLegacyModule(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (!this.shouldEnableLegacyModuleInterop) {
            return null;
        }
        NativeModule nativeModule = null;
        for (b bVar : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(bVar);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(moduleName) : null;
            if (reactModuleInfo != null && !reactModuleInfo.m20567c() && (nativeModule == null || reactModuleInfo.m20565a())) {
                NativeModule module = bVar.getModule(moduleName);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (nativeModule instanceof TurboModule) {
            return null;
        }
        return nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public TurboModule getModule(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        NativeModule nativeModule = null;
        for (b bVar : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(bVar);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(moduleName) : null;
            if (reactModuleInfo != null && reactModuleInfo.m20567c() && (nativeModule == null || reactModuleInfo.m20565a())) {
                NativeModule module = bVar.getModule(moduleName);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        Intrinsics.m34620e(nativeModule, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.interfaces.TurboModule");
        return (TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Iterator<b> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(moduleName) : null;
            if (reactModuleInfo != null && !reactModuleInfo.m20567c()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Iterator<b> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(moduleName) : null;
            if (reactModuleInfo != null && reactModuleInfo.m20567c()) {
                return true;
            }
        }
        return false;
    }
}
