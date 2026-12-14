package com.facebook.react.uimanager;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;

/* JADX INFO: renamed from: com.facebook.react.uimanager.n0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C4861n0 implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    private final Map f19321a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4863o0 f19322b;

    public ComponentCallbacks2C4861n0(InterfaceC4863o0 viewManagerResolver) {
        Intrinsics.checkNotNullParameter(viewManagerResolver, "viewManagerResolver");
        this.f19321a = new LinkedHashMap();
        this.f19322b = viewManagerResolver;
    }

    /* JADX INFO: renamed from: h */
    private final ViewManager m21185h(String str) {
        InterfaceC4863o0 interfaceC4863o0 = this.f19322b;
        ViewManager viewManagerMo20921b = interfaceC4863o0 != null ? interfaceC4863o0.mo20921b(str) : null;
        if (viewManagerMo20921b != null) {
            this.f19321a.put(str, viewManagerMo20921b);
        }
        return viewManagerMo20921b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m21186k(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m21187l(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).invalidate();
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m21188n(List list, int i10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).onSurfaceStopped(i10);
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m21189o(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m21190p(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ViewManager) it.next()).trimMemory();
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m21191q(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: renamed from: g */
    public final synchronized ViewManager m21192g(String className) {
        try {
            Intrinsics.checkNotNullParameter(className, "className");
            ViewManager viewManager = (ViewManager) this.f19321a.get(className);
            if (viewManager != null) {
                return viewManager;
            }
            String str = "RCT" + className;
            ViewManager viewManager2 = (ViewManager) this.f19321a.get(str);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.f19322b == null) {
                throw new C4866q("No ViewManager found for class " + className);
            }
            ViewManager viewManagerM21185h = m21185h(className);
            if (viewManagerM21185h != null) {
                return viewManagerM21185h;
            }
            ViewManager viewManagerM21185h2 = m21185h(str);
            if (viewManagerM21185h2 != null) {
                return viewManagerM21185h2;
            }
            throw new C4866q("Can't find ViewManager '" + className + "' nor '" + str + "' in ViewManagerRegistry, existing names are: " + this.f19322b.mo20920a());
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized ViewManager m21193i(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        ViewManager viewManager = (ViewManager) this.f19321a.get(className);
        if (viewManager != null) {
            return viewManager;
        }
        return this.f19322b != null ? m21185h(className) : null;
    }

    /* JADX INFO: renamed from: j */
    public final void m21194j() {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f19321a.values());
        }
        final Function0 function0 = new Function0() { // from class: com.facebook.react.uimanager.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentCallbacks2C4861n0.m21187l(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            function0.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.i0
                @Override // java.lang.Runnable
                public final void run() {
                    ComponentCallbacks2C4861n0.m21186k(function0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m21195m(final int i10) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f19321a.values());
        }
        final Function0 function0 = new Function0() { // from class: com.facebook.react.uimanager.l0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentCallbacks2C4861n0.m21188n(arrayList, i10);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            function0.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.m0
                @Override // java.lang.Runnable
                public final void run() {
                    ComponentCallbacks2C4861n0.m21189o(function0);
                }
            });
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(40);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        final ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f19321a.values());
        }
        final Function0 function0 = new Function0() { // from class: com.facebook.react.uimanager.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentCallbacks2C4861n0.m21190p(arrayList);
            }
        };
        if (UiThreadUtil.isOnUiThread()) {
            function0.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.k0
                @Override // java.lang.Runnable
                public final void run() {
                    ComponentCallbacks2C4861n0.m21191q(function0);
                }
            });
        }
    }

    public ComponentCallbacks2C4861n0(List viewManagerList) {
        Intrinsics.checkNotNullParameter(viewManagerList, "viewManagerList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(viewManagerList, 10)), 16));
        for (Object obj : viewManagerList) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.f19321a = AbstractC7944L.m34346v(linkedHashMap);
        this.f19322b = null;
    }
}
