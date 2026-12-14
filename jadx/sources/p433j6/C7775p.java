package p433j6;

import com.facebook.react.AbstractC4491S;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.optimove.reactnative.OptimoveReactNativeModule;
import java.util.HashMap;
import java.util.Map;
import p172O3.InterfaceC1784a;

/* JADX INFO: renamed from: j6.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7775p extends AbstractC4491S {

    /* JADX INFO: renamed from: j6.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1784a {
        a() {
        }

        @Override // p172O3.InterfaceC1784a
        /* JADX INFO: renamed from: a */
        public Map mo7018a() {
            HashMap map = new HashMap();
            map.put("OptimoveReactNative", new ReactModuleInfo("OptimoveReactNative", "OptimoveReactNative", false, false, false, true));
            return map;
        }
    }

    @Override // com.facebook.react.AbstractC4493a
    /* JADX INFO: renamed from: c */
    public InterfaceC1784a mo11457c() {
        return new a();
    }

    @Override // com.facebook.react.AbstractC4493a, com.facebook.react.InterfaceC4486M
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("OptimoveReactNative")) {
            return new OptimoveReactNativeModule(reactApplicationContext);
        }
        return null;
    }
}
