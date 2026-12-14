package p595w6;

import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.Collections;
import java.util.List;
import p043D6.InterfaceC0447d;
import p055E6.InterfaceC0527a;

/* JADX INFO: renamed from: w6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9299a implements InterfaceC0527a, InterfaceC0447d {

    /* JADX INFO: renamed from: a */
    private ReactContext f34917a;

    public C9299a(ReactContext reactContext) {
        this.f34917a = reactContext;
    }

    @Override // p043D6.InterfaceC0447d
    /* JADX INFO: renamed from: c */
    public List mo1713c() {
        return Collections.singletonList(InterfaceC0527a.class);
    }

    @Override // p055E6.InterfaceC0527a
    /* JADX INFO: renamed from: d */
    public void mo2119d(String str, Bundle bundle) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f34917a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, Arguments.fromBundle(bundle));
    }
}
