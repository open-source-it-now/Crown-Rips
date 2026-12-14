package expo.modules.adapters.react;

import com.facebook.react.bridge.BaseJavaModule;
import p007A6.C0030b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ModuleRegistryReadyNotifier extends BaseJavaModule {
    private C0030b mModuleRegistry;

    public ModuleRegistryReadyNotifier(C0030b c0030b) {
        this.mModuleRegistry = c0030b;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ModuleRegistryReadyNotifier";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        this.mModuleRegistry.m113a();
    }
}
