package p422i8;

import com.facebook.react.InterfaceC4486M;
import com.facebook.react.bridge.ReactApplicationContext;
import io.invertase.firebase.analytics.NativeRNFBTurboAnalytics;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: i8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6868m implements InterfaceC4486M {
    @Override // com.facebook.react.InterfaceC4486M
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NativeRNFBTurboAnalytics(reactApplicationContext));
        return arrayList;
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.EMPTY_LIST;
    }
}
