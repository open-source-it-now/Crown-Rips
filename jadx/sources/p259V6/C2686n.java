package p259V6;

import com.facebook.react.bridge.ReadableArray;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.views.C6321t;
import expo.modules.kotlin.views.C6323v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p007A6.C0030b;
import p462l8.AbstractC8213r;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: V6.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2686n {

    /* JADX INFO: renamed from: a */
    private final C2676d f9489a;

    public C2686n(InterfaceC2690r modulesProvider, C0030b legacyModuleRegistry, WeakReference reactContext) {
        Intrinsics.checkNotNullParameter(modulesProvider, "modulesProvider");
        Intrinsics.checkNotNullParameter(legacyModuleRegistry, "legacyModuleRegistry");
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f9489a = new C2676d(modulesProvider, legacyModuleRegistry, reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final C2689q m10394f() {
        return this.f9489a.m10345A();
    }

    /* JADX INFO: renamed from: b */
    public final void m10395b(String moduleName, String method, ReadableArray arguments, InterfaceC2691s promise) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            C2688p c2688pM10427l = m10394f().m10427l(moduleName);
            if (c2688pM10427l != null) {
                Object[] array = arguments.toArrayList().toArray();
                Intrinsics.checkNotNullExpressionValue(array, "toArray(...)");
                c2688pM10427l.m10409c(method, array, promise);
            } else {
                throw new IllegalArgumentException(("Trying to call '" + method + "' on the non-existing module '" + moduleName + "'").toString());
            }
        } catch (CodedException e10) {
            promise.mo10391g(e10);
        } catch (Throwable th) {
            promise.mo10391g(new UnexpectedException(th));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m10396c() {
        this.f9489a.m10352I();
    }

    /* JADX INFO: renamed from: d */
    public final List m10397d() {
        AbstractC9476a.m40298b("[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagerDelegates");
        try {
            C2689q<C2688p> c2689qM10394f = m10394f();
            ArrayList arrayList = new ArrayList();
            for (C2688p c2688p : c2689qM10394f) {
                Map mapM29586h = c2688p.m10410e().m29586h();
                ArrayList arrayList2 = new ArrayList(mapM29586h.size());
                for (Map.Entry entry : mapM29586h.entrySet()) {
                    arrayList2.add(new C6323v(c2688p, (C6321t) entry.getValue(), Intrinsics.m34617b((String) entry.getKey(), "DEFAULT_MODULE_VIEW") ? c2688p.m10413h() : null));
                }
                CollectionsKt.m34543C(arrayList, arrayList2);
            }
            return arrayList;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final C2676d m10398e() {
        return this.f9489a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10399g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m10394f().m10430q(name);
    }

    /* JADX INFO: renamed from: h */
    public final void m10400h() {
        this.f9489a.m10350F();
    }

    /* JADX INFO: renamed from: i */
    public final void m10401i() {
        this.f9489a.m10353J();
        AbstractC2678f.m10379a().m2550d("✅ KotlinInteropModuleRegistry was destroyed");
    }

    /* JADX INFO: renamed from: j */
    public final void m10402j(NativeModulesProxy proxyModule) {
        Intrinsics.checkNotNullParameter(proxyModule, "proxyModule");
        this.f9489a.m10359Q(new WeakReference(proxyModule));
    }

    /* JADX INFO: renamed from: k */
    public final void m10403k(List viewDelegates) {
        Intrinsics.checkNotNullParameter(viewDelegates, "viewDelegates");
        AbstractC9476a.m40298b("[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewDelegates");
        try {
            Iterator it = viewDelegates.iterator();
            while (it.hasNext()) {
                C6323v c6323v = (C6323v) it.next();
                C2688p c2688pM10427l = m10394f().m10427l(c6323v.m27020c().m10413h());
                if (c2688pM10427l == null) {
                    throw new IllegalArgumentException(("Cannot update the module holder for " + c6323v.m27020c().m10413h() + ".").toString());
                }
                c6323v.m27027j(c2688pM10427l);
            }
            Unit unit = Unit.f30640a;
            AbstractC9476a.m40300d();
        } catch (Throwable th) {
            AbstractC9476a.m40300d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Map m10404l() {
        AbstractC9476a.m40298b("[ExpoModulesCore] KotlinInteropModuleRegistry.viewManagersMetadata");
        try {
            C2689q<C2688p> c2689qM10394f = m10394f();
            ArrayList arrayList = new ArrayList();
            for (C2688p c2688p : c2689qM10394f) {
                Map mapM29586h = c2688p.m10410e().m29586h();
                ArrayList arrayList2 = new ArrayList(mapM29586h.size());
                for (Map.Entry entry : mapM29586h.entrySet()) {
                    String str = (String) entry.getKey();
                    C6321t c6321t = (C6321t) entry.getValue();
                    arrayList2.add(AbstractC8213r.m35247a(Intrinsics.m34617b(str, "DEFAULT_MODULE_VIEW") ? c2688p.m10413h() : c2688p.m10413h() + "_" + str, AbstractC7944L.m34330f(AbstractC8213r.m35247a("propsNames", c6321t.m27012h()))));
                }
                CollectionsKt.m34543C(arrayList, arrayList2);
            }
            return AbstractC7944L.m34342r(arrayList);
        } finally {
            AbstractC9476a.m40300d();
        }
    }
}
