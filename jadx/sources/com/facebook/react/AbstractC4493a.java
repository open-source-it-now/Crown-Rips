package com.facebook.react;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p172O3.InterfaceC1784a;

/* JADX INFO: renamed from: com.facebook.react.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4493a implements InterfaceC4486M {
    /* JADX INFO: renamed from: c */
    public abstract InterfaceC1784a mo11457c();

    @Override // com.facebook.react.InterfaceC4486M
    public List createNativeModules(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        throw new UnsupportedOperationException("createNativeModules method is not supported. Use getModule() method instead.");
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        List listMo12513d = mo12513d(reactContext);
        if (listMo12513d == null || listMo12513d.isEmpty()) {
            return CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo12513d.iterator();
        while (it.hasNext()) {
            Object obj = ((ModuleSpec) it.next()).provider().get();
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type com.facebook.react.uimanager.ViewManager<*, *>");
            arrayList.add((ViewManager) obj);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    protected List mo12513d(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.m34527m();
    }

    @Override // com.facebook.react.InterfaceC4486M
    public abstract NativeModule getModule(String str, ReactApplicationContext reactApplicationContext);
}
