package p571u6;

import android.content.Context;
import com.facebook.react.AbstractC4489P;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.InterfaceC5017y;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.BindingsInstaller;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.text.StringsKt;
import p043D6.InterfaceC0450g;
import p043D6.InterfaceC0453j;
import p292Y3.InterfaceC2952e;

/* JADX INFO: renamed from: u6.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9135h {

    /* JADX INFO: renamed from: a */
    public static final C9135h f34293a = new C9135h();

    /* JADX INFO: renamed from: b */
    private static InterfaceC5016x f34294b;

    /* JADX INFO: renamed from: u6.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC5017y {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f34305a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f34306b;

        b(List list, boolean z10) {
            this.f34305a = list;
            this.f34306b = z10;
        }

        @Override // com.facebook.react.InterfaceC5017y
        /* JADX INFO: renamed from: a */
        public void mo20554a(ReactContext context) {
            Intrinsics.checkNotNullParameter(context, "context");
            List list = this.f34305a;
            boolean z10 = this.f34306b;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0453j) it.next()).mo1732f(z10, context);
            }
        }
    }

    private C9135h() {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5016x m39263a(Context context, List packageList, String jsMainModulePath, String jsBundleAssetPath, String str, JSRuntimeFactory jSRuntimeFactory, boolean z10, BindingsInstaller bindingsInstaller) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageList, "packageList");
        Intrinsics.checkNotNullParameter(jsMainModulePath, "jsMainModulePath");
        Intrinsics.checkNotNullParameter(jsBundleAssetPath, "jsBundleAssetPath");
        if (f34294b == null) {
            List listM39260a = C9130c.f34286b.m39260a();
            ArrayList<InterfaceC0453j> arrayList = new ArrayList();
            Iterator it = listM39260a.iterator();
            while (it.hasNext()) {
                List listMo1714a = ((InterfaceC0450g) it.next()).mo1714a(context);
                Intrinsics.checkNotNullExpressionValue(listMo1714a, "createReactNativeHostHandlers(...)");
                CollectionsKt.m34543C(arrayList, listMo1714a);
            }
            a aVar = new a(new WeakReference(context), packageList, jsMainModulePath, jsBundleAssetPath, str, z10, bindingsInstaller, null, arrayList, 128, null);
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.register(componentFactory);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((InterfaceC0453j) it2.next()).mo1734h(z10);
            }
            ReactHostImpl reactHostImpl = new ReactHostImpl(context, aVar, componentFactory, true, z10);
            for (InterfaceC0453j interfaceC0453j : arrayList) {
                interfaceC0453j.mo1736j(context, reactHostImpl);
                interfaceC0453j.mo1730d(reactHostImpl.getDevSupportManager());
            }
            reactHostImpl.mo20880o(new b(arrayList, z10));
            f34294b = reactHostImpl;
        }
        InterfaceC5016x interfaceC5016x = f34294b;
        Intrinsics.m34620e(interfaceC5016x, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return interfaceC5016x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u6.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements InterfaceC2952e {

        /* JADX INFO: renamed from: a */
        private final WeakReference f34295a;

        /* JADX INFO: renamed from: b */
        private final List f34296b;

        /* JADX INFO: renamed from: c */
        private final String f34297c;

        /* JADX INFO: renamed from: d */
        private final String f34298d;

        /* JADX INFO: renamed from: e */
        private final String f34299e;

        /* JADX INFO: renamed from: f */
        private final boolean f34300f;

        /* JADX INFO: renamed from: g */
        private final BindingsInstaller f34301g;

        /* JADX INFO: renamed from: h */
        private final AbstractC4489P.a f34302h;

        /* JADX INFO: renamed from: i */
        private final List f34303i;

        /* JADX INFO: renamed from: j */
        private JSBundleLoader f34304j;

        public a(WeakReference weakContext, List packageList, String jsMainModulePath, String str, String str2, boolean z10, BindingsInstaller bindingsInstaller, AbstractC4489P.a turboModuleManagerDelegateBuilder, List hostHandlers) {
            Intrinsics.checkNotNullParameter(weakContext, "weakContext");
            Intrinsics.checkNotNullParameter(packageList, "packageList");
            Intrinsics.checkNotNullParameter(jsMainModulePath, "jsMainModulePath");
            Intrinsics.checkNotNullParameter(turboModuleManagerDelegateBuilder, "turboModuleManagerDelegateBuilder");
            Intrinsics.checkNotNullParameter(hostHandlers, "hostHandlers");
            this.f34295a = weakContext;
            this.f34296b = packageList;
            this.f34297c = jsMainModulePath;
            this.f34298d = str;
            this.f34299e = str2;
            this.f34300f = z10;
            this.f34301g = bindingsInstaller;
            this.f34302h = turboModuleManagerDelegateBuilder;
            this.f34303i = hostHandlers;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final String m39268j(a aVar, InterfaceC0453j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo1735i(aVar.f34300f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final String m39269k(a aVar, InterfaceC0453j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.mo1737k(aVar.f34300f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final Boolean m39270l(InterfaceC0453j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.m1733g();
        }

        @Override // p292Y3.InterfaceC2952e
        /* JADX INFO: renamed from: a */
        public JSRuntimeFactory getJsRuntimeFactory() {
            return new HermesInstance();
        }

        @Override // p292Y3.InterfaceC2952e
        /* JADX INFO: renamed from: b */
        public List getReactPackages() {
            return this.f34296b;
        }

        @Override // p292Y3.InterfaceC2952e
        /* JADX INFO: renamed from: c */
        public void mo11460c(Exception error) throws Exception {
            Intrinsics.checkNotNullParameter(error, "error");
            if (this.f34303i.isEmpty()) {
                throw error;
            }
            Iterator it = this.f34303i.iterator();
            while (it.hasNext()) {
                ((InterfaceC0453j) it.next()).mo1731e(m39273o(), error);
            }
        }

        @Override // p292Y3.InterfaceC2952e
        /* JADX INFO: renamed from: d */
        public JSBundleLoader getJsBundleLoader() {
            JSBundleLoader jSBundleLoader = this.f34304j;
            if (jSBundleLoader != null) {
                return jSBundleLoader;
            }
            Context context = (Context) this.f34295a.get();
            if (context == null) {
                throw new IllegalStateException("Unable to get concrete Context");
            }
            String strM39272n = m39272n();
            if (strM39272n != null) {
                return StringsKt.m35015K(strM39272n, "assets://", false, 2, null) ? JSBundleLoader.INSTANCE.createAssetLoader(context, strM39272n, true) : JSBundleLoader.INSTANCE.createFileLoader(strM39272n);
            }
            return JSBundleLoader.INSTANCE.createAssetLoader(context, "assets://" + m39271m(), true);
        }

        @Override // p292Y3.InterfaceC2952e
        /* JADX INFO: renamed from: e */
        public AbstractC4489P.a getTurboModuleManagerDelegateBuilder() {
            return this.f34302h;
        }

        @Override // p292Y3.InterfaceC2952e
        /* JADX INFO: renamed from: f */
        public String getJsMainModulePath() {
            return this.f34297c;
        }

        @Override // p292Y3.InterfaceC2952e
        public BindingsInstaller getBindingsInstaller() {
            return this.f34301g;
        }

        /* JADX INFO: renamed from: m */
        public final String m39271m() {
            String str = (String) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(this.f34303i), new Function1() { // from class: u6.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C9135h.a.m39268j(this.f34291a, (InterfaceC0453j) obj);
                }
            }));
            return str == null ? this.f34298d : str;
        }

        /* JADX INFO: renamed from: n */
        public final String m39272n() {
            String str = (String) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(this.f34303i), new Function1() { // from class: u6.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C9135h.a.m39269k(this.f34292a, (InterfaceC0453j) obj);
                }
            }));
            return str == null ? this.f34299e : str;
        }

        /* JADX INFO: renamed from: o */
        public final boolean m39273o() {
            Boolean bool = (Boolean) AbstractC8092j.m34788B(AbstractC8092j.m34796J(CollectionsKt.m34269X(this.f34303i), new Function1() { // from class: u6.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C9135h.a.m39270l((InterfaceC0453j) obj);
                }
            }));
            return bool != null ? bool.booleanValue() : this.f34300f;
        }

        public /* synthetic */ a(WeakReference weakReference, List list, String str, String str2, String str3, boolean z10, BindingsInstaller bindingsInstaller, AbstractC4489P.a aVar, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, list, str, str2, (i10 & 16) != 0 ? null : str3, z10, (i10 & 64) != 0 ? null : bindingsInstaller, (i10 & 128) != 0 ? new DefaultTurboModuleManagerDelegate.C4547a() : aVar, list2);
        }
    }
}
