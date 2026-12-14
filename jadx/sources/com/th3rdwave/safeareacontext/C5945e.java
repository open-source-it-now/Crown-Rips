package com.th3rdwave.safeareacontext;

import com.facebook.react.AbstractC4493a;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p172O3.InterfaceC1784a;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5945e extends AbstractC4493a {
    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: c */
    public InterfaceC1784a mo11457c() {
        final HashMap map = new HashMap();
        Class cls = new Class[]{SafeAreaContextModule.class}[0];
        InterfaceC1700a interfaceC1700a = (InterfaceC1700a) cls.getAnnotation(InterfaceC1700a.class);
        if (interfaceC1700a != null) {
            String strName = interfaceC1700a.name();
            String strName2 = interfaceC1700a.name();
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            map.put(strName, new ReactModuleInfo(strName2, name, true, interfaceC1700a.needsEagerInit(), interfaceC1700a.isCxxModule(), true));
        }
        return new InterfaceC1784a() { // from class: com.th3rdwave.safeareacontext.d
            @Override // p172O3.InterfaceC1784a
            /* JADX INFO: renamed from: a */
            public final Map mo7018a() {
                return C5945e.m25380f(map);
            }
        };
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.m34530p(new SafeAreaProviderManager(), new SafeAreaViewManager());
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        if (Intrinsics.m34617b(name, "RNCSafeAreaContext")) {
            return new SafeAreaContextModule(reactContext);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Map m25380f(Map map) {
        return map;
    }
}
