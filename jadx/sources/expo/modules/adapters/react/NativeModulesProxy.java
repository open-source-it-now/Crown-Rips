package expo.modules.adapters.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p007A6.C0030b;
import p259V6.AbstractC2678f;
import p259V6.AbstractC2682j;
import p259V6.C2685m;
import p259V6.C2686n;
import p259V6.InterfaceC2690r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeModulesProxy extends ReactContextBaseJavaModule {
    private static final String EXPORTED_METHODS_KEY = "exportedMethods";
    private static final String MODULES_CONSTANTS_KEY = "modulesConstants";
    private static final String NAME = "NativeUnimoduleProxy";
    private static final String UNDEFINED_METHOD_ERROR = "E_UNDEFINED_METHOD";
    private static final String VIEW_MANAGERS_METADATA_KEY = "viewManagersMetadata";
    private Map<String, Object> cachedConstants;
    private C2686n mKotlinInteropModuleRegistry;
    private C0030b mModuleRegistry;

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, C0030b c0030b) {
        super(reactApplicationContext);
        this.mModuleRegistry = c0030b;
        InterfaceC2690r interfaceC2690rM10384a = AbstractC2682j.f9483a.m10384a();
        Objects.requireNonNull(interfaceC2690rM10384a);
        this.mKotlinInteropModuleRegistry = new C2686n(interfaceC2690rM10384a, c0030b, new WeakReference(reactApplicationContext));
    }

    @ReactMethod
    public void callMethod(String str, String str2, ReadableArray readableArray, Promise promise) {
        if (this.mKotlinInteropModuleRegistry.m10399g(str)) {
            this.mKotlinInteropModuleRegistry.m10395b(str, str2, readableArray, new C2685m(promise));
            return;
        }
        promise.reject(UNDEFINED_METHOD_ERROR, "Method " + str2 + " of Java module " + str + " is undefined.");
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        Map<String, Object> map = this.cachedConstants;
        if (map != null) {
            return map;
        }
        this.mModuleRegistry.m113a();
        C2686n kotlinInteropModuleRegistry = getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.m10400h();
        kotlinInteropModuleRegistry.m10396c();
        HashMap map2 = new HashMap(3);
        map2.put(MODULES_CONSTANTS_KEY, new HashMap());
        map2.put(EXPORTED_METHODS_KEY, new HashMap());
        map2.put(VIEW_MANAGERS_METADATA_KEY, this.mKotlinInteropModuleRegistry.m10404l());
        AbstractC2678f.m10379a().m2550d("✅ Constants were exported");
        this.cachedConstants = map2;
        return map2;
    }

    public C2686n getKotlinInteropModuleRegistry() {
        return this.mKotlinInteropModuleRegistry;
    }

    C0030b getModuleRegistry() {
        return this.mModuleRegistry;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    ReactApplicationContext getReactContext() {
        return getReactApplicationContext();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        this.mModuleRegistry.m116d();
        this.mKotlinInteropModuleRegistry.m10401i();
    }

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, C0030b c0030b, InterfaceC2690r interfaceC2690r) {
        super(reactApplicationContext);
        this.mModuleRegistry = c0030b;
        Objects.requireNonNull(interfaceC2690r);
        this.mKotlinInteropModuleRegistry = new C2686n(interfaceC2690r, c0030b, new WeakReference(reactApplicationContext));
    }
}
