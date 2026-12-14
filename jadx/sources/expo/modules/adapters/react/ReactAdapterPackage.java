package expo.modules.adapters.react;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import expo.modules.core.BasePackage;
import java.util.Arrays;
import java.util.List;
import p583v6.C9248f;
import p595w6.C9299a;
import p595w6.C9300b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ReactAdapterPackage extends BasePackage {
    @Override // expo.modules.core.BasePackage, p043D6.InterfaceC0450g
    /* JADX INFO: renamed from: f */
    public List mo1719f(Context context) {
        ReactContext reactContext = (ReactContext) context;
        return Arrays.asList(new C9300b(reactContext), new C9299a(reactContext), new C9248f(reactContext));
    }
}
