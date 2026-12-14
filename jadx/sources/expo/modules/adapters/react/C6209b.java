package expo.modules.adapters.react;

import com.facebook.react.InterfaceC4486M;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.ExpoBridgeModule;
import expo.modules.kotlin.views.C6323v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import p007A6.C0030b;
import p043D6.InterfaceC0446c;
import p043D6.InterfaceC0447d;
import p259V6.AbstractC2678f;
import p259V6.InterfaceC2690r;

/* JADX INFO: renamed from: expo.modules.adapters.react.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6209b implements InterfaceC4486M {

    /* JADX INFO: renamed from: a */
    protected C6210c f23657a;

    /* JADX INFO: renamed from: b */
    protected InterfaceC2690r f23658b;

    /* JADX INFO: renamed from: d */
    private NativeModulesProxy f23660d;

    /* JADX INFO: renamed from: c */
    protected ReactAdapterPackage f23659c = new ReactAdapterPackage();

    /* JADX INFO: renamed from: e */
    private List f23661e = null;

    /* JADX INFO: renamed from: f */
    private FabricComponentsRegistry f23662f = null;

    public C6209b(List list) {
        this.f23657a = new C6210c(list, null);
    }

    /* JADX INFO: renamed from: b */
    private synchronized NativeModulesProxy m26611b(ReactApplicationContext reactApplicationContext, C0030b c0030b) {
        try {
            NativeModulesProxy nativeModulesProxy = this.f23660d;
            if (nativeModulesProxy != null && nativeModulesProxy.getReactContext() != reactApplicationContext) {
                m26612c(null);
            }
            if (this.f23660d == null) {
                C0030b c0030bM26615b = c0030b != null ? c0030b : this.f23657a.m26615b(reactApplicationContext);
                InterfaceC2690r interfaceC2690r = this.f23658b;
                if (interfaceC2690r != null) {
                    m26612c(new NativeModulesProxy(reactApplicationContext, c0030bM26615b, interfaceC2690r));
                } else {
                    m26612c(new NativeModulesProxy(reactApplicationContext, c0030bM26615b));
                }
            }
            if (c0030b != null && c0030b != this.f23660d.getModuleRegistry()) {
                AbstractC2678f.m10379a().m2549b("❌ NativeModuleProxy was configured with a different instance of the modules registry.", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f23660d;
    }

    /* JADX INFO: renamed from: c */
    private void m26612c(NativeModulesProxy nativeModulesProxy) {
        this.f23660d = nativeModulesProxy;
        if (nativeModulesProxy != null) {
            nativeModulesProxy.getKotlinInteropModuleRegistry().m10402j(this.f23660d);
        }
    }

    /* JADX INFO: renamed from: a */
    protected List m26613a(ReactApplicationContext reactApplicationContext, C0030b c0030b, InterfaceC0446c interfaceC0446c) {
        ArrayList arrayList = new ArrayList(2);
        NativeModulesProxy nativeModulesProxyM26611b = m26611b(reactApplicationContext, c0030b);
        if (interfaceC0446c != null) {
            interfaceC0446c.apply(nativeModulesProxyM26611b.getKotlinInteropModuleRegistry().m10398e());
        }
        arrayList.add(nativeModulesProxyM26611b);
        arrayList.add(new ModuleRegistryReadyNotifier(c0030b));
        Iterator it = ((C6211d) c0030b.m114b(C6211d.class)).m26618b().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((InterfaceC4486M) it.next()).createNativeModules(reactApplicationContext));
        }
        arrayList.add(new ExpoBridgeModule(reactApplicationContext, new WeakReference(nativeModulesProxyM26611b)));
        return arrayList;
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        NativeModulesProxy nativeModulesProxyM26611b = m26611b(reactApplicationContext, null);
        C0030b moduleRegistry = nativeModulesProxyM26611b.getModuleRegistry();
        Iterator it = this.f23659c.mo1719f(reactApplicationContext).iterator();
        while (it.hasNext()) {
            moduleRegistry.m117e((InterfaceC0447d) it.next());
        }
        List listM26613a = m26613a(reactApplicationContext, moduleRegistry, null);
        if (this.f23661e != null) {
            nativeModulesProxyM26611b.getKotlinInteropModuleRegistry().m10403k(this.f23661e);
        }
        return listM26613a;
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList(this.f23657a.m26616c(reactApplicationContext));
        NativeModulesProxy nativeModulesProxyM26611b = m26611b(reactApplicationContext, null);
        Objects.requireNonNull(nativeModulesProxyM26611b);
        List listM10397d = nativeModulesProxyM26611b.getKotlinInteropModuleRegistry().m10397d();
        this.f23661e = listM10397d;
        arrayList.addAll((List) listM10397d.stream().map(new Function() { // from class: expo.modules.adapters.react.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((C6323v) obj).m27028k();
            }
        }).collect(Collectors.toList()));
        this.f23662f = new FabricComponentsRegistry(listM10397d);
        return arrayList;
    }
}
